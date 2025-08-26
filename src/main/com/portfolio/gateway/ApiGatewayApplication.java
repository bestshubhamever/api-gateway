package com.portfolio.gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class ApiGatewayApplication {

    public static void main(String[] args) {
        SpringApplication.run(ApiGatewayApplication.class, args);
    }

    @Bean
    public RouteLocator customRouteLocator(RouteLocatorBuilder builder) {
        return builder.routes()
                // User Service Routes
                .route("user-service", r -> r.path("/api/users/**", "/auth/**")
                        .uri("http://localhost:8081"))
                
                // Portfolio Service Routes
                .route("portfolio-service", r -> r.path("/api/portfolios/**", "/api/projects/**", "/api/skills/**")
                        .uri("http://localhost:8082"))
                
                // Notification Service Routes
                .route("notification-service", r -> r.path("/api/notifications/**")
                        .uri("http://localhost:8083"))
                
                // Static content and frontend
                .route("frontend", r -> r.path("/", "/static/**", "/assets/**")
                        .uri("http://localhost:3000"))
                
                build();
    }
}