package com.space.journalApp.entity;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import javax.persistence.*;

@ApiModel(description = "Role entity model for user permissions")
@Entity
@Table(name = "roles")
public class Role {
    
    @ApiModelProperty(value = "Unique identifier for the role", example = "1")
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ApiModelProperty(value = "Role name/type", required = true, example = "ROLE_ADMIN")
    @Enumerated(EnumType.STRING)
    @Column(length = 20)
    private ERole name;

    @ApiModel(description = "Available role types")
    public enum ERole {
        @ApiModelProperty(value = "Basic user role")
        ROLE_USER,
        @ApiModelProperty(value = "Moderator role with enhanced permissions")
        ROLE_MODERATOR,
        @ApiModelProperty(value = "Administrator role with full access")
        ROLE_ADMIN
    }

    public Role() {}

    public Role(ERole name) {
        this.name = name;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public ERole getName() {
        return name;
    }

    public void setName(ERole name) {
        this.name = name;
    }
}
