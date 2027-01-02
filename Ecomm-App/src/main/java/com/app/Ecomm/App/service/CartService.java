package com.app.Ecomm.App.service;

import com.app.Ecomm.App.dto.CartRequest;
import com.app.Ecomm.App.entity.CartItem;
import com.app.Ecomm.App.entity.Product;
import com.app.Ecomm.App.entity.User;
import com.app.Ecomm.App.exceptions.InsufficientStockException;
import com.app.Ecomm.App.exceptions.ResourceNotFoundException;
import com.app.Ecomm.App.repository.CartRepository;
import com.app.Ecomm.App.repository.ProductRepository;
import com.app.Ecomm.App.repository.UserRepository;
import jakarta.transaction.Transactional;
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

    public void addToCart(String userId, CartRequest request) {
        //look for product if its valid
        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(()->new ResourceNotFoundException("Product not found with this id"+userId));
//        if (product.isEmpty()) {
//            return false;
//        }
//        Product product = productOpt.get();

        //check if there is enough stockQuantity of a valid product
        if (product.getStockQuantity() < request.getQuantity()) {
            throw new InsufficientStockException(product.getName());
        }
//look for user validations
        User user = userRepository.findById(Long.valueOf(userId))//required was Long and we were passing value as string (in userRequest)
                .orElseThrow(()->new ResourceNotFoundException("User not found with this id"+userId));
//        if (userOpt.isEmpty()) {
//            return false;
//        }
//        User user = userOpt.get();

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
    }
    @Transactional
    public void deleteFromCart(String userid, Long productId) {
        // 1. Product validation
        Product product = productRepository.findById(productId)
                .orElseThrow(()->new ResourceNotFoundException("Product not found with id"+productId));
        // 2. User validation
        User user = userRepository.findById(Long.valueOf(userid))
                .orElseThrow(()-> new ResourceNotFoundException("User not found with this id"+userid));
        //check if the item is  actually in the cart before deleting
        CartItem existingCartItem= cartRepository.findByUserAndProduct( user,product);
        if(existingCartItem==null) {
            //else throw  exception if either product is not valid or user is not valid thn we cant delete it
            throw new ResourceNotFoundException("Product is not in the cart");
        }
        cartRepository.delete(existingCartItem);
    }

    public List<CartItem> getCartItem(String userid) {
        //validation if user is valid
        User user=userRepository.findById(Long.valueOf(userid))
                .orElseThrow(()->new ResourceNotFoundException("User not found with id"+userid));
            return cartRepository.findByUser(user);

    }
}
