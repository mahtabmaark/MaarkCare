package app.repository;

import app.entity.UserAccount;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.repository.*;

public interface PatientSearchRepository extends JpaRepository<UserAccount, Integer> {
  @Query("select u from UserAccount u where u.role = 'PATIENT' and u.active = true and (lower(u.name) like lower(concat('%', ?1, '%')) or lower(u.email) like lower(concat('%', ?1, '%')))")
  Page<UserAccount> search(String q, Pageable pageable);

  long countByRoleAndActiveTrue(String role);
}