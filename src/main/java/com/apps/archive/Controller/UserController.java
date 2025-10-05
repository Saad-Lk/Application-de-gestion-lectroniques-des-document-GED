package com.apps.archive.Controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import com.apps.archive.Service.documentService;


@Controller
@RequestMapping("/archive")
public class UserController {
@Autowired
  documentService documentService;
@GetMapping("/")
    public String home(){
        return "archive/home.html";
    }
  
}
