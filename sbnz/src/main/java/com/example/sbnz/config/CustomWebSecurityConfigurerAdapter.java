package com.example.sbnz.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class CustomWebSecurityConfigurerAdapter {
	
	@Autowired private MyUserDetailsService myUserDetailsService;
	@Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
		http.csrf(AbstractHttpConfigurer::disable).authorizeHttpRequests(authorizationManagerRequestMatcherRegistry ->
		authorizationManagerRequestMatcherRegistry.requestMatchers(HttpMethod.DELETE).hasRole("ADMIN")
			.requestMatchers("/","/home","/initialize", "/authenticate").permitAll()
			.requestMatchers("/getUser", "/register").permitAll()
			.requestMatchers("/aranzmani", "aranzmani/{id}", "aranzmani/preporuka").permitAll()
			.requestMatchers("/rezervacija", "rezervacija/getAllForAranzman/**","/rezervacija/getAllForUser", "/rezervacija/nova","rezervacija/details/{id}", "rezervacija/{id}/iznajmljivanje-auta").permitAll()
			.requestMatchers("/ocene").permitAll()
			.requestMatchers(HttpMethod.GET).permitAll()
			.requestMatchers(HttpMethod.POST).permitAll()
			.requestMatchers(HttpMethod.PUT).permitAll()

//			.requestMatchers("/getUser").permitAll()
//kao u prethodnoj liniji treba propustiti sve nove endpointe kroz filterChain
				).httpBasic(Customizer.withDefaults()).
		sessionManagement(httpSecuritySessionManagementConfigurer ->
		httpSecuritySessionManagementConfigurer.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
				);
	    return http.build();
    }
	
	@Bean
    public AuthenticationManager customAuthenticationManager(HttpSecurity http) throws Exception {
        AuthenticationManagerBuilder authenticationManagerBuilder = http.getSharedObject(AuthenticationManagerBuilder.class);
        authenticationManagerBuilder.userDetailsService(myUserDetailsService)
            .passwordEncoder(bCryptPasswordEncoder());
        return authenticationManagerBuilder.build();
    }
	 @Bean
	    public BCryptPasswordEncoder bCryptPasswordEncoder() {
	        return new BCryptPasswordEncoder();
	    }
}
