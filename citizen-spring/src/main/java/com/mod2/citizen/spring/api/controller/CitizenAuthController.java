package com.mod2.citizen.spring.api.controller;

import com.mod2.citizen.spring.api.dto.CitizenAuthRequest;
import com.mod2.citizen.spring.api.dto.CitizenAuthResponse;
import com.mod2.citizen.spring.api.dto.CitizenRegisterRequest;
import com.mod2.citizen.spring.api.dto.CitizenRegisterResponse;
import com.mod2.citizen.spring.application.service.CitizenLoginService;
import com.mod2.citizen.spring.application.service.CitizenRegisterService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
public class CitizenAuthController {

    private final CitizenLoginService loginService;
    private final CitizenRegisterService registerService;

    public CitizenAuthController(CitizenLoginService loginService,
                                 CitizenRegisterService registerService) {
        this.loginService = loginService;
        this.registerService = registerService;
    }

    @PostMapping("/login")
    public ResponseEntity<CitizenAuthResponse> login(@RequestBody CitizenAuthRequest request) {
        return ResponseEntity.ok(loginService.login(request));
    }

    @PostMapping("/register")
    public ResponseEntity<CitizenRegisterResponse> register(@RequestBody CitizenRegisterRequest request) {
        return ResponseEntity.ok(registerService.register(request));
    }
}
