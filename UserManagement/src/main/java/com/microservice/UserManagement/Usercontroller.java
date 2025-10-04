package com.microservice.UserManagement;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
@RequestMapping("/usermanagement")
public class UserController {

    @GetMapping("/getproduct")
    public String getProduct(){
        return "We are inside";
    }
}

