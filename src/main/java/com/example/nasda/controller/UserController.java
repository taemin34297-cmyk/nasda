package com.example.nasda.controller;

import com.example.nasda.domain.UserEntity;
import com.example.nasda.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequiredArgsConstructor
@RequestMapping("/user")
public class UserController {

    private final UserService userService;

    @GetMapping("/signup")
    public String signupForm() {
        return "user/signup";
    }

//    @PostMapping("/signup")
//    public String signup(UserEntity user) {
//        userService.join(user);
//        return "redirect:/user/login";
//    }

    @GetMapping("/login")
    public String loginForm() {
        return "user/login";
    }
}