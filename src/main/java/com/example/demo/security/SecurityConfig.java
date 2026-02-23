package com.example.demo.security;

import org.springframework.boot.security.autoconfigure.web.servlet.PathRequest;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.User.UserBuilder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {
	
	public SecurityConfig() {
	    System.out.println("✅ SecurityConfig loaded");
	  }
	
//	@Bean
//	public SecurityFilterChain securityFilterChanin(HttpSecurity http) throws Exception {
//		//  http.csrf(csrf -> csrf.disable())
//		
//		 http.authorizeHttpRequests(auth -> auth
//	       .requestMatchers("/public/**").permitAll()
//	       //.requestMatchers("/h2-console/**", "/error").permitAll() 
//	       .requestMatchers("/user/**").hasAnyRole("USER","ADMIN")
//	       .requestMatchers("/admin/**").hasRole("ADMIN")
//	       .anyRequest().authenticated())
//		  // .httpBasic(Customizer.withDefaults());
//	      .headers(headers -> headers.frameOptions(frame -> frame.sameOrigin()))
//	      .csrf(csrf -> csrf.ignoringRequestMatchers("/h2-console/**"));
//		 
//	 		return http.build();
//	}
	
//	@Bean
//	  SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
//	    return http
//	        .authorizeHttpRequests(auth -> auth
//	            .requestMatchers("/error").permitAll()
//	            .requestMatchers("/h2-console/**").permitAll()
//	            .requestMatchers("/", "/public/**").permitAll()
//	            .anyRequest().authenticated()
//	        )
//	        .csrf(csrf -> csrf.ignoringRequestMatchers("/h2-console/**"))
//	        .headers(headers -> headers.frameOptions(frame -> frame.sameOrigin()))
//	        .httpBasic(Customizer.withDefaults())
//	        .build();
//	  }
	
	
	@Bean
	SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
	  return http
	      .authorizeHttpRequests(auth -> auth
	          .requestMatchers("/h2-console/**").permitAll()
	          .requestMatchers("/error").permitAll()
	          .requestMatchers("/", "/public/**").permitAll()
	          .anyRequest().authenticated()
	      )
	      .csrf(csrf -> csrf.ignoringRequestMatchers("/h2-console/**"))
	      .headers(headers -> headers.frameOptions(frame -> frame.sameOrigin()))
	      .httpBasic(Customizer.withDefaults())
	      .build();
	}
	@Bean
	InMemoryUserDetailsManager users() {
		
		UserDetails user = User.withUsername("user")
				.password("{noop}user123")
				.roles("USER")
				.build();
			
		UserDetails admin = User.withUsername("admin")
				 .password("{noop}admin123")
				 .roles("ADMIN")
				 .build();
		
		return new InMemoryUserDetailsManager(user,admin);
	 
	}
	
	

}
