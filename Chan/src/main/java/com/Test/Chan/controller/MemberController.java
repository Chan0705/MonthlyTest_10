package com.Test.Chan.controller;


import com.Test.Chan.DTO.MemberDTO;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("/members")
@Controller
public class MemberController {

    // 로그인
    @GetMapping("/signup")
    public String signUp(@ModelAttribute MemberDTO memberDTO){
        // 파라미터 값에 model 보내기
        return "members/signup"; //signup.html
    }

    @PostMapping("/signup")
    public String logIn(@Valid MemberDTO memberDTO, BindingResult bindingResult){

        
        // 에러 있으면 되돌림
        if(bindingResult.hasErrors()){
            return "members/signup"; //signup.html
        }
        return "home";
    }

}
