package org.example.backend.controller;


import org.example.backend.entity.User;
import org.example.backend.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping
public class IndexController {
    private UserService userService;
    public IndexController(@Autowired UserService userService) {
        this.userService = userService;
    }
    @GetMapping
    public ResponseEntity<User> getUser() {
        User admin = userService.getUserByUsername("admin");
        admin.setId("403");
        return ResponseEntity.ok(admin);
    }

    @GetMapping("/add/{username}/{password}")
    public ResponseEntity<User> addUser(@PathVariable String username, @PathVariable String password) {
        User user = userService.addUser(username, password);
        user.setId("403");
        return ResponseEntity.ok(user);
    }

    @GetMapping("/login/{username}/{password}")
    public ResponseEntity<String> login(@PathVariable String username, @PathVariable String password) {
        return ResponseEntity.ok(userService.login(username, password));
    }

    @GetMapping("/get/{token}")
    public ResponseEntity<User> getId(@PathVariable String token) {
        User user = userService.getUserByToken(token);
        return ResponseEntity.ok(user);
    }

    @GetMapping("/auth")
    public ResponseEntity<String> auth() {
        return ResponseEntity.ok("Welcome");
    }
}
