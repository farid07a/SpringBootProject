package com.university.studentManagement.service;

import com.university.studentManagement.converter.userRequestForAdminConverter;
import com.university.studentManagement.converter.userResponseForAdminConverter;
import com.university.studentManagement.dtos.userForAdmin;
import com.university.studentManagement.repository.UserRepository;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class userService {
    private final UserRepository userRepository;
    public final userResponseForAdminConverter userResponseForAdmin_converter;
    public final userRequestForAdminConverter userRequestForAdmin_converter;

    public List<userForAdmin> getAllUsers(){
        return userRepository.findAll().stream().map(userResponseForAdmin_converter::convert).collect(Collectors.toList());
    }
}
