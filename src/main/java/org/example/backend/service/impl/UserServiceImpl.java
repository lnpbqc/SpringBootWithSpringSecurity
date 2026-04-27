package org.example.backend.service.impl;

import org.example.backend.repository.UserRepository;
import org.example.backend.entity.User;
import org.example.backend.service.UserService;
import org.example.backend.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;


@Service
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public UserServiceImpl(
            @Autowired UserRepository userRepository,
            @Autowired PasswordEncoder passwordEncoder,
            @Autowired JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }
    @Override
    public User getUserByUsername(String username) {
        return userRepository.findByUsername(username).orElse(null);
    }

    @Override
    public User addUser(String username, String password) {
        User user = new User();
        user.setUsername(username);
        user.setPassword(passwordEncoder.encode(password));
        user.setRole(User.UserType.USER);
        return userRepository.save(user);
    }

    @Override
    public String login(String username, String password) {
        User user = getUserByUsername(username);
        if(user==null)
            throw new UsernameNotFoundException(username);
        if (passwordEncoder.matches(password, user.getPassword())) {
            return jwtUtil.generateToken(user.getId(), user.getRole().toString());
        }
        throw new IllegalArgumentException("Wrong password");
    }

    @Override
    public User getUserByToken(String token) {
        String id = jwtUtil.getSubjectFromAuthorization(token);
        System.out.println(id);
        Optional<User> user = userRepository.findById(id);
        return user.orElse(null);
    }
}
