package com.university.studentManagement.controller;


import com.university.studentManagement.dtos.userForAdmin;
import com.university.studentManagement.model.User;
import com.university.studentManagement.repository.UserRepository;
import com.university.studentManagement.service.userAdminService;
import com.university.studentManagement.service.userService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;


/**
 * In controller we need annotation Controller or RestController
 * But in Controller this use with mvc Project when I want to get View Html
 * and with Controller we must A
 * u
 **/

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import lombok.RequiredArgsConstructor;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

//@RestController
@Controller
//@RequestMapping("api/v1/users")
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {
    @Autowired
    private final UserRepository userRepository;
    @Autowired
    private final userAdminService userAdmin_service; // this called because has @service o component
    @Autowired
    private final userService user_service;

    List<User> listUsersData=new ArrayList<>();

    @GetMapping
    public List<userForAdmin> getUsers() {

        return userAdmin_service.getAllUsers();
//        return this.userRepository.findAll();
    }


    @GetMapping("/{id}")
    public User getUser(@PathVariable("id") int id) {
        return userRepository.findById(id)
                .orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND,"User Not found"));
    }
    @GetMapping("/ls-users")
    public String getAllUserInView(Model model){
        List<userForAdmin> lsUsers=userAdmin_service.getAllUsers();

        model.addAttribute("listUsers",lsUsers);
        return "Users";
    }

    @GetMapping("/send-to-form")
    public String ViewInform(Model model){
        User user=new User(2,"farid","fk@gmail.col","psw",true,true,
                true,true);
        model.addAttribute("key_user",user);
        return "formPage";
    }
    @GetMapping("/add-new-user")
    public String addNewUser(Model model){
        User user=new User();
        user.setUsername("Farid");
        user.setEmail("f@gmail.com");
        model.addAttribute("newUser",user);
        return "newUser";
    }

    @GetMapping("/add-new-user-data")
    public String addNewUserData(Model model,@RequestParam(required = false) String id){
        User user=null;
        if(id == null) System.out.println("ID  is Null");
        else System.out.println("ID > 0 :"+id);

        model.addAttribute("newUser", new User());
        return "newUserData";
    }


    @PostMapping("/insertUser")
    public String addUserInnerList(@Valid @ModelAttribute("newUser") User user, BindingResult result){
        System.out.println(result.hasErrors());
        if (result.hasErrors()){
            System.out.println();
            return "newUserData";

        }

        this.listUsersData.add(user);
        System.out.println("Success add User in list");
        return "redirect:/users/list-users-data";
    }

    @GetMapping("/list-users-data")
    public String listDataUsers(Model model){
        model.addAttribute("dataUsers",listUsersData);
        return "ListUsersData";

    }


    @GetMapping("/add-new-user-id")
    public String addNewUserByID(Model model,@RequestParam(required = false) int id){

        User user  = new User();
        user.setUsername("Farid");
        user.setEmail("fff@gmail.com");

         model.addAttribute("newUserById",user);
        return "newUserHiddenId";
    }

    @PostMapping("/dataSubmitFormHTML")
    public String dataSubmitForm(User user){
            if (user.getPassword() == null || user.getPassword().isEmpty())
                user.setPassword("123");
        userAdmin_service.saveNewUser(user);

        return "redirect:/users/ls-users";

    }



}

