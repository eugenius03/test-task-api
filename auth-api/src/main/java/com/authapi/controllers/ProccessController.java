package com.authapi.controllers;

import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.authapi.entities.ProcessingLog;
import com.authapi.entities.User;
import com.authapi.repositories.ProcessingLogRepository;
import com.authapi.repositories.UserRepository;
import com.authapi.security.JwtUtil;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class ProccessController {

    private final JwtUtil jwtUtil;
    private final UserRepository userRepository;
    private final ProcessingLogRepository processingLogRepository;

    private final RestTemplate restTemplate = new RestTemplate();

    @Value("${INTERNAL_TOKEN}")
    private String internalToken;

    @PostMapping("/process")
    public ResponseEntity<?> process(
        @RequestHeader("Authorization") String authHeader,
        @RequestBody Map<String, String> body
    ){
            
        if (authHeader == null || !authHeader.startsWith("Bearer ")){
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }

        String token = authHeader.substring(7);
        if(!jwtUtil.validateToken(token)){
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }

        String email = jwtUtil.getEmailFromToken(token);
        Optional<User> userOptional = userRepository.findByEmail(email);

        if (userOptional.isEmpty()){
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        
        User user = userOptional.get();

        String text = body.get("text");
        if (text==null) text="";

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("X-Internal-Token", internalToken);

        HttpEntity<Map<String, String>> request = new HttpEntity<>(Map.of("text", text), headers);
        ResponseEntity<Map> response = restTemplate.postForEntity(
                "http://data-api:8081/api/transform",
                request,
                Map.class
        );

        if (!response.getStatusCode().is2xxSuccessful()) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }

        String result = (String) response.getBody().get("result");

        
        ProcessingLog log = new ProcessingLog();
        log.setUserId(user.getId());
        log.setInputText(text);
        log.setOutputText(result);
        processingLogRepository.save(log);

        return ResponseEntity.ok(Map.of("result", result));
}
        


}
