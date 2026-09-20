package com.myportfolio.hospitalreservation.security;

import com.myportfolio.hospitalreservation.member.domain.Roles;
import lombok.Getter;
import lombok.Setter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.User;

import java.util.Collection;
@Getter
@Setter
public class CustomUser extends User {
    private String name;
    private String phone;
    private Roles role;
    private Long memberId;
    public CustomUser(String username, String password, Collection<? extends GrantedAuthority> authorities) {
        super(username, password, authorities);
    }
}
