package com.wfit.carmanagement.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@Component
@ConfigurationProperties(prefix = "jwt")
public class JwtProperties {

    /**
     * HS256 密钥，至少 32 字符，生产环境请通过环境变量 JWT_SECRET 注入
     */
    private String secret = "dev-only-change-me-in-production-32chars";

    private long expirationMs = 3600000L;
}
