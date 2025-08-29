package com.dataapi.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api")
public class TransformController {

    @Value("${INTERNAL_TOKEN}")
    private String internalToken;

    @PostMapping("/transform")
    public ResponseEntity<Map<String, String>> transform(
        @RequestHeader("X-Internal-Token") String token,
        @RequestBody Map<String, String> body
    ){
        if(!internalToken.equals(token)){
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }
        String text = body.get("text");
        String result = new StringBuilder(text).toString().toUpperCase();
        return ResponseEntity.ok(Map.of("result", result));
    }
}
