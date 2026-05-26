package com.mastercard.developer.encryption;

import com.jayway.jsonpath.Configuration;
import com.jayway.jsonpath.DocumentContext;
import com.jayway.jsonpath.JsonPath;
import com.jayway.jsonpath.Option;
import com.jayway.jsonpath.spi.json.JsonProvider;
import com.mastercard.developer.json.JsonEngine;
import java.util.Collection;
import java.util.Collections;

public final class JsonParser {

    private JsonParser() {
        // Nothing to do here
    }

    static JsonEngine jsonEngine;

    static Configuration jsonPathConfig = withJsonEngine(JsonEngine.getDefault());

    /**
     * Specify the JSON engine to be used.
     *
     * @param jsonEngine A {@link com.mastercard.developer.json.JsonEngine} instance
     */
    public static synchronized Configuration withJsonEngine(JsonEngine jsonEngine) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void addDecryptedDataToPayload(DocumentContext payloadContext, String decryptedValue, String jsonPathOut) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void checkOrCreateOutObject(DocumentContext context, String jsonPathOutString) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Object readJsonElement(DocumentContext context, String jsonPathString) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Object readJsonObject(DocumentContext context, String jsonPathString) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void deleteIfExists(DocumentContext context, String jsonPathString) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
