package com.weg.jpa.service;

import com.weg.jpa.model.User;
import com.weg.jpa.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    public User addUser(User u){
        return userRepository.save(u);
    }

    public List<User> getUsers(){
        return userRepository.findAll();
    }

    public User getUserById(Long id){
        return userRepository.findById(id).orElseThrow(() -> new RuntimeException("User doesn't exists" ));
    }

    public User updUser(Long id, User u){
        User saveUser = userRepository.findById(id).orElseThrow(() -> new RuntimeException("User doesn't exists"));

        saveUser.setName(u.getName());
        saveUser.setInventory(u.getInventory());
        saveUser.setXpoints(u.getXpoints());

        return userRepository.save(saveUser);
    }


    public void dltUser(Long id){
        userRepository.deleteById(id);

    }
}
