package com.example.blog.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.blog.model.Post;
import com.example.blog.model.User;
public interface PostRepo extends JpaRepository <Post,Long> {

    List<Post>findByUser(User user);
}
