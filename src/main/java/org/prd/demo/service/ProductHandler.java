package org.prd.demo.service;

import org.prd.demo.model.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

@Component
public class ProductHandler {

    @Autowired
    private ProductService productService;

    private Mono<ServerResponse> error404 = ServerResponse.notFound().build();
    private Mono<ServerResponse> error406 = ServerResponse.status(HttpStatus.NOT_ACCEPTABLE).build();

    public Mono<ServerResponse> getAllProducts(ServerRequest request) {
        return ServerResponse.ok().body(productService.getAllProducts(), Product.class);
    }

    public Mono<ServerResponse> getProductByName(ServerRequest request) {
        String name = request.queryParam("name").orElse("");
        return productService.getProductByName(name)
                .flatMap(p-> ServerResponse.ok().body(Mono.just(p), Product.class))
                .switchIfEmpty(error404);
    }

    public Mono<ServerResponse> saveProduct(ServerRequest request) {
        return request.bodyToMono(Product.class)
                .flatMap(product -> productService.saveProduct(product))
                .flatMap(p-> ServerResponse.ok().body(Mono.just(p), Product.class))
                .switchIfEmpty(error406);
    }

    public Mono<ServerResponse> updateProduct(ServerRequest request) {
        String id = request.pathVariable("id");
        return request.bodyToMono(Product.class)
                .flatMap(product -> productService.updateProduct(id, product))
                .flatMap(p-> ServerResponse.ok().body(Mono.just(p), Product.class))
                .switchIfEmpty(error404);
    }

    public Mono<ServerResponse> deleteProduct(ServerRequest request) {
        String id = request.pathVariable("id");
        return productService.deleteProduct(id)
                .then(ServerResponse.ok().build())
                .switchIfEmpty(error404);
    }

}