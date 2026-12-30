package com.app.Ecomm.App.controller;

import com.app.Ecomm.App.dto.ProductRequest;
import com.app.Ecomm.App.dto.ProductResponse;
import com.app.Ecomm.App.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/product")
@RequiredArgsConstructor
public class ProductController {

  //if we use final in field injection with requiredArgsConstructor it will act as dependency injection
      private final ProductService productService;
      //this is one method to do dependency injection using constructor injection
//    public ProductController(ProductService productService){
//        this.productService=productService;
//    }

    @PostMapping
    public ResponseEntity<ProductResponse> createProduct(@RequestBody ProductRequest productRequest){
        return new ResponseEntity<ProductResponse>(productService.createProduct(productRequest), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<ProductResponse>> getProducts(){
        return ResponseEntity.ok(productService.getProducts());
    }

    @GetMapping("/search")
    public ResponseEntity<List<ProductResponse>> searchProducts(@RequestParam String keyword){
        return ResponseEntity.ok(productService.searchProducts(keyword));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductResponse> updateProduct(@RequestBody ProductRequest productRequest, @PathVariable Long id){
        return productService.updateProduct(productRequest,id)
                .map(ResponseEntity::ok)
                .orElseGet(()->ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void>deleteProduct(@PathVariable Long id){
         boolean product=productService.deleteProduct(id);
         if(product) { //if product is deleted thn show no content found which means its deleted from database
            return ResponseEntity.noContent().build();
         }
         return ResponseEntity.notFound().build(); //else product not found
    }

}
