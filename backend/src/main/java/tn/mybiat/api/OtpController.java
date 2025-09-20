package tn.mybiat.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.constraints.NotBlank;
import lombok.RequiredArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.mybiat.otp.OtpService;

import java.time.Duration;

@RestController
@RequestMapping("/api/otp")
@RequiredArgsConstructor
public class OtpController {
    private final OtpService otpService;

    record OtpRequest(String phone, String email,
                      @NotBlank String purpose, String correlationId) {}
    record OtpVerify(String recipient, @NotBlank String purpose, @NotBlank String code) {}

    @Operation(summary = "Demander un OTP", description = "Envoie un OTP par SMS et/ou email selon le destinataire fourni.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "OTP envoyé"),
            @ApiResponse(responseCode = "400", description = "Requête invalide")
    })
    @PostMapping("/request")
    public ResponseEntity<?> request(@RequestBody OtpRequest req) {
        otpService.requestOtp(req.phone, req.email, req.purpose, req.correlationId, Duration.ofMinutes(5));
        return ResponseEntity.ok().body("{\"message\":\"OTP sent (if recipient provided)\",\"ttlSeconds\":300}");
    }

    @PostMapping("/verify")
    public ResponseEntity<?> verify(@RequestBody OtpVerify req) {
        boolean ok = otpService.verify(req.recipient, req.purpose, req.code);
        return ok ? ResponseEntity.ok("{\"valid\":true}") : ResponseEntity.status(400).body("{\"valid\":false}");
    }
}
