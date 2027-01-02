package com.app.Ecomm.App.service;

import com.app.Ecomm.App.dto.ProductRequest;
import com.app.Ecomm.App.dto.ProductResponse;
import com.app.Ecomm.App.entity.Product;
import com.app.Ecomm.App.exceptions.ResourceNotFoundException;
import com.app.Ecomm.App.repository.ProductRepository;
import org.jspecify.annotations.Nullable;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ProductService {
    private ProductRepository productRepository;
    public ProductService(ProductRepository productRepository){
        this.productRepository=productRepository;
    }

    public ProductResponse createProduct(ProductRequest productRequest) {
        Product product=new Product();
        updateProductFromRequest(product,productRequest);
        Product saved= productRepository.save(product);
        return mapToProductResponse(saved);
    }

    private void updateProductFromRequest(Product product, ProductRequest productRequest){
        product.setName(productRequest.getName());
        product.setDescription(productRequest.getDescription());
        product.setPrice(productRequest.getPrice());
        product.setCategory(productRequest.getCategory());
        product.setImageUrl(productRequest.getImageUrl());
        product.setStockQuantity(productRequest.getStockQuantity());
    }

    private ProductResponse mapToProductResponse(Product product){
        ProductResponse response=new ProductResponse();

        response.setId(String.valueOf(product.getId()));
        response.setName(product.getName());
        response.setPrice(product.getPrice());
        response.setDescription(product.getDescription());
        response.setCategory(product.getCategory());
        response.setActive(product.getActive());
        response.setImageUrl(product.getImageUrl());
        response.setStockQuantity(product.getStockQuantity());
        return response;
    }

    public ProductResponse updateProduct(ProductRequest productRequest, Long id) {
        Product existingProduct= productRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Product not found with id"+ id));
        updateProductFromRequest(existingProduct,productRequest);
        Product savedProduct=productRepository.save(existingProduct);
        return mapToProductResponse(savedProduct);
    }

    public  List<ProductResponse> getProducts() {
        return productRepository.findByActiveTrue().stream()
                .map(this::mapToProductResponse)
                .collect(Collectors.toList());
    }
    public void deleteProduct(Long id) {
        Product product= productRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Product not found with id"+ id));
                    product.setActive(false);
                    productRepository.save(product);
    }

    public  List<ProductResponse> searchProducts(String keyword) {
        return productRepository.searchProduct(keyword).stream()
                .map(this::mapToProductResponse)
                .collect(Collectors.toList());
    }
}
