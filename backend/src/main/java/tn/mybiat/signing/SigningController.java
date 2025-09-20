package tn.mybiat.signing;


import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.nio.file.Path;
import java.util.Map;

@RestController
@RequestMapping("/api/signing")
@RequiredArgsConstructor
public class SigningController {
    private final DocuSignService service;

    @PostMapping("/envelope")
    public Map<String,String> start(@RequestParam String email, @RequestParam String name) throws Exception {
        Path pdf = Path.of("templates/ouverture_compte.pdf"); // TODO: générer selon ton dossier
        String signingUrl = service.createEnvelopeAndGetRecipientView(email, name, pdf);
        return Map.of("signingUrl", signingUrl);
    }

    // Webhook (statuts d'enveloppe)
    @PostMapping("/webhook")
    public ResponseEntity<Void> webhook(@RequestBody String payload) {
        // TODO: vérifier signature HMAC si activée, persister statut
        return ResponseEntity.ok().build();
    }
}

