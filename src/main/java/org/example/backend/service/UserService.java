package org.example.backend.service;

import org.example.backend.entity.User;

public interface UserService {
    User getUserByUsername(String username);
    User addUser(String username,String password);
    String login(String username,String password);

    User getUserByToken(String token);
}
