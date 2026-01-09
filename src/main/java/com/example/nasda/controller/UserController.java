package com.example.nasda.controller;

import com.example.nasda.domain.UserEntity;
import com.example.nasda.dto.UserJoinDto;
import com.example.nasda.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
@RequestMapping("/user")
public class UserController {

    private final UserService userService;

//    // 닉네임 중복 확인용도 반드시 추가되어야 합니다!
//    @GetMapping("/check-nickname")
//    @ResponseBody
//    public boolean checkNickname(@RequestParam("nickname") String nickname) {
//        return userService.isNicknameAvailable(nickname);
//    }

    @GetMapping("/signup")
    public String signupForm() {
        return "user/signup";
    }

    @PostMapping("/signup")
    public String signup(UserJoinDto user) {
        userService.join(user);
        return "redirect:/user/login";
    }

    @GetMapping("/login")
    public String loginForm() {
        return "user/login";
    }
}