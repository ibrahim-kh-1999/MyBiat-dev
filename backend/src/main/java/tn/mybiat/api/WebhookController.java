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

  // DocuSign webhook
  @PostMapping("/docusign")
  public ResponseEntity<Void> docusignWebhook(@RequestBody Map<String,Object> payload){
    // TODO: vérifier X-DocuSign-Signature-1 si tu configures la validation
    // Parsing simple: status == completed -> application.setStatus("SIGNED")
    var status = String.valueOf(payload.getOrDefault("status", ""));
    if ("completed".equalsIgnoreCase(status)) {
      // ... charger application par référence (customField, etc.) et avancer l’état
    }
    return ResponseEntity.ok().build();
  }
}
