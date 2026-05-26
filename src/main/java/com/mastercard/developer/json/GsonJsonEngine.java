package com.mastercard.developer.json;

import com.jayway.jsonpath.spi.json.GsonJsonProvider;
import com.jayway.jsonpath.spi.json.JsonProvider;

public class GsonJsonEngine extends JsonEngine {

    private static final JsonProvider jsonProvider = new GsonJsonProvider();

    @Override
    public JsonProvider getJsonProvider() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object parse(String string) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
