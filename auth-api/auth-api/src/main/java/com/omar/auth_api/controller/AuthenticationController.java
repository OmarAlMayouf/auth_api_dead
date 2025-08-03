package com.omar.auth_api.controller;

import com.omar.auth_api.dtos.LoginUserDto;
import com.omar.auth_api.dtos.RegisterUserDto;
import com.omar.auth_api.entities.User;
import com.omar.auth_api.response.LoginResponse;
import com.omar.auth_api.services.AuthenticationService;
import com.omar.auth_api.services.JwtService;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@FieldDefaults(level = AccessLevel.PRIVATE)
@RequiredArgsConstructor
@CrossOrigin
public class AuthenticationController {

    final AuthenticationService authenticationService;
    final JwtService jwtService;

    @PostMapping("/signup")
    public ResponseEntity<User> signup(@RequestBody RegisterUserDto registerUserDto){

        User registeredUser = authenticationService.signUp(registerUserDto);

        return ResponseEntity.ok(registeredUser);
    }

    @PostMapping("login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginUserDto loginUserDto){

        User authUser = authenticationService.authenticate(loginUserDto);
        String jwtToken = jwtService.generateToken(authUser);

        LoginResponse loginResponse = new LoginResponse();
        loginResponse.setToken(jwtToken);
        loginResponse.setExpiresIn(jwtService.getExpirationTime());

        return ResponseEntity.ok(loginResponse);
    }
}