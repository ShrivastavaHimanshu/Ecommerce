package com.himanshu.service.impl;

import com.himanshu.DTO.ProductMapper;
import com.himanshu.DTO.ProductRequest;
import com.himanshu.DTO.ProductResponse;
import com.himanshu.DTO.ProductUpdateRequest;
import com.himanshu.entity.Product;
import com.himanshu.exception.ProductNotFoundException;
import com.himanshu.repository.ProductRepository;
import com.himanshu.service.ProductService;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {


    private final ProductRepository productRepository;

    public ProductServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

     // Private method for internal use - returns raw entity
     private Product findProductById(Long id) {
         return productRepository.findById(id)
                 .orElseThrow(() -> new ProductNotFoundException(id));
     }

     @Override
    public ProductResponse createProduct(ProductRequest productReq) {
        Product product = ProductMapper.toEntity(productReq);
        Product saved = productRepository.save(product);
        return ProductMapper.toResponse(saved);
    }

    // Public method for API - returns DTO
    @Override
    public ProductResponse getProductById(Long id) {
        return ProductMapper.toResponse(findProductById(id));
    }


    @Override
    public Page<Product> getAllProductsWithPagination(int page, int size) {
        Pageable pageable = PageRequest.of(page,size, Sort.by("id").descending());
       return  productRepository.findAll(pageable);
    }

    // Update now uses the private helper
    @Override
    public ProductResponse updateProduct(Long id, ProductUpdateRequest request) {
        Product existing = findProductById(id); // ← use private method here

        existing.setName(request.getName());
        existing.setDescription(request.getDescription());
        existing.setPrice(request.getPrice());
        existing.setStockQuantity(request.getStockQuantity());
        existing.setCategory(request.getCategory());
        existing.setBrand(request.getBrand());

        Product saved = productRepository.save(existing);
        return ProductMapper.toResponse(saved);
    }


    @Override
    public void deleteProduct(Long id) {
        Product existing = findProductById(id);
        productRepository.delete(existing);
    }

    //@Cacheable("products")
    @Override
    public List<ProductResponse> getAllProducts() {
        return productRepository.findAll()
                .stream()
                .map(ProductMapper::toResponse)
                .toList();
    }
}
