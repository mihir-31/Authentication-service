package com.space.journalApp.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import javax.validation.constraints.NotBlank;

@ApiModel(description = "Login request model")
public class LoginRequest {
    
    @ApiModelProperty(value = "Username for authentication", required = true, example = "admin")
    @NotBlank
    private String username;

    @ApiModelProperty(value = "Password for authentication", required = true, example = "admin123")
    @NotBlank
    private String password;

    public LoginRequest() {}

    public LoginRequest(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
