package com.ceog.Security_jwt_P42.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.HashSet;
import java.util.Set;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name="Users")
public class AppUser {
    @Id
    private String username;
    private String password;
    private String email;
    private boolean enabled;
    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name="user_roles",
            joinColumns = @JoinColumn(name="user"),
            inverseJoinColumns = @JoinColumn(name="roles_id")
    )
    private Set<Roles> roles=new HashSet<>();
}
