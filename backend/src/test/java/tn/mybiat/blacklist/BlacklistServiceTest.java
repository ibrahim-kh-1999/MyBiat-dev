package tn.mybiat.blacklist;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class BlacklistServiceTest {

  @Autowired BlacklistRepository repo;

  @Test
  void check() {
    BlacklistEntry e = new BlacklistEntry();
    e.setIdNumber("CIN123");
    repo.save(e);
    assertTrue(repo.findByIdNumber("CIN123").isPresent());
  }
}
