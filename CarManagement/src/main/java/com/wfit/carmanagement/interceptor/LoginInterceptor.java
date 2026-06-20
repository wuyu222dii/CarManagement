package com.wfit.carmanagement.interceptor;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.wfit.carmanagement.annotate.RequireAdmin;
import com.wfit.carmanagement.annotate.SkipLoginValidation;
import com.wfit.carmanagement.domain.Result;
import com.wfit.carmanagement.domain.TokenThreadLocal;
import com.wfit.carmanagement.utils.JwtUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.Arrays;
import java.util.List;

@Slf4j
@Component
public class LoginInterceptor implements HandlerInterceptor {

    private static final List<String> WHITE_LIST = Arrays.asList(
            "/api/users/login",
            "/api/admin/login",
            "/api/users/register",
            "/api/contract",
            "/api/swagger-ui",
            "/api/swagger-ui/",
            "/api/v3/api-docs",
            "/api/swagger-resources",
            "/api/webjars"
    );

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private ObjectMapper objectMapper;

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

        if (token == null || !jwtUtil.isTokenValid(token)) {
            writeJson(response, HttpServletResponse.SC_UNAUTHORIZED,
                    Result.error(401, "未登录或登录已过期"));
            return false;
        }

        Object userIdClaim = jwtUtil.getClaim(token, "userId");
        if (userIdClaim instanceof Number) {
            TokenThreadLocal.setUserId(((Number) userIdClaim).longValue());
        }

        Object roleClaim = jwtUtil.getClaim(token, "role");
        if (roleClaim != null) {
            TokenThreadLocal.setRole(String.valueOf(roleClaim));
        }

        if (handler instanceof HandlerMethod) {
            HandlerMethod handlerMethod = (HandlerMethod) handler;
            boolean requireAdmin = handlerMethod.getBeanType().isAnnotationPresent(RequireAdmin.class)
                    || handlerMethod.hasMethodAnnotation(RequireAdmin.class);
            if (requireAdmin && !"admin".equals(TokenThreadLocal.getRole())) {
                writeJson(response, HttpServletResponse.SC_FORBIDDEN,
                        Result.error(403, "无管理员权限"));
                return false;
            }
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
        TokenThreadLocal.clear();
    }

    private void writeJson(HttpServletResponse response, int status, Result result) {
        response.setStatus(status);
        response.setContentType("application/json;charset=UTF-8");
        try {
            response.getWriter().write(objectMapper.writeValueAsString(result));
        } catch (Exception e) {
            log.error("write auth response failed", e);
        }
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
