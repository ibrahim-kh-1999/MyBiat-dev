package tn.mybiat.signing;

import com.fasterxml.jackson.databind.ObjectMapper;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import java.util.Base64;
import org.springframework.web.client.RestTemplate;

import java.security.KeyFactory;
import java.security.PrivateKey;
import java.security.spec.PKCS8EncodedKeySpec;
import java.time.Instant;
import java.util.Map;

@Service @RequiredArgsConstructor
public class DocuSignService {
    private final RestTemplate rt = new RestTemplate();
    private final ObjectMapper om = new ObjectMapper();

    @Value("${docusign.basePath}")     String basePath;
    @Value("${docusign.authServer}")   String authServer;
    @Value("${docusign.integrationKey}") String integrationKey;
    @Value("${docusign.userId}")       String userId;
    @Value("${docusign.accountId}")    String accountId;
    @Value("${docusign.privateKeyBase64}") String pkB64;
    @Value("${docusign.webhookUrl}")   String webhookUrl;
    @Value("${docusign.templateId:}")  String templateId;

    private String getAccessToken() throws Exception {
        // JWT assertion (3h)
        Instant now = Instant.now();
        String jwt = Jwts.builder()
                .setIssuer(integrationKey)
                .setSubject(userId)
                .setAudience(authServer + "/oauth/token")
                .setIssuedAt(java.util.Date.from(now))
                .setExpiration(java.util.Date.from(now.plusSeconds(60 * 2))) // short-lived
                .claim("scope","signature impersonation")
                .signWith(loadPrivateKey(), SignatureAlgorithm.RS256)
                .compact();

        HttpHeaders h = new HttpHeaders();
        h.setContentType(MediaType.APPLICATION_FORM_URLENCODED);
        String body = "grant_type=urn:ietf:params:oauth:grant-type:jwt-bearer&assertion=" + jwt;

        ResponseEntity<Map> resp = rt.exchange(authServer + "/oauth/token", HttpMethod.POST, new HttpEntity<>(body,h), Map.class);
        return (String) resp.getBody().get("access_token");
    }

    private PrivateKey loadPrivateKey() throws Exception {
        byte[] pk = Base64.getDecoder().decode(pkB64);
        return KeyFactory.getInstance("RSA").generatePrivate(new PKCS8EncodedKeySpec(pk));
    }

    public String sendEnvelopeForApplication(Long applicationId, String signerEmail, String signerName) throws Exception {
        String token = getAccessToken();

        // Envelope definition (template ou doc simple)
        Map<String,Object> envelope;
        if (templateId != null && !templateId.isBlank()) {
            envelope = Map.of(
                    "templateId", templateId,
                    "templateRoles", new Object[] {
                            Map.of("email", signerEmail, "name", signerName, "roleName", "signer")
                    },
                    "status", "sent",
                    "eventNotification", Map.of(
                            "url", webhookUrl,
                            "useSoapInterface", "false",
                            "loggingEnabled", "true", "requireAcknowledgment", "true",
                            "envelopeEvents", new Object[]{ Map.of("envelopeEventStatusCode","completed") }
                    )
            );
        } else {
            // minimal with one doc from HTML string (exemple)
            String html = "<html><body><h1>Convention</h1><p>Application #"+applicationId+"</p><p>Signer: "+signerName+"</p><div data-dsig=\"signHere\"></div></body></html>";
            envelope = Map.of(
                    "emailSubject","Signature Convention MyBiat",
                    "documents", new Object[] {
                            Map.of("documentBase64", Base64.getEncoder().encodeToString(html.getBytes()),
                                    "name","Convention.html","fileExtension","html","documentId","1")
                    },
                    "recipients", Map.of(
                            "signers", new Object[] {
                                    Map.of("email",signerEmail,"name",signerName,"recipientId","1",
                                            "tabs", Map.of("signHereTabs", new Object[]{ Map.of("anchorString","signHere","anchorUnits","pixels","anchorXOffset","0","anchorYOffset","0") }))
                            }
                    ),
                    "eventNotification", Map.of(
                            "url", webhookUrl,
                            "useSoapInterface", "false",
                            "envelopeEvents", new Object[]{ Map.of("envelopeEventStatusCode","completed") }
                    ),
                    "status","sent"
            );
        }

        HttpHeaders h = new HttpHeaders();
        h.setBearerAuth(token);
        h.setContentType(MediaType.APPLICATION_JSON);
        ResponseEntity<Map> resp = rt.exchange(
                basePath + "/v2.1/accounts/" + accountId + "/envelopes",
                HttpMethod.POST, new HttpEntity<>(envelope, h), Map.class);

        return (String) resp.getBody().get("envelopeId");
    }
}
