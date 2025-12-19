package com.muneesh.service;

import com.fasterxml.jackson.databind.deser.std.StringArrayDeserializer;
import com.muneesh.config.Jwt;
import com.muneesh.dto.Irctc_loginRequest;
import com.muneesh.dto.Irctc_userRequest;

import java.util.Optional;

import com.muneesh.dto.LoginResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
 import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.muneesh.Repository.IrctcUserRepository;
import com.muneesh.entity.Irctc_users;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;


@Service
@Slf4j
public class Irctc_userservice {
    @Autowired
    public IrctcUserRepository userrepository;
     @Autowired
    private Jwt Jwt;
     @Autowired
     public PasswordEncoder encoder;
     @Autowired
     public RestTemplate template;

    public String registeruser(Irctc_userRequest request) {
        Optional<Irctc_users> existingUser = userrepository.findByUserid(request.getUserid());
        if(existingUser.isPresent()){
            return "user id already exists";
        }


        Irctc_users users = new Irctc_users();
        users.setFirstname(request.getFirstname());
        users.setLastname(request.getLastname());
        users.setUserid(request.getUserid());
        users.setPassword(encoder.encode(request.getPassword()));
        users.setRole(request.getRole());
        users.setCreatedAt(LocalDateTime.now());
        userrepository.save(users);
        log.info("user registered successfully with userid: {}", request.getUserid());
        return "user registered succesfully";


    }

    public LoginResponse loginUser(Irctc_loginRequest request) {
        LoginResponse response = new LoginResponse();
        Optional<Irctc_users> userOptional = userrepository.findByUserid(request.getUserid());
        if (userOptional.isEmpty()) {
            response.setMessage("User not found");
            return response;
        }
        Irctc_users users = userOptional.get();
        if (!encoder.matches(request.getPassword(), users.getPassword())) {
            response.setMessage("invalid password");
            return response;

        }
        String token = com.muneesh.config.Jwt.generateToken(users.getUserid(), users.getRole(), 24 * 60 * 60 * 1000);
        System.out.println(token);
        response.setMessage("Login Successfully");
        response.setToken(token);
        return response;
    }


    public Irctc_users getByUserid(String userid) {
        return userrepository.findByUserid(userid).orElse(null);
    }


    public String callingExternalApi(){
        String url = "https://jsonplaceholder.typicode.com/users";

        return template.getForObject(url, String.class);
    }
}