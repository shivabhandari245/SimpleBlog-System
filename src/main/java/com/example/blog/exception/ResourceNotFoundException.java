package com.example.blog.exception;

import org.apache.catalina.User;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.example.blog.dto.ApiResponse;

public class ResourceNotFoundException extends RuntimeException {
 
     public ResourceNotFoundException(String message){
        super (message);
    
}



}
