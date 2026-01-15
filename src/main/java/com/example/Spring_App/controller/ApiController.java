package com.example.Spring_App.controller;

import com.example.Spring_App.dto.UsersDto;
import com.example.Spring_App.model.Users;
import com.example.Spring_App.security.JwtTokenManager;
import com.example.Spring_App.service.UsersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
public class ApiController {

    @Autowired
    private UsersService usersService;

    @GetMapping("/users/all")
    public List<UsersDto> getAllUsers() {
        List<Users> users = usersService.findAll();
        return users.stream().map(UsersDto::new).toList();
    }

    @PostMapping("/users/login")
    public Map<String, String> login() {
        Map<String, String> map = new HashMap<>();

        String token = JwtTokenManager.generateToken("1");
        map.put("token", token);
        return map;
    }



}
