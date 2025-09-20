package tn.mybiat.otp;

import jakarta.persistence.*;
import java.time.Instant;

@Entity @Table(name = "otp_token")
public class OtpToken {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="recipient", nullable=false)  // phone or email
    private String recipient;

    @Column(name="channel", nullable=false)    // SMS / EMAIL / BOTH
    private String channel;

    @Column(name="purpose", nullable=false)    // e.g. ONBOARDING_SUBMIT
    private String purpose;

    @Column(name="code_hash", nullable=false, length=128)
    private String codeHash;

    @Column(name="expires_at", nullable=false)
    private Instant expiresAt;

    @Column(name="attempts", nullable=false)
    private int attempts=0;

    @Column(name="correlation_id")
    private String correlationId; // e.g. applicationId

    @Column(name="created_at", nullable=false)
    private Instant createdAt = Instant.now();

    public Long getId() {
        return id;
    }

    public String getRecipient() {
        return recipient;
    }

    public String getChannel() {
        return channel;
    }

    public String getPurpose() {
        return purpose;
    }

    public String getCodeHash() {
        return codeHash;
    }

    public Instant getExpiresAt() {
        return expiresAt;
    }

    public int getAttempts() {
        return attempts;
    }

    public String getCorrelationId() {
        return correlationId;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setRecipient(String recipient) {
        this.recipient = recipient;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public void setPurpose(String purpose) {
        this.purpose = purpose;
    }

    public void setCodeHash(String codeHash) {
        this.codeHash = codeHash;
    }

    public void setExpiresAt(Instant expiresAt) {
        this.expiresAt = expiresAt;
    }

    public void setAttempts(int attempts) {
        this.attempts = attempts;
    }

    public void setCorrelationId(String correlationId) {
        this.correlationId = correlationId;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    // (génère via lombook @Data si tu utilises)
}
