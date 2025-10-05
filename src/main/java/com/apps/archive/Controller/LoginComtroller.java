package com.apps.archive.Controller;

import com.apps.archive.Service.UserServiceimpl;
import com.apps.archive.model.Userapp;

import javax.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;


@Controller
public class LoginComtroller {
    @Autowired
    UserServiceimpl userService;
    @GetMapping("/")
    public  String index(){
        return "login";
    }
    @GetMapping("/Singin")
    public String login(){
        return "login";
    }
    @GetMapping("/register")
    public String register(){
         return "register";
    }

    
    @PostMapping("/register")
    public String createUser(@ModelAttribute Userapp user, HttpSession session, Model model){
       boolean f = userService.checkemail(user.getEmail());
      
       if(f){
                    session.setAttribute("alert" , "Email already exist");

           return "redirect:/register";
       }else {
           Userapp s = userService.createUser(user);
           if (s!=null){
               session.setAttribute("msg","Registre reussite");
           } 
       }
       return "redirect:/Singin";

    }

}
