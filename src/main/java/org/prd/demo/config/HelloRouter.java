package org.prd.demo.config;

import org.prd.demo.service.HelloHandler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.RouterFunctions;
import org.springframework.web.reactive.function.server.ServerResponse;

@Configuration
public class HelloRouter {

    @Autowired
    private HelloHandler helloHandler;

    @Bean
    public RouterFunction<ServerResponse> route() {
        return RouterFunctions.route()
                .GET("/route/mono", (serverRequest)-> helloHandler.getMonoHelloWorld(serverRequest))
                .GET("/route/flux", (serverRequest)-> helloHandler.getFluxHelloWorld(serverRequest))
                .build();
    }
}