package com.example.blog.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.blog.dto.ApiResponse;
import com.example.blog.model.Post;
import com.example.blog.model.User;
import com.example.blog.model.UserInfoDetail;
import com.example.blog.service.PostService;
import com.example.blog.service.UserService;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController
@RequestMapping("/api/auth/post")
public class PostController {


    @Autowired
    private PostService postService;

@Autowired
private UserService userService;


 

@PostMapping()
public ResponseEntity<ApiResponse> create(@RequestBody Post post) {
  
    Post created = postService.createPost(post);
    return ResponseEntity.status(200)
            .body(new ApiResponse(true, "Post created successfully", created));
}




}
