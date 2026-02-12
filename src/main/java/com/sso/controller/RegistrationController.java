//package com.sso.controller;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestParam;
//import org.springframework.web.bind.annotation.RestController;
//
//import com.sso.entity.UserEntity;
//import com.sso.repository.UserRepository;
//
//@RestController
//public class RegistrationController {
//
//    @Autowired
//    private UserRepository userRepository;
//
//    @PostMapping("/register")
//    public String register(@RequestParam String username, @RequestParam String password) {
//        UserEntity user = new UserEntity();
//        user.setUsername(username);
//        user.setPassword(password);
//        userRepository.save(user);
//        return "redirect:/login?registered";
//    }
//}