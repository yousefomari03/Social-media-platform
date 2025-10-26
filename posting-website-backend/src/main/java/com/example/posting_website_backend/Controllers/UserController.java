package com.example.posting_website_backend.Controllers;


import com.example.posting_website_backend.DTOs.UserRequestDto;
import com.example.posting_website_backend.DTOs.UserResponseDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.posting_website_backend.service.UserService;

@RestController
@RequestMapping()
public class UserController {
    @Autowired
    private UserService userService;

    @GetMapping("/user/{id}")
    public UserResponseDto getUsersById(@PathVariable long id){
        return userService.getUsersById(id);

    }
    @PostMapping("/user")
    public void createUser(@RequestBody UserRequestDto dto){
        userService.creatUser(dto);
    }

}
