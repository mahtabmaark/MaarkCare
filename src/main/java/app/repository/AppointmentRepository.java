package app.repository;

import java.time.LocalDateTime;
import java.util.*;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class AppointmentRepository {
  private static final String SELECT = "select a.*, p.name patient, d.name doctor from appointments a join users p on p.id=a.patient_id join users d on d.id=a.doctor_id ";
  private final JdbcTemplate db;
  public AppointmentRepository(JdbcTemplate db) { this.db = db; }

  public List<Map<String, Object>> findAll() { return db.queryForList(SELECT + "order by a.slot desc"); }
  public List<Map<String, Object>> findByPatient(Object id) { return db.queryForList(SELECT + "where a.patient_id=? order by a.slot desc", id); }
  public List<Map<String, Object>> findByDoctor(Object id) { return db.queryForList(SELECT + "where a.doctor_id=? order by a.status, a.slot", id); }
  public boolean patientBusy(Object patientId, LocalDateTime slot) {
    return !db.queryForList("select id from appointments where patient_id=? and slot=? and status='BOOKED'", patientId, slot).isEmpty();
  }
  public void insert(Object patientId, int doctorId, LocalDateTime slot, String reason) {
    db.update("insert into appointments(patient_id,doctor_id,slot,reason) values(?,?,?,?)", patientId, doctorId, slot, reason);
  }
  public int cancel(int id, Object patientId) {
    return db.update("delete from appointments where id=? and patient_id=? and status='BOOKED' and slot>?", id, patientId, LocalDateTime.now());
  }
  public void cancelForDoctor(int doctorId) { db.update("update appointments set status='CANCELLED' where doctor_id=? and status='BOOKED'", doctorId); }
  public int saveReport(int id, Object doctorId, String report) {
    return db.update("update appointments set status='COMPLETED', report=? where id=? and doctor_id=? and status<>'CANCELLED'", report, id, doctorId);
  }
  public void saveFile(int id, String type, byte[] data) { db.update("update appointments set file_type=?, file_data=? where id=?", type, data, id); }
  public List<Map<String, Object>> findFile(int id, Object userId) {
    return db.queryForList("select a.file_type, a.file_data from appointments a join users u on u.id=? and u.active "
        + "where a.id=? and a.file_data is not null and (u.role='ADMIN' or a.patient_id=u.id or a.doctor_id=u.id)", userId, id);
  }
}
