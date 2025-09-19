package tn.mybiat.api;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.mybiat.onboarding.AccountApplicationRepository;

import java.util.Map;

@RestController
@RequestMapping("/api/webhook")
public class WebhookController {
  private final AccountApplicationRepository repo;

  public WebhookController(AccountApplicationRepository repo) { this.repo = repo; }

  // Stub DocuSign webhook
  @PostMapping("/docusign")
  public ResponseEntity<?> docusign(@RequestBody Map<String,Object> body) {
    // expect {applicationId: 123, status: "signed"}
    Long id = Long.valueOf(body.get("applicationId").toString());
    var app = repo.findById(id).orElse(null);
    if (app != null && "signed".equalsIgnoreCase(String.valueOf(body.get("status")))) {
      app.setStatus("SIGNED");
      repo.save(app);
    }
    return ResponseEntity.ok(Map.of("ok", true));
  }
}
