package com.jp.SpringSecEx.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
// import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;



@Configuration        // Customizing Filter chain
@EnableWebSecurity    // Telling spring use the custom flow instead drfault.
public class SecurityConfig {
  

  private final UserDetailsService userDetailsService;

  private final JWTFilter jwtFilter;

  SecurityConfig(UserDetailsService userDetailsService, JWTFilter jwtFilter) {
    this.userDetailsService = userDetailsService;
    this.jwtFilter = jwtFilter;
  }


  @Bean
  public SecurityFilterChain securityFilterChain( HttpSecurity http){
     return  http  
                .csrf(customizer -> customizer.disable())                                   // Disable CSRF Protection
                .authorizeHttpRequests(request -> request
                                    .requestMatchers("/register","/login")
                                    .permitAll()
                                    .anyRequest().authenticated())     // Require authentication for every request apart of login & register
                .httpBasic(Customizer.withDefaults())                                       // Enable username and password authentication through Http headers.
                .sessionManagement( session ->                                
                  session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)            // Do not create or use Http sessions to store authentication
                )
                .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class)
                .build();

                // http.formLogin(Customizer.withDefaults())                                // Enable the default HTML login form provided by Spring Security

  }

  @Bean
  public AuthenticationProvider authenticationProvider(){
    DaoAuthenticationProvider provider = new DaoAuthenticationProvider(userDetailsService);
    provider.setPasswordEncoder(new BCryptPasswordEncoder(12));
    return provider;
  }

  @Bean
  public AuthenticationManager authenticationManager(AuthenticationConfiguration config){
    return config.getAuthenticationManager();
  }
}
