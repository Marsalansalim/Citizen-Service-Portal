package com.csp.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest   //starts entire springboot app
@AutoConfigureMockMvc //configure MockMvc
class LoginControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void loginPageLoads() throws Exception {
        mockMvc.perform(get("/login"))
               .andExpect(status().isOk());
    }
    @Test
    void dashboardRedirectsToLoginWhenNotAuthenticated() throws Exception {
        mockMvc.perform(get("/citizen/dashboard"))
               .andExpect(status().is3xxRedirection());
    }
}
