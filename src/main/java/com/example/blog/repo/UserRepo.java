package com.example.blog.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.blog.model.Post;
import com.example.blog.model.User;


public interface UserRepo extends JpaRepository <User, Long> {
 User findByUsername(String username);
}
