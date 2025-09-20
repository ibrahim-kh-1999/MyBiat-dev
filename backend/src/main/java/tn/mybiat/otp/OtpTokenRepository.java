package tn.mybiat.otp;

import org.springframework.data.jpa.repository.JpaRepository;

import java.time.Instant;
import java.util.Optional;

public interface OtpTokenRepository extends JpaRepository<OtpToken, Long> {
    Optional<OtpToken> findTopByRecipientAndPurposeOrderByCreatedAtDesc(String recipient, String purpose);
    long deleteByExpiresAtBefore(Instant instant);
}
