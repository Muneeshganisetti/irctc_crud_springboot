package com.muneesh.controller;

import com.fasterxml.jackson.databind.deser.std.StringArrayDeserializer;
import com.muneesh.dto.Irctc_loginRequest;
import com.muneesh.dto.Irctc_userRequest;
import com.muneesh.dto.LoginResponse;
import com.muneesh.service.Irctc_userservice;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@Slf4j
@RestController
@RequestMapping("/api")
public class Irctc_userController {

    @Autowired
    private Irctc_userservice service;

    @PostMapping("/signup")
    public ResponseEntity<?> registerUser(@Valid @RequestBody Irctc_userRequest request) {
        String response = service.registeruser(request);
        if (response.equals("user id already exists")) {
            return ResponseEntity.status(400).body("User ID already exists. Please choose a different User ID.");
        } else {
            return ResponseEntity.status(201).body("Registration successful");
        }
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> loginUser(@RequestBody Irctc_loginRequest request) {

        LoginResponse response = service.loginUser(request);
        if ("User not found".equalsIgnoreCase(response.getMessage())) {
            return ResponseEntity.status(404).body(response);
        } else if ("Invalid password".equalsIgnoreCase(response.getMessage())) {
            return ResponseEntity.status(401).body(response);
        } else {
            log.info("user logged in successfully with userid: {}", request.getUserid());
            return ResponseEntity.ok(response);

        }
    }
    @GetMapping("/external")
    public ResponseEntity<?> callExternalApi(){
       String api = service.callingExternalApi();       log.info("ENTRY POINY");
       if(api != null){
           return ResponseEntity.ok(api);
       }
       else{
           return ResponseEntity.status(404).body("Failed to fetch data from external API");

       }
    }
    @GetMapping("/kanna")
    public ResponseEntity<?> api(){
    
}
