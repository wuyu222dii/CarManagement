package com.wfit.carmanagement.interceptor;

import com.alibaba.fastjson.JSON;
import com.wfit.carmanagement.annotate.SkipLoginValidation;
import com.wfit.carmanagement.domain.Result;
import com.wfit.carmanagement.domain.TokenThreadLocal;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.Arrays;
import java.util.List;

import static com.wfit.carmanagement.utils.JwtUtil.getClaim;
import static com.wfit.carmanagement.utils.JwtUtil.isTokenValid;

@Slf4j
@Component
public class LoginInterceptor implements HandlerInterceptor {

    private static final List<String> WHITE_LIST = Arrays.asList(
            "/api/users/login",
            "/api/admin/login",
            "/api/users/register",
            "/api/common/upload",
            "/api/contract",
            "/api/swagger-ui",
            "/api/swagger-ui/",
            "/api/v3/api-docs",
            "/api/swagger-resources",
            "/api/webjars"
    );

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        String path = request.getRequestURI();

        if (isWhiteListed(path)) {
            return true;
        }

        if (handler instanceof HandlerMethod) {
            HandlerMethod handlerMethod = (HandlerMethod) handler;
            if (handlerMethod.getBeanType().isAnnotationPresent(SkipLoginValidation.class)
                    || handlerMethod.hasMethodAnnotation(SkipLoginValidation.class)) {
                return true;
            }
        }

        String token = request.getHeader("Authorization");
        if (token != null && token.startsWith("Bearer ")) {
            token = token.substring(7);
        }

        if (token == null || !isTokenValid(token)) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.setContentType("application/json;charset=UTF-8");
            try {
                response.getWriter().write(JSON.toJSONString(Result.error(401, "login error.")));
            } catch (Exception e) {
                log.error("write auth response failed", e);
            }
            return false;
        }

        Object userIdClaim = getClaim(token, "userId");
        if (userIdClaim instanceof Number) {
            TokenThreadLocal.setUserId(((Number) userIdClaim).longValue());
        }

        return true;
    }

    @Override
    public void postHandle(HttpServletRequest request, HttpServletResponse response,
                           Object handler, ModelAndView modelAndView) {
        // no-op
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response,
                                Object handler, Exception ex) {
        TokenThreadLocal.removeUserId();
    }

    private boolean isWhiteListed(String path) {
        if (WHITE_LIST.contains(path)) {
            return true;
        }
        for (String prefix : WHITE_LIST) {
            if (path.startsWith(prefix)) {
                return true;
            }
        }
        return false;
    }
}
