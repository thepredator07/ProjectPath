package com.projectPath.dto;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
public class AuthLoginResponse {
    private String token;
    private String tokenType = "Bearer";

    public AuthLoginResponse(String token) {
        this.token = token;
    }
}
