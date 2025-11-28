package com.makers.makersbnb.model;

import jakarta.persistence.*;

@Entity
@Table(name = "spaces")  // lowercase recommended
public class Space {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String description;
    private Integer price;
    private String rules;

    // Zero-argument constructor (required by Spring)
    public Space() {}

    // One-argument constructor
    public Space(String name) {
        this.name = name;
    }

    // Getters / Setters
    public Long getId() { return id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Integer getPrice() { return price; }
    public void setPrice(Integer price) { this.price = price; }

    public String getRules() { return rules; }
    public void setRules(String rules) { this.rules = rules; }
}
