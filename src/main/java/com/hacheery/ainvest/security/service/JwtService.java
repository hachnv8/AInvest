package com.hacheery.ainvest.security.service;

import com.hacheery.ainvest.security.entity.User;

public interface JwtService {
    String extractUsername(String token);
    String generateToken(User user);
}
