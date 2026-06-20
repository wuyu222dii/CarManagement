package com.wfit.carmanagement.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import springfox.documentation.builders.PathSelectors;
import springfox.documentation.builders.RequestHandlerSelectors;
import springfox.documentation.spi.DocumentationType;
import springfox.documentation.spring.web.plugins.Docket;
// Swagger 是一款可以根据 resutful 风格生成的接口开发文档
@Configuration
public class SwaggerConfig {

    @Bean
    public Docket api() {
        return new Docket(DocumentationType.SWAGGER_2)
                .select()
                .apis(RequestHandlerSelectors.basePackage("com.wfit.carmanagement")) // 设置扫描的包
                .paths(PathSelectors.any()) // 设置扫描的路径
                .build()
                .pathMapping("/"); // 设置基础路径;
    }
}
