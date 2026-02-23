package com.university.studentManagement.converter;

import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.type.TypeFactory;
import com.fasterxml.jackson.databind.util.Converter;
import com.university.studentManagement.dtos.userResponse;
import com.university.studentManagement.model.User;
import org.springframework.stereotype.Component;

@Component
public class userRequestConverter implements Converter<User, userResponse> {

    @Override
    public userResponse convert(User user) {
        return userResponse.builder().id(user.getId())
                .username(user.getUsername()).
                email(user.getEmail()).
                enable(user.isEnable()).
                accountNoExpired(user.isAccountNoExpired()).
                accountNonLocked(user.isAccountNonLocked()).
                credentialsNonExpired(user.isCredentialsNonExpired()).build();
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
