package com.author.author.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class Book {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    private String genre;



    @ManyToOne(fetch = FetchType.LAZY) // Many books can belong to 1 user
    @JoinColumn(name = "user_id") // foreign key column in book table
    private User author; // this is the whole User entity // must match mappedBy in User
}
