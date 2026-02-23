package com.university.studentManagement.model;

import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class Student
{
    java.util.List<String> list_Student=new ArrayList<>();

    public Student(){
        list_Student.add("A");
        list_Student.add("B");
        list_Student.add("C");
    }
    public String getStudentFromDB(){

        return list_Student.get(0);
    }
    public List<String> getNames(){
        System.out.println(this.list_Student);
        return list_Student;
    }

}
