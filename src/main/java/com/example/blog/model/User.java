package com.example.blog.model;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import java.util.List;
import jakarta.persistence.CascadeType;

@Entity
@Setter
@Getter
@Data
public class User {


    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)

    private Long id;
    private String username;
    private String password;
private String role;


// yedi kunai relationship use garna paryo vaney yo batw balla start garni 

  @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Post> posts;


}
