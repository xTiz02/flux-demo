package org.prd.demo.controller;

import org.prd.demo.model.Product;
import org.prd.demo.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    @GetMapping("/all")
    public Flux<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    @GetMapping(value = "/stream", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<Product> streamAllProducts() {
        return productService.getAllProducts();
    }

    @GetMapping(value = "/stream/error", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<Product> streamAllProductsWithError() {
        return productService.getAllProductsWithError();
    }

    @GetMapping("/byName")
    public Mono<ResponseEntity<Product>> getProductByName(@RequestParam(name = "name") String name) {
        return productService.getProductByName(name)
                .map(p-> ResponseEntity.ok(p))
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }

    @GetMapping("all/page")
    public Mono<ResponseEntity<Page<Product>>> getAllProducts(
            @RequestParam(name = "page", defaultValue = "0") int page,
            @RequestParam(name = "size", defaultValue = "5") int size)
    {
        Pageable pageable = PageRequest.of(page, size);
        return productService.getAllProductsPage(pageable)
                .map(p-> ResponseEntity.ok(p))
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }

    @PostMapping("/save")
    public Mono<ResponseEntity<Product>> saveProduct(@RequestBody Product product) {
        return productService.saveProduct(product)
                .map(p-> ResponseEntity.ok(p))
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }

    @PutMapping("/update/{id}")
    public Mono<ResponseEntity<Product>> updateProduct(@PathVariable String id, @RequestBody Product product) {
        return productService.updateProduct(id, product)
                .map(p-> ResponseEntity.ok(p))
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/delete/{id}")
    public Mono<Void> deleteProduct(@PathVariable String id) {
        return productService.deleteProduct(id);
    }
}