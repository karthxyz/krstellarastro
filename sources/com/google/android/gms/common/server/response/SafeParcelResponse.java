package com.google.android.gms.common.server.response;

import A.a;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.server.response.FastJsonResponse;
import com.google.android.gms.common.util.Base64Utils;
import com.google.android.gms.common.util.JsonUtils;
import com.google.android.gms.common.util.MapUtils;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

@KeepForSdk
@SafeParcelable.Class(creator = "SafeParcelResponseCreator")
public class SafeParcelResponse extends FastSafeParcelableJsonResponse {
    @KeepForSdk
    public static final Parcelable.Creator<SafeParcelResponse> CREATOR = new zaq();
    @SafeParcelable.VersionField(getter = "getVersionCode", id = 1)
    private final int zaa;
    @SafeParcelable.Field(getter = "getParcel", id = 2)
    private final Parcel zab;
    private final int zac;
    @SafeParcelable.Field(getter = "getFieldMappingDictionary", id = 3)
    private final zan zad;
    private final String zae;
    private int zaf;
    private int zag;

    @SafeParcelable.Constructor
    public SafeParcelResponse(@SafeParcelable.Param(id = 1) int i2, @SafeParcelable.Param(id = 2) Parcel parcel, @SafeParcelable.Param(id = 3) zan zan) {
        this.zaa = i2;
        this.zab = (Parcel) Preconditions.checkNotNull(parcel);
        this.zac = 2;
        this.zad = zan;
        this.zae = zan == null ? null : zan.zaa();
        this.zaf = 2;
    }

    @KeepForSdk
    public static <T extends FastJsonResponse & SafeParcelable> SafeParcelResponse from(T t2) {
        zan zan = new zan(t2.getClass());
        zaF(zan, t2);
        zan.zac();
        zan.zad();
        return new SafeParcelResponse((SafeParcelable) t2, zan, (String) Preconditions.checkNotNull(t2.getClass().getCanonicalName()));
    }

    private static void zaF(zan zan, FastJsonResponse fastJsonResponse) {
        Class<?> cls = fastJsonResponse.getClass();
        if (!zan.zaf(cls)) {
            Map<String, FastJsonResponse.Field<?, ?>> fieldMappings = fastJsonResponse.getFieldMappings();
            zan.zae(cls, fieldMappings);
            for (String str : fieldMappings.keySet()) {
                FastJsonResponse.Field field = fieldMappings.get(str);
                Class cls2 = field.zag;
                if (cls2 != null) {
                    try {
                        zaF(zan, (FastJsonResponse) cls2.newInstance());
                    } catch (InstantiationException e2) {
                        throw new IllegalStateException("Could not instantiate an object of type ".concat(String.valueOf(((Class) Preconditions.checkNotNull(field.zag)).getCanonicalName())), e2);
                    } catch (IllegalAccessException e3) {
                        throw new IllegalStateException("Could not access object of type ".concat(String.valueOf(((Class) Preconditions.checkNotNull(field.zag)).getCanonicalName())), e3);
                    }
                }
            }
        }
    }

