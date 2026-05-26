package com.mastercard.developer.encryption.jwe;

import com.mastercard.developer.encryption.EncryptionException;
import com.mastercard.developer.encryption.JweConfig;
import com.mastercard.developer.encryption.aes.AESCBC;
import com.mastercard.developer.encryption.aes.AESEncryption;
import com.mastercard.developer.encryption.aes.AESGCM;
import com.mastercard.developer.encryption.rsa.RSA;
import com.mastercard.developer.json.JsonEngine;
import com.mastercard.developer.utils.ByteUtils;
import com.mastercard.developer.utils.EncodingUtils;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.Key;
import java.util.Arrays;
import java.util.Base64;
import java.util.List;

public class JweObject {

    private final JweHeader header;

    private final String rawHeader;

    private final String encryptedKey;

    private final String iv;

    private final String cipherText;

    private final String authTag;

    private static final String A128CBC_HS256 = "A128CBC-HS256";

    private static final List<String> AES_GCM_ENCRYPTION_METHODS = Arrays.asList("A128GCM", "A192GCM", "A256GCM");

    private JweObject(JweHeader header, String rawHeader, String encryptedKey, String iv, String cipherText, String authTag) {
        this.header = header;
        this.rawHeader = rawHeader;
        this.encryptedKey = encryptedKey;
        this.iv = iv;
        this.cipherText = cipherText;
        this.authTag = authTag;
    }

    public String decrypt(JweConfig config) throws EncryptionException, GeneralSecurityException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String encrypt(JweConfig config, String payload, JweHeader header) throws EncryptionException, GeneralSecurityException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static String serialize(String header, String encryptedKey, String iv, String cipherText, String authTag) {
        return header + '.' + encryptedKey + '.' + iv + '.' + cipherText + '.' + authTag;
    }

    public static JweObject parse(String encryptedPayload, JsonEngine jsonEngine) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JweHeader getHeader() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getRawHeader() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String getEncryptedKey() {
        return encryptedKey;
    }

    public String getIv() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getCipherText() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getAuthTag() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
