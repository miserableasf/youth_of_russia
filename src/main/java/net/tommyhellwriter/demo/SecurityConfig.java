package net.tommyhellwriter.demo;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(auth -> auth
                        // Разрешить доступ ко ВСЕМ запросам
                        .anyRequest().permitAll()
                )
                // Отключаем formLogin, так как он не нужен для простого перехода
                .formLogin(form -> form.disable())
                // Отключаем logout, так как он не нужен для простого перехода
                .logout(logout -> logout.disable())
                // Для простоты отключаем CSRF, если не будет форм с POST-запросами
                .csrf(csrf -> csrf.disable());

        return http.build();
    }
}