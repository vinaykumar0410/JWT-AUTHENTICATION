package com.gama.demo.controller;

import com.gama.demo.dto.DeveloperDto;
import com.gama.demo.dto.LoginRequest;
import com.gama.demo.model.Developer;
import com.gama.demo.service.DeveloperService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class AuthController {

    private final DeveloperService developerService;

    @PostMapping("/register")
    public ResponseEntity<String> register(
            @Valid @RequestBody DeveloperDto developerDto){
        return new ResponseEntity<>(developerService.register(developerDto),
                HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(
            @Valid @RequestBody LoginRequest loginRequest){
        return new ResponseEntity<>(developerService.login(loginRequest)
        , HttpStatus.OK);
    }


}
