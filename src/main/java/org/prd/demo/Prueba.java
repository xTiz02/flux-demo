package org.prd.demo;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.Duration;

public class Prueba {
    public static void main(String[] args) {
        //Mono / cuando se necesita retornar un solo dato
        Mono<Integer> mono = Mono.just(1);
        mono.subscribe(m -> {
            System.out.println(m);
        });

        //Mono with error / cuando se necesita retornar un error
        Mono<Integer> monoError = Mono.error(new RuntimeException("Error"));
        monoError.subscribe(m -> {
            System.out.println(m);
        }, err -> {
            System.out.println("Error: " + err.getMessage());
        });

        //Mono with empty / cuando no hay datos que retornar pero se necesita un Mono para completar el flujo
        Mono<Integer> monoEmpty = Mono.empty();
        monoEmpty.subscribe(m -> {
            System.out.println(m); //onNext()
        }, err -> {
            System.out.println("Error: " + err.getMessage()); //onError()
        }, () -> {
            System.out.println("Empty"); //onComplete()
        });

        //Mono with supplier / cuando se necesita retornar un dato que se obtiene de un supplier
        Mono<Integer> monoSupplier = Mono.fromSupplier(() -> {
            return 2;
        });
        monoSupplier.subscribe(m -> {
            System.out.println(m);
        });

        //Mono with runnable / Se ejecuta un proceso y no retorna nada
        Mono<Integer> monoRunnable = Mono.fromRunnable(() -> {
            System.out.println("Runnable");
        });
        monoRunnable.subscribe(m -> {
            System.out.println(m);
        });

        //Mono with callable / se ejecuta un proceso y retorna un dato
        Mono<Integer> monoCallable = Mono.fromCallable(() -> {
            return 3;
        });
        monoCallable.subscribe(m -> {
            System.out.println(m);
        });

        //Mono with delay / se ejecuta un proceso y retorna un dato despues de un tiempo
        Mono<Integer> monoDelay = Mono.delay(Duration.ofSeconds(5)).map(m -> {
            return 4;
        });
        monoDelay.subscribe(m -> {
            System.out.println("Delay: " + m);
        });



        //Flux / cuando se necesita retornar varios datos
        Flux<Integer> flux = Flux.just(1, 2, 3, 4, 5);
        flux.subscribe(f -> {
            //System.out.println(f);
        });

        Flux<Integer> fluxRange = Flux.range(1, 5);

        fluxRange.filter(f-> f%2!=0).doOnNext(f -> {  //doOnNext() / se ejecuta antes de cada dato filtrado
            System.out.println("doOnNext: " + f);
        }).doOnComplete(()->{
            System.out.println("doOnComplete"); //doOnComplete() / se ejecuta al finalizar el flujo
        }).doOnDiscard(Integer.class, f -> {
            System.out.println("doOnDiscard: " + f);  //doOnDiscard() / se ejecuta cuando se descarta un dato
        }).doOnCancel(()->{
            System.out.println("doOnCancel"); //doOnCancel() / se ejecuta cuando se cancela el flujo
        }).doFirst(()->{
            System.out.println("doFirst"); //doFirst() / se ejecuta al principio del flujo
        }).doOnSubscribe(s -> {
            System.out.println("doOnSubscribe"); //doOnSubscribe() / se ejecuta al suscribirse al flujo
        }).doOnRequest(r -> {
            System.out.println("doOnRequest: " + r); //doOnRequest() / se ejecuta cuando se solicita un dato
        }).doOnTerminate(()->{
            System.out.println("doOnTerminate"); //doOnTerminate() / se ejecuta al finalizar el flujo
        }).doFinally(s -> {
            System.out.println("doFinally"); //doFinally() / se ejecuta al finalizar el flujo
        }).doAfterTerminate(() -> {
            System.out.println("doAfterTerminate"); //doAfterTerminate() / se ejecuta al finalizar el flujo
        }).subscribe(f -> {
            System.out.println("subscribe: " + f);
        });

        System.out.println("---------------------------------------------------");
        //Ejemplo
        Flux<String> nombres = Flux.just("Pedro Diaz", "Juan Rodriguez", "Maria Lana", "Luis Diaz", "Ana Maria");
        Flux<User> usuarios = nombres.map(n -> {
            var parts = n.split(" ");
            return new User(parts[0], parts[1]);
        }).filter(u ->u.getLastname().equals("Diaz")).doOnNext(u -> {
            if(u==null){
                throw new RuntimeException("Usuario no encontrado");
            }
            System.out.println(u);
        }).map(user -> {
            String nombre = user.getName().toUpperCase();
            user.setName(nombre);
            return user;
        });

        usuarios.subscribe(u -> {
            System.out.println(u.toString());
        }, err -> {
            System.out.println("Error: " + err.getMessage());
        },
        () -> {
            System.out.println("Complete");
        });







    }

    public static class User{
        private String name;
        private String lastname;

        public String getLastname() {
            return lastname;
        }

        public User(String name, String lastname) {
            this.lastname = lastname;
            this.name = name;
        }

        public void setLastname(String lastname) {
            this.lastname = lastname;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }


        @Override
        public String toString() {
            return "User{" +
                    "name='" + name + '\'' +
                    ", lastname='" + lastname +
                    '}';
        }
    }
}