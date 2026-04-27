package org.example.backend;

import jakarta.annotation.PostConstruct;
import org.example.backend.repository.UserRepository;
import org.example.backend.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class BackendApplication {

	@Autowired
	private UserRepository userRepository;
	@Autowired
	private PasswordEncoder passwordEncoder;

	public static void main(String[] args) {
		SpringApplication.run(BackendApplication.class, args);
	}

	@PostConstruct
	public void init() {
		if (userRepository.count() != 0) {
			return;
		}
		User user = new User();
		user.setUsername("admin");
		user.setPassword(passwordEncoder.encode("admin"));
		user.setPhone("12345678901");
		user.setRole(User.UserType.ADMIN);
		userRepository.save(user);
	}
}
