package com.author.author.model;


import com.author.author.model.User;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Data
public class BookResponse {

    private Long id;        // book id
    private String title;   // book title

    public BookResponse(Long id, String title) {
    }
    // full author object fetched via Feign client
}
