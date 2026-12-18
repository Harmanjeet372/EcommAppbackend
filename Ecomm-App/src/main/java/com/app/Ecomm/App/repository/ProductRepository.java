package com.app.Ecomm.App.repository;

import com.app.Ecomm.App.dto.ProductResponse;
import com.app.Ecomm.App.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Collection;
import java.util.List;

public interface ProductRepository extends JpaRepository<Product,Long> {


    List<Product> findByActiveTrue();

    @Query("SELECT p FROM Products p Where p.active=true AND p.stockQuantity>0 AND lower(p.name) LIKE LOWER (CONCAT('%',:keyword, '%'))")
    List<Product> searchProduct(@Param("keyword") String keyword);
}
