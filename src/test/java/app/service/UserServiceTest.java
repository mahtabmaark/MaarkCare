package app.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

import app.repository.*;
import java.util.Map;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {
  @Mock UserRepository users;
  @Mock AppointmentRepository appointments;
  @InjectMocks UserService service;

  @Test void rejectsShortPassword() {
    assertThrows(IllegalArgumentException.class,
        () -> service.add("Ali", "ali@test.com", "123", "PATIENT", "999", null));
    verifyNoInteractions(users);
  }

  @Test void savesEmailInLowerCase() {
    service.add("Ali", "ALI@Test.com", "secret123", "PATIENT", "999", null);
    verify(users).insert(eq("Ali"), eq("ali@test.com"), anyString(), eq("PATIENT"), eq("999"), isNull());
  }

  @Test void rejectsWrongCurrentPassword() {
    String hash = new BCryptPasswordEncoder().encode("oldpass12");
    when(users.findById(1)).thenReturn(Map.of("password", hash));
    assertThrows(IllegalArgumentException.class, () -> service.changePassword(1, "wrong", "newpass12"));
    verify(users, never()).updatePassword(any(), any());
  }

  @Test void removingDoctorCancelsAppointments() {
    when(users.deactivateDoctor(2)).thenReturn(1);
    service.removeDoctor(2);
    verify(appointments).cancelForDoctor(2);
  }
}