package tn.mybiat.signing;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "docusign")
public class DocusignProperties {
    private String basePath;
    private String authServer;
    private String integrationKey;
    private String userId;
    private String accountId;
    private String privateKeyBase64;
    private String emailSubject;
    private String webhookUrl;
    private String connectKey;


    public String getBasePath() {
        return basePath;
    }

    public String getAuthServer() {
        return authServer;
    }

    public String getIntegrationKey() {
        return integrationKey;
    }

    public String getUserId() {
        return userId;
    }

    public String getAccountId() {
        return accountId;
    }

    public String getPrivateKeyBase64() {
        return privateKeyBase64;
    }

    public String getEmailSubject() {
        return emailSubject;
    }

    public String getWebhookUrl() {
        return webhookUrl;
    }

    public String getConnectKey() {
        return connectKey;
    }

    public void setBasePath(String basePath) {
        this.basePath = basePath;
    }

    public void setAuthServer(String authServer) {
        this.authServer = authServer;
    }

    public void setIntegrationKey(String integrationKey) {
        this.integrationKey = integrationKey;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public void setAccountId(String accountId) {
        this.accountId = accountId;
    }

    public void setPrivateKeyBase64(String privateKeyBase64) {
        this.privateKeyBase64 = privateKeyBase64;
    }

    public void setEmailSubject(String emailSubject) {
        this.emailSubject = emailSubject;
    }

    public void setWebhookUrl(String webhookUrl) {
        this.webhookUrl = webhookUrl;
    }

    public void setConnectKey(String connectKey) {
        this.connectKey = connectKey;
    }
}
