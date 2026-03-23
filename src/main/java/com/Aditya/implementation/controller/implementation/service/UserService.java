package com.Aditya.implementation.controller.implementation.service;

import com.Aditya.implementation.controller.implementation.model.User;
import com.Aditya.implementation.controller.implementation.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

	private final UserRepository userRepository;
	@Autowired
	private PasswordEncoder passwordEncoder;

	public UserService(UserRepository userRepository) {
		this.userRepository = userRepository;
	}

	public void registerUser(String username, String password, Long mobileNo, String fullName, String role) {
		User user = new User();
		user.setUsername(username);
		user.setEmail(username); // Username is the email
		user.setPassword(passwordEncoder.encode(password));
		user.setFullName(fullName);
		user.setMobileNo(mobileNo);
		user.setRole(role != null ? role : "CUSTOMER");
		userRepository.save(user);
	}
}
