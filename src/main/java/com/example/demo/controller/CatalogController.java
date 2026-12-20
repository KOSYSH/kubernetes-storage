package com.example.demo.controller;

import com.example.demo.model.Product;
import com.example.demo.model.User;
import com.example.demo.repository.ProductRepository;
import com.example.demo.repository.UserRepository;
import java.util.List;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
public class CatalogController {
    private final UserRepository users;
    private final ProductRepository products;

    public CatalogController(UserRepository users, ProductRepository products) {
        this.users = users;
        this.products = products;
    }

    @GetMapping("/users")
    public List<User> users() {
        return users.findAll(Sort.by("id"));
    }

    @PostMapping("/users")
    @ResponseStatus(HttpStatus.CREATED)
    public User createUser(@RequestBody NameRequest request) {
        return users.save(new User(requiredName(request)));
    }

    @GetMapping("/products")
    public List<Product> products() {
        return products.findAll(Sort.by("id"));
    }

    @PostMapping("/products")
    @ResponseStatus(HttpStatus.CREATED)
    public Product createProduct(@RequestBody NameRequest request) {
        return products.save(new Product(requiredName(request)));
    }

    private String requiredName(NameRequest request) {
        String name = request.name();
        if (name == null || name.isBlank() || name.length() > 120) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Le nom doit contenir entre 1 et 120 caractères.");
        }
        return name.strip();
    }

    public record NameRequest(String name) {
    }
}
