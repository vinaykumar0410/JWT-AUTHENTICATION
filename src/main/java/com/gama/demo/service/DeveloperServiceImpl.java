package com.gama.demo.service;

import com.gama.demo.dto.DeveloperDto;
import com.gama.demo.dto.LoginRequest;
import com.gama.demo.model.Developer;
import com.gama.demo.repository.DeveloperRepository;
import com.gama.demo.security.JWTService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class DeveloperServiceImpl implements DeveloperService{

    private final DeveloperRepository developerRepository;
    private final ModelMapper modelMapper;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JWTService jwtService;
    private final UserDetailsService userDetailsService;

    @Transactional
    @Override
    public String register(DeveloperDto developerDto) {
        developerDto.setPassword(passwordEncoder.encode(developerDto.getPassword()));
        developerRepository.save(
                modelMapper.map(developerDto, Developer.class));
        return "Developer Registered Successfully!!";
    }

    @Override
    public String login(LoginRequest loginRequest) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginRequest.getEmail(),
                        loginRequest.getPassword())
        );
        UserDetails userDetails = userDetailsService.loadUserByUsername(loginRequest.getEmail());
        String token = jwtService.generateToken(userDetails);
        System.out.println(token);
        return token;
    }

}
