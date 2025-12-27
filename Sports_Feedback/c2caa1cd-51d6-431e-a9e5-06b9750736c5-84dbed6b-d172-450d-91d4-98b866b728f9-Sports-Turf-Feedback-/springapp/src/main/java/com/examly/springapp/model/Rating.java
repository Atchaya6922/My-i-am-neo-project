// // Rating.java
// package com.example.model;

// import jakarta.persistence.*;

// @Entity
// public class Rating {
//     @Id
//     @GeneratedValue(strategy = GenerationType.IDENTITY)
//     private Long id;
//     private int stars;

//     @ManyToOne
//     private Product product;

//     // getters & setters
//     public Long getId() { return id; }
//     public void setId(Long id) { this.id = id; }

//     public int getStars() { return stars; }
//     public void setStars(int stars) { this.stars = stars; }

//     public Product getProduct() { return product; }
//     public void setProduct(Product product) { this.product = product; }
// }
