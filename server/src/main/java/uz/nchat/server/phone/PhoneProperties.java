package uz.nchat.server.phone;

import org.springframework.boot.context.properties.ConfigurationProperties;

import java.time.Duration;

@ConfigurationProperties("nchat.phone")
public record PhoneProperties(String pepper, String telegramToken, Duration codeTtl) {

    public PhoneProperties {
        if (pepper == null || pepper.length() < 32) {
            throw new IllegalArgumentException("nchat.phone.pepper must be at least 32 characters");
        }
        if (codeTtl == null) {
            codeTtl = Duration.ofMinutes(5);
        }
    }

    public boolean telegramEnabled() {
        return telegramToken != null && !telegramToken.isBlank();
    }
}
