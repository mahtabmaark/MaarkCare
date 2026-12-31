package app.repository;

import java.util.*;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class UserRepository {
  private final JdbcTemplate db;
  public UserRepository(JdbcTemplate db) { this.db = db; }

  public int countAdmins() { return db.queryForObject("select count(*) from users where role='ADMIN'", Integer.class); }
  public boolean hasRole(Object id, String role) {
    return !db.queryForList("select id from users where id=? and role=? and active", id, role).isEmpty();
  }
  public Map<String, Object> findById(Object id) { return db.queryForMap("select * from users where id=?", id); }
  public List<Map<String, Object>> findByEmail(String email) { return db.queryForList("select * from users where email=? and active", email); }
  public List<Map<String, Object>> findByRole(String role) { return db.queryForList("select * from users where role=? and active order by name", role); }
  public void insert(String name, String email, String hash, String role, String phone, String specialty) {
    db.update("insert into users(name,email,password,role,phone,specialty) values(?,?,?,?,?,?)", name, email, hash, role, phone, specialty);
  }
  public void updatePassword(Object id, String hash) { db.update("update users set password=? where id=?", hash, id); }
  public void updateHours(Object id, int start, int end) { db.update("update users set start_hour=?, end_hour=? where id=?", start, end, id); }
  public int deactivateDoctor(int id) { return db.update("update users set active=false where id=? and role='DOCTOR'", id); }
}
