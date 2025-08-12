package com.google.api.client.json.jackson2;

import com.google.api.client.json.JsonGenerator;
import java.math.BigDecimal;
import java.math.BigInteger;

final class JacksonGenerator extends JsonGenerator {
    private final JacksonFactory factory;
    private final com.fasterxml.jackson.core.JsonGenerator generator;

    public JacksonGenerator(JacksonFactory jacksonFactory, com.fasterxml.jackson.core.JsonGenerator jsonGenerator) {
        this.factory = jacksonFactory;
        this.generator = jsonGenerator;
    }

    public void close() {
        this.generator.close();
    }

    public void enablePrettyPrint() {
        this.generator.useDefaultPrettyPrinter();
    }

    public void flush() {
        this.generator.flush();
    }

    public void writeBoolean(boolean z2) {
        this.generator.writeBoolean(z2);
    }

    public void writeEndArray() {
        this.generator.writeEndArray();
    }

    public void writeEndObject() {
        this.generator.writeEndObject();
    }

    public void writeFieldName(String str) {
        this.generator.writeFieldName(str);
    }

    public void writeNull() {
        this.generator.writeNull();
    }

    public void writeNumber(double d2) {
        this.generator.writeNumber(d2);
    }

    public void writeStartArray() {
        this.generator.writeStartArray();
    }

    public void writeStartObject() {
        this.generator.writeStartObject();
    }

    public void writeString(String str) {
        this.generator.writeString(str);
    }

    public JacksonFactory getFactory() {
        return this.factory;
    }

    public void writeNumber(float f2) {
        this.generator.writeNumber(f2);
    }

    public void writeNumber(int i2) {
        this.generator.writeNumber(i2);
    }

    public void writeNumber(long j2) {
        this.generator.writeNumber(j2);
    }

    public void writeNumber(String str) {
        this.generator.writeNumber(str);
    }

    public void writeNumber(BigDecimal bigDecimal) {
        this.generator.writeNumber(bigDecimal);
    }

    public void writeNumber(BigInteger bigInteger) {
        this.generator.writeNumber(bigInteger);
    }
}
