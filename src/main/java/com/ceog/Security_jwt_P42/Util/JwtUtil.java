package com.ceog.Security_jwt_P42.Util;

import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import io.jsonwebtoken.security.SignatureException;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;

@Component
public class JwtUtil {

    private static final String SECRECT_KEY_STRING="3#vhvbbgdfghjkrtyuizlmzbjkdszmzvhnkb";
    private final Key SECRECT_KEY= Keys.hmacShaKeyFor(SECRECT_KEY_STRING.getBytes());

    public String GenerateToken(String username){
        String Token= Jwts.builder()
                .setSubject(username)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis()+1000*60*5))
                .signWith(SECRECT_KEY)
                .compact();
        System.out.print(Token);
        return Token;
    }

    public boolean velidaToken(String Token){
        try{
            Jwts.parserBuilder().setSigningKey(SECRECT_KEY).build().parseClaimsJws(Token);
            return true;
        }
        catch (ExpiredJwtException e){
            System.out.print("Token Expire "+e.getMessage());
            return false;
        }
        catch (SignatureException e){
            System.out.print("invalid jwt signature "+e.getMessage());
            return false;
        }
        catch (Exception e){
            System.out.print("JWT Expired "+e.getMessage());
            return false;
        }
    }

    public boolean EditeValidToken(String AuthorizationHeader){
        if(AuthorizationHeader!=null && AuthorizationHeader.startsWith("Bearer ")){
            String token=AuthorizationHeader.substring(7);
            if(velidaToken(token)){
                return true;
            }
            else{
                return false;
            }
        }
        else{
            return false;
        }

    }
}
