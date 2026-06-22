package com.gama.demo.service;

import com.gama.demo.dto.DeveloperDto;
import com.gama.demo.dto.LoginRequest;

public interface DeveloperService {

    String register(DeveloperDto developerDto);

    String login(LoginRequest loginRequest);

}
