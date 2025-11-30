package com.mod2.citizen.router.config;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RouteConfig {

    @Bean
    public RouteLocator routes(RouteLocatorBuilder builder) {
        return builder.routes()
                .route("citizen_auth", r -> r
                        .path("/api/v1/auth/**")
                        .uri("http://citizen-spring:8081/"))
                .build();
    }
}
