package org.prd.demo.service;

import org.prd.demo.model.Product;
import org.prd.demo.model.rep.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.Duration;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;


    public Flux<Product> getAllProducts() {
        return productRepository.findAll().delayElements(Duration.ofSeconds(1));
    }

    public Flux<Product> getAllProductsWithError() {
        return productRepository.findAll().delayElements(Duration.ofSeconds(1))
                .flatMap(pro->{
                    if(pro.getName().equals("Product 4")){
                        return Mono.error(new RuntimeException("Product 4 not found"));
                    }
                    return Mono.just(pro);
                })//.onErrorContinue((e,p)->{
//                    System.out.println(p);
//                    //Si se produce un error, se sigue con el flujo de datos
//                    System.out.println("Error: "+e.getMessage());
//                })//si hay un error que no se puede manejar, se puede usar onErrorStop() para detener el flujo
                //Reintentar la operación 2 veces si falla con retry() o retryWhen() para reintentar la operación en función de una condición
                //.retry(2);
                //En caso de error, se puede manejar con un valor por defecto
                .onErrorReturn(new Product("Product 4","Product 4",4.0,"Category 4"));



    }

    public Mono<Product> getProductByName(String name) {
        return productRepository.findByName(name);
    }

    public Mono<Product> saveProduct(Product product) {
        return productRepository.insert(product);
    }

    public Mono<Product> updateProduct(String id,Product product) {
        return productRepository.findById(id)
                .flatMap(p->{
                    p.setName(product.getName());
                    p.setDescription(product.getDescription());
                    p.setPrice(product.getPrice());
                    p.setCategory(product.getCategory());
                    return productRepository.save(p);
                });
    }

    public Mono<Page<Product>> getAllProductsPage(Pageable pageable) {
        return productRepository.findAll()
                .collectList()
                .zipWith(productRepository.count())
                .map(data->{
                    return new PageImpl<>(data.getT1(),pageable,data.getT2());
                });
    }

    public Mono<Void> deleteProduct(String id) {
        return productRepository.deleteById(id);
    }
}