package com.google.api.client.json.jackson2;

import com.google.api.client.json.JsonParser;
import com.google.api.client.json.JsonToken;
import java.math.BigDecimal;
import java.math.BigInteger;

final class JacksonParser extends JsonParser {
    private final JacksonFactory factory;
    private final com.fasterxml.jackson.core.JsonParser parser;

    public JacksonParser(JacksonFactory jacksonFactory, com.fasterxml.jackson.core.JsonParser jsonParser) {
        this.factory = jacksonFactory;
        this.parser = jsonParser;
    }

    public void close() {
        this.parser.close();
    }

    public BigInteger getBigIntegerValue() {
        return this.parser.getBigIntegerValue();
    }

    public byte getByteValue() {
        return this.parser.getByteValue();
    }

    public String getCurrentName() {
        return this.parser.getCurrentName();
    }

    public JsonToken getCurrentToken() {
        return JacksonFactory.convert(this.parser.getCurrentToken());
    }

    public BigDecimal getDecimalValue() {
        return this.parser.getDecimalValue();
    }

    public double getDoubleValue() {
        return this.parser.getDoubleValue();
    }

    public float getFloatValue() {
        return this.parser.getFloatValue();
    }

    public int getIntValue() {
        return this.parser.getIntValue();
    }

    public long getLongValue() {
        return this.parser.getLongValue();
    }

    public short getShortValue() {
        return this.parser.getShortValue();
    }

    public String getText() {
        return this.parser.getText();
    }

    public JsonToken nextToken() {
        return JacksonFactory.convert(this.parser.nextToken());
    }

    public JsonParser skipChildren() {
        this.parser.skipChildren();
        return this;
    }

    public JacksonFactory getFactory() {
        return this.factory;
    }
}
