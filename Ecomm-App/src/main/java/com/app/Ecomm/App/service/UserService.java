package com.app.Ecomm.App.service;

import com.app.Ecomm.App.dto.AddressDTO;
import com.app.Ecomm.App.dto.UserRequest;
import com.app.Ecomm.App.dto.UserResponse;
import com.app.Ecomm.App.entity.Address;
import com.app.Ecomm.App.entity.User;
import com.app.Ecomm.App.exceptions.ResourceNotFoundException;
import com.app.Ecomm.App.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class UserService {
    private final UserRepository userRepository;
    // private List<User> userList=new ArrayList<>();

    //private Long nextId=1L;

    //here we are injecting the dependency of repository layer
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<UserResponse> fetchAllUsers() {
        return userRepository.findAll().stream()
                .map(this::mapToUserResponse)
                .collect(Collectors.toList());
        //using this findAll method which is prebuilt in jpa  and can be accesed thru JPAinterface
    }

    public void addUser(UserRequest userRequest) {
        //user.setId(nextId++);as it is now auto generated
        User user=new User();
        updateUserFromRequest(user,userRequest);
        userRepository.save(user);
    }

    public UserResponse fetchUser(Long id) {
        //this is old fashioned code
//        for(User user:userList){
//            if(user.getId().equals(id)){
//                return user;
//            }
//        }
//        // Instead of returning null, explicitly throw a 404 error
//        throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User with ID " + id + " not found");
        //this is new Java 8 features
        //return userList.stream()
        // .filter(user->user.getId().equals(id))
        //  .findFirst();
        //this above thing was implemented bcoz we wew using list as database but now we have repo layer to interactwith database so
        User user= userRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("User not found with id"));
        return mapToUserResponse(user);

    }

    public UserResponse  updateUser(Long id, UserRequest updateUserRequest) {
        User existingUser= userRepository.findById(id)//findById takes optional and of form user
                .orElseThrow(()-> new ResourceNotFoundException("User not found with id"));
        updateUserFromRequest(existingUser,updateUserRequest);
        User saved=userRepository.save(existingUser); //here we are using repo layer and saving the user details after updating
        return mapToUserResponse(saved);
    }

    private void updateUserFromRequest(User user, UserRequest userRequest) {
        user.setFirstName(userRequest.getFirstName());
        user.setLastName(userRequest.getLastName());
        user.setEmail(userRequest.getEmail());
        user.setPhone(userRequest.getPhone());


        AddressDTO addressDto = userRequest.getAddress();
        if (addressDto != null) {
            // reuse the existing Address row if there is one, otherwise create a new one
            Address address = user.getAddress() != null ? user.getAddress() : new Address();
            address.setStreet(addressDto.getStreet());
            address.setCity(addressDto.getCity());
            address.setState(addressDto.getState());
            address.setZipcode(addressDto.getZipcode());
            address.setCountry(addressDto.getCountry());
            user.setAddress(address);
        }
    }

    private UserResponse mapToUserResponse(User user) {
        if (user == null) {
            return null;
        }

        UserResponse response = new UserResponse();
        response.setId(String.valueOf(user.getId()));
        response.setFirstName(user.getFirstName());
        response.setLastName(user.getLastName());
        response.setEmail(user.getEmail());
        response.setPhone(user.getPhone());
        response.setRole(user.getRole());

        if (user.getAddress() != null) {
            AddressDTO address = new AddressDTO();
            address.setCity(user.getAddress().getCity());
            address.setCountry(user.getAddress().getCountry());
            address.setStreet(user.getAddress().getStreet());
            address.setZipcode(user.getAddress().getZipcode());
            address.setState(user.getAddress().getState());
            response.setAddress(address);
        }

        return response;
    }
}
