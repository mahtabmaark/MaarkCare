package app.exception;

import jakarta.servlet.http.HttpServletRequest;
import java.time.format.DateTimeParseException;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.RequestContextUtils;

@ControllerAdvice
public class GlobalExceptionHandler {
  @ExceptionHandler({IllegalArgumentException.class, DuplicateKeyException.class, DateTimeParseException.class})
  public String handle(Exception e, HttpServletRequest req) {
    String msg = e instanceof DuplicateKeyException ? "That email or time slot is already taken."
        : e instanceof IllegalArgumentException ? e.getMessage() : "Enter a valid date and time.";
    RequestContextUtils.getOutputFlashMap(req).put("msg", msg);
    String path = req.getServletPath();
    for (String area : new String[] {"/patient", "/doctor", "/admin"})
      if (path.startsWith(area)) return "redirect:" + area;
    return "redirect:/login";
  }
  @ExceptionHandler(org.springframework.web.bind.MethodArgumentNotValidException.class)
  public String invalid(org.springframework.web.bind.MethodArgumentNotValidException e, HttpServletRequest req) {
    String msg = e.getBindingResult().getFieldErrors().get(0).getDefaultMessage();
    RequestContextUtils.getOutputFlashMap(req).put("msg", msg);
    return "redirect:" + (req.getServletPath().startsWith("/admin") ? "/admin" : "/login");
  }
}
