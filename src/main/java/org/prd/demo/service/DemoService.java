package org.prd.demo.service;

import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.Duration;

@Service
public class DemoService {

    public Mono<String> buscar() {
        return Mono.just("Pedro");
    }

    public Flux<String> listar() {
        return Flux.just("Pedro", "Juan", "Diego");
    }

    public Flux<String> listarLento() {
        return Flux.just("Pedro", "Juan", "Diego").delaySequence(Duration.ofSeconds(5));
    }

}