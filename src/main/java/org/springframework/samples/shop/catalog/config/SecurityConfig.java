
package org.springframework.samples.shop.catalog.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableMethodSecurity
public class SecurityConfig {

	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

		http.authorizeHttpRequests(auth -> auth

			// Страница входа и системные страницы
			.requestMatchers("/login", "/error", "/css/**", "/js/**", "/images/**", "/fonts/**", "/webjars/**",
					"/favicon.ico")
			.permitAll()

			// Управление пользователями — только администратор
			.requestMatchers("/users/**", "/admin/**", "/roles/**")
			.hasRole("ADMIN")

			.requestMatchers("/orders/**", "/cart/**", "/my-orders/**", "/register")
			.denyAll()

			// Все остальные страницы — только авторизованные
			.anyRequest()
			.authenticated())

			// Авторизация
			.formLogin(login -> login.loginPage("/login").defaultSuccessUrl("/", true).permitAll())

			// Выход из системы
			.logout(logout -> logout.logoutUrl("/logout").logoutSuccessUrl("/login?logout").permitAll());

		return http.build();
	}

	// BCrypt — шифрование паролей
	@Bean
	public BCryptPasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}

}