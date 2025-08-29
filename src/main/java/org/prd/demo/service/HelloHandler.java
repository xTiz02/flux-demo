package org.prd.demo.service;

import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.Duration;

@Component
public class HelloHandler {

    public Mono<ServerResponse> getMonoHelloWorld(ServerRequest request) {
        //Path variable
        //String name = request.pathVariable("name");
        //Query parameter
        //String name = request.queryParam("name").orElse("World");
        //Body
        //String name = request.bodyToMono(String.class).block();
        //Header
        //String name = request.headers().header("name").get(0);

        return ServerResponse.ok().body(Mono.just("Hello World Mono"), String.class);
    }

    public Mono<ServerResponse> getFluxHelloWorld(ServerRequest request) {
        return ServerResponse.ok()
                .contentType(MediaType.TEXT_EVENT_STREAM)
                //.contentType(MediaType.TEXT_PLAIN)
                //.contentType(MediaType.APPLICATION_JSON)
                .body(Flux.just("Hello", "World", "Flux").delayElements(Duration.ofSeconds(1)), String.class);
    }
}