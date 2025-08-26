package com.example.demo.securityrealted;

import java.security.NoSuchAlgorithmException;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;

import org.springframework.stereotype.Service;


import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
@Service
public class JwtUtil {
private String secretKey="";
	
	public JwtUtil() {
		try {
			
		KeyGenerator keyGen=KeyGenerator.getInstance("HmacSHA256");
		       SecretKey sk= keyGen.generateKey();
		       secretKey=Base64.getEncoder().encodeToString(sk.getEncoded()); 
		       
		}catch(NoSuchAlgorithmException e) {
			throw new RuntimeException(e);
			
		}
	}
	public String generateToken(String email, String role) {
		
		Map<String,Object> claims=new HashMap<String,Object>();
		
		claims.put("role",role);
		return Jwts
				.builder()
				.claims()
				.add(claims)
				.subject(email)
				.issuedAt(new Date(System.currentTimeMillis()))
				.expiration(new Date(System.currentTimeMillis()+60*60*30))
				.and()
				.signWith(getKey())
				.compact();
		
	}
	
	
	public SecretKey getKey() {
		
		byte[] keyBytes=Decoders.BASE64.decode(secretKey);
	return Keys.hmacShaKeyFor(keyBytes);
	
	}

	

    private <T> T extractClaim(String token, Function<Claims, T> claimResolver) {
        final Claims claims = extractAllClaims(token);
        return claimResolver.apply(claims);
    }

    private Claims extractAllClaims(String token) {
        return Jwts.parser()
                .verifyWith(getKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }
    
 
    public String extractEmail(String token) {
        return extractAllClaims(token).getSubject();
    }

    public String extractRole(String token) {
        Object r = extractAllClaims(token).get("role");
        return r != null ? r.toString() : null;
    }

    public boolean isTokenExpired(String token) {
        Date exp = extractAllClaims(token).getExpiration();
        return exp.before(new Date());
    }

    public boolean validateToken(String token, String username) {
        final String email = extractEmail(token);
        return (email != null && email.equals(username) && !isTokenExpired(token));
    }
}
