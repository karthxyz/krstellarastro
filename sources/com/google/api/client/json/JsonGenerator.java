package com.google.api.client.json;

import java.io.Closeable;
import java.io.Flushable;
import java.math.BigDecimal;
import java.math.BigInteger;

public abstract class JsonGenerator implements Closeable, Flushable {
    public abstract void close();

    public void enablePrettyPrint() {
    }

    public abstract void flush();

    public abstract JsonFactory getFactory();

    public final void serialize(Object obj) {
        serialize(false, obj);
    }

    public abstract void writeBoolean(boolean z2);

    public abstract void writeEndArray();

    public abstract void writeEndObject();

    public abstract void writeFieldName(String str);

    public abstract void writeNull();

    public abstract void writeNumber(double d2);

    public abstract void writeNumber(float f2);

    public abstract void writeNumber(int i2);

    public abstract void writeNumber(long j2);

    public abstract void writeNumber(String str);

    public abstract void writeNumber(BigDecimal bigDecimal);

    public abstract void writeNumber(BigInteger bigInteger);

    public abstract void writeStartArray();

    public abstract void writeStartObject();

    public abstract void writeString(String str);

    /* JADX WARNING: Code restructure failed: missing block: B:65:0x0100, code lost:
        if (r9 == null) goto L_0x000d;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void serialize(boolean r9, java.lang.Object r10) {
        /*
            r8 = this;
            if (r10 != 0) goto L_0x0003
            return
        L_0x0003:
            java.lang.Class r0 = r10.getClass()
            boolean r1 = com.google.api.client.util.Data.isNull(r10)
            if (r1 == 0) goto L_0x0012
        L_0x000d:
            r8.writeNull()
            goto L_0x015d
        L_0x0012:
            boolean r1 = r10 instanceof java.lang.String
            if (r1 == 0) goto L_0x001d
            java.lang.String r10 = (java.lang.String) r10
            r8.writeString(r10)
            goto L_0x015d
        L_0x001d:
            boolean r1 = r10 instanceof java.lang.Number
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L_0x00a5
            if (r9 == 0) goto L_0x002e
            java.lang.String r9 = r10.toString()
        L_0x0029:
            r8.writeString(r9)
            goto L_0x015d
        L_0x002e:
            boolean r9 = r10 instanceof java.math.BigDecimal
            if (r9 == 0) goto L_0x0039
            java.math.BigDecimal r10 = (java.math.BigDecimal) r10
            r8.writeNumber((java.math.BigDecimal) r10)
            goto L_0x015d
        L_0x0039:
            boolean r9 = r10 instanceof java.math.BigInteger
            if (r9 == 0) goto L_0x0044
            java.math.BigInteger r10 = (java.math.BigInteger) r10
            r8.writeNumber((java.math.BigInteger) r10)
            goto L_0x015d
        L_0x0044:
            boolean r9 = r10 instanceof java.lang.Long
            if (r9 == 0) goto L_0x0053
            java.lang.Long r10 = (java.lang.Long) r10
            long r9 = r10.longValue()
            r8.writeNumber((long) r9)
            goto L_0x015d
        L_0x0053:
            boolean r9 = r10 instanceof java.lang.Float
            if (r9 == 0) goto L_0x0072
            java.lang.Number r10 = (java.lang.Number) r10
            float r9 = r10.floatValue()
            boolean r10 = java.lang.Float.isInfinite(r9)
            if (r10 != 0) goto L_0x006a
            boolean r10 = java.lang.Float.isNaN(r9)
            if (r10 != 0) goto L_0x006a
            r2 = r3
        L_0x006a:
            com.google.api.client.util.Preconditions.checkArgument(r2)
            r8.writeNumber((float) r9)
            goto L_0x015d
        L_0x0072:
            boolean r9 = r10 instanceof java.lang.Integer
            if (r9 != 0) goto L_0x009a
            boolean r9 = r10 instanceof java.lang.Short
            if (r9 != 0) goto L_0x009a
            boolean r9 = r10 instanceof java.lang.Byte
            if (r9 == 0) goto L_0x007f
            goto L_0x009a
        L_0x007f:
            java.lang.Number r10 = (java.lang.Number) r10
            double r9 = r10.doubleValue()
            boolean r0 = java.lang.Double.isInfinite(r9)
            if (r0 != 0) goto L_0x0092
            boolean r0 = java.lang.Double.isNaN(r9)
            if (r0 != 0) goto L_0x0092
            r2 = r3
        L_0x0092:
            com.google.api.client.util.Preconditions.checkArgument(r2)
            r8.writeNumber((double) r9)
            goto L_0x015d
        L_0x009a:
            java.lang.Number r10 = (java.lang.Number) r10
            int r9 = r10.intValue()
            r8.writeNumber((int) r9)
            goto L_0x015d
        L_0x00a5:
            boolean r1 = r10 instanceof java.lang.Boolean
            if (r1 == 0) goto L_0x00b4
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r9 = r10.booleanValue()
            r8.writeBoolean(r9)
            goto L_0x015d
        L_0x00b4:
            boolean r1 = r10 instanceof com.google.api.client.util.DateTime
            if (r1 == 0) goto L_0x00c0
            com.google.api.client.util.DateTime r10 = (com.google.api.client.util.DateTime) r10
            java.lang.String r9 = r10.toStringRfc3339()
            goto L_0x0029
        L_0x00c0:
            boolean r1 = r10 instanceof java.lang.Iterable
            if (r1 != 0) goto L_0x00ca
            boolean r1 = r0.isArray()
            if (r1 == 0) goto L_0x00f0
        L_0x00ca:
            boolean r1 = r10 instanceof java.util.Map
            if (r1 != 0) goto L_0x00f0
            boolean r1 = r10 instanceof com.google.api.client.util.GenericData
            if (r1 != 0) goto L_0x00f0
            r8.writeStartArray()
            java.lang.Iterable r10 = com.google.api.client.util.Types.iterableOf(r10)
            java.util.Iterator r10 = r10.iterator()
        L_0x00dd:
            boolean r0 = r10.hasNext()
            if (r0 == 0) goto L_0x00eb
            java.lang.Object r0 = r10.next()
            r8.serialize(r9, r0)
            goto L_0x00dd
        L_0x00eb:
            r8.writeEndArray()
            goto L_0x015d
        L_0x00f0:
            boolean r1 = r0.isEnum()
            if (r1 == 0) goto L_0x0104
            java.lang.Enum r10 = (java.lang.Enum) r10
            com.google.api.client.util.FieldInfo r9 = com.google.api.client.util.FieldInfo.of((java.lang.Enum<?>) r10)
            java.lang.String r9 = r9.getName()
            if (r9 != 0) goto L_0x0029
            goto L_0x000d
        L_0x0104:
            r8.writeStartObject()
            boolean r1 = r10 instanceof java.util.Map
            if (r1 == 0) goto L_0x0111
            boolean r1 = r10 instanceof com.google.api.client.util.GenericData
            if (r1 != 0) goto L_0x0111
            r1 = r3
            goto L_0x0112
        L_0x0111:
            r1 = r2
        L_0x0112:
            if (r1 == 0) goto L_0x0116
            r0 = 0
            goto L_0x011a
        L_0x0116:
            com.google.api.client.util.ClassInfo r0 = com.google.api.client.util.ClassInfo.of(r0)
        L_0x011a:
            java.util.Map r10 = com.google.api.client.util.Data.mapOf(r10)
            java.util.Set r10 = r10.entrySet()
            java.util.Iterator r10 = r10.iterator()
        L_0x0126:
            boolean r4 = r10.hasNext()
            if (r4 == 0) goto L_0x015a
            java.lang.Object r4 = r10.next()
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            java.lang.Object r5 = r4.getValue()
            if (r5 == 0) goto L_0x0126
            java.lang.Object r4 = r4.getKey()
            java.lang.String r4 = (java.lang.String) r4
            if (r1 == 0) goto L_0x0142
            r6 = r9
            goto L_0x0153
        L_0x0142:
            java.lang.reflect.Field r6 = r0.getField(r4)
            if (r6 == 0) goto L_0x0152
            java.lang.Class<com.google.api.client.json.JsonString> r7 = com.google.api.client.json.JsonString.class
            java.lang.annotation.Annotation r6 = r6.getAnnotation(r7)
            if (r6 == 0) goto L_0x0152
            r6 = r3
            goto L_0x0153
        L_0x0152:
            r6 = r2
        L_0x0153:
            r8.writeFieldName(r4)
            r8.serialize(r6, r5)
            goto L_0x0126
        L_0x015a:
            r8.writeEndObject()
        L_0x015d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.api.client.json.JsonGenerator.serialize(boolean, java.lang.Object):void");
    }
}
