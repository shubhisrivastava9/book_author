package com.author.author.controller;


import com.author.author.model.BookResponse;
import com.author.author.model.User;
import com.author.author.model.UserWithBooksDTO;
import com.author.author.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService authorservice;

    public UserController(UserService authorservice) {
        this.authorservice = authorservice;
    }
    @GetMapping("/{id}/details")
    public ResponseEntity<UserWithBooksDTO> getUserDetails(@PathVariable Long id) {
        return ResponseEntity.ok(authorservice.getUserWithBooks(id));
    }
    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody User user) {
        return ResponseEntity.status(HttpStatus.CREATED).body(authorservice.createUser(user));
    }


    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable Long id) {
        return authorservice.getUserById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/all")
    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok(authorservice.getAllUsers());
    }

    @PutMapping("/{id}")
    public ResponseEntity<User> updateUser(
            @PathVariable Long id,
            @RequestBody User user) {

        return authorservice.updateUser(id, user)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ✅ DELETE USER
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {

        if (authorservice.deleteUser(id)) {
            return ResponseEntity.noContent().build(); // 204
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    @GetMapping("/{id}/books")
    public ResponseEntity<UserWithBooksDTO> getUserWithBooks(@PathVariable Long id) {
        UserWithBooksDTO dto = authorservice.getUserWithBooks(id);
        if (dto == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(dto);
    }





}
