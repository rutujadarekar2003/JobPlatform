

package com.jobplatform1.Security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {
	
	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http)throws Exception{
		http
		.authorizeHttpRequests(auth -> auth
				.antMatchers("/api/auth/**",
						"/api/admins/**",
						"/api/Dashboard/**",
						"/api/applications/**",
						"/api/auditLogs/**",
						"/api/email/**",
						"/api/employees/**",
						"/api/uploadFiles/**",
						"/api/jobPosts/**",
						//"/api/notifications/**",
						"/api/paidsubscriptions/**",
						"/api/recruiters/**",
						"/api/subscription-plans/**"
						).permitAll()
				.anyRequest()
				.authenticated()
				)
		.csrf(csrf -> csrf.disable())//new lambda style
		.httpBasic(Customizer.withDefaults()); //new style
		
		return http.build();
	}
	
	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
	
	@Bean
	public AuthenticationManager authManager(AuthenticationConfiguration config)throws Exception {
		return config.getAuthenticationManager();
		
	}

}