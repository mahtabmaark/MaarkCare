package app.controller;

import app.service.*;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/patient")
public class PatientController {
  private final UserService users;
  private final AppointmentService appointments;
  private final FeedbackService feedback;
  public PatientController(UserService u, AppointmentService a, FeedbackService f) { users = u; appointments = a; feedback = f; }

  @GetMapping String dashboard(HttpSession s, Model m) {
    m.addAttribute("me", users.find(s.getAttribute("uid")));
    m.addAttribute("doctors", users.doctors());
    m.addAttribute("appts", appointments.forPatient(s.getAttribute("uid")));
    return "patient";
  }
  @PostMapping("/book") String book(int doctorId, String slot, String reason, HttpSession s, RedirectAttributes ra) {
    appointments.book(s.getAttribute("uid"), doctorId, slot, reason);
    return done(ra, "Appointment booked.");
  }
  @PostMapping("/cancel") String cancel(int id, HttpSession s, RedirectAttributes ra) {
    boolean ok = appointments.cancel(id, s.getAttribute("uid"));
    return done(ra, ok ? "Appointment cancelled." : "This appointment cannot be cancelled.");
  }
  @PostMapping("/feedback") String send(String message, HttpSession s, RedirectAttributes ra) {
    feedback.send(s.getAttribute("uid"), message);
    return done(ra, "Feedback sent.");
  }
  private String done(RedirectAttributes ra, String msg) { ra.addFlashAttribute("msg", msg); return "redirect:/patient"; }
}
