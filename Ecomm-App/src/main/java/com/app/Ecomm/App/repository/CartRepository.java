package com.app.Ecomm.App.repository;

import com.app.Ecomm.App.entity.CartItem;
import com.app.Ecomm.App.entity.Product;
import com.app.Ecomm.App.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CartRepository extends JpaRepository<CartItem,Long> {


    CartItem findByUserAndProduct(User user, Product product);

    void deleteByUserAndProduct(User user, Product product);

    List<CartItem> findByUser(User user);

    void deleteByUser(User user);//this method will delete cart items after they have been shifted as order
}
