package com.himanshu.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.himanshu.DTO.ProductRequest;
import com.himanshu.DTO.ProductResponse;
import com.himanshu.DTO.ProductUpdateRequest;
import com.himanshu.entity.Product;
import org.springframework.data.domain.Page;

import java.util.List;


public interface ProductService {

    ProductResponse createProduct(ProductRequest product);

    ProductResponse getProductById(Long id);

    Page<Product> getAllProductsWithPagination(int page, int size);

    ProductResponse updateProduct(Long id, ProductUpdateRequest request);

    void deleteProduct(Long id);

    List<ProductResponse> getAllProducts();

}
