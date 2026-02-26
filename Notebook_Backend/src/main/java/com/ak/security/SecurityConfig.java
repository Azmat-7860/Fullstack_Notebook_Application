package com.ak.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.web.authentication.www.BasicAuthenticationFilter;
@Configuration
@EnableWebSecurity
public class SecurityConfig {

	 @Autowired private JwtFilter jwtFilter;
	 
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
    	System.out.println("SecurityConfig.filterChain()");
        return http
            .csrf(csrf -> csrf.disable())
            .cors(cors -> {})   // CORS handled by your WebMvcConfigurer
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/auth/login", "/auth/register").permitAll()
                .anyRequest().authenticated()   
            )
            .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class)
            .build();
    }
}/*
	 * @Autowired private PasswordEncoder passEncoder;
	 * 
	 * // @Autowired private JwtFilter jwtFilter;
	 * 
	 * @Bean public SecurityFilterChain filterChain(HttpSecurity http) throws
	 * Exception { return http.csrf(csrf -> csrf.disable()).cors(cors ->
	 * cors.disable()) .authorizeHttpRequests(auth ->
	 * auth.requestMatchers("/auth/login",
	 * "/auth/register","/notes/showAll").permitAll() .anyRequest().authenticated())
	 * 
	 * .sessionManagement(session ->
	 * session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
	 * .addFilterBefore(jwtFilter,
	 * UsernamePasswordAuthenticationFilter.class).httpBasic(x -> x.disable())
	 * .formLogin(form -> form.disable()) .build();
	 * 
	 * }
	 */


