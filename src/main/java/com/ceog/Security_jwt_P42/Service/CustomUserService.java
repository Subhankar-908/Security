package com.ceog.Security_jwt_P42.Service;

import com.ceog.Security_jwt_P42.Entity.AppUser;
import com.ceog.Security_jwt_P42.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
@Configuration
public class CustomUserService implements UserDetailsService {

    @Autowired
    private UserRepository userRepository;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        AppUser user=userRepository.findByUsername(username)
                .orElseThrow(()->new UsernameNotFoundException("user not found ,username "+username));

        return new org.springframework.security.core.userdetails.User(user.getUsername(),user.getPassword(),user.isEnabled(),
                true,true,true,
                user.getRoles().stream().map(roles-> new SimpleGrantedAuthority("ROLE_"+roles.getName())).toList());
    }
}
