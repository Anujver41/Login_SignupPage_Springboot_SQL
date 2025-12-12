package com.example.loginPage.controller;

import com.example.loginPage.model.User;
import com.example.loginPage.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class UserController {

    @Autowired
    private UserService userService;

    // ---------- LOGIN PAGE ----------
    @GetMapping("/login")
    public String loginPage() {
        return "login";   // login.html
    }

    @PostMapping("/login")
    public String loginUser(@RequestParam String email,
                            @RequestParam String password,
                            Model model) {

        User user = userService.findByMail(email);

        if (user == null) {
            model.addAttribute("message", "Email not registered! Please sign up first.");
            return "redirect:/signup";
        }

        if (!user.getPassword().equals(password)) {
            model.addAttribute("error", "Incorrect password!");
            return "login";
        }

        model.addAttribute("name", user.getName());
        return "welcome";   // welcome.html (create later)
    }


    // ---------- SIGNUP PAGE ----------
    @GetMapping("/signup")
    public String signupPage() {
        return "signup";   // signup.html
    }

    @PostMapping("/signup")
    public String signupUser(@RequestParam String name,
                             @RequestParam String email,
                             @RequestParam String password,
                             Model model) {

        if (userService.emailExists(email)) {
            model.addAttribute("error", "Email already exists!");
            return "signup";
        }

        User user = new User();
        user.setName(name);
        user.setEmail(email);
        user.setPassword(password);

        userService.addUser(user);

        return "redirect:/login";
    }
}
