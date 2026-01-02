package com.example.blog.exception;

import com.example.blog.dto.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@ControllerAdvice
public class GlobalExceptionHandler {

 @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiResponse> handleNotFound(ResourceNotFoundException ex){
        return new ResponseEntity<>(new ApiResponse(false,ex.getMessage(),null),HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse> handleException(Exception ex){
        return new ResponseEntity<>(new ApiResponse(false,"Error: "+ex.getMessage(),null),
                HttpStatus.INTERNAL_SERVER_ERROR);
    }

}
