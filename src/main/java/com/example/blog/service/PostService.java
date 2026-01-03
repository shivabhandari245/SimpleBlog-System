package com.example.blog.service;

import com.example.blog.exception.ResourceNotFoundException;
import com.example.blog.model.Post;
import com.example.blog.model.User;
import com.example.blog.repo.PostRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PostService {

@Autowired

private PostRepo postRepo;
//create post
public Post createPost( User user){
   Post post =  new Post();
   post.setUser(user);
    return postRepo.save(post);
}

//list kun chai user le gareko xa vanerw

public List<Post> getPostByUser(User user){

    return postRepo.findByUser(user);

}

//deletepost
   public void deletePost(Long id, User user, boolean isAdmin) {
        Post post = postRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Post not found: " + id));
        if (!isAdmin && !post.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("Not allowed");
        }
        postRepo.delete(post);
    }



public List<Post> getAllPost() {
    return postRepo.findAll();
}

}





