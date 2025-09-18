package com.example.refactor.controller;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.refactor.dto.ApiResponse;
import com.example.refactor.dto.UserRequest;
import com.example.refactor.model.User;
import com.example.refactor.service.UserService;
@RestController
@RequestMapping("/api/users")
public class UserController {
   private final UserService userService; 
     
    @Autowired     public UserController(UserService userService) {         
        this.userService = userService; 
    } 
     
    @GetMapping 
    public ResponseEntity<List<User>> getAllUsers() {         
        List<User> users = userService.getAllUsers();         
        return ResponseEntity.ok(users); 
    } 
     
    @GetMapping("/{id}") 
    public ResponseEntity<User> getUserById(@PathVariable Long id) {         
        User user = userService.getUserById(id);         
        return ResponseEntity.ok(user); 
    } 
    @PostMapping     
    public ResponseEntity<ApiResponse> createUser(@RequestBody UserRequest userRequest) { 
        User createdUser = userService.createUser(userRequest);         
        ApiResponse response = new ApiResponse("User created successfully", createdUser);         
        return ResponseEntity.status(HttpStatus.CREATED).body(response); 
    } 
     
    @PutMapping("/{id}")     
    public ResponseEntity<ApiResponse> updateUser(@PathVariable Long id,                                                   
    @RequestBody UserRequest userRequest) { 
        User updatedUser = userService.updateUser(id, userRequest);         
        ApiResponse response = new ApiResponse("User updated successfully", updatedUser);         
        return ResponseEntity.ok(response); 
    } 
     
    @DeleteMapping("/{id}") 
    public ResponseEntity<ApiResponse> deleteUser(@PathVariable Long id) {        
        userService.deleteUser(id); 
        ApiResponse response = new ApiResponse("User deleted successfully", null);         
        return ResponseEntity.ok(response); 
    } 
     
    @ExceptionHandler(IllegalArgumentException.class)    
    public ResponseEntity<ApiResponse> handleNotFoundException(IllegalArgumentException ex) {         
        ApiResponse response = new ApiResponse(ex.getMessage(), null);         
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response); 
    } 

}
