package com.tradingjournal.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
	
	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
		http
		.csrf(csrf ->csrf.disable())
		.httpBasic(Customizer.withDefaults())
		.formLogin(Customizer.withDefaults())
		.authorizeHttpRequests(authorize-> authorize
			.requestMatchers(HttpMethod.GET, "/tj/**").hasRole("user")
			.requestMatchers(HttpMethod.POST,"/tj/**").hasRole("user")
			.requestMatchers(HttpMethod.PUT,"/tj/**").hasRole("user")
			.requestMatchers(HttpMethod.DELETE,"/tj/**").hasRole("admin")
			// DELETE blocked for USER by not adding it
			.anyRequest().authenticated());
		
		return http.build();
	}
	
	@Bean
	public UserDetailsService userDetailsService() {
		UserDetails user = 	User.builder()
				.username("username")
				.password("{noop}password")
				.roles("user")
				.build();
		
		UserDetails admin = User.builder()
				.username("admin")
				.password("{noop}password")
				.roles("admin")
				.build();
		return new InMemoryUserDetailsManager(user,admin);
	}
}
 
