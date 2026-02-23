package com.university.studentManagement.service;

import com.university.studentManagement.converter.userRequestForAdminConverter;
import com.university.studentManagement.converter.userResponseForAdminConverter;
import com.university.studentManagement.dtos.userForAdmin;
import com.university.studentManagement.model.User;
import com.university.studentManagement.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.stream.Collectors;
@Service
@RequiredArgsConstructor
public class userAdminService {

    private final UserRepository userRepository;
    public final userResponseForAdminConverter userResponseForAdmin_converter;
    public final userRequestForAdminConverter userRequestForAdmin_converter;

    public List<userForAdmin> getAllUsers(){
        return userRepository.findAll().stream().map(userResponseForAdmin_converter::convert).collect(Collectors.toList());
    }

    public userForAdmin getUserForAdmin(int id){
        User user=userRepository.findById(id).
                orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"User Not Found"));
        return userResponseForAdmin_converter.convert(user);
    }

    public void saveNewUser(User user){
        userRepository.save(user);

    }
}
