package btvn.ex2.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http)
            throws Exception {

        http

                // Tắt CSRF cho REST API
                .csrf(csrf -> csrf.disable())

                // Stateless
                .sessionManagement(session ->
                        session.sessionCreationPolicy(
                                SessionCreationPolicy.STATELESS))

                // Phân quyền
                .authorizeHttpRequests(auth -> auth

                        .requestMatchers(
                                "/api/auth/register",
                                "/api/auth/login"
                        ).permitAll()

                        .requestMatchers("/api/**")
                        .authenticated()

                        .anyRequest()
                        .denyAll()
                )

                // Tắt form login mặc định
                .formLogin(form -> form.disable())

                // Tắt logout mặc định
                .logout(logout -> logout.disable())

                // Basic Auth để demo/test nhanh
                .httpBasic(Customizer.withDefaults());

        return http.build();
    }
}