package com.ceog.Security_jwt_P42.Repository;

import com.ceog.Security_jwt_P42.Entity.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<AppUser,String> {
    Optional<AppUser> findByUsername(String username);
    Optional<AppUser> findByUsernameAndRoles_name(String username,String roles);
}
