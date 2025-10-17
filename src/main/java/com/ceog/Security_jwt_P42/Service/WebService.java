package com.ceog.Security_jwt_P42.Service;

import com.ceog.Security_jwt_P42.Dto.UserRequestDto;
import com.ceog.Security_jwt_P42.Entity.AppUser;
import com.ceog.Security_jwt_P42.Entity.Roles;
import com.ceog.Security_jwt_P42.Repository.RolesRepository;
import com.ceog.Security_jwt_P42.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class WebService {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private RolesRepository rolesRepository;
    @Autowired
    private PasswordEncoder encoder;

    public void addUser(List<UserRequestDto> userRequestDto){
        AppUser user=new AppUser();
        for(UserRequestDto req:userRequestDto){
            user.setUsername(req.getUsername());
            user.setPassword(encoder.encode(req.getPassword()));
            user.setEmail(req.getEmail());
            user.setEnabled(true);

            Set<Roles> rolesSet=new HashSet<>();
            for(String role: req.getRoles()){
                Roles roles=rolesRepository.findByName(role)
                        .orElseGet(()->{
                            Roles roles1=new Roles();
                            roles1.setName(role);

                            return rolesRepository.save(roles1);
                        });
                rolesSet.add(roles);
            }
            user.setRoles(rolesSet);
            userRepository.save(user);
        }
    }

    public void deleteUser(String username, String roles){
        AppUser user=userRepository.findByUsernameAndRoles_name(username,roles)
                .orElseThrow(()-> new UsernameNotFoundException("User Not found with username "+username));
        userRepository.delete(user);
//
//        user.getRoles().removeIf(roles -> roles.getName().equalsIgnoreCase(RoleName));
//        if(user.getRoles().isEmpty()){
//            user.getRoles().clear();
//            userRepository.delete(user);
//        }
//        else{
//            userRepository.save(user);
//        }
    }

    public boolean verifyUser(String username,String password){
        AppUser user=userRepository.findByUsername(username)
                .orElseThrow(()-> new UsernameNotFoundException("User not found"));

        if(encoder.matches(password,user.getPassword())){
            return true;
        }else{
            return false;
        }
    }
}
