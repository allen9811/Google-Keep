package com.alex.googlekeep.authservice.service;

import com.alex.googlekeep.authservice.entity.UserEntity;

public interface JwtService {

    String generateToken(UserEntity user);

}
