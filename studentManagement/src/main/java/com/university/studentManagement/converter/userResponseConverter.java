package com.university.studentManagement.converter;

import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.type.TypeFactory;
import com.fasterxml.jackson.databind.util.Converter;
import com.university.studentManagement.dtos.userRequest;
import com.university.studentManagement.model.User;

public class userResponseConverter implements Converter<userRequest, User> {
    @Override
    public User convert(userRequest userRequest) {
        return User.builder().username(userRequest.getUsername()).
                password(userRequest.getPassword()).email(userRequest.getEmail()).build();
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
