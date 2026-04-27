package com.tugas6.tugas6.controller;

import com.tugas6.tugas6.model.User;
import com.tugas6.tugas6.repository.UserRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class UserController {

    @Autowired
    private UserRepository userRepository;

    // LOGIN
    @GetMapping("/")
    public String loginPage() {
        return "login";
    }

    @PostMapping("/login")
    public String doLogin(@RequestParam String username,
                          @RequestParam String password,
                          HttpSession session,
                          Model model) {

        if (username.equals("admin") && password.equals("20230140067")) {
            session.setAttribute("loggedIn", true);
            return "redirect:/home";
        } else {
            model.addAttribute("error", "Username atau password salah!");
            return "login";
        }
    }

    // HOME (AMBIL DARI DATABASE)
    @GetMapping("/home")
    public String homePage(HttpSession session, Model model) {

        if (session.getAttribute("loggedIn") == null) {
            return "redirect:/";
        }

        model.addAttribute("userList", userRepository.findAll());
        return "home";
    }

    // FORM PAGE
    @GetMapping("/form")
    public String formPage(HttpSession session) {

        if (session.getAttribute("loggedIn") == null) {
            return "redirect:/";
        }

        return "form";
    }

    // SIMPAN KE DATABASE
    @PostMapping("/form")
    public String submitForm(@ModelAttribute User user,
                             HttpSession session) {

        if (session.getAttribute("loggedIn") == null) {
            return "redirect:/";
        }

        userRepository.save(user);
        return "redirect:/home";
    }

    // LOGOUT
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }
}