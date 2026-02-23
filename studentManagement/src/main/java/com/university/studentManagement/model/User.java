package com.university.studentManagement.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id",nullable = false,unique = true) private int id;
    @NotBlank(message = "Username cannot black ")
    @Column(name = "username",nullable = false,unique = true) private String username;
    @NotBlank(message = "email cannot black name")
    @Column(name = "email",nullable = false,unique = true) private String email;
    @Column(name = "password",nullable = true) private String password;
    // Security Variables

    @ManyToMany
    @JoinTable(name = "user_roles",joinColumns = @JoinColumn(name = "user_id"),inverseJoinColumns = @JoinColumn(name = "role_id"))
    private final Set<Role> roles=new HashSet<Role>() ;

    @Column(name = "enable",columnDefinition = "BOOLEAN DEFAULT TRUE") private boolean enable;
    @Column(name = "account_no_expired",columnDefinition = "BOOLEAN DEFAULT TRUE") private boolean accountNoExpired;

    @Column(name = "account_non_locked",columnDefinition = "BOOLEAN DEFAULT TRUE") private boolean accountNonLocked;
    @Column(name = "credentials_non_expired",columnDefinition = "BOOLEAN DEFAULT TRUE") private boolean credentialsNonExpired;

}
