package com.example.session11_multipart.controller;

import com.example.session11_multipart.model.User;
import com.example.session11_multipart.model.dto.UserLogin;
import com.example.session11_multipart.model.dto.UserRegisterDTO;
import com.example.session11_multipart.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

@Controller
@RequestMapping("/auth")
public class UserController {
    @Autowired
    private UserService userService;

    @GetMapping("/login")
    public String login(Model model) {
        model.addAttribute("userLogin", new UserLogin());
        return "auth/login";
    }

    @PostMapping("/login")
    public String handleLogin(HttpServletResponse response, @Valid @ModelAttribute UserLogin userLogin,
                              BindingResult bindingResult, Model model, RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("userLogin", userLogin);
            return "auth/login";
        }
        User user = userService.login(userLogin);
        if (user != null) {
            Cookie cookie = new Cookie("user", user.getUsername());
            cookie.setPath("/");
            cookie.setMaxAge(60 * 60 * 24);
            response.addCookie(cookie);
            model.addAttribute("user", user);
            return "redirect:/";
        } else {
            model.addAttribute("userLogin", userLogin);
            model.addAttribute("message", "Username or password is incorrect");
            return "auth/login";
        }
    }
    @GetMapping ("/register")
    public String register(Model model) {
        model.addAttribute("userRegisterDTO", new UserRegisterDTO());

        return "auth/register";
    }
    @PostMapping ("/register")
    public String registerUser ( @Valid @ModelAttribute UserRegisterDTO userRegisterDTO,
                                 BindingResult bindingResult, Model model, RedirectAttributes redirectAttributes) {
        if (userRegisterDTO.getAvatar() == null || userRegisterDTO.getAvatar().isEmpty()) {
            bindingResult.rejectValue("avatar", "error.avatar.empty", "avatar is empty");
        }
        if (bindingResult.hasErrors()) {
            model.addAttribute("userRegisterDTO", userRegisterDTO);
            return "auth/register";
        }
        User user = userService.register(userRegisterDTO);
        if (user != null) {
            redirectAttributes.addFlashAttribute("message", "User has been registered successfully");
            return "redirect:/auth/login";
        }else  {
            redirectAttributes.addFlashAttribute("message", "Username or password is incorrect");
            return "redirect:/auth/register";
        }
    }
    @GetMapping("/logout")
    public String logout(HttpServletResponse response) {
        Cookie cookie = new Cookie("user", null);
        cookie.setMaxAge(0);
        cookie.setPath("/");
        response.addCookie(cookie);
        return "redirect:/auth/login";


    }
}
