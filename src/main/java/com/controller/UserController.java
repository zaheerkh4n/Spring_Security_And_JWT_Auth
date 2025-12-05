package com.controller;

import com.model.Users;
import com.service.MyUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;


@RestController
@RequestMapping("user")
public class UserController {
    @Autowired
    private MyUserService userService;
    @PostMapping("register")
    public Users register(@RequestBody Users user){
return userService.registers(user);
    }
    @PostMapping("login")
    public String login(@RequestBody Users user){
        System.out.println(user);
       return  userService.verify(user);
    }
}
