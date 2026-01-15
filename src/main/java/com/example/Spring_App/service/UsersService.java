package com.example.Spring_App.service;

import com.example.Spring_App.model.Users;
import com.example.Spring_App.repository.UsersRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsersService implements UserDetailsService {

    @Autowired
    private UsersRepository usersRepository;


    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Users users = usersRepository.findByEmailIgnoreCase(username);
        if (users == null) {
            throw new UsernameNotFoundException("Email not found");
        }
        return users;
    }

    public Users save(Users users) {
        return usersRepository.save(users);
    }
    public List<Users> findAll() {
        return usersRepository.findAll();
    }

    public Users findByEmailIgnoreCase(String username) {
        return usersRepository.findByEmailIgnoreCase(username);
    }

}
