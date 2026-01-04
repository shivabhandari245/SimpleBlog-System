package com.example.blog.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.blog.dto.ApiResponse;
import com.example.blog.model.Post;
import com.example.blog.model.User;
import com.example.blog.service.PostService;
import com.example.blog.service.UserService;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/auth/post")
public class PostController {

    @Autowired
    private PostService postService;

    @Autowired
    private UserService userService;

    // Create post
    @PostMapping("/create")
    public ResponseEntity<ApiResponse> create(@Valid @RequestBody Post post) {
        User user = userService.getCurrentUser();
        if (user == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(new ApiResponse(false, "Unauthorized", null));
        }

        Post created = postService.createPost(post, user);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse(true, "Post created successfully", created));
    }

    // Delete post
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ApiResponse> deletePost(@PathVariable Long id) {
        User user = userService.getCurrentUser();
        if (user == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(new ApiResponse(false, "Unauthorized", null));
        }

        postService.deletePost(id, user);

        return ResponseEntity.ok(new ApiResponse(true, "Post deleted successfully", null));
    }

    // Update post
    @PutMapping("/update/{id}")
    public ResponseEntity<ApiResponse> updatePost(@PathVariable Long id, @Valid @RequestBody Post post) {
        User user = userService.getCurrentUser();
        if (user == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(new ApiResponse(false, "Unauthorized", null));
        }

        Post updated = postService.updatePost(id, post, user);

        return ResponseEntity.ok(new ApiResponse(true, "Post updated successfully", updated));
    }



@GetMapping("/users/{userId}/post")
public ResponseEntity<ApiResponse> getPostByUser(@PathVariable Long userId) {

    List<Post> posts = postService.getPostByUser(userId);

    return ResponseEntity.ok(
        new ApiResponse(true, "All posts by user are shown", posts)
    );
}

@GetMapping("/users/post")
public ResponseEntity<ApiResponse> getAllPost() {

    List<Post> allPosts = postService.getAllPost();

    return ResponseEntity.ok(
        new ApiResponse(true, "All posts are shown", allPosts)
    );
}




}
