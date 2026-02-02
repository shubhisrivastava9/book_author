package com.author.author.model;

import lombok.Data;

import java.util.List;

@Data
public class UserWithBooksDTO {
    private Long id;
    private String name;
    private String email;
    private List<BookResponse> books; // BookResponse from Book service
}
