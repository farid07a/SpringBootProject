package com.university.studentManagement.converter;

import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.type.TypeFactory;
import com.fasterxml.jackson.databind.util.Converter;
import com.university.studentManagement.dtos.userForAdmin;
import com.university.studentManagement.model.User;
import org.springframework.stereotype.Component;

@Component
public class userResponseForAdminConverter implements Converter<User, userForAdmin> {
    @Override
    public userForAdmin convert(User user) {
        return userForAdmin.builder().id(user.getId()).
                username(user.getUsername()).
                email(user.getEmail()).enable(user.isEnable()).
                accountNoExpired(user.isAccountNoExpired()).
                accountNonLocked(user.isAccountNonLocked()).
                credentialsNonExpired(user.isCredentialsNonExpired()).
                roles(user.getRoles()).
                build();
    }

    @Override
    public JavaType getInputType(TypeFactory typeFactory) {
        return null;
    }

    @Override
    public JavaType getOutputType(TypeFactory typeFactory) {
        return null;
    }
}
