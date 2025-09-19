package tn.mybiat.blacklist;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.StringTokenizer;
import java.util.Optional;

@Service
public class BlacklistService {
  private final BlacklistRepository repo;

  public BlacklistService(BlacklistRepository repo) {
    this.repo = repo;
  }

  public int importCsv(MultipartFile file) throws Exception {
    int count = 0;
    try (var reader = new InputStreamReader(file.getInputStream(), StandardCharsets.UTF_8);
         var parser = new CSVParser(reader, CSVFormat.DEFAULT
                 .withFirstRecordAsHeader()
                 .withIgnoreEmptyLines()
                 .withTrim())) {
      for (var r : parser) {
        String idNumber = r.get("id_number");
        String fullName = r.get("full_name");
        String reason = r.get("reason");
        if (idNumber == null || idNumber.isBlank()) continue;
        var e = repo.findByIdNumber(idNumber).orElseGet(BlacklistEntry::new);
        e.setIdNumber(idNumber);
        e.setFullName(fullName);
        e.setReason(reason);
        repo.save(e);
        count++;
      }
    }
    return count;
  }

  public boolean isBlacklisted(String cin) {
    return repo.findByIdNumber(cin).isPresent();
  }
}
