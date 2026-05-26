package com.mastercard.developer.encryption.jwe;

import com.jayway.jsonpath.spi.json.JsonProvider;
import com.mastercard.developer.json.JsonEngine;
import com.mastercard.developer.utils.EncodingUtils;

public final class JweHeader {

    private final String enc;

    private final String kid;

    private final String alg;

    private final String cty;

    public JweHeader(String alg, String enc, String kid, String cty) {
        this.alg = alg;
        this.enc = enc;
        this.kid = kid;
        this.cty = cty;
    }

    String toJson() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JweHeader parseJweHeader(String encodedHeader, JsonEngine jsonEngine) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    String getEnc() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    String getAlg() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    String getKid() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    String getCty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
