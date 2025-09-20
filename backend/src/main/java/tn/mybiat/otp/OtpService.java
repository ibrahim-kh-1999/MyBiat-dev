package tn.mybiat.otp;

import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCrypt;
import org.springframework.stereotype.Service;
import tn.mybiat.notify.NotificationEvent;
import tn.mybiat.notify.NotificationPublisher;

import java.security.SecureRandom;
import java.time.Duration;
import java.time.Instant;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class OtpService {

    private final OtpTokenRepository repo;
    private final NotificationPublisher publisher;
    private final SecureRandom random = new SecureRandom();

    private String genCode() {
        int n = 100000 + random.nextInt(900000);
        return String.valueOf(n);
    }

    public int requestOtp(String recipientPhone, String recipientEmail, String purpose, String correlationId, Duration ttl) {
        String code = genCode();
        String hash = BCrypt.hashpw(code, BCrypt.gensalt(10));
        Instant expires = Instant.now().plus(ttl==null?Duration.ofMinutes(5):ttl);

        // SMS
        if (recipientPhone != null && !recipientPhone.isBlank()) {
            OtpToken t = new OtpToken();
            t.setRecipient(recipientPhone); t.setChannel("SMS");
            t.setPurpose(purpose); t.setCodeHash(hash);
            t.setExpiresAt(expires); t.setCorrelationId(correlationId);
            repo.save(t);

            String smsBody = "MyBiat - Votre code OTP est: " + code + " (valide 5 min).";
            publisher.publish(NotificationEvent.of(
                    "OTP","SMS",recipientPhone,null,smsBody,correlationId,
                    Map.of("purpose",purpose)
            ));
        }
        // EMAIL
        if (recipientEmail != null && !recipientEmail.isBlank()) {
            OtpToken t = new OtpToken();
            t.setRecipient(recipientEmail); t.setChannel("EMAIL");
            t.setPurpose(purpose); t.setCodeHash(hash);
            t.setExpiresAt(expires); t.setCorrelationId(correlationId);
            repo.save(t);

            String html = """
              <p>Bonjour,</p>
              <p>Votre code de vérification <b>MyBiat</b> est : <b>%s</b>. Il expire dans 5 minutes.</p>
              """.formatted(code);
            publisher.publish(NotificationEvent.of(
                    "OTP","EMAIL",recipientEmail,"Votre code OTP",html,correlationId,
                    Map.of("purpose",purpose)
            ));
        }
        return 6;
    }

    public boolean verify(String recipient, String purpose, String code) {
        var opt = repo.findTopByRecipientAndPurposeOrderByCreatedAtDesc(recipient, purpose);
        if (opt.isEmpty()) return false;
        var token = opt.get();
        if (token.getExpiresAt().isBefore(Instant.now())) return false;
        if (token.getAttempts() >= 5) return false;
        token.setAttempts(token.getAttempts()+1);
        repo.save(token);
        return BCrypt.checkpw(code, token.getCodeHash());
    }

    public long cleanupExpired() {
        return repo.deleteByExpiresAtBefore(Instant.now());
    }
}
