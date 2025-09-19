package tn.mybiat.blacklist;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface BlacklistRepository extends JpaRepository<BlacklistEntry, Long> {
  Optional<BlacklistEntry> findByIdNumber(String idNumber);

}
