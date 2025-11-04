package com.cg.example.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

import com.cg.example.security.JWTAuthenticationFilter;
import com.cg.example.util.JwtTokenProvider;

//@Configuration
public class SecurityConfig {
	

	  private final JwtTokenProvider jwtUtil;

	    public SecurityConfig(JwtTokenProvider jwtUtil) {
	        this.jwtUtil = jwtUtil;
	    }

	   // @Bean
	    SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
	    	
            http.csrf(csrf -> csrf.disable())
            		.formLogin(form -> form.disable())
                    .authorizeHttpRequests(auth -> auth
                                    .requestMatchers(
                                    		  "/auth/**",
                                    		  "/products/**",
                                              "/swagger-ui/**",
                                              "/v3/api-docs/**",
                                              "/swagger-ui.html").permitAll()
                                    .anyRequest().authenticated()
                    )
                    .addFilterBefore(new JWTAuthenticationFilter(jwtUtil),
                            org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter.class);

	        return http.build();
	    }


}
