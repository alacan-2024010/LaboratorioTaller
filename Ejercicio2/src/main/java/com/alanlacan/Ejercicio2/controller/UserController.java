package com.alanlacan.Ejercicio2.controller;


import com.alanlacan.Ejercicio2.model.User;
import com.alanlacan.Ejercicio2.service.UserService;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public List<User> getAllUsers(){
        return userService.getAllUsers();
    }

    @GetMapping("/{id}")
    public User getUserById(@PathVariable Integer id){
        return userService.getUserById(id);
    }

    @PostMapping
    public ResponseEntity<Object>  createUser(@RequestBody User user ){
        try {
            User createdUser = userService.saveUser(user);
            return new ResponseEntity<>(createdUser, HttpStatus.CREATED);
        } catch (DataIntegrityViolationException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateUser(@PathVariable Integer id, @RequestBody User user){
        try{
           User updateUser= userService.updateUser(id,user);
            return new ResponseEntity<>(updateUser, HttpStatus.OK);
        }catch (DataIntegrityViolationException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable Integer id) {
        if (userService.getUserById(id) != null) {
            userService.deleteUser(id);
            return new ResponseEntity<>("El usuario con ID " + id + " ha sido eliminado correctamente.", HttpStatus.OK);
        } else {
            return new ResponseEntity<>("No se encontró un usuario con ID " + id, HttpStatus.NOT_FOUND);
        }
    }

}
