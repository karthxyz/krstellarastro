package com.fasterxml.jackson.core.util;

import com.fasterxml.jackson.core.Base64Variant;
import com.fasterxml.jackson.core.FormatSchema;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonStreamContext;
import com.fasterxml.jackson.core.ObjectCodec;
import com.fasterxml.jackson.core.PrettyPrinter;
import com.fasterxml.jackson.core.SerializableString;
import com.fasterxml.jackson.core.TreeNode;
import com.fasterxml.jackson.core.Version;
import com.fasterxml.jackson.core.io.CharacterEscapes;
import java.io.InputStream;
import java.io.Reader;
import java.math.BigDecimal;
import java.math.BigInteger;

public class JsonGeneratorDelegate extends JsonGenerator {
    protected JsonGenerator delegate;
    protected boolean delegateCopyMethods;

    public JsonGeneratorDelegate(JsonGenerator jsonGenerator) {
        this(jsonGenerator, true);
    }

    public boolean canOmitFields() {
        return this.delegate.canOmitFields();
    }

    public boolean canUseSchema(FormatSchema formatSchema) {
        return this.delegate.canUseSchema(formatSchema);
    }

    public boolean canWriteBinaryNatively() {
        return this.delegate.canWriteBinaryNatively();
    }

    public boolean canWriteObjectId() {
        return this.delegate.canWriteObjectId();
    }

    public boolean canWriteTypeId() {
        return this.delegate.canWriteTypeId();
    }

    public void close() {
        this.delegate.close();
    }

    public void copyCurrentEvent(JsonParser jsonParser) {
        if (this.delegateCopyMethods) {
            this.delegate.copyCurrentEvent(jsonParser);
        } else {
            super.copyCurrentEvent(jsonParser);
        }
    }

    public void copyCurrentStructure(JsonParser jsonParser) {
        if (this.delegateCopyMethods) {
            this.delegate.copyCurrentStructure(jsonParser);
        } else {
            super.copyCurrentStructure(jsonParser);
        }
    }

    public JsonGenerator disable(JsonGenerator.Feature feature) {
        this.delegate.disable(feature);
        return this;
    }

    public JsonGenerator enable(JsonGenerator.Feature feature) {
        this.delegate.enable(feature);
        return this;
    }

    public void flush() {
        this.delegate.flush();
    }

    public CharacterEscapes getCharacterEscapes() {
        return this.delegate.getCharacterEscapes();
    }

    public ObjectCodec getCodec() {
        return this.delegate.getCodec();
    }

    public Object getCurrentValue() {
        return this.delegate.getCurrentValue();
    }

    public JsonGenerator getDelegate() {
        return this.delegate;
    }

    public int getFeatureMask() {
        return this.delegate.getFeatureMask();
    }

    public int getHighestEscapedChar() {
        return this.delegate.getHighestEscapedChar();
    }

    public int getOutputBuffered() {
        return this.delegate.getOutputBuffered();
    }

    public JsonStreamContext getOutputContext() {
        return this.delegate.getOutputContext();
    }

    public Object getOutputTarget() {
        return this.delegate.getOutputTarget();
    }

    public PrettyPrinter getPrettyPrinter() {
        return this.delegate.getPrettyPrinter();
    }

    public FormatSchema getSchema() {
        return this.delegate.getSchema();
    }

    public boolean isClosed() {
        return this.delegate.isClosed();
    }

    public boolean isEnabled(JsonGenerator.Feature feature) {
        return this.delegate.isEnabled(feature);
    }

    public JsonGenerator overrideFormatFeatures(int i2, int i3) {
        this.delegate.overrideFormatFeatures(i2, i3);
        return this;
    }

    public JsonGenerator overrideStdFeatures(int i2, int i3) {
        this.delegate.overrideStdFeatures(i2, i3);
        return this;
    }

    public JsonGenerator setCharacterEscapes(CharacterEscapes characterEscapes) {
        this.delegate.setCharacterEscapes(characterEscapes);
        return this;
    }

    public JsonGenerator setCodec(ObjectCodec objectCodec) {
        this.delegate.setCodec(objectCodec);
        return this;
    }

    public void setCurrentValue(Object obj) {
        this.delegate.setCurrentValue(obj);
    }

    @Deprecated
    public JsonGenerator setFeatureMask(int i2) {
        this.delegate.setFeatureMask(i2);
        return this;
    }

    public JsonGenerator setHighestNonEscapedChar(int i2) {
        this.delegate.setHighestNonEscapedChar(i2);
        return this;
    }

    public JsonGenerator setPrettyPrinter(PrettyPrinter prettyPrinter) {
        this.delegate.setPrettyPrinter(prettyPrinter);
        return this;
    }

    public JsonGenerator setRootValueSeparator(SerializableString serializableString) {
        this.delegate.setRootValueSeparator(serializableString);
        return this;
    }

    public void setSchema(FormatSchema formatSchema) {
        this.delegate.setSchema(formatSchema);
    }

    public JsonGenerator useDefaultPrettyPrinter() {
        this.delegate.useDefaultPrettyPrinter();
        return this;
    }

    public Version version() {
        return this.delegate.version();
    }

    public void writeArray(double[] dArr, int i2, int i3) {
        this.delegate.writeArray(dArr, i2, i3);
    }

