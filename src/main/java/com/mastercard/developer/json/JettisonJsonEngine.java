package com.mastercard.developer.json;

import com.jayway.jsonpath.spi.json.JettisonProvider;
import com.jayway.jsonpath.spi.json.JsonProvider;

public class JettisonJsonEngine extends JsonEngine {

    private static final JsonProvider jsonProvider = new JettisonProvider();

    @Override
    public JsonProvider getJsonProvider() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object parse(String string) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
