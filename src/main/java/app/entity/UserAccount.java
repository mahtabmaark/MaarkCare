package app.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "users")
public class UserAccount {
  @Id private Integer id;
  private String name, email, phone, role;
  private boolean active;

  public String getName() { return name; }
  public String getEmail() { return email; }
  public String getPhone() { return phone; }
}