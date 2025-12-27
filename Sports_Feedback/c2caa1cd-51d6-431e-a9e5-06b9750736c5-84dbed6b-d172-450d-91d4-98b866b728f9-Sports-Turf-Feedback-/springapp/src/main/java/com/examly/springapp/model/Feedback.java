// // Feedback.java
// package com.example.model;

// import jakarta.persistence.*;

// @Entity
// public class Feedback {
//     @Id
//     @GeneratedValue(strategy = GenerationType.IDENTITY)
//     private Long id;
//     private String comment;

//     @ManyToOne
//     private User user;

//     // getters & setters
//     public Long getId() { return id; }
//     public void setId(Long id) { this.id = id; }

//     public String getComment() { return comment; }
//     public void setComment(String comment) { this.comment = comment; }

//     public User getUser() { return user; }
//     public void setUser(User user) { this.user = user; }
// }
