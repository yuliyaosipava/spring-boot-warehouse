package org.springframework.samples.shop; // <- подставь реальный пакет файла

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@ComponentScan(basePackages = { "org.springframework.samples.shop", "org.springframework.samples.shop.catalog" })
@EnableJpaRepositories(basePackages = "org.springframework.samples.shop.catalog.repository")
public class ShopApplication {

	public static void main(String[] args) {
		SpringApplication.run(ShopApplication.class, args);
	}

}
