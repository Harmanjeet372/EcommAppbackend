package com.app.Ecomm.App.controller;

import com.app.Ecomm.App.dto.CartRequest;
import com.app.Ecomm.App.entity.CartItem;
import com.app.Ecomm.App.service.CartService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cart")
public class CartController {

    private CartService cartService;

    public CartController(CartService cartService){
        this.cartService=cartService;
    }

    @PostMapping
    public ResponseEntity<String> addToCart(@RequestHeader("X-User-ID") String userId ,
                                          @RequestBody CartRequest request) {
        if(!cartService.addToCart(userId,request)){
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @DeleteMapping("/items/{productid}")
    public ResponseEntity<Void> deleteFromCart(@RequestHeader("X-User-Id") String userid, @PathVariable Long productId){
        boolean deleted=cartService.deleteFromCart(userid,productId);
        if(deleted){
            return  ResponseEntity.noContent().build();
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    @GetMapping
    public ResponseEntity<List<CartItem>> getCartItem(@RequestHeader("X-User-Id") String userid){
          List<CartItem> getItems=cartService.getCartItem(userid);
          return ResponseEntity.ok(getItems);
    }
}
