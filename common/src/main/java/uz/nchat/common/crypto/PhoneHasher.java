package uz.nchat.common.crypto;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.util.HexFormat;

public final class PhoneHasher {

    private static final byte[] SALT = "nixchat-phone-v1".getBytes(StandardCharsets.UTF_8);
    private static final int ITERATIONS = 200_000;
    private static final int KEY_BITS = 256;
    private static final String DEFAULT_COUNTRY_CODE = "998";

    private PhoneHasher() {
    }

    public static String normalize(String input) {
        if (input == null) {
            throw new IllegalArgumentException("Phone number is required");
        }
        StringBuilder digits = new StringBuilder();
        boolean plus = false;
        for (char c : input.strip().toCharArray()) {
            if (Character.isDigit(c)) {
                digits.append(c);
            } else if (c == '+' && digits.isEmpty()) {
                plus = true;
            } else if (c != ' ' && c != '-' && c != '(' && c != ')') {
                throw new IllegalArgumentException("Phone number may contain only digits, spaces, -, ( ) and a leading +");
            }
        }
        String number = digits.toString();
        if (!plus) {
            if (number.length() == 9) {
                number = DEFAULT_COUNTRY_CODE + number; // local Uzbek format: 90 123 45 67
            } else if (number.startsWith("00")) {
                number = number.substring(2);
            }
        }
        if (number.length() < 8 || number.length() > 15 || number.charAt(0) == '0') {
            throw new IllegalArgumentException("Enter the number in international format, e.g. +998 90 123 45 67");
        }
        return "+" + number;
    }

    public static String phoneKey(String phoneNumber) {
        String e164 = normalize(phoneNumber);
        try {
            PBEKeySpec spec = new PBEKeySpec(e164.toCharArray(), SALT, ITERATIONS, KEY_BITS);
            byte[] key = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(spec).getEncoded();
            spec.clearPassword();
            return HexFormat.of().formatHex(key);
        } catch (GeneralSecurityException e) {
            throw new IllegalStateException("PBKDF2 is not available", e);
        }
    }

    public static boolean isPhoneKey(String value) {
        return value != null && value.matches("[0-9a-f]{64}");
    }

    public static String mask(String phoneNumber) {
        String e164 = normalize(phoneNumber);
        return e164.substring(0, 4) + " •• ••• " + e164.substring(e164.length() - 4, e164.length() - 2)
                + " " + e164.substring(e164.length() - 2);
    }
}
