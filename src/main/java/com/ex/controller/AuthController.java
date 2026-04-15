package com.ex.controller;

import com.ex.dto.RegisterDto;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/auth")
public class AuthController {

    @GetMapping("/register")
    public String showForm(Model model) {
        model.addAttribute("user", new RegisterDto());
        return "register-form";
    }

    @PostMapping("/register")
    public String register(
            @Valid @ModelAttribute("user") RegisterDto dto,
            BindingResult result,
            Model model
    ) {
        if (result.hasErrors()) {
            return "register-form";
        }

        model.addAttribute("success", "Đăng ký thành công!");
        return "register-form";
    }
}
