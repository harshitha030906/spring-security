package com.harshitha.springsecurity.springsecurity.utils;

import com.harshitha.springsecurity.springsecurity.entities.enums.Permission;
import com.harshitha.springsecurity.springsecurity.entities.enums.Role;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import static com.harshitha.springsecurity.springsecurity.entities.enums.Permission.*;
import static com.harshitha.springsecurity.springsecurity.entities.enums.Role.*;

public class PermissionMapping {

    public static final Map<Role, Set<Permission>> permissions = Map.of(
            USER, Set.of(USER_VIEW, POST_VIEW, USER_CREATE),
            CREATOR, Set.of(POST_CREATE, POST_UPDATE, USER_UPDATE),
            ADMIN, Set.of(POST_UPDATE, POST_DELETE,USER_DELETE)
    );

    public static Set<SimpleGrantedAuthority> getAuthoritiesForRole(Role role){
        return permissions.get(role).stream()
                .map(permission -> new SimpleGrantedAuthority(permission.name()))
                .collect(Collectors.toSet());
    }

}
