package com.gama.demo.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class Controller {

    @GetMapping("/user")
    @PreAuthorize("hasAuthority('USER')")
    public String onlyForUser(){
        return "Only For User";
    }

    @GetMapping("/admin")
    @PreAuthorize("hasAuthority('ADMIN')")
    public String onlyForAdmin(){
        return "Only For Admin";
    }

    @GetMapping("/userAdmin")
    @PreAuthorize("hasAnyAuthority('USER', 'ADMIN')")
    public String bothCan(){
        return "Both For User & Admin";
    }

}
