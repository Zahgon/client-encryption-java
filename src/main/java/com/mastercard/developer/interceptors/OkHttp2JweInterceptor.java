package com.mastercard.developer.interceptors;

import com.mastercard.developer.encryption.EncryptionConfig;
import com.mastercard.developer.encryption.EncryptionException;
import com.mastercard.developer.encryption.JweConfig;
import com.mastercard.developer.encryption.JweEncryption;
import okhttp3.Request;
import okhttp3.Response;

/**
 * An OkHttp2 JWE interceptor for encrypting/decrypting parts of HTTP payloads.
 */
public class OkHttp2JweInterceptor extends OkHttp2EncryptionInterceptor {

    private final JweConfig config;

    public OkHttp2JweInterceptor(EncryptionConfig config) {
        this.config = (JweConfig) config;
    }

    @Override
    protected String encryptPayload(Request request, Request.Builder requestBuilder, String requestPayload) throws EncryptionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected String decryptPayload(Response response, Response.Builder responseBuilder, String responsePayload) throws EncryptionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
