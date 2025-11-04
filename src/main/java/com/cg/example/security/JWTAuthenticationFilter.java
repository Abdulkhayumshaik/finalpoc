package com.cg.example.security;

import java.io.IOException;
import java.util.ArrayList;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.web.filter.OncePerRequestFilter;

import com.cg.example.util.JwtTokenProvider;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class JWTAuthenticationFilter extends OncePerRequestFilter {
	
	    private final JwtTokenProvider jwtUtil;

	    public JWTAuthenticationFilter(JwtTokenProvider jwtUtil) {
	        this.jwtUtil = jwtUtil;
	    }

	    
	    @Override
	    protected void doFilterInternal(HttpServletRequest request,
	                                    HttpServletResponse response,
	                                    FilterChain filterChain) throws ServletException, IOException {
	    	System.out.println("JWT Filter triggered");

	        String authHeader = request.getHeader("Authorization");

	        if (authHeader != null && authHeader.startsWith("Bearer ")) {
	            String token = authHeader.substring(7);
	            String username = jwtUtil.validateTokenAndGetUsername(token);
	           // System.out.println("JWT Filter Endedddddd" + token);
	           // System.out.println("JWT Filter Endedddddd" + username);
	            
	            if (username != null) {
	                UsernamePasswordAuthenticationToken authToken =
	                        new UsernamePasswordAuthenticationToken(username, null, new ArrayList());
	                authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
	                SecurityContextHolder.getContext().setAuthentication(authToken);
	                
	                System.out.println("JWT Filter Endedddddd" + authToken); 
	                 
	               
	            }
	        }
	        
	       
	        System.out.println("JWT Filter Endedddddd");
	        filterChain.doFilter(request, response);
	    }

		
		
}
