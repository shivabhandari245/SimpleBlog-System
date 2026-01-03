package com.example.blog.service;

import com.example.blog.model.User;
import com.example.blog.model.UserInfoDetail;
import com.example.blog.repo.UserRepo;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService implements UserDetailsService {

    private final UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;

    
    public UserService(UserRepo userRepo, PasswordEncoder passwordEncoder) {
        this.userRepo = userRepo;
        this.passwordEncoder = passwordEncoder;
    }

    public User registerUser(User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
       user.setRole("ROLE_USER");
        return userRepo.save(user);
    }

    public User validateUser(String username, String password) {
        User user = userRepo.findByUsername(username);
        if (user != null && passwordEncoder.matches(password, user.getPassword())) {
            return user;
        }
        return null;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepo.findByUsername(username);
        if (user == null) {
            throw new UsernameNotFoundException("User not found: " + username);
        }
        return new UserInfoDetail(user);
    }


    public User getCurrentUser() {
    Object principal = SecurityContextHolder
            .getContext()
            .getAuthentication()
            .getPrincipal();

    if (principal instanceof UserInfoDetail) {
        return ((UserInfoDetail) principal).getUser();
    }
    return null;
}

}
