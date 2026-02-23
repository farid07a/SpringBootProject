package com.university.studentManagement.util;

import com.university.studentManagement.dtos.userForAdmin;
import com.university.studentManagement.model.Role;
import com.university.studentManagement.model.User;

import java.util.Set;

public class UserUtilTest {
    public static final int id=1;
    public static final String USERNAME="username";
    public static final String PASSWORD="password";
    public static final String EMAIL ="email";
    public static final String ADMIN_ROLE="ADMIN";
    public static final String USER_ROLE="USER";

    public final Set<Role> roles(){return Set.of(adminRole(),userRole());};

    public static Role adminRole(){
        return new Role(1,ADMIN_ROLE);
    }
    public static Role userRole(){
        return new Role(2,USER_ROLE);
    }
    public static User user(){
        return User.builder().id(id).username(USERNAME).password(PASSWORD).email(EMAIL).enable(true).
                accountNoExpired(true).accountNonLocked(true).credentialsNonExpired(true).build();
    }

    public static userForAdmin user_for_admin(){

        return userForAdmin.builder().id(id).username(USERNAME).email(EMAIL).roles(null).build();

    }

}
