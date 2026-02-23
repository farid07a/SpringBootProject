package com.university.studentManagement.controller;


import com.university.studentManagement.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.PrintStream;
import java.util.Objects;

@RestController
@RequestMapping("/x")
@Component
public class StudentController
{
    @Autowired
    private StudentService student_service;//ben
    @GetMapping("/student")
    public void PrintControllerStudent(){
        System.out.println("Print My controller Student");

    }
    @GetMapping("/name_std")
    public String getNameStudentWithCap(){
        //return new StudentService().printDataToController("Farid Khebbache");
        //return this.student_service.printDataToController();
        return this.getNameIsExist("A");
    }

    @GetMapping("/find_name")
    public String getNameIsExist(String name){
        return student_service.getListFromModelSendToController().stream().filter(i-> Objects.equals(i, name)).findAny().orElse("No Name of this lIST");

    }

    @GetMapping("/get-students")
    public String showData(){
        StringBuilder stb=new StringBuilder();
        int i=0;
        while(i<student_service.getListStudents().size()){
            String ch=(String)student_service.getListStudents().get(i);
            stb.append(ch).append(" ");
            System.out.println(ch);
            i++;
        }

        PrintStream SoutPrintObj = System.out.printf("");
        SoutPrintObj.println(stb);

        return stb.toString();
    }
}
