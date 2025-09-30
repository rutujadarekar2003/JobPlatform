package com.jobplatform1.Security;

import java.security.Key;
import java.util.Date;
import java.util.jar.JarException;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.SignatureAlgorithm;


@Component
public class JWTUtil {

//    // Use a secret key at least 64 chars for HS512 (512 bits)
//    private static final String SECRET = "ZidioSecretkeyZidioSecretkeyZidioSecretkeyZidioSecretkeyZidioSecretkeyZidioSecretkey";
//
//    private static final long EXPIRATION = 86400000; // 1 day in milliseconds
//
//    private final Key key;
//
//    public JWTUtil() {
//        this.key = Keys.hmacShaKeyFor(SECRET.getBytes());
//    }
//
//    public String generateToken(String email, String role) {
//        return Jwts.builder()
//                .setSubject(email)
//                .claim("role", role)
//                .setIssuedAt(new Date())
//                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION))
//                .signWith(key, SignatureAlgorithm.HS512)
//                .compact();
//    }
//
//    public String extractUsername(String token) {
//        return Jwts.parserBuilder()
//                .setSigningKey(key)
//                .build()
//                .parseClaimsJws(token)
//                .getBody()
//                .getSubject();
//    }
//
//    public String extractUserRole(String token) {
//        return Jwts.parserBuilder()
//                .setSigningKey(key)
//                .build()
//                .parseClaimsJws(token)
//                .getBody()
//                .get("role", String.class);
//    }
//
//    public boolean validateToken(String token) {
//        try {
//            Jwts.parserBuilder()
//                .setSigningKey(key)
//                .build()
//                .parseClaimsJws(token);
//            return true;
//        } catch (ExpiredJwtException e) {
//            System.err.println("Token expired: " + e.getMessage());
//        } catch (MalformedJwtException e) {
//            System.err.println("Invalid token: " + e.getMessage());
//        } catch (SecurityException e) {
//            System.err.println("Invalid signature: " + e.getMessage());
//        } catch (IllegalArgumentException e) {
//            System.err.println("Token is null or empty: " + e.getMessage());
//        } catch (Exception e) {
//            System.err.println("Token validation error: " + e.getMessage());
//        }
//        return false;
//    }
//}
	private final String secret = "zidioSecretKey";
	private final long expiration = 86400000;
	
	public String generateToken(String email, String role) {
		return Jwts.builder()
				.setSubject(email)
				.claim("role", role)
				.setIssuedAt(new Date())
				.setExpiration(new Date(System.currentTimeMillis() + expiration))
				.signWith(SignatureAlgorithm.HS512, secret)
				.compact();
	}
	
	public String extractUsername(String token) {
		return Jwts.parser().setSigningKey(secret)
				.parseClaimsJws(token).getBody().getSubject();

}
	public boolean validateToken(String token) {
        try {
            Jwts.parser().setSigningKey(secret).parseClaimsJws(token);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
	

	
	public boolean validationToken(String token) throws JarException{
		Jwts.parser().setSigningKey(secret).parseClaimsJws(token);
		return true;
	}
}