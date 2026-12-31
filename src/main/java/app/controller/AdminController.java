package app.controller;

import app.dto.DoctorForm;
import app.repository.PatientSearchRepository;
import app.service.*;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin")
public class AdminController {
  private final UserService users;
  private final AppointmentService appointments;
  private final FeedbackService feedback;
  private final PatientSearchRepository patientSearch;

  public AdminController(UserService users, AppointmentService appointments,
      FeedbackService feedback, PatientSearchRepository patientSearch) {
    this.users = users;
    this.appointments = appointments;
    this.feedback = feedback;
    this.patientSearch = patientSearch;
  }

  @GetMapping String dashboard(@RequestParam(defaultValue = "") String q,
      @RequestParam(defaultValue = "0") int page, HttpSession s, Model m) {
    var result = patientSearch.search(q.trim(), PageRequest.of(Math.max(page, 0), 5, Sort.by("name")));
    m.addAttribute("q", q);
    m.addAttribute("patientPage", result);
    m.addAttribute("patients", result.getContent());
    m.addAttribute("patientCount", patientSearch.countByRoleAndActiveTrue("PATIENT"));
    m.addAttribute("me", users.find(s.getAttribute("uid")));
    m.addAttribute("doctors", users.doctors());
    m.addAttribute("appts", appointments.all());
    m.addAttribute("feedback", feedback.all());
    return "admin";
  }

  @PostMapping("/doctors") String add(@Valid DoctorForm f, RedirectAttributes ra) {
    users.add(f.name(), f.email(), f.password(), "DOCTOR", null, f.specialty());
    return done(ra, "Doctor added.");
  }

  @PostMapping("/remove") String remove(int id, RedirectAttributes ra) {
    users.removeDoctor(id);
    return done(ra, "Doctor removed. Their open appointments were cancelled.");
  }

  @PostMapping("/password") String password(String current, String next, HttpSession s, RedirectAttributes ra) {
    users.changePassword(s.getAttribute("uid"), current, next);
    return done(ra, "Password changed.");
  }

  private String done(RedirectAttributes ra, String msg) {
    ra.addFlashAttribute("msg", msg);
    return "redirect:/admin";
  }
}