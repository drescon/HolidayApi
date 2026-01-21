package com.co.drescon.holidayapi.api.modules.auth.infrastructure.adapters.output.security;

import com.auth0.jwt.JWT;
import com.auth0.jwt.JWTVerifier;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.DecodedJWT;
import com.co.drescon.holidayapi.api.modules.auth.application.ports.output.TokenProviderPort;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.concurrent.TimeUnit;

@Component
public class JwtTokenProvider implements TokenProviderPort
{
    private static  final String SECRET_KEY = "and_pizzas";
    private static  final Algorithm ALGORITHM = Algorithm.HMAC256(SECRET_KEY);

    @Override
    public String generateToken(String username) {
        return JWT.create()
                .withSubject(username)
                .withIssuer("holiday-api")
                .withIssuedAt(new Date())
                .withExpiresAt(new Date(System.currentTimeMillis()+ TimeUnit.DAYS.toMillis(15)))
                .sign(ALGORITHM);
    }

    @Override
    public boolean validateToken(String token) {
        try {
            JWTVerifier verifier = JWT.require(ALGORITHM).build();
            verifier.verify(token);
            return true;
        }catch (Exception e){
            return false;
        }
    }

    @Override
    public String getUsernameFromToken(String token) {
       try{
           JWTVerifier verifier = JWT.require(ALGORITHM).build();
           DecodedJWT jwt = verifier.verify(token);
           return jwt.getSubject();
       }catch (Exception e){
           return null;
       }
    }
}
