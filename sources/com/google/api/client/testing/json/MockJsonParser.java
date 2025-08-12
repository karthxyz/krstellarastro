package com.google.api.client.testing.json;

import com.google.api.client.json.JsonFactory;
import com.google.api.client.json.JsonParser;
import com.google.api.client.json.JsonToken;
import com.google.api.client.util.Beta;
import java.math.BigDecimal;
import java.math.BigInteger;

@Beta
public class MockJsonParser extends JsonParser {
    private final JsonFactory factory;
    private boolean isClosed;

    public MockJsonParser(JsonFactory jsonFactory) {
        this.factory = jsonFactory;
    }

    public void close() {
        this.isClosed = true;
    }

    public BigInteger getBigIntegerValue() {
        return null;
    }

    public byte getByteValue() {
        return 0;
    }

    public String getCurrentName() {
        return null;
    }

    public JsonToken getCurrentToken() {
        return null;
    }

    public BigDecimal getDecimalValue() {
        return null;
    }

    public double getDoubleValue() {
        return 0.0d;
    }

    public JsonFactory getFactory() {
        return this.factory;
    }

    public float getFloatValue() {
        return 0.0f;
    }

    public int getIntValue() {
        return 0;
    }

    public long getLongValue() {
        return 0;
    }

    public short getShortValue() {
        return 0;
    }

    public String getText() {
        return null;
    }

    public boolean isClosed() {
        return this.isClosed;
    }

    public JsonToken nextToken() {
        return null;
    }

    public JsonParser skipChildren() {
        return null;
    }
}
