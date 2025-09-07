package com.example.ships;

import com.example.ships.dto.CreateShipRequest;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class ShipsApiApplicationTests {

    @Autowired
    private MockMvc mockMvc;
    @Autowired
    private ObjectMapper objectMapper;

    private static final String API_KEY = "secret123";

    @Test
    void getAllShips_ok() throws Exception {
        mockMvc.perform(get("/ships"))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON));
    }

    @Test
    void createShip_requiresApiKey_andValidates() throws Exception {
        CreateShipRequest req = new CreateShipRequest();
        req.setName("Odyssey");
        req.setEmail("captain@odyssey.com");
        // missing API key -> 401
        mockMvc.perform(post("/ships")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isUnauthorized());

        // with API key -> 201
        mockMvc.perform(post("/ships")
                        .header("X-API-Key", API_KEY)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isCreated())
                .andExpect(header().exists("Location"))
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.name").value("Odyssey"));
    }

    @Test
    void getById_notFound() throws Exception {
        mockMvc.perform(get("/ships/999999")).andExpect(status().isNotFound());
    }
}
