package com.Security1.practise1.config;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.SessionManagementConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http){
        http.csrf(customizer-> customizer.disable());
        http.authorizeHttpRequests(request->request.anyRequest().authenticated()); // Authentication is applied here but login is disabled if You write first two lines
        http.formLogin(Customizer.withDefaults()); //   Now we got form login
        http.httpBasic(Customizer.withDefaults()); //
        http.sessionManagement(session->session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)); // we are creating new session id for every request





return http.build();
    }

}
