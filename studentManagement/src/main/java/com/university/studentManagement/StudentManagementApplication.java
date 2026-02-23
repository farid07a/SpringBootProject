package com.university.studentManagement;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
//import com.university.studentManagement.service
/*this annotation for detect Spring boot*/
//@SpringBootApplication(scanBasePackages = "com.university.studentManagement.service")
@SpringBootApplication
public class StudentManagementApplication {

	public static void main(String[] args) {
		SpringApplication.run(StudentManagementApplication.class, args);
		System.out.println("TEST Spring");
	}

}
