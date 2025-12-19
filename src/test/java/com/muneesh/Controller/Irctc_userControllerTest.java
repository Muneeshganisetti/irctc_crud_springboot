/*
package com.muneesh.Controller;


import com.muneesh.dto.Irctc_userRequest;
import com.muneesh.service.Irctc_userservice;
import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.http.MediaType;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
@WebMvcTest
public class Irctc_userControllerTest {

    @Autowired
    MockMvc mvc;
    @MockitoBean
    private Irctc_userservice service;
    @MockitoBean
    private com.muneesh.service.Stations_service stationsService;



    @Test
    public void shouldReturn200() throws Exception {

        when(service.registeruser(any(Irctc_userRequest.class))).thenReturn("Registration successful");
        String json = """ 
                {
                    "userid": "testuser",
                    "firstname": "Test",
                    "lastname": "User",
                    "password": "password",
                    "role": "USER"
                }
                """;



        mvc.perform(post("/signup")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isOk())
                .andExpect(content().string("Registration successful"));



    }

}
*/
