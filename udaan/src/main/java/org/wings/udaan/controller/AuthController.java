package org.wings.udaan.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.wings.udaan.dto.LoginReq;
import org.wings.udaan.dto.RegReq;
import org.wings.udaan.dto.UdaanResponse;
import org.wings.udaan.entity.Role;
import org.wings.udaan.services.AuthService;

@RequestMapping("/api/auth")
@RestController
public class AuthController {
    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register/bhadwa")
    public ResponseEntity<UdaanResponse> register (@RequestBody RegReq req) {
        UdaanResponse response = authService.register(req, Role.ROLE_BHADWA);
        return new ResponseEntity<UdaanResponse> (response, HttpStatus.OK);
    }
    @PostMapping("/register/baap")
    public ResponseEntity<UdaanResponse> registerBaap (@RequestBody RegReq req) {
        UdaanResponse response = authService.register(req, Role.ROLE_BAAP);
        return new ResponseEntity<UdaanResponse> (response, HttpStatus.OK);
    }
    @PostMapping("/register/sabkabaap")
    public ResponseEntity<UdaanResponse> registerSabkaBaap (@RequestBody RegReq req) {
        UdaanResponse response = authService.register(req, Role.ROLE_SABKABAAP);
        return new ResponseEntity<UdaanResponse> (response, HttpStatus.OK);
    }
    @PostMapping("/register/mod")
    public ResponseEntity<UdaanResponse>  registerMod (@RequestBody RegReq req) {
        UdaanResponse response = authService.register(req, Role.ROLE_MODERATOR);
        return new ResponseEntity<UdaanResponse> (response, HttpStatus.OK);
    }
    @PostMapping("/login")
    public ResponseEntity<UdaanResponse> login (@RequestBody LoginReq req) {
        UdaanResponse response = authService.login(req);
        return new ResponseEntity<UdaanResponse> (response, HttpStatus.OK);
    }
}
