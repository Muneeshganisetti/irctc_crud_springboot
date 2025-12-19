package com.muneesh.dto;

import lombok.Data;
 import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor

public class LoginResponse {
    private String message;
    private String token;
}
