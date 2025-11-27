package com.yesmine.usersmicroservices.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    private final SecurityBeansConfiguration beansConfig;

    public SecurityConfig(SecurityBeansConfiguration beansConfig) {
        this.beansConfig = beansConfig;
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        AuthenticationManager authMgr = beansConfig.authenticationManager(
                new org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration()
        );

        http.csrf(csrf -> csrf.disable())
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(requests ->
                        requests.requestMatchers("/login").permitAll()
                                .requestMatchers("/users/all").hasRole("ADMIN")
                                .anyRequest().authenticated()
                )
                .addFilterBefore(new JWTAuthorizationFilter(),
                        UsernamePasswordAuthenticationFilter.class)
                .addFilterBefore(new JWTAuthentificationFilter(authMgr),
                        UsernamePasswordAuthenticationFilter.class);


        return http.build();
    }
}
