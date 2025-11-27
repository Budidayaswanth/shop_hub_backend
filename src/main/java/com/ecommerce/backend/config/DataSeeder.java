package com.ecommerce.backend.config;

import com.ecommerce.backend.controller.RegisterRequest;
import com.ecommerce.backend.model.Product;
import com.ecommerce.backend.repository.ProductRepository;
import com.ecommerce.backend.service.AuthenticationService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final AuthenticationService authService;
    private final ProductRepository productRepository;

    @Override
    public void run(String... args) throws Exception {
        // Create default user
        try {
            authService.register(RegisterRequest.builder()
                    .firstname("Admin")
                    .lastname("User")
                    .email("admin@example.com")
                    .password("password")
                    .build());
            System.out.println("Default user created: admin@example.com / password");
        } catch (Exception e) {
            System.out.println("User likely already exists");
        }

        // Create sample products
        if (productRepository.count() == 0) {
            productRepository.save(Product.builder()
                    .name("Smartphone")
                    .description("High-end smartphone")
                    .price(new BigDecimal("999.99"))
                    .imageUrl("https://via.placeholder.com/150")
                    .build());
            productRepository.save(Product.builder()
                    .name("Laptop")
                    .description("Powerful laptop")
                    .price(new BigDecimal("1499.99"))
                    .imageUrl("https://via.placeholder.com/150")
                    .build());
            System.out.println("Sample products created");
        }
    }
}
