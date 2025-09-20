package tn.mybiat.signing;

import com.docusign.esign.client.ApiClient;
import com.docusign.esign.client.auth.OAuth;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.Base64;
import java.util.List;

@Component
public class DocusignClient {

    private final DocusignProperties props;
    private volatile String accessToken;
    private volatile Instant tokenExpiresAt;
    private final Object lock = new Object();

    public DocusignClient(DocusignProperties props) {
        this.props = props;
    }

    public ApiClient getApiClient() throws Exception {
        ensureToken();
        ApiClient apiClient = new ApiClient(props.getBasePath());
        apiClient.addDefaultHeader("Authorization", "Bearer " + accessToken);
        return apiClient;
    }

    private void ensureToken() throws Exception {
        if (accessToken != null && tokenExpiresAt != null && tokenExpiresAt.isAfter(Instant.now().plusSeconds(60))) {
            return;
        }
        synchronized (lock) {
            if (accessToken != null && tokenExpiresAt != null && tokenExpiresAt.isAfter(Instant.now().plusSeconds(60))) {
                return;
            }
            ApiClient oauthClient = new ApiClient();
            oauthClient.setOAuthBasePath(props.getAuthServer());
            byte[] privateKeyBytes = Base64.getDecoder().decode(props.getPrivateKeyBase64().getBytes(StandardCharsets.UTF_8));
            List<String> scopes = List.of("signature","impersonation");
            OAuth.OAuthToken token = oauthClient.requestJWTUserToken(
                    props.getIntegrationKey(),
                    props.getUserId(),
                    scopes,
                    privateKeyBytes,
                    3600
            );
            this.accessToken = token.getAccessToken();
            // la durée renvoyée n'est pas toujours exposée; on met un TTL conservateur :
            this.tokenExpiresAt = Instant.now().plusSeconds(3500);
        }
    }

    public String getAccountId() { return props.getAccountId(); }
    public String getWebhookUrl() { return props.getWebhookUrl(); }
    public String getConnectKey() { return props.getConnectKey(); }
    public String getEmailSubject() { return props.getEmailSubject(); }
}
