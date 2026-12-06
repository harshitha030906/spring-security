package com.harshitha.springsecurity.springsecurity.dto;

import com.harshitha.springsecurity.springsecurity.entities.enums.Permission;
import com.harshitha.springsecurity.springsecurity.entities.enums.Role;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.Set;

@Data
@Getter
@Setter
public class SignUpDTO {
    private String email;
    private String name;
    private String password;
    private Set<Role> roles;
    private Set<Permission> permissions;
}
