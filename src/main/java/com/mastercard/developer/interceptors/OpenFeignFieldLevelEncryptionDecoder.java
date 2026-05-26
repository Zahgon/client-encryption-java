package com.mastercard.developer.interceptors;

import com.mastercard.developer.encryption.*;
import feign.Response;
import feign.codec.Decoder;
import static com.mastercard.developer.utils.FeignUtils.readHeader;
import static com.mastercard.developer.utils.FeignUtils.removeHeader;

/**
 * A Feign decoder for decrypting parts of HTTP payloads.
 */
public class OpenFeignFieldLevelEncryptionDecoder extends OpenFeignDecoderExecutor {

    private final FieldLevelEncryptionConfig config;

    public OpenFeignFieldLevelEncryptionDecoder(EncryptionConfig config, Decoder delegate) {
        super(delegate);
        this.config = (FieldLevelEncryptionConfig) config;
    }

    @Override
    protected String decryptPayload(Response response, String responsePayload) throws EncryptionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected Response removeHeaders(Response response) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
