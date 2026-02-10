package com.sparta.springmvc;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.sparta.springmvc.response.Star;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class JacksonTest {

    @Test
    @DisplayName("Object to JSON: get Method 필요")
    void test1() throws JsonProcessingException {
        Star star = new Star("Robbie", 95);
        ObjectMapper mapper = new ObjectMapper();
        String json = mapper.writeValueAsString(star);
        System.out.println("json = " + json);
    }

    @Test
    @DisplayName("Object to JSON: get Method 필요")
    void test2() throws JsonProcessingException {
        String json = "{\"name\": \"Danbi\", \"age\": 3213 }";
        ObjectMapper mapper = new ObjectMapper();
        Star star = mapper.readValue(json, Star.class);
//        System.out.println("star.name = " + star.getName());
    }
}

