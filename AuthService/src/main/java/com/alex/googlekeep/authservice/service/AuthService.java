package com.alex.googlekeep.authservice.service;

import com.alex.googlekeep.authservice.dto.AuthResponse;
import com.alex.googlekeep.authservice.dto.CreateUserRequest;
import com.alex.googlekeep.authservice.dto.LoginUserRequest;

public interface AuthService {

    AuthResponse createUser(CreateUserRequest createUserRequest);

    AuthResponse loginUser(LoginUserRequest loginUserRequest);
}
