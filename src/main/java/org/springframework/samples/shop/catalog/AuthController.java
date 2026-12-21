
package org.springframework.samples.shop.catalog;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import org.springframework.samples.shop.catalog.repository.UserRepository;
import org.springframework.samples.shop.catalog.repository.RoleRepository;
import org.springframework.samples.shop.catalog.model.User;
import org.springframework.samples.shop.catalog.model.Role;

@Controller
public class AuthController {

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private RoleRepository roleRepository;

	@Autowired
	private BCryptPasswordEncoder passwordEncoder;

	@GetMapping("/login")
	public String loginPage() {
		return "login";
	}

	@GetMapping("/register")
	public String registerPage(Model model) {
		model.addAttribute("user", new User());
		return "register";
	}

	@PostMapping("/register")
	public String registerUser(@ModelAttribute User user) {

		user.setPassword(passwordEncoder.encode(user.getPassword()));
		user.setEnabled(true);

		Role role = roleRepository.findByName("ROLE_USER")
			.orElseThrow(() -> new IllegalArgumentException("Role ROLE_USER not found"));

		user.setRole(role);

		userRepository.save(user);

		return "redirect:/login";
	}

}