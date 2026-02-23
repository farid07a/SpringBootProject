package com.university.studentManagement.controller;


import com.university.studentManagement.model.Staff;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Controller
@RequestMapping("/ReqMap")
public class StuffController {
    @GetMapping("/a")
    public String getaA(){
        System.out.println("aaaaaaaaaaaaaaa");
        return "a"; // return a.html view

    }
    @GetMapping("/a-str")
    public String getaAStr(Model model){
        System.out.println("aaaaaaaaaaaaaaa");
        Staff stuff_pb=new Staff("Developper","Software Engenieer",1500.45f);
//        //model.addA

        return "string - a"; // return a.html view
    }

    @GetMapping("/b")
    public void getB(){
        System.out.println("bbbbbbbbbbbbbb");
        //return "b"; // return a.html view

    }

    @GetMapping("/staffNames")
    public String getStaffName(){

        return "staffNames";
    }

    @GetMapping("/details")
    public String getStaffDetails(Model model){
        Staff stuff_pb=new Staff("developer","Software Engenieer",1500.45f);
        model.addAttribute("stf",stuff_pb);

        return "StaffDetails";
    }


    // use thymeleaf related between model parameter and views (return oneStaff in method)
    @GetMapping("/oneStaff")
    public String displayOneStaff(Model model){
        // ServiceStuff.getItem()
        Staff oneStuff=new Staff("javaDev","CompanySoft",100.100);
        model.addAttribute("KeyOneStaff",oneStuff);
        return "oneStaff";
    }

    /*
    * when make request to server "https://localhost/testGetM" ==> print testGetMethodResponse in browser
    * */
    @GetMapping("/testGetM")
    public String getItemName(){

    return "testGetMethodResponse"; // this return name file html testGetMethodResponse.html
    }
}
