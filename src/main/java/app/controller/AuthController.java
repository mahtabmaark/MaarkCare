package app.controller;

import app.dto.SignupForm;
import app.service.UserService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class AuthController {
  private final UserService users;
  public AuthController(UserService users) { this.users = users; }

  @GetMapping("/") String home() { return "redirect:/login"; }
  @GetMapping("/login") String page() { return "auth"; }

  @PostMapping("/signup") String signup(@Valid SignupForm f, RedirectAttributes ra) {
    users.add(f.name(), f.email(), f.password(), "PATIENT", f.phone(), null);
    ra.addFlashAttribute("msg", "Account created. Log in to continue.");
    return "redirect:/login";
  }
}