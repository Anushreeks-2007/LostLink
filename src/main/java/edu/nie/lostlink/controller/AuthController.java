package edu.nie.lostlink.controller;

import edu.nie.lostlink.model.UserAccount;
import edu.nie.lostlink.repository.UserRepository;
import jakarta.validation.Valid;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
public class AuthController {
    private final UserRepository users; private final PasswordEncoder encoder;
    public AuthController(UserRepository users, PasswordEncoder encoder){this.users=users;this.encoder=encoder;}
    @GetMapping("/login") public String login(){return "login";}
    @GetMapping("/register") public String register(Model model){model.addAttribute("account",new UserAccount());return "register";}
    @PostMapping("/register") public String create(@Valid @ModelAttribute("account") UserAccount account, BindingResult result, Model model){
        if(users.existsByEmail(account.getEmail())) result.rejectValue("email","duplicate","An account with this email already exists.");
        if(account.getPassword()==null || account.getPassword().length()<8) result.rejectValue("password","short","Use at least 8 characters.");
        if(result.hasErrors()) return "register";
        account.setRole("USER"); account.setPassword(encoder.encode(account.getPassword())); users.save(account);
        return "redirect:/login?registered";
    }
}