    public int writeBinary(Base64Variant base64Variant, InputStream inputStream, int i2) {
        return this.delegate.writeBinary(base64Variant, inputStream, i2);
    }

    public void writeBoolean(boolean z2) {
        this.delegate.writeBoolean(z2);
    }

    public void writeEmbeddedObject(Object obj) {
        this.delegate.writeEmbeddedObject(obj);
    }

    public void writeEndArray() {
        this.delegate.writeEndArray();
    }

    public void writeEndObject() {
        this.delegate.writeEndObject();
    }

    public void writeFieldId(long j2) {
        this.delegate.writeFieldId(j2);
    }

    public void writeFieldName(SerializableString serializableString) {
        this.delegate.writeFieldName(serializableString);
    }

    public void writeNull() {
        this.delegate.writeNull();
    }

    public void writeNumber(double d2) {
        this.delegate.writeNumber(d2);
    }

    public void writeObject(Object obj) {
        if (this.delegateCopyMethods) {
            this.delegate.writeObject(obj);
        } else if (obj == null) {
            writeNull();
        } else {
            ObjectCodec codec = getCodec();
            if (codec != null) {
                codec.writeValue(this, obj);
            } else {
                _writeSimpleObject(obj);
            }
        }
    }

    public void writeObjectId(Object obj) {
        this.delegate.writeObjectId(obj);
    }

    public void writeObjectRef(Object obj) {
        this.delegate.writeObjectRef(obj);
    }

    public void writeOmittedField(String str) {
        this.delegate.writeOmittedField(str);
    }

    public void writeRaw(char c3) {
        this.delegate.writeRaw(c3);
    }

    public void writeRawUTF8String(byte[] bArr, int i2, int i3) {
        this.delegate.writeRawUTF8String(bArr, i2, i3);
    }

    public void writeRawValue(String str) {
        this.delegate.writeRawValue(str);
    }

    public void writeStartArray() {
        this.delegate.writeStartArray();
    }

    public void writeStartObject() {
        this.delegate.writeStartObject();
    }

    public void writeString(SerializableString serializableString) {
        this.delegate.writeString(serializableString);
    }

    public void writeTree(TreeNode treeNode) {
        if (this.delegateCopyMethods) {
            this.delegate.writeTree(treeNode);
        } else if (treeNode == null) {
            writeNull();
        } else {
            ObjectCodec codec = getCodec();
            if (codec != null) {
                codec.writeTree(this, treeNode);
                return;
            }
            throw new IllegalStateException("No ObjectCodec defined");
        }
    }

    public void writeTypeId(Object obj) {
        this.delegate.writeTypeId(obj);
    }

    public void writeUTF8String(byte[] bArr, int i2, int i3) {
        this.delegate.writeUTF8String(bArr, i2, i3);
    }

    public JsonGeneratorDelegate(JsonGenerator jsonGenerator, boolean z2) {
        this.delegate = jsonGenerator;
        this.delegateCopyMethods = z2;
    }

    public void writeArray(int[] iArr, int i2, int i3) {
        this.delegate.writeArray(iArr, i2, i3);
    }

    public void writeBinary(Base64Variant base64Variant, byte[] bArr, int i2, int i3) {
        this.delegate.writeBinary(base64Variant, bArr, i2, i3);
    }

    public void writeFieldName(String str) {
        this.delegate.writeFieldName(str);
    }

    public void writeNumber(float f2) {
        this.delegate.writeNumber(f2);
    }

    public void writeRaw(SerializableString serializableString) {
        this.delegate.writeRaw(serializableString);
    }

    public void writeRawValue(String str, int i2, int i3) {
        this.delegate.writeRawValue(str, i2, i3);
    }

    public void writeStartArray(int i2) {
        this.delegate.writeStartArray(i2);
    }

    public void writeStartObject(Object obj) {
        this.delegate.writeStartObject(obj);
    }

    public void writeString(Reader reader, int i2) {
        this.delegate.writeString(reader, i2);
    }

    public void writeArray(long[] jArr, int i2, int i3) {
        this.delegate.writeArray(jArr, i2, i3);
    }

    public void writeNumber(int i2) {
        this.delegate.writeNumber(i2);
    }

    public void writeRaw(String str) {
        this.delegate.writeRaw(str);
    }

    public void writeRawValue(char[] cArr, int i2, int i3) {
        this.delegate.writeRawValue(cArr, i2, i3);
    }

    public void writeString(String str) {
        this.delegate.writeString(str);
    }

    public void writeNumber(long j2) {
        this.delegate.writeNumber(j2);
    }

    public void writeRaw(String str, int i2, int i3) {
        this.delegate.writeRaw(str, i2, i3);
    }

    public void writeString(char[] cArr, int i2, int i3) {
        this.delegate.writeString(cArr, i2, i3);
    }

    public void writeNumber(String str) {
        this.delegate.writeNumber(str);
    }

    public void writeRaw(char[] cArr, int i2, int i3) {
        this.delegate.writeRaw(cArr, i2, i3);
    }

    public void writeNumber(BigDecimal bigDecimal) {
        this.delegate.writeNumber(bigDecimal);
    }

    public void writeNumber(BigInteger bigInteger) {
        this.delegate.writeNumber(bigInteger);
    }

    public void writeNumber(short s2) {
        this.delegate.writeNumber(s2);
    }
}
