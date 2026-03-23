package com.Aditya.implementation.controller.implementation.service;

import com.Aditya.implementation.controller.implementation.model.User;
import com.Aditya.implementation.controller.implementation.repository.UserRepository;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomUserDetails implements UserDetailsService {

	private UserRepository userRepository;

	public CustomUserDetails(UserRepository userRepository) {
		this.userRepository = userRepository;
	}

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		User user = userRepository.findByUsernameOrEmail(username, username);
		if (user == null) {
			throw new UsernameNotFoundException("User not found: " + username);
		}
		String role = user.getRole() != null ? user.getRole() : "CUSTOMER";
		String loginName = user.getUsername() != null ? user.getUsername() : user.getEmail();
		return org.springframework.security.core.userdetails.User
				.withUsername(loginName)
				.password(user.getPassword())
				.authorities(List.of(new SimpleGrantedAuthority(role)))
				.build();
	}
}

