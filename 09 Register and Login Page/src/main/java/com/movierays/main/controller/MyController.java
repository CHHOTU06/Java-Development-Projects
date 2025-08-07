package com.movierays.main.controller;

import com.movierays.main.entity.User;
import com.movierays.main.services.UserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

/**********************************************************************************************
 Developer Name:-CHHOTU KUMAR
 Developer contact:-chhotu36118@gmail.com
 Created on:-15-07-2025 at 11:35 Tuesday
 Project Name:-09 Register and Login Page
 **********************************************************************************************/
@Controller
public class MyController {
    @Autowired
    private UserService userService;
    @GetMapping("/regPage")
    public String openRegPage(Model model){
        model.addAttribute("user",new User());
        return "register";
    }
    @PostMapping("/regForm")
    public String submitRegForm(@ModelAttribute("user") User user, Model model){
        boolean status=userService.registerUser(user);
        if(status){
            model.addAttribute("successMsg","User registered successfully");
        }
        else {
            model.addAttribute("errorMsg","User not registered");
        }
        return "register";
    }
    @GetMapping("/loginPage")
    public String openLoginPage(Model model){
        model.addAttribute("user",new User());
        return "login";
    }
    @PostMapping("/loginForm")
    public String submitLoginPage(@ModelAttribute("user") User user,Model model){
        User validUser=userService.loginUser(user.getEmail(),user.getPassword());
        if(validUser !=null){
            model.addAttribute("modelName",validUser.getName());
            return "profile";
        }
        else{
            model.addAttribute("errorMsg","User email or password did not match!");
            return "login";
        }
    }
    @GetMapping("/logout")
    public String openLogout(HttpServletRequest request){
        HttpSession session=request.getSession(false    );
        if(session !=null){
            session.invalidate();
        }
        return "login";
    }
}
