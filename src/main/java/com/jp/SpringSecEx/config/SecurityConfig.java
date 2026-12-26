package com.jp.SpringSecEx.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;

@Configuration        // Customizing Filter chain
@EnableWebSecurity    // Telling spring use the custom flow instead drfault.
public class SecurityConfig {
  

  @Bean
  public SecurityFilterChain securityFilterChain( HttpSecurity http){
      http  
            .csrf(customizer -> customizer.disable())                                   // Disable CSRF Protection
            .authorizeHttpRequests(request -> request.anyRequest().authenticated())     // Require authentication for every request
            .httpBasic(Customizer.withDefaults())                                       // Enable username and password authentication through Http headers.
            .sessionManagement( session ->                                
              session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)            // Do not create or use Http sessions to store authentication
            );

            // http.formLogin(Customizer.withDefaults())                                // Enable the default HTML login form provided by Spring Security
    return http.build();

  }
}
