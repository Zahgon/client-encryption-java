package com.mastercard.developer.utils;

import feign.RequestTemplate;
import feign.Response;
import java.util.*;

/**
 * Utility class for working with Feign objects.
 */
public class FeignUtils {

    private FeignUtils() {
    }

    /**
     * Update the value of an HTTP request header. Delete the header if the value is null.
     */
    public static void updateHeader(RequestTemplate request, String name, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Update the value of an HTTP response header and return the updated response. Delete the header if the value is null.
     */
    public static Response updateHeader(Response response, String name, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Return the value of an HTTP request header.
     */
    public static String readHeader(Response response, String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Delete an HTTP response header.
     */
    public static Response removeHeader(Response response, String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
