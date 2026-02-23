package com.university.studentManagement.service;

import com.university.studentManagement.model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class StudentService {

    @Autowired
    private Student student;
    public String printDataToController(){
        return student.getStudentFromDB().toUpperCase()+" --- returned ";
    }

    public List<String> getListFromModelSendToController(){
        return student.getNames();

    }
    
    public List getListStudents(){

        return new ArrayList<>(student.getNames());
    }

}
