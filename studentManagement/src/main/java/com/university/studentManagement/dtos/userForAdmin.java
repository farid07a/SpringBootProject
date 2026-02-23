package com.university.studentManagement.dtos;

import com.university.studentManagement.model.Role;
import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;


@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@ToString
@Builder
public class userForAdmin {

    private int id;
    private String username;
    private String email;
    private String password;
    // Security Variables
    private Set<Role> roles = new HashSet<Role>();
//    private final Set<Role> roles = new HashSet<Role>();

    private boolean enable;
    private boolean accountNoExpired;

    private boolean accountNonLocked;
    private boolean credentialsNonExpired;

}
