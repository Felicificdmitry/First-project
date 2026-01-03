package com.Blog.Blog.security;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    private final com.Blog.Blog.service.CustomUserDetailsService customUserDetailsService;

    // Внедряем наш сервис через конструктор
    public SecurityConfig(com.Blog.Blog.service.CustomUserDetailsService customUserDetailsService) {
        this.customUserDetailsService = customUserDetailsService;
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests((authz) -> authz
                        // Разрешаем доступ к статическим ресурсам и страницам регистрации/логина всем
                        .requestMatchers("/", "/about", "/blog", "/blog/{id}", "/blog/today", "/blog/popular").permitAll()
                        // Страницы только для админов
                        .requestMatchers("/blog/add", "/blog/{id}/edit", "/blog/{id}/remove").hasRole("ADMIN")
                        // Все остальные страницы требуют аутентификации (любая роль)
                        .anyRequest().authenticated()
                )
                .formLogin((form) -> form
                        .loginPage("/login") // Указываем свою страницу логина
                        .permitAll() // Разрешаем всем доступ к странице логина
                        .defaultSuccessUrl("/", true) // После успешного входа перенаправляем на главную
                )
                .logout((logout) -> logout
                        .permitAll()
                        .logoutSuccessUrl("/login?logout") // После выхода перенаправляем на логин
                )
                // Говорим Security использовать нашу базу данных для аутентификации
                .userDetailsService(customUserDetailsService);

        return http.build();
    }

    // УДАЛИТЕ этот бин! Он больше не нужен, так как мы используем БД.
    // @Bean
    // public InMemoryUserDetailsManager userDetailsService() { ... }
}