package com.inferredgate.gatewaycore;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class GatewayCoreApplication {

    public static void main(String[] args) {
        SpringApplication.run(GatewayCoreApplication.class, args);
    }

    @Bean
    public RouteLocator customRouteLocator(RouteLocatorBuilder builder) {
        return builder.routes()
                .route("mock_route", r -> r.path("/mock/**")
                        .uri("http://httpbin.org:80/get")) // A simple mock endpoint for testing
                .build();
    }
}
