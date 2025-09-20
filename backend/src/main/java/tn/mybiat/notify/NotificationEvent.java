package tn.mybiat.notify;

import java.time.Instant;
import java.util.Map;

public record NotificationEvent(
        String type,           // e.g. OTP, APPLICATION_VALIDATED, APPLICATION_REJECTED, SIGNATURE_COMPLETED, CLAIM_RECEIVED
        String channel,        // SMS or EMAIL
        String to,             // phone (+216...) or email
        String subject,        // for email
        String body,           // final message content
        String correlationId,  // applicationId / claimId / userId etc.
        Map<String, Object> meta,
        Instant createdAt
) {
    public static NotificationEvent of(String type, String channel, String to, String subject, String body, String correlationId, Map<String,Object> meta) {
        return new NotificationEvent(type, channel, to, subject, body, correlationId, meta, Instant.now());
    }
}
