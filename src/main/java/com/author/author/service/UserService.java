package com.author.author.service;

import com.author.author.model.User;
import com.author.author.model.UserWithBooksDTO;

import java.util.List;
import java.util.Optional;

public interface UserService {

    User createUser(User user);

    Optional<User> getUserById(Long id);

    List<User> getAllUsers();
    Optional<User> updateUser(Long id, User user);
    public boolean deleteUser(Long id);

    UserWithBooksDTO getUserWithBooks(Long id);
}
