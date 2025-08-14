package com.space.journalApp.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;
import java.util.Set;

@ApiModel(description = "User registration request model")
public class SignupRequest {
    
    @ApiModelProperty(value = "Username for the account", required = true, example = "newuser")
    @NotBlank
    @Size(min = 3, max = 20)
    private String username;

    @ApiModelProperty(value = "Email address for the account", required = true, example = "user@example.com")
    @NotBlank
    @Size(max = 50)
    @Email
    private String email;

    @ApiModelProperty(value = "Roles for the user (optional, defaults to USER role)", example = "[\"user\", \"mod\"]")
    private Set<String> roles;

    @ApiModelProperty(value = "Password for the account", required = true, example = "password123")
    @NotBlank
    @Size(min = 6, max = 40)
    private String password;

    public SignupRequest() {}

    public SignupRequest(String username, String email, String password) {
        this.username = username;
        this.email = email;
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Set<String> getRoles() {
        return this.roles;
    }

    public void setRoles(Set<String> roles) {
        this.roles = roles;
    }
}
