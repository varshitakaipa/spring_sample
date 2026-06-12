package com.training.spring_sample.controller;

import com.training.spring_sample.controller.vo.UserEntity;
import com.training.spring_sample.service.UserService;
import com.training.spring_sample.controller.vo.UserVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("user")
public class UserController {

    @Autowired
    UserService userService;

    @GetMapping()
    public String testPing(){
        return "User Controller is Working.";
    }

    @RequestMapping(value = "add", method = RequestMethod.POST)
    public UserVO addUser (@RequestBody UserVO userVO){
        return userService.addUser(userVO);
    }

    @GetMapping("all")
    public List<UserEntity> getAllUsers(){
        return userService.getAllUsers();
    }

    @GetMapping("{id}")
    public UserEntity getUserById(@PathVariable int id){
        return userService.getUserById(id);
    }


}
