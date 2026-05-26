package com.mastercard.developer.interceptors;

import com.google.api.client.http.ByteArrayContent;
import com.google.api.client.http.HttpContent;
import com.google.api.client.http.HttpExecuteInterceptor;
import com.google.api.client.http.HttpHeaders;
import com.google.api.client.http.HttpRequest;
import com.google.api.client.http.HttpResponse;
import com.google.api.client.http.HttpResponseInterceptor;
import com.mastercard.developer.encryption.EncryptionConfig;
import com.mastercard.developer.encryption.EncryptionException;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.reflect.Field;
import java.nio.charset.StandardCharsets;
import static com.mastercard.developer.utils.StringUtils.isNullOrEmpty;

/**
 * A Google Client API interceptor for encrypting/decrypting parts of HTTP payloads.
 * See also:
 * - {@link com.google.api.client.http.HttpExecuteInterceptor}
 * - {@link com.google.api.client.http.HttpResponseInterceptor}
 */
public abstract class HttpExecuteEncryptionInterceptor implements HttpExecuteInterceptor, HttpResponseInterceptor {

    protected abstract String encryptPayload(HttpHeaders headers, String requestPayload) throws EncryptionException;

    protected abstract String decryptPayload(HttpHeaders headers, String responsePayload) throws EncryptionException;

    public static HttpExecuteEncryptionInterceptor from(EncryptionConfig config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void intercept(HttpRequest request) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @java.lang.SuppressWarnings("squid:S3011")
    public void interceptResponse(HttpResponse response) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void removeHeader(HttpHeaders headers, String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void updateHeader(HttpHeaders headers, String name, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
