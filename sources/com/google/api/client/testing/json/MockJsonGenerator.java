package com.google.api.client.testing.json;

import com.google.api.client.json.JsonFactory;
import com.google.api.client.json.JsonGenerator;
import com.google.api.client.util.Beta;
import java.math.BigDecimal;
import java.math.BigInteger;

@Beta
public class MockJsonGenerator extends JsonGenerator {
    private final JsonFactory factory;

    public MockJsonGenerator(JsonFactory jsonFactory) {
        this.factory = jsonFactory;
    }

    public void close() {
    }

    public void flush() {
    }

    public JsonFactory getFactory() {
        return this.factory;
    }

    public void writeBoolean(boolean z2) {
    }

    public void writeEndArray() {
    }

    public void writeEndObject() {
    }

    public void writeFieldName(String str) {
    }

    public void writeNull() {
    }

    public void writeNumber(double d2) {
    }

    public void writeStartArray() {
    }

    public void writeStartObject() {
    }

    public void writeString(String str) {
    }

    public void writeNumber(float f2) {
    }

    public void writeNumber(int i2) {
    }

    public void writeNumber(long j2) {
    }

    public void writeNumber(String str) {
    }

    public void writeNumber(BigDecimal bigDecimal) {
    }

    public void writeNumber(BigInteger bigInteger) {
    }
}
