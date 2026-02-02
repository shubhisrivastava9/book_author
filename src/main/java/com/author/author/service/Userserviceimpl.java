package com.author.author.service;

import com.author.author.Repository.UserRepo;
import com.author.author.model.BookResponse;
import com.author.author.model.User;
import com.author.author.model.UserWithBooksDTO;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class Userserviceimpl implements UserService {

    private final UserRepo authorRepository;

    public Userserviceimpl(UserRepo authorRepository) {
        this.authorRepository = authorRepository;
    }

    @Override
    public User createUser(User user) {
        User savedUser = authorRepository.save(user);
        System.out.println("user saves");
        return savedUser;
    }

    @Override
    public Optional<User> getUserById(Long id) {
        return authorRepository.findById(id);
    }

    @Override
    public List<User> getAllUsers() {
        return authorRepository.findAll();
    }

    public Optional<User> updateUser(Long id, User user) {
        return authorRepository.findById(id).map(existingUser -> {
            existingUser.setName(user.getName());
            existingUser.setEmail(user.getEmail());
            // add other fields if any

            return authorRepository.save(existingUser);
        });
    }

    @Override
    public boolean deleteUser(Long id) {
        if (authorRepository.existsById(id)) {
            authorRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public UserWithBooksDTO getUserWithBooks(Long id) {
        return authorRepository.findById(id).map(user -> {
            UserWithBooksDTO dto = new UserWithBooksDTO();
            dto.setId(user.getId());
            dto.setName(user.getName());
            dto.setEmail(user.getEmail());
            dto.setBooks(user.getBooks().stream()
                    .map(book -> new BookResponse(book.getId(), book.getTitle()))
                    .collect(Collectors.toList()));
            return dto;
        }).orElse(null);
    }


}
