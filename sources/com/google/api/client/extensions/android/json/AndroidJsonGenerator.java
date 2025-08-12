package com.google.api.client.extensions.android.json;

import android.annotation.TargetApi;
import android.util.JsonWriter;
import com.google.api.client.json.JsonFactory;
import com.google.api.client.json.JsonGenerator;
import com.google.api.client.util.Beta;
import java.math.BigDecimal;
import java.math.BigInteger;

@Beta
@TargetApi(11)
class AndroidJsonGenerator extends JsonGenerator {
    private final AndroidJsonFactory factory;
    private final JsonWriter writer;

    public static final class StringNumber extends Number {
        private static final long serialVersionUID = 1;
        private final String encodedValue;

        public StringNumber(String str) {
            this.encodedValue = str;
        }

        public double doubleValue() {
            return 0.0d;
        }

        public float floatValue() {
            return 0.0f;
        }

        public int intValue() {
            return 0;
        }

        public long longValue() {
            return 0;
        }

        public String toString() {
            return this.encodedValue;
        }
    }

    public AndroidJsonGenerator(AndroidJsonFactory androidJsonFactory, JsonWriter jsonWriter) {
        this.factory = androidJsonFactory;
        this.writer = jsonWriter;
        jsonWriter.setLenient(true);
    }

    public void close() {
        this.writer.close();
    }

    public void enablePrettyPrint() {
        this.writer.setIndent("  ");
    }

    public void flush() {
        this.writer.flush();
    }

    public JsonFactory getFactory() {
        return this.factory;
    }

    public void writeBoolean(boolean z2) {
        this.writer.value(z2);
    }

    public void writeEndArray() {
        this.writer.endArray();
    }

    public void writeEndObject() {
        this.writer.endObject();
    }

    public void writeFieldName(String str) {
        this.writer.name(str);
    }

    public void writeNull() {
        this.writer.nullValue();
    }

    public void writeNumber(double d2) {
        this.writer.value(d2);
    }

    public void writeStartArray() {
        this.writer.beginArray();
    }

    public void writeStartObject() {
        this.writer.beginObject();
    }

    public void writeString(String str) {
        this.writer.value(str);
    }

    public void writeNumber(float f2) {
        this.writer.value((double) f2);
    }

    public void writeNumber(int i2) {
        this.writer.value((long) i2);
    }

    public void writeNumber(long j2) {
        this.writer.value(j2);
    }

    public void writeNumber(String str) {
        this.writer.value(new StringNumber(str));
    }

    public void writeNumber(BigDecimal bigDecimal) {
        this.writer.value(bigDecimal);
    }

    public void writeNumber(BigInteger bigInteger) {
        this.writer.value(bigInteger);
    }
}
