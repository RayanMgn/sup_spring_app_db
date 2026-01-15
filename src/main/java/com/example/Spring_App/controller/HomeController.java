package com.example.Spring_App.controller;

import com.example.Spring_App.model.Role;
import com.example.Spring_App.model.Users;
import com.example.Spring_App.service.RoleService;
import com.example.Spring_App.service.UsersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class HomeController {
    @Autowired
    private UsersService usersService;
    @Autowired
    private RoleService roleService;
    @Autowired
    private BCryptPasswordEncoder PasswordEncoder;

    @GetMapping("/")
    public String index() {

        List<Users> users = usersService.findAll();
        if (users.isEmpty()){
            Role role = new Role();
            role.setName("ROLE_USER");
            this.roleService.save(role);

            Users user = new Users();
            user.setActive(true);
            user.setNom("M");
            user.setPrenom("Rayan");
            user.setPassword(this.PasswordEncoder.encode("test1234"));
            user.setEmail("a@a.fr");
            user.setRoles(List.of(role));
            this.usersService.save(user);
        }
        return "index";
    }
}
