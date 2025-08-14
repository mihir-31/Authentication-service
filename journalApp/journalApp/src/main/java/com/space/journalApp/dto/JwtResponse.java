package com.space.journalApp.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.util.List;

@ApiModel(description = "JWT authentication response model")
public class JwtResponse {
    
    @ApiModelProperty(value = "JWT access token", example = "eyJhbGciOiJIUzUxMiJ9...")
    private String token;
    
    @ApiModelProperty(value = "Token type", example = "Bearer")
    private String type = "Bearer";
    
    @ApiModelProperty(value = "User ID", example = "1")
    private Long id;
    
    @ApiModelProperty(value = "Username", example = "admin")
    private String username;
    
    @ApiModelProperty(value = "User email", example = "admin@journalapp.com")
    private String email;
    
    @ApiModelProperty(value = "User roles", example = "[\"ROLE_ADMIN\"]")
    private List<String> roles;

    public JwtResponse(String accessToken, Long id, String username, String email, List<String> roles) {
        this.token = accessToken;
        this.id = id;
        this.username = username;
        this.email = email;
        this.roles = roles;
    }

    public String getAccessToken() {
        return token;
    }

    public void setAccessToken(String accessToken) {
        this.token = accessToken;
    }

    public String getTokenType() {
        return type;
    }

    public void setTokenType(String tokenType) {
        this.type = tokenType;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public List<String> getRoles() {
        return roles;
    }

    public void setRoles(List<String> roles) {
        this.roles = roles;
    }
}
