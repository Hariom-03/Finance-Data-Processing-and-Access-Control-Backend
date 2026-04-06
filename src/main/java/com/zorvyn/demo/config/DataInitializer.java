package com.zorvyn.demo.config;

import com.zorvyn.demo.dto.RegisterRequest;
import com.zorvyn.demo.model.Role;
import com.zorvyn.demo.service.AuthService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner initData(AuthService authService) {
        return args -> {
            // Create Admin
            authService.register(RegisterRequest.builder()
                    .username("admin")
                    .email("admin@demo.com")
                    .password("admin123")
                    .role(Role.ADMIN)
                    .build());

            // Create Analyst
            authService.register(RegisterRequest.builder()
                    .username("analyst")
                    .email("analyst@demo.com")
                    .password("analyst123")
                    .role(Role.ANALYST)
                    .build());

            // Create Viewer
            authService.register(RegisterRequest.builder()
                    .username("viewer")
                    .email("viewer@demo.com")
                    .password("viewer123")
                    .role(Role.VIEWER)
                    .build());

            System.out.println("Initial users created: admin/admin123, analyst/analyst123, viewer/viewer123");
        };
    }
}
