package com.mastercard.developer.utils;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.security.*;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import static com.mastercard.developer.utils.ByteUtils.concat;
import static com.mastercard.developer.utils.EncodingUtils.base64Decode;

/**
 * Utility class for loading certificates and keys.
 */
public final class EncryptionUtils {

    private static final String PKCS_1_PEM_HEADER = "-----BEGIN RSA PRIVATE KEY-----";

    private static final String PKCS_1_PEM_FOOTER = "-----END RSA PRIVATE KEY-----";

    private static final String PKCS_8_PEM_HEADER = "-----BEGIN PRIVATE KEY-----";

    private static final String PKCS_8_PEM_FOOTER = "-----END PRIVATE KEY-----";

    private EncryptionUtils() {
    }

    /**
     * Populate a X509 encryption certificate object with the certificate data at the given file path.
     */
    public static Certificate loadEncryptionCertificate(String certificatePath) throws CertificateException, IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Populate a X509 encryption certificate object with the certificate data at the given certificate data in bytes.
     */
    public static Certificate loadEncryptionCertificate(InputStream certificateStream) throws CertificateException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Load a RSA decryption key from a file (PEM or DER).
     */
    public static PrivateKey loadDecryptionKey(String keyFilePath) throws GeneralSecurityException, IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Load a RSA decryption key from key data in bytes.
     */
    public static PrivateKey loadDecryptionKey(InputStream keyDataStream) throws GeneralSecurityException, IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Load a RSA decryption key out of a PKCS#12 container.
     */
    public static PrivateKey loadDecryptionKey(String pkcs12KeyFilePath, String decryptionKeyAlias, String decryptionKeyPassword) throws GeneralSecurityException, IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Create a PrivateKey instance from raw PKCS#8 bytes.
     */
    private static PrivateKey readPkcs8PrivateKey(byte[] pkcs8Bytes) throws GeneralSecurityException {
        KeyFactory keyFactory = KeyFactory.getInstance("RSA");
        PKCS8EncodedKeySpec keySpec = new PKCS8EncodedKeySpec(pkcs8Bytes);
        try {
            return keyFactory.generatePrivate(keySpec);
        } catch (InvalidKeySpecException e) {
            throw new IllegalArgumentException("Unexpected key format!", e);
        }
    }

    /**
     * Create a PrivateKey instance from raw PKCS#1 bytes.
     */
    private static PrivateKey readPkcs1PrivateKey(byte[] pkcs1Bytes) throws GeneralSecurityException {
        // We can't use Java internal APIs to parse ASN.1 structures, so we build a PKCS#8 key Java can understand
        int pkcs1Length = pkcs1Bytes.length;
        int totalLength = pkcs1Length + 22;
        byte[] pkcs8Header = new byte[] { // Sequence + total length
        0x30, // Sequence + total length
        (byte) 0x82, // Sequence + total length
        (byte) ((totalLength >> 8) & 0xff), // Sequence + total length
        (byte) (totalLength & 0xff), // Integer (0)
        0x2, // Integer (0)
        0x1, // Integer (0)
        0x0, // Sequence: 1.2.840.113549.1.1.1, NULL
        0x30, // Sequence: 1.2.840.113549.1.1.1, NULL
        0xD, // Sequence: 1.2.840.113549.1.1.1, NULL
        0x6, // Sequence: 1.2.840.113549.1.1.1, NULL
        0x9, // Sequence: 1.2.840.113549.1.1.1, NULL
        0x2A, // Sequence: 1.2.840.113549.1.1.1, NULL
        (byte) 0x86, // Sequence: 1.2.840.113549.1.1.1, NULL
        0x48, // Sequence: 1.2.840.113549.1.1.1, NULL
        (byte) 0x86, // Sequence: 1.2.840.113549.1.1.1, NULL
        (byte) 0xF7, // Sequence: 1.2.840.113549.1.1.1, NULL
        0xD, // Sequence: 1.2.840.113549.1.1.1, NULL
        0x1, // Sequence: 1.2.840.113549.1.1.1, NULL
        0x1, // Sequence: 1.2.840.113549.1.1.1, NULL
        0x1, // Sequence: 1.2.840.113549.1.1.1, NULL
        0x5, // Sequence: 1.2.840.113549.1.1.1, NULL
        0x0, // Octet string + length
        0x4, // Octet string + length
        (byte) 0x82, // Octet string + length
        (byte) ((pkcs1Length >> 8) & 0xff), // Octet string + length
        (byte) (pkcs1Length & 0xff) };
        byte[] pkcs8bytes = concat(pkcs8Header, pkcs1Bytes);
        return readPkcs8PrivateKey(pkcs8bytes);
    }

    public static String sanitizeJson(String json) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
