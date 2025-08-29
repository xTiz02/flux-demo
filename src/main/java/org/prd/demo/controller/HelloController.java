package org.prd.demo.controller;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.Duration;

@RestController
public class HelloController {


    @GetMapping("/mono")
    public Mono<String> hello(){
        return Mono.just("Hello World");
    }

    @GetMapping(value = "/event", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<String> helloFluxEvent(){
        return Flux.just("Hello", "World", "Flux").delayElements(Duration.ofSeconds(1));
    }

    @GetMapping(value = "/flux")
    public Flux<String> helloFlux(){
        return Flux.just("Hello", "World", "Flux").delayElements(Duration.ofSeconds(1));
    }
}