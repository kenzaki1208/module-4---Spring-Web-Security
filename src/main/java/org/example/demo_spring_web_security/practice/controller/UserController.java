package org.example.demo_spring_web_security.practice.controller;

import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import java.security.Principal;

@Controller
@RequestMapping("/practice")
public class UserController {
    @GetMapping("/")
    public ModelAndView index() {
        return new ModelAndView("/practice/index");
    }

    @GetMapping("/user")
    public ModelAndView user(Principal principal) {
        System.out.println(principal.getName());
        return new ModelAndView("/practice/user");
    }

    @GetMapping("/admin")
    public ModelAndView admin() {
        SecurityContext context = SecurityContextHolder.getContext();
        System.out.println(context.getAuthentication().getAuthorities());
        return new ModelAndView("/practice/admin");
    }
}
