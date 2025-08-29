package org.prd.demo;

import org.prd.demo.model.Product;
import org.prd.demo.model.rep.ProductRepository;
import org.prd.demo.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import reactor.core.publisher.Flux;

@SpringBootApplication
public class DemoApplication implements CommandLineRunner {

//    @Autowired
//    private ProductRepository productRepository;

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
//        productRepository.saveAll(
//                Flux.just(
//                        new Product("Product 1","Descripción 1",100.9, "Category 1"),
//                        new Product("Product 2","Descripción 2",200.9, "Category 2"),
//                        new Product("Product 3","Descripción 3",300.9, "Category 3"),
//                        new Product("Product 4","Descripción 4",400.9, "Category 4"),
//                        new Product("Product 5","Descripción 5",500.9, "Category 5"),
//                        new Product("Product 6","Descripción 6",600.9, "Category 6"),
//                        new Product("Product 7","Descripción 7",700.9, "Category 7"),
//                        new Product("Product 8","Descripción 8",800.9, "Category 8"),
//                        new Product("Product 9","Descripción 9",900.9, "Category 9"),
//                        new Product("Product 10","Descripción 10",1000.9, "Category 10"),
//                        new Product("Product 11","Descripción 11",1100.9, "Category 11"),
//                        new Product("Product 12","Descripción 12",1200.9, "Category 12"),
//                        new Product("Product 13","Descripción 13",1300.9, "Category 13"),
//                        new Product("Product 14","Descripción 14",1400.9, "Category 14"),
//                        new Product("Product 15","Descripción 15",1500.9, "Category 15"),
//                        new Product("Product 16","Descripción 16",1600.9, "Category 16")
//                )
//        ).subscribe();


    }
}