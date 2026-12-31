package app.service;

import app.repository.*;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.*;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

@Service
public class AppointmentService {
  private final AppointmentRepository appointments;
  private final UserRepository users;
  public AppointmentService(AppointmentRepository appointments, UserRepository users) { this.appointments = appointments; this.users = users; }

  public void book(Object patientId, int doctorId, String slot, String reason) {
    LocalDateTime t = LocalDateTime.parse(slot);
    if (t.isBefore(LocalDateTime.now()) || t.getMinute() % 30 != 0 || t.getSecond() != 0)
      throw new IllegalArgumentException("Choose a future time on the hour or half hour.");
    if (!users.hasRole(doctorId, "DOCTOR")) throw new IllegalArgumentException("That doctor is no longer available.");
    var d = users.findById(doctorId);
    if (t.getHour() < (Integer) d.get("start_hour") || t.getHour() >= (Integer) d.get("end_hour"))
      throw new IllegalArgumentException("The doctor is not available at that time.");
    if (appointments.patientBusy(patientId, t)) throw new IllegalArgumentException("You already have an appointment at that time.");
    appointments.insert(patientId, doctorId, t, reason);
  }
  public boolean cancel(int id, Object patientId) { return appointments.cancel(id, patientId) > 0; }

  @Transactional public void saveReport(int id, Object doctorId, String report, MultipartFile file) throws IOException {
    if (report.isBlank()) throw new IllegalArgumentException("Write a report first.");
    byte[] data = null;
    String type = null;
    if (file != null && !file.isEmpty()) {
      data = file.getBytes();
      String hex = HexFormat.of().formatHex(data, 0, Math.min(4, data.length));
      if (hex.equals("25504446")) type = "application/pdf";
      else if (hex.equals("89504e47")) type = "image/png";
      else if (hex.startsWith("ffd8ff")) type = "image/jpeg";
      else throw new IllegalArgumentException("Upload only a PDF, JPG or PNG file.");
    }
    if (appointments.saveReport(id, doctorId, report) == 0) throw new ResponseStatusException(HttpStatus.NOT_FOUND);
    if (data != null) appointments.saveFile(id, type, data);
  }
  public Map<String, Object> file(int id, Object userId) {
    return appointments.findFile(id, userId).stream().findFirst()
        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
  }
  public List<Map<String, Object>> all() { return appointments.findAll(); }
  public List<Map<String, Object>> forPatient(Object id) { return appointments.findByPatient(id); }
  public List<Map<String, Object>> forDoctor(Object id) { return appointments.findByDoctor(id); }
}
