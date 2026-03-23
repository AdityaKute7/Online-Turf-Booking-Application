package com.Aditya.implementation.controller.implementation.model;//package com.codeWithRaman.implementation.model;
//import jakarta.annotation.Nullable;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.security.core.GrantedAuthority;
//import org.springframework.security.core.authority.SimpleGrantedAuthority;
//import org.springframework.security.core.userdetails.UserDetails;
//
//import java.util.Collection;
//import java.util.Collections;
//
//public class UserPrinciple implements UserDetails {
//
//    private User user;
//
//    public UserPrinciple(User user) {
//        this.user = user;
//    }
//
//    @Override
//    public Collection<? extends GrantedAuthority> getAuthorities() {
//        return Collections.singleton(new SimpleGrantedAuthority("User"));
//    }
//
//    @Override
//    public @Nullable String getPassword() {
//        return user.getUsername();
//    }
//
//    @Override
//    public String getUsername() {
//        return user.getPassword();
//    }
//}
