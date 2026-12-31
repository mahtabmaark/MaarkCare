package app.service;

import app.repository.FeedbackRepository;
import java.util.*;
import org.springframework.stereotype.Service;

@Service
public class FeedbackService {
  private final FeedbackRepository feedback;
  public FeedbackService(FeedbackRepository feedback) { this.feedback = feedback; }
  public void send(Object patientId, String message) { feedback.insert(patientId, message); }
  public List<Map<String, Object>> all() { return feedback.findAll(); }
}
