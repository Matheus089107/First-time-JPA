package com.weg.jpa.controllers;

import com.weg.jpa.model.User;
import com.weg.jpa.service.UserService;
import jakarta.persistence.PostUpdate;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService service;
    @PostMapping
    public User addUser(@RequestBody User user){
        return service.addUser(user);
    }
    @GetMapping
    public List<User> getAllUser(){
        return service.getUsers();
    }
    @GetMapping("/{id}")
    public User getUser(@PathVariable Long id){
        return service.getUserById(id);
    }

    @DeleteMapping("/{id}")
    public void dltUser (@PathVariable Long id){
         service.dltUser(id);
    }
    @PutMapping("/{id}")
    public User updUser (@PathVariable Long id, @RequestBody User user){
        return service.updUser(id, user);
    }
}
