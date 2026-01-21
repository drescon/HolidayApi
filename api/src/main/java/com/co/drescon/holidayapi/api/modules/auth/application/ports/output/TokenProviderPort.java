package com.co.drescon.holidayapi.api.modules.auth.application.ports.output;

public interface TokenProviderPort {
    String generateToken(String username);
    boolean validateToken(String token);
    String getUsernameFromToken(String token);
}
