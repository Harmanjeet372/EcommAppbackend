package com.app.Ecomm.App.controller;

import com.app.Ecomm.App.dto.UserRequest;
import com.app.Ecomm.App.dto.UserResponse;
import com.app.Ecomm.App.entity.User;
import com.app.Ecomm.App.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    //fetch the details of all the users
    @GetMapping("/api/users")
    public ResponseEntity<List<UserResponse>> getAllUsers(){

        return ResponseEntity.ok(userService.fetchAllUsers());
    }

    //fetch the details of the particular user which we will do by using path variable or dynamic id
    @GetMapping("/api/users/{id}")
    public ResponseEntity<UserResponse> getUser(@PathVariable Long id){
        return userService.fetchUser(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
    @PostMapping("/api/users")
    public ResponseEntity<String> createUser(@RequestBody UserRequest userRequest){
        userService.addUser(userRequest);
        return  ResponseEntity.ok("User created successfully !");
    }

    @PutMapping("/api/users/{id}")
    public ResponseEntity<UserResponse> updateUser(@PathVariable Long id, @RequestBody UserRequest updateUserRequest){
       Optional<UserResponse> updated= userService.updateUser(id,updateUserRequest);
       if(updated.isPresent()) {
           return ResponseEntity.ok(updated.get());
           //here we are providing thr body to the user
       }
       return ResponseEntity.notFound().build();
    }

}
