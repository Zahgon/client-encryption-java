package com.mastercard.developer.interceptors;

import com.mastercard.developer.encryption.EncryptionConfig;
import com.mastercard.developer.encryption.EncryptionException;
import feign.RequestTemplate;
import feign.codec.EncodeException;
import feign.codec.Encoder;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import static com.mastercard.developer.utils.FeignUtils.updateHeader;

/**
 * A Feign encoder for encrypting parts of HTTP payloads.
 */
public abstract class OpenFeignEncoderExecutor implements Encoder {

    public static OpenFeignEncoderExecutor from(EncryptionConfig config, Encoder delegate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private final Encoder delegate;

    OpenFeignEncoderExecutor(Encoder delegate) {
        this.delegate = delegate;
    }

    protected abstract String encryptPayload(RequestTemplate requestTemplate, String requestPayload) throws EncryptionException;

    @Override
    public void encode(Object object, Type type, RequestTemplate requestTemplate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
