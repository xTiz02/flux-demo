package org.prd.demo;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public class Prueba2 {
    public static void main(String[] args) {

        //Este operador devuelve un valor predeterminado cuando ocurre un error.
        Flux<String> flux = Flux.just("A", "B")
                .concatWith(Mono.error(new RuntimeException("Error inesperado")))
                .concatWith(Flux.just("C"))//No se ejecuta por el error
                .onErrorReturn("Valor por defecto");

        flux.subscribe(System.out::println);

        //Este operador permite recuperar el flujo con otro Publisher en caso de error.
        Flux<String> flux2 = Flux.just("A", "B")
                .concatWith(Mono.error(new RuntimeException("Error en el flujo")))
                .concatWith(Flux.just("C")) //No se ejecuta por el error
                .onErrorResume(error -> {
                    System.out.println("Ocurrió un error: " + error.getMessage());
                    return Flux.just("Recuperado 1", "Recuperado 2"); //Se recupera el flujo
                });

        flux2.subscribe(System.out::println);

//        Flux<String> flux3 = Flux.just("A", "B")
//                .concatWith(Mono.error(new IllegalStateException("Estado inválido")))
//                .onErrorMap(error -> new CustomException("Error personalizado", error));
//
//        flux3.subscribe(
//                System.out::println,
//                error -> System.out.println("Manejando error: " + error.getMessage())
//        );
//        class CustomException extends RuntimeException {
//            public CustomException(String message, Throwable cause) {
//                super(message, cause);
//            }
//        }


        Flux<String> flux3 = Flux.just("A", "B", "C", "D")
                .map(e->{
                    if(e.equals("C")){
                        throw new RuntimeException("Error en C");
                    }
                    return e;
                }).onErrorContinue((ex,e) -> { //Continua con el flujo ignorando el error
                    System.out.println("Error: " + ex.getMessage());
                    System.out.println("Elemento: " + e);
                });

        flux3.log().subscribe(System.out::println);














    }
}