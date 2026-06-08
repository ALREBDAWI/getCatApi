package com.getcat.api.controller;

import com.getcat.api.dto.UserPublicProfileResponseDTO;
import com.getcat.api.dto.UserRequestDTO;
import com.getcat.api.dto.UserProfileResponseDTO;
import com.getcat.api.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping
    //ResponseEntity gives better http response control
    public ResponseEntity<List<UserProfileResponseDTO>> getAll(){
        return ResponseEntity.ok(userService.getAllUsers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserPublicProfileResponseDTO> getUserById(@PathVariable Integer id){
        return ResponseEntity.ok(userService.getPublicUserById(id)); //ResponseEntity.ok means if status is 200
    }

    /**
     * this endpoint is used to return the user details of the current connected user only
     **/
    @GetMapping("/me")
    public ResponseEntity<UserProfileResponseDTO> getCurrentUser(
            Authentication authentication
    ){

        String email = authentication.getName();
        UserProfileResponseDTO user = userService.getUserByEmail(email);
        return ResponseEntity.ok(user);
    }

    @PostMapping
    public ResponseEntity<UserProfileResponseDTO> createUser(@RequestBody UserRequestDTO request){
        // http status if created with success = 201
        return new ResponseEntity<>(userService.createUser(request) , HttpStatus.CREATED);
    }

    @PutMapping("/me")
    public ResponseEntity<UserProfileResponseDTO> modifyCurrentUser(
            Authentication authentication, @RequestBody UserRequestDTO request
    ){

        String email = authentication.getName();
        UserProfileResponseDTO user = userService.updateCurrentUser(email, request);
        return ResponseEntity.ok(user);
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserProfileResponseDTO> updateUser(
            @PathVariable Integer id,
            @RequestBody UserRequestDTO request
    ){
        return ResponseEntity.ok(userService.updateUser(id, request)) ;
    }

    @DeleteMapping("/admin/{id}")
    public ResponseEntity<Void> softDeleteUser(@PathVariable Integer id){
        userService.softDeleteUser(id);
        return ResponseEntity.noContent().build(); // status 204
    }

    @DeleteMapping("/{id}/hard")
    public ResponseEntity<Void> hardDeleteUser(@PathVariable Integer id){
        userService.hardDeleteUser(id);
        return ResponseEntity.noContent().build(); // status 204
    }
}
