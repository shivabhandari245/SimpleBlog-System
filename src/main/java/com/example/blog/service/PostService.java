package com.example.blog.service;

import com.example.blog.exception.ResourceNotFoundException;
import com.example.blog.model.Post;
import com.example.blog.model.User;
import com.example.blog.repo.PostRepo;
import com.example.blog.repo.UserRepo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PostService {

    @Autowired
    private PostRepo postRepo;


    @Autowired
    private UserRepo userRepo;
    // Create a post
    public Post createPost(Post post, User user) {
        post.setUser(user);
        return postRepo.save(post);
    }

    // Get posts by user
    public List<Post> getPostByUser(Long userId) {

        User user = userRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + userId));

        return postRepo.findByUser(user);
    }

    public List<Post> getAllPost() {
        return postRepo.findAll();
    }

    // Delete post
    public void deletePost(Long id, User user) {
        Post post = postRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Post not found: " + id));

        if (!post.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("You are not allowed to delete this post");
        }

        postRepo.delete(post);
    }

    // Update post
    public Post updatePost(Long id, Post updatedPost, User user) {
        Post existingPost = postRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Post not found: " + id));

        if (!existingPost.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("You are not allowed to update this post");
        }

        existingPost.setTitle(updatedPost.getTitle());
        existingPost.setContent(updatedPost.getContent());

        return postRepo.save(existingPost);
    }
}

