package com.alex.googlekeep.authservice.service.impl;

import com.alex.googlekeep.authservice.dto.AuthResponse;
import com.alex.googlekeep.authservice.dto.CreateUserRequest;
import com.alex.googlekeep.authservice.dto.LoginUserRequest;
import com.alex.googlekeep.authservice.dto.UserDto;
import com.alex.googlekeep.authservice.entity.Role;
import com.alex.googlekeep.authservice.entity.UserEntity;
import com.alex.googlekeep.authservice.repository.RoleRepository;
import com.alex.googlekeep.authservice.repository.UserRepository;
import com.alex.googlekeep.authservice.service.AuthService;
import com.alex.googlekeep.authservice.service.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;

    private final RoleRepository roleRepository;

    private final PasswordEncoder passwordEncoder;

    private final JwtService jwtService;

    private final AuthenticationManager authenticationManager;

    public AuthResponse createUser(CreateUserRequest createUserRequest) {

        if(userRepository.existsByUsername(createUserRequest.username())) {
            throw new IllegalArgumentException("User already exists");
        }

        Role role = roleRepository.findByName("USER").orElseGet(() -> roleRepository.save(new Role("USER")));

        UserEntity user = UserEntity.builder()
                .username(createUserRequest.username())
                .email(createUserRequest.email())
                .password(passwordEncoder.encode(createUserRequest.password()))
                .roles(Set.of(role))
                .build();

        UserEntity userSaved = userRepository.save(user);

        UserDto userDto = new UserDto(userSaved.getId(), userSaved.getUsername(), userSaved.getEmail());
        String token = jwtService.generateToken(userSaved);

        return new AuthResponse(userDto, token);
    }

    public AuthResponse loginUser(LoginUserRequest loginUserRequest) {

        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(loginUserRequest.username(), loginUserRequest.password())
            );

            UserEntity user = userRepository.findByUsername(loginUserRequest.username())
                    .orElseThrow(() -> new IllegalStateException("User not found after authentication"));

            String token = jwtService.generateToken(user);
            UserDto userDto = new UserDto(user.getId(), user.getUsername(), user.getEmail());
            return new AuthResponse(userDto, token);
        } catch (BadCredentialsException exception) {
            throw new IllegalStateException("Bad Credentials");
        }

    }

}
