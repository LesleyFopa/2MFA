package com.lesley.Auth2MFA.repository;

import com.lesley.Auth2MFA.dto.UserRegisterData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GoogleAuthRepo extends JpaRepository<UserRegisterData , Long> {

    UserRegisterData findAllByUsername(String username);
}