    private final void zaG(FastJsonResponse.Field field) {
        if (field.zaf != -1) {
            Parcel parcel = this.zab;
            if (parcel != null) {
                int i2 = this.zaf;
                if (i2 == 0) {
                    this.zag = SafeParcelWriter.beginObjectHeader(parcel);
                    this.zaf = 1;
                } else if (i2 != 1) {
                    throw new IllegalStateException("Attempted to parse JSON with a SafeParcelResponse object that is already filled with data.");
                }
            } else {
                throw new IllegalStateException("Internal Parcel object is null.");
            }
        } else {
            throw new IllegalStateException("Field does not have a valid safe parcelable field id.");
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:73:0x020d, code lost:
        r11.append(r2);
        r11.append("\"");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:0x023a, code lost:
        r11.append(r2);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void zaH(java.lang.StringBuilder r11, java.util.Map r12, android.os.Parcel r13) {
        /*
            r10 = this;
            android.util.SparseArray r0 = new android.util.SparseArray
            r0.<init>()
            java.util.Set r12 = r12.entrySet()
            java.util.Iterator r12 = r12.iterator()
        L_0x000d:
            boolean r1 = r12.hasNext()
            if (r1 == 0) goto L_0x0027
            java.lang.Object r1 = r12.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getValue()
            com.google.android.gms.common.server.response.FastJsonResponse$Field r2 = (com.google.android.gms.common.server.response.FastJsonResponse.Field) r2
            int r2 = r2.getSafeParcelableFieldId()
            r0.put(r2, r1)
            goto L_0x000d
        L_0x0027:
            r12 = 123(0x7b, float:1.72E-43)
            r11.append(r12)
            int r12 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.validateObjectHeader(r13)
            r1 = 0
            r2 = r1
        L_0x0032:
            int r3 = r13.dataPosition()
            if (r3 >= r12) goto L_0x0268
            int r3 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.readHeader(r13)
            int r4 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.getFieldId(r3)
            java.lang.Object r4 = r0.get(r4)
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            if (r4 == 0) goto L_0x0032
            java.lang.String r5 = ","
            if (r2 == 0) goto L_0x004f
            r11.append(r5)
        L_0x004f:
            java.lang.Object r2 = r4.getKey()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r4 = r4.getValue()
            com.google.android.gms.common.server.response.FastJsonResponse$Field r4 = (com.google.android.gms.common.server.response.FastJsonResponse.Field) r4
            java.lang.String r6 = "\""
            r11.append(r6)
            r11.append(r2)
            java.lang.String r2 = "\":"
            r11.append(r2)
            boolean r2 = r4.zaj()
            r7 = 1
            if (r2 == 0) goto L_0x0122
            int r2 = r4.zac
            switch(r2) {
                case 0: goto L_0x0115;
                case 1: goto L_0x010c;
                case 2: goto L_0x00ff;
                case 3: goto L_0x00f2;
                case 4: goto L_0x00e5;
                case 5: goto L_0x00dc;
                case 6: goto L_0x00cf;
                case 7: goto L_0x00c6;
                case 8: goto L_0x00bd;
                case 9: goto L_0x00bd;
                case 10: goto L_0x0088;
                case 11: goto L_0x0080;
                default: goto L_0x0074;
            }
        L_0x0074:
            java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException
            java.lang.String r12 = "Unknown field out type = "
            java.lang.String r12 = A.a.n(r2, r12)
            r11.<init>(r12)
            throw r11
        L_0x0080:
            java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException
            java.lang.String r12 = "Method does not accept concrete type."
            r11.<init>(r12)
            throw r11
        L_0x0088:
            android.os.Bundle r2 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.createBundle(r13, r3)
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            java.util.Set r5 = r2.keySet()
            java.util.Iterator r5 = r5.iterator()
        L_0x0099:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L_0x00b3
            java.lang.Object r6 = r5.next()
            java.lang.String r6 = (java.lang.String) r6
            java.lang.String r8 = r2.getString(r6)
            java.lang.Object r8 = com.google.android.gms.common.internal.Preconditions.checkNotNull(r8)
            java.lang.String r8 = (java.lang.String) r8
            r3.put(r6, r8)
            goto L_0x0099
        L_0x00b3:
            java.lang.Object r2 = com.google.android.gms.common.server.response.FastJsonResponse.zaD(r4, r3)
        L_0x00b7:
            zaJ(r11, r4, r2)
        L_0x00ba:
            r2 = r7
            goto L_0x0032
        L_0x00bd:
            byte[] r2 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.createByteArray(r13, r3)
            java.lang.Object r2 = com.google.android.gms.common.server.response.FastJsonResponse.zaD(r4, r2)
            goto L_0x00b7
        L_0x00c6:
            java.lang.String r2 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.createString(r13, r3)
            java.lang.Object r2 = com.google.android.gms.common.server.response.FastJsonResponse.zaD(r4, r2)
            goto L_0x00b7
        L_0x00cf:
            boolean r2 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.readBoolean(r13, r3)
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            java.lang.Object r2 = com.google.android.gms.common.server.response.FastJsonResponse.zaD(r4, r2)
            goto L_0x00b7
        L_0x00dc:
            java.math.BigDecimal r2 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.createBigDecimal(r13, r3)
            java.lang.Object r2 = com.google.android.gms.common.server.response.FastJsonResponse.zaD(r4, r2)
            goto L_0x00b7
        L_0x00e5:
            double r2 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.readDouble(r13, r3)
            java.lang.Double r2 = java.lang.Double.valueOf(r2)
            java.lang.Object r2 = com.google.android.gms.common.server.response.FastJsonResponse.zaD(r4, r2)
            goto L_0x00b7
        L_0x00f2:
            float r2 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.readFloat(r13, r3)
            java.lang.Float r2 = java.lang.Float.valueOf(r2)
            java.lang.Object r2 = com.google.android.gms.common.server.response.FastJsonResponse.zaD(r4, r2)
            goto L_0x00b7
        L_0x00ff:
            long r2 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.readLong(r13, r3)
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            java.lang.Object r2 = com.google.android.gms.common.server.response.FastJsonResponse.zaD(r4, r2)
            goto L_0x00b7
        L_0x010c:
            java.math.BigInteger r2 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.createBigInteger(r13, r3)
            java.lang.Object r2 = com.google.android.gms.common.server.response.FastJsonResponse.zaD(r4, r2)
            goto L_0x00b7
        L_0x0115:
            int r2 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.readInt(r13, r3)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object r2 = com.google.android.gms.common.server.response.FastJsonResponse.zaD(r4, r2)
            goto L_0x00b7
        L_0x0122:
            boolean r2 = r4.zad
            if (r2 == 0) goto L_0x01a4
            java.lang.String r2 = "["
            r11.append(r2)
            int r2 = r4.zac
            switch(r2) {
                case 0: goto L_0x0196;
                case 1: goto L_0x018e;
                case 2: goto L_0x0186;
                case 3: goto L_0x017e;
                case 4: goto L_0x0176;
                case 5: goto L_0x016e;
                case 6: goto L_0x0166;
                case 7: goto L_0x015e;
                case 8: goto L_0x0156;
                case 9: goto L_0x0156;
                case 10: goto L_0x0156;
                case 11: goto L_0x0138;
                default: goto L_0x0130;
            }
        L_0x0130:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "Unknown field type out."
            r11.<init>(r12)
            throw r11
        L_0x0138:
            android.os.Parcel[] r2 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.createParcelArray(r13, r3)
            int r3 = r2.length
            r6 = r1
        L_0x013e:
            if (r6 >= r3) goto L_0x019d
            if (r6 <= 0) goto L_0x0145
            r11.append(r5)
        L_0x0145:
            r8 = r2[r6]
            r8.setDataPosition(r1)
            java.util.Map r8 = r4.zah()
            r9 = r2[r6]
            r10.zaH(r11, r8, r9)
            int r6 = r6 + 1
            goto L_0x013e
        L_0x0156:
            java.lang.UnsupportedOperationException r11 = new java.lang.UnsupportedOperationException
            java.lang.String r12 = "List of type BASE64, BASE64_URL_SAFE, or STRING_MAP is not supported"
            r11.<init>(r12)
            throw r11
        L_0x015e:
            java.lang.String[] r2 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.createStringArray(r13, r3)
            com.google.android.gms.common.util.ArrayUtils.writeStringArray(r11, r2)
            goto L_0x019d
        L_0x0166:
            boolean[] r2 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.createBooleanArray(r13, r3)
            com.google.android.gms.common.util.ArrayUtils.writeArray((java.lang.StringBuilder) r11, (boolean[]) r2)
            goto L_0x019d
        L_0x016e:
            java.math.BigDecimal[] r2 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.createBigDecimalArray(r13, r3)
            com.google.android.gms.common.util.ArrayUtils.writeArray((java.lang.StringBuilder) r11, (T[]) r2)
            goto L_0x019d
        L_0x0176:
            double[] r2 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.createDoubleArray(r13, r3)
            com.google.android.gms.common.util.ArrayUtils.writeArray((java.lang.StringBuilder) r11, (double[]) r2)
            goto L_0x019d
        L_0x017e:
            float[] r2 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.createFloatArray(r13, r3)
            com.google.android.gms.common.util.ArrayUtils.writeArray((java.lang.StringBuilder) r11, (float[]) r2)
            goto L_0x019d
        L_0x0186:
            long[] r2 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.createLongArray(r13, r3)
            com.google.android.gms.common.util.ArrayUtils.writeArray((java.lang.StringBuilder) r11, (long[]) r2)
            goto L_0x019d
        L_0x018e:
            java.math.BigInteger[] r2 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.createBigIntegerArray(r13, r3)
            com.google.android.gms.common.util.ArrayUtils.writeArray((java.lang.StringBuilder) r11, (T[]) r2)
            goto L_0x019d
        L_0x0196:
            int[] r2 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.createIntArray(r13, r3)
            com.google.android.gms.common.util.ArrayUtils.writeArray((java.lang.StringBuilder) r11, (int[]) r2)
        L_0x019d:
            java.lang.String r2 = "]"
        L_0x019f:
            r11.append(r2)
            goto L_0x00ba
        L_0x01a4:
            int r2 = r4.zac
            switch(r2) {
                case 0: goto L_0x025f;
                case 1: goto L_0x025a;
                case 2: goto L_0x0251;
                case 3: goto L_0x0248;
                case 4: goto L_0x023f;
                case 5: goto L_0x0236;
                case 6: goto L_0x022d;
                case 7: goto L_0x0221;
                case 8: goto L_0x0215;
                case 9: goto L_0x0202;
                case 10: goto L_0x01c1;
                case 11: goto L_0x01b1;
                default: goto L_0x01a9;
            }
        L_0x01a9:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "Unknown field type out"
            r11.<init>(r12)
            throw r11
        L_0x01b1:
            android.os.Parcel r2 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.createParcel(r13, r3)
            r2.setDataPosition(r1)
            java.util.Map r3 = r4.zah()
            r10.zaH(r11, r3, r2)
            goto L_0x00ba
        L_0x01c1:
            android.os.Bundle r2 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.createBundle(r13, r3)
            java.util.Set r3 = r2.keySet()
            java.lang.String r4 = "{"
            r11.append(r4)
            java.util.Iterator r3 = r3.iterator()
            r4 = r7
        L_0x01d3:
            boolean r8 = r3.hasNext()
            if (r8 == 0) goto L_0x01ff
            java.lang.Object r8 = r3.next()
            java.lang.String r8 = (java.lang.String) r8
            if (r4 != 0) goto L_0x01e4
            r11.append(r5)
        L_0x01e4:
            r11.append(r6)
            r11.append(r8)
            java.lang.String r4 = "\":\""
            r11.append(r4)
            java.lang.String r4 = r2.getString(r8)
            java.lang.String r4 = com.google.android.gms.common.util.JsonUtils.escapeString(r4)
            r11.append(r4)
            r11.append(r6)
            r4 = r1
            goto L_0x01d3
        L_0x01ff:
            java.lang.String r2 = "}"
            goto L_0x019f
        L_0x0202:
            byte[] r2 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.createByteArray(r13, r3)
            r11.append(r6)
            java.lang.String r2 = com.google.android.gms.common.util.Base64Utils.encodeUrlSafe(r2)
        L_0x020d:
            r11.append(r2)
            r11.append(r6)
            goto L_0x00ba
        L_0x0215:
            byte[] r2 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.createByteArray(r13, r3)
            r11.append(r6)
            java.lang.String r2 = com.google.android.gms.common.util.Base64Utils.encode(r2)
            goto L_0x020d
        L_0x0221:
            java.lang.String r2 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.createString(r13, r3)
            r11.append(r6)
            java.lang.String r2 = com.google.android.gms.common.util.JsonUtils.escapeString(r2)
            goto L_0x020d
        L_0x022d:
            boolean r2 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.readBoolean(r13, r3)
            r11.append(r2)
            goto L_0x00ba
        L_0x0236:
            java.math.BigDecimal r2 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.createBigDecimal(r13, r3)
        L_0x023a:
            r11.append(r2)
            goto L_0x00ba
        L_0x023f:
            double r2 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.readDouble(r13, r3)
            r11.append(r2)
            goto L_0x00ba
        L_0x0248:
            float r2 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.readFloat(r13, r3)
            r11.append(r2)
            goto L_0x00ba
        L_0x0251:
            long r2 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.readLong(r13, r3)
            r11.append(r2)
            goto L_0x00ba
        L_0x025a:
            java.math.BigInteger r2 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.createBigInteger(r13, r3)
            goto L_0x023a
        L_0x025f:
            int r2 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.readInt(r13, r3)
            r11.append(r2)
            goto L_0x00ba
        L_0x0268:
            int r0 = r13.dataPosition()
            if (r0 != r12) goto L_0x0274
            r12 = 125(0x7d, float:1.75E-43)
            r11.append(r12)
            return
        L_0x0274:
            com.google.android.gms.common.internal.safeparcel.SafeParcelReader$ParseException r11 = new com.google.android.gms.common.internal.safeparcel.SafeParcelReader$ParseException
            java.lang.String r0 = "Overread allowed size end="
            java.lang.String r12 = A.a.n(r12, r0)
            r11.<init>(r12, r13)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.server.response.SafeParcelResponse.zaH(java.lang.StringBuilder, java.util.Map, android.os.Parcel):void");
    }

    private static final void zaI(StringBuilder sb, int i2, Object obj) {
        switch (i2) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                sb.append(obj);
                return;
            case 7:
                sb.append("\"");
                sb.append(JsonUtils.escapeString(Preconditions.checkNotNull(obj).toString()));
                sb.append("\"");
                return;
            case 8:
                sb.append("\"");
                sb.append(Base64Utils.encode((byte[]) obj));
                sb.append("\"");
                return;
            case 9:
                sb.append("\"");
                sb.append(Base64Utils.encodeUrlSafe((byte[]) obj));
                sb.append("\"");
                return;
            case 10:
                MapUtils.writeStringMapToJson(sb, (HashMap) Preconditions.checkNotNull(obj));
                return;
            case 11:
                throw new IllegalArgumentException("Method does not accept concrete type.");
            default:
                throw new IllegalArgumentException(a.n(i2, "Unknown type = "));
        }
    }

    private static final void zaJ(StringBuilder sb, FastJsonResponse.Field field, Object obj) {
        if (field.zab) {
            ArrayList arrayList = (ArrayList) obj;
            sb.append("[");
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                if (i2 != 0) {
                    sb.append(",");
                }
                zaI(sb, field.zaa, arrayList.get(i2));
            }
            sb.append("]");
            return;
        }
        zaI(sb, field.zaa, obj);
    }

    public final <T extends FastJsonResponse> void addConcreteTypeArrayInternal(FastJsonResponse.Field field, String str, ArrayList<T> arrayList) {
        zaG(field);
        ArrayList arrayList2 = new ArrayList();
        ((ArrayList) Preconditions.checkNotNull(arrayList)).size();
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            arrayList2.add(((SafeParcelResponse) ((FastJsonResponse) arrayList.get(i2))).zaE());
        }
        SafeParcelWriter.writeParcelList(this.zab, field.getSafeParcelableFieldId(), arrayList2, true);
    }

    public final <T extends FastJsonResponse> void addConcreteTypeInternal(FastJsonResponse.Field field, String str, T t2) {
        zaG(field);
        SafeParcelWriter.writeParcel(this.zab, field.getSafeParcelableFieldId(), ((SafeParcelResponse) t2).zaE(), true);
    }

    public final Map<String, FastJsonResponse.Field<?, ?>> getFieldMappings() {
        zan zan = this.zad;
        if (zan == null) {
            return null;
        }
        return zan.zab((String) Preconditions.checkNotNull(this.zae));
    }

    public final Object getValueObject(String str) {
        throw new UnsupportedOperationException("Converting to JSON does not require this method.");
    }

    public final boolean isPrimitiveFieldSet(String str) {
        throw new UnsupportedOperationException("Converting to JSON does not require this method.");
    }

    public final void setBooleanInternal(FastJsonResponse.Field<?, ?> field, String str, boolean z2) {
        zaG(field);
        SafeParcelWriter.writeBoolean(this.zab, field.getSafeParcelableFieldId(), z2);
    }

    public final void setDecodedBytesInternal(FastJsonResponse.Field<?, ?> field, String str, byte[] bArr) {
        zaG(field);
        SafeParcelWriter.writeByteArray(this.zab, field.getSafeParcelableFieldId(), bArr, true);
    }

    public final void setIntegerInternal(FastJsonResponse.Field<?, ?> field, String str, int i2) {
        zaG(field);
        SafeParcelWriter.writeInt(this.zab, field.getSafeParcelableFieldId(), i2);
    }

    public final void setLongInternal(FastJsonResponse.Field<?, ?> field, String str, long j2) {
        zaG(field);
        SafeParcelWriter.writeLong(this.zab, field.getSafeParcelableFieldId(), j2);
    }

    public final void setStringInternal(FastJsonResponse.Field<?, ?> field, String str, String str2) {
        zaG(field);
        SafeParcelWriter.writeString(this.zab, field.getSafeParcelableFieldId(), str2, true);
    }

    public final void setStringMapInternal(FastJsonResponse.Field<?, ?> field, String str, Map<String, String> map) {
        zaG(field);
        Bundle bundle = new Bundle();
        for (String str2 : ((Map) Preconditions.checkNotNull(map)).keySet()) {
            bundle.putString(str2, map.get(str2));
        }
        SafeParcelWriter.writeBundle(this.zab, field.getSafeParcelableFieldId(), bundle, true);
    }

    public final void setStringsInternal(FastJsonResponse.Field<?, ?> field, String str, ArrayList<String> arrayList) {
        zaG(field);
        int size = ((ArrayList) Preconditions.checkNotNull(arrayList)).size();
        String[] strArr = new String[size];
        for (int i2 = 0; i2 < size; i2++) {
            strArr[i2] = arrayList.get(i2);
        }
        SafeParcelWriter.writeStringArray(this.zab, field.getSafeParcelableFieldId(), strArr, true);
    }

    public final String toString() {
        Preconditions.checkNotNull(this.zad, "Cannot convert to JSON on client side.");
        Parcel zaE = zaE();
        zaE.setDataPosition(0);
        StringBuilder sb = new StringBuilder(100);
        zaH(sb, (Map) Preconditions.checkNotNull(this.zad.zab((String) Preconditions.checkNotNull(this.zae))), zaE);
        return sb.toString();
    }

    public final void writeToParcel(Parcel parcel, int i2) {
        int i3 = this.zaa;
        int beginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeInt(parcel, 1, i3);
        SafeParcelWriter.writeParcel(parcel, 2, zaE(), false);
        SafeParcelWriter.writeParcelable(parcel, 3, this.zac != 0 ? this.zad : null, i2, false);
        SafeParcelWriter.finishObjectHeader(parcel, beginObjectHeader);
    }

    public final Parcel zaE() {
        int i2 = this.zaf;
        if (i2 != 0) {
            if (i2 == 1) {
                SafeParcelWriter.finishObjectHeader(this.zab, this.zag);
            }
            return this.zab;
        }
        int beginObjectHeader = SafeParcelWriter.beginObjectHeader(this.zab);
        this.zag = beginObjectHeader;
        SafeParcelWriter.finishObjectHeader(this.zab, beginObjectHeader);
        this.zaf = 2;
        return this.zab;
    }

    public final void zab(FastJsonResponse.Field field, String str, BigDecimal bigDecimal) {
        zaG(field);
        SafeParcelWriter.writeBigDecimal(this.zab, field.getSafeParcelableFieldId(), bigDecimal, true);
    }

    public final void zad(FastJsonResponse.Field field, String str, ArrayList arrayList) {
        zaG(field);
        int size = ((ArrayList) Preconditions.checkNotNull(arrayList)).size();
        BigDecimal[] bigDecimalArr = new BigDecimal[size];
        for (int i2 = 0; i2 < size; i2++) {
            bigDecimalArr[i2] = (BigDecimal) arrayList.get(i2);
        }
        SafeParcelWriter.writeBigDecimalArray(this.zab, field.getSafeParcelableFieldId(), bigDecimalArr, true);
    }

    public final void zaf(FastJsonResponse.Field field, String str, BigInteger bigInteger) {
        zaG(field);
        SafeParcelWriter.writeBigInteger(this.zab, field.getSafeParcelableFieldId(), bigInteger, true);
    }

    public final void zah(FastJsonResponse.Field field, String str, ArrayList arrayList) {
        zaG(field);
        int size = ((ArrayList) Preconditions.checkNotNull(arrayList)).size();
        BigInteger[] bigIntegerArr = new BigInteger[size];
        for (int i2 = 0; i2 < size; i2++) {
            bigIntegerArr[i2] = (BigInteger) arrayList.get(i2);
        }
        SafeParcelWriter.writeBigIntegerArray(this.zab, field.getSafeParcelableFieldId(), bigIntegerArr, true);
    }

    public final void zak(FastJsonResponse.Field field, String str, ArrayList arrayList) {
        zaG(field);
        int size = ((ArrayList) Preconditions.checkNotNull(arrayList)).size();
        boolean[] zArr = new boolean[size];
        for (int i2 = 0; i2 < size; i2++) {
            zArr[i2] = ((Boolean) arrayList.get(i2)).booleanValue();
        }
        SafeParcelWriter.writeBooleanArray(this.zab, field.getSafeParcelableFieldId(), zArr, true);
    }

    public final void zan(FastJsonResponse.Field field, String str, double d2) {
        zaG(field);
        SafeParcelWriter.writeDouble(this.zab, field.getSafeParcelableFieldId(), d2);
    }

    public final void zap(FastJsonResponse.Field field, String str, ArrayList arrayList) {
        zaG(field);
        int size = ((ArrayList) Preconditions.checkNotNull(arrayList)).size();
        double[] dArr = new double[size];
        for (int i2 = 0; i2 < size; i2++) {
            dArr[i2] = ((Double) arrayList.get(i2)).doubleValue();
        }
        SafeParcelWriter.writeDoubleArray(this.zab, field.getSafeParcelableFieldId(), dArr, true);
    }

    public final void zar(FastJsonResponse.Field field, String str, float f2) {
        zaG(field);
        SafeParcelWriter.writeFloat(this.zab, field.getSafeParcelableFieldId(), f2);
    }

    public final void zat(FastJsonResponse.Field field, String str, ArrayList arrayList) {
        zaG(field);
        int size = ((ArrayList) Preconditions.checkNotNull(arrayList)).size();
        float[] fArr = new float[size];
        for (int i2 = 0; i2 < size; i2++) {
            fArr[i2] = ((Float) arrayList.get(i2)).floatValue();
        }
        SafeParcelWriter.writeFloatArray(this.zab, field.getSafeParcelableFieldId(), fArr, true);
    }

    public final void zaw(FastJsonResponse.Field field, String str, ArrayList arrayList) {
        zaG(field);
        int size = ((ArrayList) Preconditions.checkNotNull(arrayList)).size();
        int[] iArr = new int[size];
        for (int i2 = 0; i2 < size; i2++) {
            iArr[i2] = ((Integer) arrayList.get(i2)).intValue();
        }
        SafeParcelWriter.writeIntArray(this.zab, field.getSafeParcelableFieldId(), iArr, true);
    }

    public final void zaz(FastJsonResponse.Field field, String str, ArrayList arrayList) {
        zaG(field);
        int size = ((ArrayList) Preconditions.checkNotNull(arrayList)).size();
        long[] jArr = new long[size];
        for (int i2 = 0; i2 < size; i2++) {
            jArr[i2] = ((Long) arrayList.get(i2)).longValue();
        }
        SafeParcelWriter.writeLongArray(this.zab, field.getSafeParcelableFieldId(), jArr, true);
    }

    private SafeParcelResponse(SafeParcelable safeParcelable, zan zan, String str) {
        this.zaa = 1;
        Parcel obtain = Parcel.obtain();
        this.zab = obtain;
        safeParcelable.writeToParcel(obtain, 0);
        this.zac = 1;
        this.zad = (zan) Preconditions.checkNotNull(zan);
        this.zae = (String) Preconditions.checkNotNull(str);
        this.zaf = 2;
    }

    public SafeParcelResponse(zan zan, String str) {
        this.zaa = 1;
        this.zab = Parcel.obtain();
        this.zac = 0;
        this.zad = (zan) Preconditions.checkNotNull(zan);
        this.zae = (String) Preconditions.checkNotNull(str);
        this.zaf = 0;
    }
}
