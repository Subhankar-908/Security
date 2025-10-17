package com.ceog.Security_jwt_P42.Repository;

import com.ceog.Security_jwt_P42.Entity.Roles;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RolesRepository extends JpaRepository<Roles,Long> {
    Optional<Roles> findByName(String name);
}
