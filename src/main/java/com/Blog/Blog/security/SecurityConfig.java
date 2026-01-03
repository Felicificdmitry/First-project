package com.Blog.Blog.security;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
    // основная система доступа
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http
                // отключение сложной защиты
                .csrf(csrf -> csrf.disable())
                // говорим, что далее пойдет описание страниц
                .authorizeHttpRequests(auth -> auth
                // доступно для всех юзеров
                .requestMatchers("/", "/about", "/blog", "/blog/{id}", "/blog/today", "/blog/popular", "/registration").permitAll()
                .requestMatchers("/", "/about", "/blog", "/blog/{id}", "/blog/today", "/blog/popular", "/registration").hasAnyRole(UserRole.USER.name(), UserRole.ADMIN.name())
                .requestMatchers("/blog/add", "/blog/{id}/edit", "/blog/{id}/remove").hasRole(UserRole.ADMIN.name())
                        .anyRequest().authenticated()
                )
                .formLogin(form -> form
                        .loginPage("/login")
                        .permitAll()
                )
                .logout(logout -> logout.permitAll())
                .build();
    }

// бин отвечает за шифровку паролей юзеров
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // УДАЛИТЕ этот бин! Он больше не нужен, так как мы используем БД.
    // @Bean
    // public InMemoryUserDetailsManager userDetailsService() { ... }
}