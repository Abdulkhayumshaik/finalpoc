package com.cg.example.util;

import java.security.Key;
import java.util.Date;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtTokenProvider {

	private final Key key = Keys.secretKeyFor(SignatureAlgorithm.HS256);

	public String generateToken(String username) {

		return Jwts.builder().setSubject(username).setIssuer("your-app").setIssuedAt(new Date())
				.setExpiration(new Date(System.currentTimeMillis() + 8400000)) // 2 hors
				.signWith(key).compact();
	}

	public String validateTokenAndGetUsername(String token) {
		return Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(token).getBody().getSubject();

	}

}
