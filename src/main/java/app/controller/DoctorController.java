package app.controller;

import app.service.*;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/doctor")
public class DoctorController {
  private final UserService users;
  private final AppointmentService appointments;
  public DoctorController(UserService u, AppointmentService a) { users = u; appointments = a; }

  @GetMapping String dashboard(HttpSession s, Model m) {
    m.addAttribute("me", users.find(s.getAttribute("uid")));
    m.addAttribute("appts", appointments.forDoctor(s.getAttribute("uid")));
    return "doctor";
  }
  @PostMapping("/attend") String attend(int id, String report, @RequestParam(required = false) MultipartFile file,
      HttpSession s, RedirectAttributes ra) throws IOException {
    appointments.saveReport(id, s.getAttribute("uid"), report, file);
    ra.addFlashAttribute("msg", "Report saved.");
    return "redirect:/doctor";
  }
  @PostMapping("/hours") String hours(int start, int end, HttpSession s, RedirectAttributes ra) {
    users.setHours(s.getAttribute("uid"), start, end);
    ra.addFlashAttribute("msg", "Working hours saved.");
    return "redirect:/doctor";
  }
}
