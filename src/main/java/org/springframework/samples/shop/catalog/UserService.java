
package org.springframework.samples.shop.catalog;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import org.springframework.samples.shop.catalog.repository.UserRepository;
import org.springframework.samples.shop.catalog.repository.RoleRepository;
import org.springframework.samples.shop.catalog.model.User;
import org.springframework.samples.shop.catalog.model.Role;

@Service
public class UserService {

	private final UserRepository userRepository;

	private final RoleRepository roleRepository;

	private final PasswordEncoder passwordEncoder;

	public UserService(UserRepository userRepository, RoleRepository roleRepository, PasswordEncoder passwordEncoder) {

		this.userRepository = userRepository;
		this.roleRepository = roleRepository;
		this.passwordEncoder = passwordEncoder;
	}

	@Transactional
	public User registerUser(String username, String rawPassword, String email, String phone, String address,
			String roleName) {

		if (userRepository.findByUsername(username).isPresent()) {
			throw new IllegalArgumentException("Username already exists");
		}

		User user = new User();

		user.setUsername(username);
		user.setPassword(passwordEncoder.encode(rawPassword));
		user.setEmail(email);
		user.setPhone(phone);
		user.setAddress(address);
		user.setEnabled(true);

		Role role = roleRepository.findByName(roleName)
			.orElseThrow(() -> new IllegalArgumentException("Role not found: " + roleName));

		user.setRole(role);

		return userRepository.save(user);
	}

	@Transactional
	public void assignRoleToUser(String username, String roleName) {

		User user = userRepository.findByUsername(username)
			.orElseThrow(() -> new IllegalArgumentException("User not found: " + username));

		Role role = roleRepository.findByName(roleName)
			.orElseThrow(() -> new IllegalArgumentException("Role not found: " + roleName));

		user.setRole(role);

		userRepository.save(user);
	}

}