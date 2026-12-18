package com.app.Ecomm.App.service;

import com.app.Ecomm.App.dto.CartRequest;
import com.app.Ecomm.App.entity.CartItem;
import com.app.Ecomm.App.entity.Product;
import com.app.Ecomm.App.entity.User;
import com.app.Ecomm.App.repository.CartRepository;
import com.app.Ecomm.App.repository.ProductRepository;
import com.app.Ecomm.App.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CartService {

    private final CartRepository cartRepository;
    private final UserRepository userRepository;
    private final ProductRepository productRepository;

    public boolean addToCart(String userId, CartRequest request) {
        //look for product if its valid
        Optional<Product> productOpt = productRepository.findById(request.getProductId());
        if (productOpt.isEmpty()) {
            return false;
        }
        Product product = productOpt.get();

        //check if there is enough stockQuantity of a valid product
        if (product.getStockQuantity() < request.getQuantity()) {
            return false;
        }
//look for user validations
        Optional<User> userOpt = userRepository.findById(Long.valueOf(userId));//required was Long and we were passing value as string (in userRequest)
        if (userOpt.isEmpty()) {
            return false;
        }
        User user = userOpt.get();

        CartItem existingCartItem = cartRepository.findByUserAndProduct(user, product);

        //part -1 check if cart is empty , if its not update the requested quantity of the products in existing one
        //part 2 else we have to put the product in the cart or just create the new cart item

        if (existingCartItem != null) {
            existingCartItem.setQuantity(existingCartItem.getQuantity() + request.getQuantity());
            //multiplying the price of each product with the existing quantity
            existingCartItem.setPrice(product.getPrice() * (existingCartItem.getQuantity()));
            cartRepository.save(existingCartItem);
        } else {
            //create the cart item
            CartItem cartItem = new CartItem();
            cartItem.setUser(user);
            cartItem.setProduct(product);
            cartItem.setQuantity(request.getQuantity());
            cartItem.setPrice(product.getPrice() * request.getQuantity());
            cartRepository.save(cartItem);
        }
        return true; // we are returning true bcoz if codebase reached till here which means we have added the product to the cart with either of two choices
    }

    public boolean deleteFromCart(String userid, Long productId) {
        // 1. Product validation
        Optional<Product> productOpt = productRepository.findById(productId);
        // 2. User validation
        Optional<User> userOpt = userRepository.findById(Long.valueOf(userid));
        //validating both of product and user simultaneously
        if(productOpt.isPresent() && userOpt.isPresent()){
            cartRepository.deleteByUserAndProduct( userOpt.get(), productOpt.get());
            return true;
        }
        //else return false if either product is not valid or user is not valid thn we cant delete it
        return false;
    }

    public List<CartItem> getCartItem(String userid) {
        //validation if user is valid
        Optional<User> userOpt=userRepository.findById(Long.valueOf(userid));
        if(userOpt.isPresent()){
            return cartRepository.findByUser(userOpt.get());
        }
        else{
            return List.of(); //returning empty list

        }

    }
}
