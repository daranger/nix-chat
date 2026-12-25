package uz.nchat.common.crypto;

import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.util.Base64;

public interface Encryptor {

    byte[] encrypt(byte[] plaintext) throws GeneralSecurityException;

    byte[] decrypt(byte[] ciphertext) throws GeneralSecurityException;

    String algorithmName();

    default String encryptText(String text) throws GeneralSecurityException {
        byte[] encrypted = encrypt(text.getBytes(StandardCharsets.UTF_8));
        return Base64.getEncoder().encodeToString(encrypted);
    }

    default String decryptText(String base64) throws GeneralSecurityException {
        byte[] decrypted = decrypt(Base64.getDecoder().decode(base64));
        return new String(decrypted, StandardCharsets.UTF_8);
    }
}
