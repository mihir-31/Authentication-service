package com.space.journalApp.controller;

import io.swagger.annotations.*;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Api(tags = "Role Testing", description = "Endpoints to test role-based access control")
@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/test")
public class TestController {
    
    @ApiOperation(value = "Public Access", notes = "Public endpoint accessible without authentication")
    @ApiResponses(value = {
            @ApiResponse(code = 200, message = "Public content accessible")
    })
    @GetMapping("/all")
    public String allAccess() {
        return "Public Content.";
    }

    @ApiOperation(value = "User Access", notes = "Endpoint accessible by USER, MODERATOR, and ADMIN roles")
    @ApiResponses(value = {
            @ApiResponse(code = 200, message = "User content accessible"),
            @ApiResponse(code = 401, message = "Unauthorized"),
            @ApiResponse(code = 403, message = "Access denied - Insufficient privileges")
    })
    @GetMapping("/user")
    @PreAuthorize("hasRole('USER') or hasRole('MODERATOR') or hasRole('ADMIN')")
    public String userAccess() {
        return "User Content.";
    }

    @ApiOperation(value = "Moderator Access", notes = "Endpoint accessible by MODERATOR and ADMIN roles only")
    @ApiResponses(value = {
            @ApiResponse(code = 200, message = "Moderator content accessible"),
            @ApiResponse(code = 401, message = "Unauthorized"),
            @ApiResponse(code = 403, message = "Access denied - Moderator role required")
    })
    @GetMapping("/mod")
    @PreAuthorize("hasRole('MODERATOR')")
    public String moderatorAccess() {
        return "Moderator Board.";
    }

    @ApiOperation(value = "Admin Access", notes = "Endpoint accessible by ADMIN role only")
    @ApiResponses(value = {
            @ApiResponse(code = 200, message = "Admin content accessible"),
            @ApiResponse(code = 401, message = "Unauthorized"),
            @ApiResponse(code = 403, message = "Access denied - Admin role required")
    })
    @GetMapping("/admin")
    @PreAuthorize("hasRole('ADMIN')")
    public String adminAccess() {
        return "Admin Board.";
    }
}
