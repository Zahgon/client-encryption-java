package com.mastercard.developer.utils;

import com.mastercard.developer.encryption.FieldLevelEncryptionConfig;
import java.util.Base64;

public class EncodingUtils {

    private EncodingUtils() {
    }

    public static String encodeBytes(byte[] bytes, FieldLevelEncryptionConfig.FieldValueEncoding encoding) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static byte[] decodeValue(String value, FieldLevelEncryptionConfig.FieldValueEncoding encoding) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static String hexEncode(byte[] bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static byte[] hexDecode(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static byte[] base64Decode(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static String base64Encode(byte[] bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * BASE64URL as per https://datatracker.ietf.org/doc/html/rfc7515#appendix-C
     */
    public static String base64UrlEncode(byte[] bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
