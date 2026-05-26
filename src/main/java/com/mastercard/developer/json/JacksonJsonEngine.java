package com.mastercard.developer.json;

import com.jayway.jsonpath.InvalidJsonException;
import com.jayway.jsonpath.spi.json.JacksonJsonProvider;
import com.jayway.jsonpath.spi.json.JsonProvider;

public class JacksonJsonEngine extends JsonEngine {

    private static final JsonProvider jsonProvider = new JacksonJsonProvider();

    @Override
    public JsonProvider getJsonProvider() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object parse(String string) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
