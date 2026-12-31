package app.controller;

import app.service.AppointmentService;
import jakarta.servlet.http.HttpSession;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
public class ReportController {
  private final AppointmentService appointments;
  public ReportController(AppointmentService appointments) { this.appointments = appointments; }

  @GetMapping("/report/{id}") ResponseEntity<byte[]> download(@PathVariable int id, HttpSession s) {
    var row = appointments.file(id, s.getAttribute("uid"));
    String type = (String) row.get("file_type");
    String ext = type.substring(type.indexOf('/') + 1);
    return ResponseEntity.ok().header("Content-Type", type)
        .header("Content-Disposition", "attachment; filename=report-" + id + "." + ext)
        .body((byte[]) row.get("file_data"));
  }
}
