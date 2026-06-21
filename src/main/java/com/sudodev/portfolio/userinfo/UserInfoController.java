package com.sudodev.portfolio.userinfo;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;

import java.util.Map;

/**
 * Receives visitor info ({@code location} + {@code ip}) collected in the browser,
 * logs it, and emails a notification via the otpservice's /api/sendEmail endpoint.
 */
@RestController
@RequestMapping("/api/user-info")
public class UserInfoController {

    private static final Logger log = LoggerFactory.getLogger(UserInfoController.class);

    // otpservice owns the SMTP config; we just call its email endpoint. Base URL comes
    // from OTP_SERVICE_URL (in the container: http://host.docker.internal:8080),
    // defaulting to localhost for local dev.
    private final RestClient otpService;

    public UserInfoController(@Value("${OTP_SERVICE_URL:http://localhost:8080}") String otpServiceUrl) {
        this.otpService = RestClient.create(otpServiceUrl);
    }

    @PostMapping
    public ResponseEntity<Void> getUserInfo(@RequestBody UserInfoRequest request) {
        log.info("visitor info: ip={} location={}", request.ip(), request.location());

        String text = """
                Someone just visited your portfolio.

                IP: %s
                Location: %s
                """.formatted(request.ip(), request.location());

        try {
            otpService.post()
                    .uri("/api/sendEmail")
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(Map.of(
                            "to", "mkush25@gmail.com",
                            "subject", "someone visited your website",
                            "text", text,
                            "sender", "portfolio-backend"))
                    .retrieve()
                    .toBodilessEntity();
        } catch (Exception e) {
            // Best-effort: a failed notification must not fail the request.
            log.warn("failed to send visit email via otpservice: {}", e.getMessage());
        }

        return ResponseEntity.noContent().build();
    }
}
