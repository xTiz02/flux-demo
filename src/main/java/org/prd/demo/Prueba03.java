package org.prd.demo;

import reactor.core.publisher.Flux;

import java.time.Duration;
import java.util.stream.Stream;

public class Prueba03 {
    public static void main(String[] args) throws InterruptedException {

        Flux<String> netFlux = Flux.fromStream(Prueba03.getStream())
                .delayElements(Duration.ofSeconds(1))
                //.share(); y //.publish(); //Va a compartir el flujo de datos entre los suscriptores
                .publish().refCount(2); //Necesita al menos 2 suscriptores para empezar a emitir datos

        netFlux.subscribe(s -> System.out.println("-Sub 1: " + s));
        Thread.sleep(4000);
        netFlux.subscribe(s -> System.out.println("*Sub 2: " + s));
        Thread.sleep(4000);
        netFlux.subscribe(s -> System.out.println("#Sub 3: " + s));
        Thread.sleep(5000);











    }

    public static Stream<String> getStream() {
        return Stream.of("Part1", "Part2", "Part3", "Part4", "Part5",
                "Part6", "Part7", "Part8", "Part9", "Part10", "Part11", "Part12",
                "Part13", "Part14", "Part15", "Part16", "Part17", "Part18", "Part19",
                "Part20", "Part21", "Part22", "Part23", "Part24", "Part25", "Part26",
                "Part27", "Part28", "Part29", "Part30", "Part31", "Part32", "Part33",
                "Part34", "Part35", "Part36", "Part37", "Part38", "Part39", "Part40",
                "Part41", "Part42", "Part43", "Part44", "Part45", "Part46", "Part47",
                "Part48", "Part49", "Part50", "Part51", "Part52", "Part53", "Part54",
                "Part55", "Part56", "Part57", "Part58", "Part59", "Part60", "Part61",
                "Part62", "Part63", "Part64", "Part65", "Part66", "Part67", "Part68",
                "Part69", "Part70", "Part71", "Part72", "Part73", "Part74", "Part75",
                "Part76", "Part77", "Part78", "Part79", "Part80", "Part81", "Part82",
                "Part83", "Part84", "Part85", "Part86", "Part87", "Part88", "Part89",
                "Part90", "Part91", "Part92", "Part93", "Part94", "Part95", "Part96",
                "Part97", "Part98", "Part99", "Part100");
    }
}