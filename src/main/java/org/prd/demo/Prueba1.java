package org.prd.demo;

import reactor.core.Disposable;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.Duration;
import java.util.List;

public class Prueba1 {
    public static void main(String[] args) throws InterruptedException {
        /*
        * El backpressure en la programación reactiva con Spring WebFlux es un mecanismo de control
        *  de flujo que permite manejar la velocidad a la que se emiten y consumen los datos en un
        * sistema reactivo. Su objetivo es evitar que un Productor (Publisher) envíe más datos de los
        *  que un Consumidor (Subscriber) puede procesar, evitando así sobrecarga de memoria o bloqueos del sistema.
        * */
        Flux<Integer> flux = Flux.range(1,5)
                .doOnNext(i -> System.out.println("Produciendo: " + i));
                //.delayElements(Duration.ofMillis(100)); // Simula un productor lento
        flux.subscribe(data -> {
            System.out.println("Consumiendo: " + data);
//            try {
//                Thread.sleep(500); // Simula un consumidor mucho más lento
//            } catch (InterruptedException e) {
//                e.printStackTrace();
//            }
        }, error -> {
            System.out.println("Error: " + error.getMessage());
        },() -> {
            System.out.println("Proceso completado");
        });

        //Permite controlar la cantidad de elementos que se solicitan al productor.
        //flux.limitRate(10).subscribe(System.out::println);
        //Guarda los elementos en un buffer cuando el consumidor no puede seguir el ritmo.
        //flux.onBackpressureBuffer(20).subscribe(System.out::println);
        //Descarta los elementos cuando el consumidor no puede procesarlos a tiempo.
        //flux.onBackpressureDrop(i -> System.out.println("Descartado: " + i))
        //        .subscribe(System.out::println);
        //Solo mantiene el último elemento, descartando los anteriores si hay sobrecarga.
        flux.onBackpressureLatest().subscribe(x -> {
            if (x == 5) {
                try {
                    Thread.sleep(1000);

                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

            }
            System.out.println("El último es: " + x);
        });

        //Cancelar un flux
        System.out.println("Cancelar un flux 1--------------------------------------");

        Flux<Integer> flux2 = Flux.range(1, 100)
                .take(5); // Solo se recibirán 5 elementos
        flux2.subscribe(System.out::println);

        System.out.println("Cancelar un flux 2--------------------------------------");
        Flux<Long> flux3 = Flux.interval(Duration.ofSeconds(1)); // Genera un número cada segundo

        Disposable subscription = flux3.subscribe(
                data -> System.out.println("Recibido: " + data),
                error -> System.err.println("Error: " + error),
                () -> System.out.println("Completado")
        );

        // Cancelar la suscripción después de 5 segundos
        Thread.sleep(5000);
        subscription.dispose();
        System.out.println("Suscripción cancelada.");


        //Flux con flatMap
        System.out.println("Flux con flatMap--------------------------------------");
        Flux<List<Integer>> flux4 = Flux.just(List.of(1, 2, 3), List.of(4, 5, 6), List.of(7, 8, 9));
        flux4.flatMap(list -> Flux.fromIterable(list)) // Convierte cada lista en un Flux de elementos individuales
                .subscribe(System.out::println);

        //Flux con concat / permite concatenar varios flujos en uno solo
//        Flux<String> firstFlux = Flux.fromArray(new String[]{"a", "b", "c"});
//        Flux<String> secondFlux = Flux.fromArray(new String[]{"d", "e", "f"});
//
//        Flux<String> fluxConcat = Flux.concat(firstFlux,secondFlux);
//
//        fluxConcat.subscribe(element -> System.out.println(element + " "));

        //Flux con merge / permite mezclar varios flujos en uno solo
        Flux<String> firstFlux2 = Flux.fromArray(new String[]{"a", "b", "c"});
        Flux<String> secondFlux2 = Flux.fromArray(new String[]{"d", "e", "f"});

        Flux<String> fluxMerge = Flux.merge(firstFlux2,secondFlux2);

        fluxMerge.subscribe(element -> System.out.println(element + " "));

        Flux<String> flux5 = Flux.fromArray(new String[]{"a", "b", "c"});
        Mono<String> mono = Mono.just("f");

        Flux<String> fluxConcat = flux5.concatWith(mono);

        fluxConcat.subscribe(element -> System.out.println(element + " "));


        System.out.println("Flux con zip--------------------------------------");
        //Flux con zip / permite combinar varios flujos en uno solo
        Flux<String> firstFlux3 = Flux.fromArray(new String[]{"a", "b", "c"});
        Flux<String> secondFlux3 = Flux.fromArray(new String[]{"d", "e", "f"});
        Flux<String> thirdFlux3 = Flux.fromArray(new String[]{"g", "h", "i"});

        Flux<String> fluxZip = Flux.zip(firstFlux3, secondFlux3, thirdFlux3)
                .map(tuple -> tuple.getT1() + tuple.getT2() + tuple.getT3());

        fluxZip.subscribe(element -> System.out.println(element + " "));


        Flux<String> flux10 = Flux.just("A", "B", "C");
        Flux<String> flux20 = Flux.just("D", "E", "F");

        flux10.zipWith(flux20,(first,second) -> first + second).subscribe(System.out::println);



    }
}