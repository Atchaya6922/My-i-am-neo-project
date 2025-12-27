package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.User;

public interface UserService {

    User add(User user);

    List<User> getAll();

    User getById(Long id);

    User update(Long id, User user);

    List<User> getByRole(String role);
}

