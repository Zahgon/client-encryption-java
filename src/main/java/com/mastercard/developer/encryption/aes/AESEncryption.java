package com.mastercard.developer.encryption.aes;

import com.mastercard.developer.encryption.EncryptionException;
import com.mastercard.developer.utils.ByteUtils;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.security.GeneralSecurityException;
import java.security.SecureRandom;

public class AESEncryption {

    private AESEncryption() {
        // Nothing to do here
    }

    public static IvParameterSpec generateIv(Integer ivSize) throws EncryptionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static SecretKeySpec generateCek(int bitLength) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
