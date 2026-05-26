package com.mastercard.developer.json;

import com.jayway.jsonpath.JsonPath;
import com.jayway.jsonpath.spi.json.JsonProvider;
import java.util.Collection;
import java.util.Collections;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import static com.mastercard.developer.utils.StringUtils.isNullOrEmpty;

public abstract class JsonEngine {

    // Returns "['obj2']" for "$['obj1']['obj2']"
    private static final Pattern LAST_ELEMENT_IN_PATH_PATTERN = Pattern.compile(".*(\\['.*'\\])");

    public abstract JsonProvider getJsonProvider();

    public abstract Object parse(String string);

    public static JsonEngine getDefault() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addProperty(Object obj, String key, Object val) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static boolean isClassFound(String className) {
        try {
            Class.forName(className);
            return true;
        } catch (ClassNotFoundException e) {
            return false;
        }
    }

    protected static Object asPrimitiveValue(String string) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toJsonString(Object object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean isJsonPrimitive(Object jsonElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isJsonObject(Object jsonElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isNullOrEmptyJson(Object jsonElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Collection<String> getPropertyKeys(Object jsonElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get JSON path to the parent of the object at the given JSON path.
     */
    public static String getParentJsonPath(String jsonPathString) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get object key at the given JSON path.
     */
    public static String getJsonElementKey(String jsonPathString) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
