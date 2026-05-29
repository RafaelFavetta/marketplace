package dev.rafaelfavetta.marketplace.registration.domain;

import org.springframework.util.Assert;

import java.util.UUID;

public class Customer {
    private CustomerId id;
    private String name;
    private String email;

    public Customer(CustomerId id, String name, String email) {
        Assert.hasText(name, "Name cannot be empty");
        Assert.hasText(email, "Email cannot be empty");
        this.id = id;
        this.name = name;
        this.email = email;
    }

    public Customer(String name,  String email) {
        this(new CustomerId(), name, email);
    }
}
