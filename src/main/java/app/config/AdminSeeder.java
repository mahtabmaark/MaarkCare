package app.config;

import app.repository.UserRepository;
import app.service.UserService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class AdminSeeder implements CommandLineRunner {
  private final UserRepository repo;
  private final UserService users;
  public AdminSeeder(UserRepository repo, UserService users) { this.repo = repo; this.users = users; }

  @Override public void run(String... args) {
    if (repo.countAdmins() == 0)
      users.add("Admin", "admin@hospital.local", System.getenv().getOrDefault("ADMIN_PASSWORD", "admin123"), "ADMIN", null, null);
  }
}
