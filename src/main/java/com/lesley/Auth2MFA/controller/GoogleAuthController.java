package com.lesley.Auth2MFA.controller;

import com.lesley.Auth2MFA.dto.UserLoginDto;
import com.lesley.Auth2MFA.dto.UserRegisterData;
import com.lesley.Auth2MFA.dto.UserRegisterDto;
import com.lesley.Auth2MFA.service.GoogleAuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GoogleAuthController {

    private final GoogleAuthService googleAuthService;
    public GoogleAuthController(GoogleAuthService googleAuthService) {
        this.googleAuthService = googleAuthService;
    }

    //add user to db
    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody UserRegisterDto userRegisterDto) {
        UserRegisterData userRegisterData = new UserRegisterData();
        try {
            String secretKey = googleAuthService.generateKey();
            userRegisterData.setPassword(userRegisterDto.getPassword());
            userRegisterData.setUsername(userRegisterDto.getUsername());
            userRegisterData.setSecretKey(secretKey);

            googleAuthService.addUser(userRegisterData);
            return  ResponseEntity.ok("User added "+ secretKey);
        }catch (Exception e){
            System.out.println(e.getMessage());
            return  ResponseEntity.status(500).body(e.getMessage());
        }
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody UserLoginDto userLoginDto) {
        String key = googleAuthService.getSecretKey(userLoginDto);

        if (key.isEmpty()) {
            return  ResponseEntity.ok("User not exists");
        }

        boolean isValid = googleAuthService.isValidKey(key, userLoginDto.getCode());
        if (isValid) {
            return  ResponseEntity.ok("User logged in");
        }else {
            return  ResponseEntity.ok("Invalid username or password");
        }

    }
}
