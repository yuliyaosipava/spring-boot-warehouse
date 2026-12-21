
package org.springframework.samples.shop.catalog.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.samples.shop.catalog.model.Role;
import org.springframework.samples.shop.catalog.model.User;
import org.springframework.samples.shop.catalog.repository.RoleRepository;
import org.springframework.samples.shop.catalog.repository.UserRepository;

@Configuration
public class DataInitializer {

	@Bean
	public CommandLineRunner createAdmin(UserRepository userRepository, RoleRepository roleRepository,
			PasswordEncoder passwordEncoder) {

		return args -> {
			if (userRepository.findByUsername("admin").isPresent()) {
				return;
			}

			Role adminRole = roleRepository.findByName("ADMIN")
				.orElseThrow(() -> new IllegalStateException("���� ADMIN �� �������"));

			User admin = new User();
			admin.setUsername("admin");
			admin.setPassword(passwordEncoder.encode("Admin123!"));
			admin.setEmail("admin@warehouse.local");
			admin.setEnabled(true);
			admin.setRole(adminRole);

			userRepository.save(admin);

			System.out.println("������������� admin ������� ������!");
		};
	}

}