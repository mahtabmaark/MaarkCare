package app.repository;

import java.util.*;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class FeedbackRepository {
  private final JdbcTemplate db;
  public FeedbackRepository(JdbcTemplate db) { this.db = db; }
  public void insert(Object patientId, String message) { db.update("insert into feedback(patient_id,message) values(?,?)", patientId, message); }
  public List<Map<String, Object>> findAll() {
    return db.queryForList("select f.*, u.name from feedback f join users u on u.id=f.patient_id order by f.created desc");
  }
}
