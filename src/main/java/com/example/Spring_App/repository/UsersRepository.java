package com.example.Spring_App.repository;

import com.example.Spring_App.model.Users;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsersRepository extends JpaRepository<Users, Long> {


    Users findByEmailIgnoreCase(String email);


}
