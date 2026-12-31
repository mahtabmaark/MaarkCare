package app.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

import app.repository.*;
import java.time.LocalDateTime;
import java.util.Map;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.mock.web.MockMultipartFile;

@ExtendWith(MockitoExtension.class)
class AppointmentServiceTest {
  @Mock AppointmentRepository appointments;
  @Mock UserRepository users;
  @InjectMocks AppointmentService service;

  private LocalDateTime tomorrow(int hour, int minute) {
    return LocalDateTime.now().plusDays(1).withHour(hour).withMinute(minute).withSecond(0).withNano(0);
  }

  private void doctorWorks9to5() {
    when(users.hasRole(2, "DOCTOR")).thenReturn(true);
    when(users.findById(2)).thenReturn(Map.of("start_hour", 9, "end_hour", 17));
  }

  private void assertRejected(LocalDateTime slot) {
    assertThrows(IllegalArgumentException.class, () -> service.book(1, 2, slot.toString(), "Fever"));
    verify(appointments, never()).insert(any(), anyInt(), any(), any());
  }

  @Test void booksValidSlot() {
    doctorWorks9to5();
    LocalDateTime slot = tomorrow(10, 0);
    service.book(1, 2, slot.toString(), "Fever");
    verify(appointments).insert(1, 2, slot, "Fever");
  }

  @Test void rejectsPastTime() {
    assertRejected(LocalDateTime.now().minusDays(1).withMinute(0).withSecond(0).withNano(0));
  }

  @Test void rejectsTimeNotOnHalfHour() {
    assertRejected(tomorrow(10, 15));
  }

  @Test void rejectsOutsideWorkingHours() {
    doctorWorks9to5();
    assertRejected(tomorrow(20, 0));
  }

  @Test void rejectsSecondBookingAtSameTime() {
    doctorWorks9to5();
    LocalDateTime slot = tomorrow(11, 0);
    when(appointments.patientBusy(1, slot)).thenReturn(true);
    assertRejected(slot);
  }

  @Test void rejectsEmptyReport() {
    assertThrows(IllegalArgumentException.class, () -> service.saveReport(5, 2, " ", null));
  }

  @Test void rejectsWrongFileType() {
    var file = new MockMultipartFile("file", "virus.pdf", "application/pdf", "hello".getBytes());
    assertThrows(IllegalArgumentException.class, () -> service.saveReport(5, 2, "OK", file));
  }
}