package com.lesley.Auth2MFA.service;

import com.lesley.Auth2MFA.dto.UserLoginDto;
import com.lesley.Auth2MFA.dto.UserRegisterData;
import com.lesley.Auth2MFA.repository.GoogleAuthRepo;
import com.warrenstrange.googleauth.GoogleAuthenticator;
import com.warrenstrange.googleauth.GoogleAuthenticatorKey;
import org.springframework.stereotype.Service;

@Service
public class GoogleAuthService {

    GoogleAuthenticator gAuth = new GoogleAuthenticator();
    private final GoogleAuthRepo googleAuthRepo;

    public GoogleAuthService(GoogleAuthRepo googleAuthRepo) {
        this.googleAuthRepo = googleAuthRepo;
    }

    //generate a new key for every user
    public  String generateKey(){
        final GoogleAuthenticatorKey key = gAuth.createCredentials();
        return key.getKey();
    }

    //method to save user to database
    public  void addUser(UserRegisterData userRegisterData){
        googleAuthRepo.save(userRegisterData);
    }

    //login
    public String getSecretKey(UserLoginDto userLoginDto){
        UserRegisterData userRegisterData = googleAuthRepo.findAllByUsername(userLoginDto.getUsername());
        return userRegisterData.getSecretKey();

    }

    //check otp
    public boolean isValidKey(String secretKey , int code){
        return gAuth.authorize(secretKey, code);
    }
}
