package app.service;

import app.repository.*;
import java.util.*;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserService {
  private final UserRepository users;
  private final AppointmentRepository appointments;
  private final BCryptPasswordEncoder bcrypt = new BCryptPasswordEncoder();
  public UserService(UserRepository users, AppointmentRepository appointments) { this.users = users; this.appointments = appointments; }

  public void add(String name, String email, String password, String role, String phone, String specialty) {
    if (name.isBlank() || email.isBlank() || password.length() < 8)
      throw new IllegalArgumentException("Enter a name, an email and a password of 8 or more characters.");
    users.insert(name.trim(), email.trim().toLowerCase(), bcrypt.encode(password), role, phone, specialty);
  }
  public Optional<Map<String, Object>> login(String email, String password) {
    return users.findByEmail(email.trim().toLowerCase()).stream()
        .filter(u -> bcrypt.matches(password, (String) u.get("password"))).findFirst();
  }
  public void changePassword(Object id, String current, String next) {
    if (!bcrypt.matches(current, (String) users.findById(id).get("password")))
      throw new IllegalArgumentException("Current password is incorrect.");
    if (next.length() < 8) throw new IllegalArgumentException("New password must be at least 8 characters.");
    users.updatePassword(id, bcrypt.encode(next));
  }
  public void setHours(Object id, int start, int end) {
    if (start < 0 || end > 24 || start >= end) throw new IllegalArgumentException("Enter valid working hours.");
    users.updateHours(id, start, end);
  }
  @Transactional public void removeDoctor(int id) {
    if (users.deactivateDoctor(id) > 0) appointments.cancelForDoctor(id);
  }
  public Map<String, Object> find(Object id) { return users.findById(id); }
  public List<Map<String, Object>> doctors() { return users.findByRole("DOCTOR"); }
  public List<Map<String, Object>> patients() { return users.findByRole("PATIENT"); }
}
