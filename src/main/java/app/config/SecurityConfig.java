package app.config;

import app.repository.UserRepository;
import org.springframework.context.annotation.*;
import org.springframework.security.authorization.*;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.access.intercept.RequestAuthorizationContext;

@Configuration
public class SecurityConfig {
  @Bean PasswordEncoder passwordEncoder() { return new BCryptPasswordEncoder(); }

  @Bean UserDetailsService userDetailsService(UserRepository users) {
    return email -> users.findByEmail(email.trim().toLowerCase()).stream().findFirst()
        .map(u -> User.withUsername((String) u.get("email"))
            .password((String) u.get("password"))
            .roles((String) u.get("role")).build())
        .orElseThrow(() -> new UsernameNotFoundException("User not found"));
  }

  @Bean SecurityFilterChain filterChain(HttpSecurity http, UserRepository users) throws Exception {
    http.authorizeHttpRequests(a -> a
            .requestMatchers("/login", "/signup", "/style.css", "/error").permitAll()
            .requestMatchers("/admin/**").access(activeRole(users, "ADMIN"))
            .requestMatchers("/doctor/**").access(activeRole(users, "DOCTOR"))
            .requestMatchers("/patient/**").access(activeRole(users, "PATIENT"))
            .anyRequest().authenticated())
        .formLogin(f -> f.loginPage("/login").usernameParameter("email")
            .successHandler((req, res, auth) -> {
              var u = users.findByEmail(auth.getName()).get(0);
              req.getSession().setAttribute("uid", u.get("id"));
              res.sendRedirect("/" + ((String) u.get("role")).toLowerCase());
            })
            .failureUrl("/login?error").permitAll())
        .logout(l -> l.logoutSuccessUrl("/login"));
    return http.build();
  }

  private AuthorizationManager<RequestAuthorizationContext> activeRole(UserRepository users, String role) {
    return (auth, context) -> {
      var session = context.getRequest().getSession(false);
      Object id = session == null ? null : session.getAttribute("uid");
      return new AuthorizationDecision(id != null && users.hasRole(id, role));
    };
  }
}