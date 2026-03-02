package com.hacheery.ainvest.security.service;


import com.hacheery.ainvest.security.payload.AuthenticationRequest;
import com.hacheery.ainvest.security.payload.AuthenticationResponse;
import com.hacheery.ainvest.security.payload.RegisterRequest;

public interface AuthenticationService {
    AuthenticationResponse register(RegisterRequest request);
    AuthenticationResponse login(AuthenticationRequest request);
    AuthenticationResponse verifyOtp(com.hacheery.ainvest.dto.VerifyOtpRequest request);
}
