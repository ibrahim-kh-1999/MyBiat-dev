package tn.mybiat.api;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import tn.mybiat.blacklist.BlacklistService;
import tn.mybiat.notify.EmailService;
import tn.mybiat.notify.NotificationService;
import tn.mybiat.notify.SmsService;
import tn.mybiat.onboarding.AccountApplication;
import tn.mybiat.onboarding.AccountApplicationRepository;
import tn.mybiat.security.ClamAVService;
import tn.mybiat.storage.StorageService;

import java.io.ByteArrayInputStream;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/onboarding")
public class OnboardingController {

  private final AccountApplicationRepository repo;
  private final StorageService storage;
  private final ClamAVService clam;
  private final BlacklistService blacklist;
  private final EmailService email;
  private final SmsService sms;

  public OnboardingController(AccountApplicationRepository repo, StorageService storage, ClamAVService clam, BlacklistService blacklist, EmailService email, SmsService sms) {
    this.repo = repo; this.storage = storage; this.clam = clam; this.blacklist = blacklist; this.email = email; this.sms = sms;
  }

  @PostMapping("/apply")
  public ResponseEntity<?> apply(@RequestBody AccountApplication app) throws Exception{
    if (app.getId_number() != null && blacklist.isBlacklisted(app.getId_number())) {
      return ResponseEntity.badRequest().body(Map.of("error", "BLACKLISTED", "message", "Ce numéro figure dans la blacklist."));
    }
    app.setStatus("SUBMITTED");
    var saved = repo.save(app);
    email.send(app.getEmail(), "MyBiat - Demande reçue", "Votre demande #" + saved.getId() + " a été reçue.");
    sms.send(app.getPhone(), "MyBiat: Demande " + saved.getId() + " reçue.");
    return ResponseEntity.ok(saved);
  }

  @PostMapping("/documents")
  public ResponseEntity<?> upload(@RequestParam("type") String type, @RequestParam("file") MultipartFile file) throws Exception {
    byte[] data = file.getBytes();
    if (!clam.isClean(new ByteArrayInputStream(data))) {
      return ResponseEntity.badRequest().body(Map.of("error", "VIRUS_DETECTED"));
    }

    String key = "docs/" + UUID.randomUUID() + "-" + file.getOriginalFilename();
    storage.put(key, file);
    return ResponseEntity.ok(Map.of("objectKey", key));
  }
}
