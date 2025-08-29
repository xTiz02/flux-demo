package org.prd.demo;

import org.junit.jupiter.api.Test;
import org.prd.demo.service.DemoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.time.Duration;

@SpringBootTest
class DemoApplicationTests {

    @Test
    void contextLoads() {
    }

    @Autowired
    DemoService service;

    @Test
    void testMono(){
        Mono<String> uno = service.buscar();
        StepVerifier.create(uno).expectNext("Pedro").verifyComplete();
    }

    @Test
    void testVarios(){
        Flux<String> varios = service.listar();
        StepVerifier.create(varios).expectNext("Pedro").expectNext("Juan").expectNext("Diego").expectNext("estas").verifyComplete();
    }

    @Test
    void testVariosLenta(){
        Flux<String> varios = service.listarLento();
        StepVerifier.create(varios)
                .expectNext("Pedro")
                .thenAwait(Duration.ofSeconds(1))
                .expectNext("Juan")
                .thenAwait(Duration.ofSeconds(1))
                .expectNextMatches(n -> n.startsWith("D"))
                .expectNext("Diego")
                .thenAwait(Duration.ofSeconds(1)).verifyComplete();
    }

    @Test
    public void testCombinarFlujosUsandoMergeConDemora(){
        Flux<String> flux1 = Flux.just("Blenders", "Old", "Johnnie")
                .delayElements(Duration.ofSeconds(1));
        Flux<String> flux2 = Flux.just("Pride", "Monk", "Walker")
                .delayElements(Duration.ofSeconds(1));

        Flux<String> fluxMerge = Flux.merge(flux1,flux2).log();

        StepVerifier.create(fluxMerge)
                .expectSubscription() // Se espera que se haya suscrito
                .expectNextCount(6)
                .verifyComplete();
    }

    @Test
    public void testCombinarFlujosConDemoraConOperadorConcat(){
        Flux<String> flux1 = Flux.just("Blenders", "Old", "Johnnie")
                .delayElements(Duration.ofSeconds(1));
        Flux<String> flux2 = Flux.just("Pride", "Monk", "Walker")
                .delayElements(Duration.ofSeconds(1));

        Flux<String> fluxConcat = Flux.concat(flux1,flux2).log();

        StepVerifier.create(fluxConcat)
                .expectSubscription()
                .expectNext("Blenders", "Old", "Johnnie", "Pride", "Monk", "Walker")
                .verifyComplete();
    }

}