package com.alex.googlekeep.authservice.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record AuthResponse(@JsonProperty(value = "User") UserDto userDto,
                            String token) {
}
