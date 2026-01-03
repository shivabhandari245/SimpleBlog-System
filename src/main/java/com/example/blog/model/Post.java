package com.example.blog.model;
import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Setter;
import lombok.Getter;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.validation.constraints.NotBlank;

@Entity
@Getter
@Setter
public class Post {

    @Id
    @GeneratedValue (strategy=GenerationType.IDENTITY)
private Long id;

@NotBlank(message="fill title")
private String title;

@NotBlank(message=" fill  content")
private String content;

//relationship kun chai ho yo tala garni 

  // Many posts belong to one user
    @ManyToOne
    @JsonIgnore
    @JoinColumn(name = "user_id") // foreign key column
    private User user;

}
