package com.health.auth.service;

public interface AuthService {
    String login(String username, String password, String tablename);
    boolean register(String username, String password);
    void logout(String token);
    boolean validateToken(String token);
}
