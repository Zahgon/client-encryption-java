package com.mastercard.developer.json;

import com.jayway.jsonpath.spi.json.JsonOrgJsonProvider;
import com.jayway.jsonpath.spi.json.JsonProvider;

public class JsonOrgJsonEngine extends JsonEngine {

    private static final JsonProvider jsonProvider = new JsonOrgJsonProvider();

    @Override
    public JsonProvider getJsonProvider() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object parse(String string) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
