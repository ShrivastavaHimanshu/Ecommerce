package com.himanshu.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.himanshu.DTO.ProductRequest;
import com.himanshu.DTO.ProductResponse;
import com.himanshu.DTO.ProductUpdateRequest;
import com.himanshu.entity.Product;
import com.himanshu.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService){
        this.productService = productService;
    }

    // Create
    @PostMapping
    public ResponseEntity<ProductResponse> createProduct(@Valid @RequestBody ProductRequest product) {
        return ResponseEntity.ok(productService.createProduct(product));
    }


    // public method for external use - get product by id
    @GetMapping("/{id}")
    public ResponseEntity<ProductResponse> getProduct(@PathVariable Long id) {
        return ResponseEntity.ok(productService.getProductById(id));
    }

     // get All products by pagenation
     @GetMapping
     public ResponseEntity<Page<Product>> getAllProductsWithPagination(
             @RequestParam(defaultValue = "0") int page,
             @RequestParam(defaultValue = "10") int size) {
           return ResponseEntity.ok(productService.getAllProductsWithPagination(page, size));
     }

     // get all products

    @GetMapping("/all")
    public ResponseEntity<List<ProductResponse>> getAllProducts() {
        return ResponseEntity.ok(productService.getAllProducts());
    }


    // Update
    @PutMapping("/{id}")
    public ResponseEntity<ProductResponse> updateProduct(@PathVariable Long id,
                                                         @Valid @RequestBody ProductUpdateRequest request) {
        return ResponseEntity.ok(productService.updateProduct(id, request));
    }

    // delete product
    @DeleteMapping("/{id}")
    public ResponseEntity<String>  deleteProduct(@PathVariable Long id){
        productService.deleteProduct(id);
        return ResponseEntity.ok("Product deleted successfully");
    }
}
