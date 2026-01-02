package com.example.blog.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.blog.repo.UserRepo;
import com.example.blog.model.User;

@Service
public class UserService {

    @Autowired

    private UserRepo userRepo;

    @Autowired

    private PasswordEncoder passwordEncoder;


    public  User  userregister(String username , String password ){
        User user = new User();
         user.setUsername(username);
        user.setPassword(passwordEncoder.encode(password));
        user.setRole("USER");
 
        return userRepo.save(user);
    }



     public User validateUser(String username, String password) {
        User user = userRepo.findByUsername(username);
        if (user != null && passwordEncoder.matches(password, user.getPassword())) {
            return user;
        }
        return null;
    }

}
