package androidx.lifecycle;

import android.os.Binder;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import androidx.activity.f;
import j0.C0350c;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;

public final class L {

    /* renamed from: f  reason: collision with root package name */
    public static final Class[] f3415f = {Boolean.TYPE, boolean[].class, Double.TYPE, double[].class, Integer.TYPE, int[].class, Long.TYPE, long[].class, String.class, String[].class, Binder.class, Bundle.class, Byte.TYPE, byte[].class, Character.TYPE, char[].class, CharSequence.class, CharSequence[].class, ArrayList.class, Float.TYPE, float[].class, Parcelable.class, Parcelable[].class, Serializable.class, Short.TYPE, short[].class, SparseArray.class, Size.class, SizeF.class};

    /* renamed from: a  reason: collision with root package name */
    public final LinkedHashMap f3416a;

    /* renamed from: b  reason: collision with root package name */
    public final LinkedHashMap f3417b;

    /* renamed from: c  reason: collision with root package name */
    public final LinkedHashMap f3418c;

    /* renamed from: d  reason: collision with root package name */
    public final LinkedHashMap f3419d;

    /* renamed from: e  reason: collision with root package name */
    public final C0350c f3420e;

    public L() {
        this.f3416a = new LinkedHashMap();
        this.f3417b = new LinkedHashMap();
        this.f3418c = new LinkedHashMap();
        this.f3419d = new LinkedHashMap();
        this.f3420e = new f(this, 1);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v3, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v2, resolved type: androidx.lifecycle.B} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static android.os.Bundle a(androidx.lifecycle.L r11) {
        /*
            r0 = 2
            r1 = 0
            r2 = 1
            java.lang.String r3 = "this$0"
            f1.g.e(r11, r3)
            java.util.LinkedHashMap r3 = r11.f3417b
            java.lang.String r4 = "<this>"
            f1.g.e(r3, r4)
            int r4 = r3.size()
            if (r4 == 0) goto L_0x0022
            if (r4 == r2) goto L_0x001d
            java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
            r4.<init>(r3)
            goto L_0x0024
        L_0x001d:
            java.util.Map r4 = U0.r.I(r3)
            goto L_0x0024
        L_0x0022:
            U0.o r4 = U0.o.f1788c
        L_0x0024:
            java.util.Set r3 = r4.entrySet()
            java.util.Iterator r3 = r3.iterator()
        L_0x002c:
            boolean r4 = r3.hasNext()
            java.util.LinkedHashMap r5 = r11.f3416a
            r6 = 0
            if (r4 == 0) goto L_0x00a4
            java.lang.Object r4 = r3.next()
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            java.lang.Object r7 = r4.getKey()
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r4 = r4.getValue()
            j0.c r4 = (j0.C0350c) r4
            android.os.Bundle r4 = r4.a()
            java.lang.String r8 = "key"
            f1.g.e(r7, r8)
            if (r4 != 0) goto L_0x0053
            goto L_0x0065
        L_0x0053:
            java.lang.Class[] r8 = f3415f
            r9 = r1
        L_0x0056:
            r10 = 29
            if (r9 >= r10) goto L_0x0087
            r10 = r8[r9]
            f1.g.b(r10)
            boolean r10 = r10.isInstance(r4)
            if (r10 == 0) goto L_0x0085
        L_0x0065:
            java.util.LinkedHashMap r8 = r11.f3418c
            java.lang.Object r8 = r8.get(r7)
            boolean r9 = r8 instanceof androidx.lifecycle.B
            if (r9 == 0) goto L_0x0072
            r6 = r8
            androidx.lifecycle.B r6 = (androidx.lifecycle.B) r6
        L_0x0072:
            if (r6 == 0) goto L_0x0078
            r6.i(r4)
            goto L_0x007b
        L_0x0078:
            r5.put(r7, r4)
        L_0x007b:
            java.util.LinkedHashMap r4 = r11.f3419d
            java.lang.Object r4 = r4.get(r7)
            com.google.common.math.a.n(r4)
            goto L_0x002c
        L_0x0085:
            int r9 = r9 + r2
            goto L_0x0056
        L_0x0087:
            java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Can't put value with type "
            r0.<init>(r1)
            java.lang.Class r1 = r4.getClass()
            r0.append(r1)
            java.lang.String r1 = " into saved state"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r11.<init>(r0)
            throw r11
        L_0x00a4:
            java.util.Set r11 = r5.keySet()
            java.util.ArrayList r3 = new java.util.ArrayList
            int r4 = r11.size()
            r3.<init>(r4)
            java.util.ArrayList r4 = new java.util.ArrayList
            int r7 = r3.size()
            r4.<init>(r7)
            java.util.Iterator r11 = r11.iterator()
        L_0x00be:
            boolean r7 = r11.hasNext()
            if (r7 == 0) goto L_0x00d5
            java.lang.Object r7 = r11.next()
            java.lang.String r7 = (java.lang.String) r7
            r3.add(r7)
            java.lang.Object r7 = r5.get(r7)
            r4.add(r7)
            goto L_0x00be
        L_0x00d5:
            T0.d r11 = new T0.d
            java.lang.String r5 = "keys"
            r11.<init>(r5, r3)
            T0.d r3 = new T0.d
            java.lang.String r5 = "values"
            r3.<init>(r5, r4)
            T0.d[] r4 = new T0.d[r0]
            r4[r1] = r11
            r4[r2] = r3
            android.os.Bundle r11 = new android.os.Bundle
            r11.<init>(r0)
        L_0x00ee:
            if (r1 >= r0) goto L_0x02a7
            r3 = r4[r1]
            java.lang.Object r5 = r3.f1769c
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r3 = r3.f1770d
            if (r3 != 0) goto L_0x00ff
            r11.putString(r5, r6)
            goto L_0x027f
        L_0x00ff:
            boolean r7 = r3 instanceof java.lang.Boolean
            if (r7 == 0) goto L_0x010e
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            r11.putBoolean(r5, r3)
            goto L_0x027f
        L_0x010e:
            boolean r7 = r3 instanceof java.lang.Byte
            if (r7 == 0) goto L_0x011d
            java.lang.Number r3 = (java.lang.Number) r3
            byte r3 = r3.byteValue()
            r11.putByte(r5, r3)
            goto L_0x027f
        L_0x011d:
            boolean r7 = r3 instanceof java.lang.Character
            if (r7 == 0) goto L_0x012c
            java.lang.Character r3 = (java.lang.Character) r3
            char r3 = r3.charValue()
            r11.putChar(r5, r3)
            goto L_0x027f
        L_0x012c:
            boolean r7 = r3 instanceof java.lang.Double
            if (r7 == 0) goto L_0x013b
            java.lang.Number r3 = (java.lang.Number) r3
            double r7 = r3.doubleValue()
            r11.putDouble(r5, r7)
            goto L_0x027f
        L_0x013b:
            boolean r7 = r3 instanceof java.lang.Float
            if (r7 == 0) goto L_0x014a
            java.lang.Number r3 = (java.lang.Number) r3
            float r3 = r3.floatValue()
            r11.putFloat(r5, r3)
            goto L_0x027f
        L_0x014a:
            boolean r7 = r3 instanceof java.lang.Integer
            if (r7 == 0) goto L_0x0159
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            r11.putInt(r5, r3)
            goto L_0x027f
        L_0x0159:
            boolean r7 = r3 instanceof java.lang.Long
            if (r7 == 0) goto L_0x0168
            java.lang.Number r3 = (java.lang.Number) r3
            long r7 = r3.longValue()
            r11.putLong(r5, r7)
            goto L_0x027f
        L_0x0168:
            boolean r7 = r3 instanceof java.lang.Short
            if (r7 == 0) goto L_0x0177
            java.lang.Number r3 = (java.lang.Number) r3
            short r3 = r3.shortValue()
            r11.putShort(r5, r3)
            goto L_0x027f
        L_0x0177:
            boolean r7 = r3 instanceof android.os.Bundle
            if (r7 == 0) goto L_0x0182
            android.os.Bundle r3 = (android.os.Bundle) r3
            r11.putBundle(r5, r3)
            goto L_0x027f
        L_0x0182:
            boolean r7 = r3 instanceof java.lang.CharSequence
            if (r7 == 0) goto L_0x018d
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            r11.putCharSequence(r5, r3)
            goto L_0x027f
        L_0x018d:
            boolean r7 = r3 instanceof android.os.Parcelable
            if (r7 == 0) goto L_0x0198
            android.os.Parcelable r3 = (android.os.Parcelable) r3
            r11.putParcelable(r5, r3)
            goto L_0x027f
        L_0x0198:
            boolean r7 = r3 instanceof boolean[]
            if (r7 == 0) goto L_0x01a3
            boolean[] r3 = (boolean[]) r3
            r11.putBooleanArray(r5, r3)
            goto L_0x027f
        L_0x01a3:
            boolean r7 = r3 instanceof byte[]
            if (r7 == 0) goto L_0x01ae
            byte[] r3 = (byte[]) r3
            r11.putByteArray(r5, r3)
            goto L_0x027f
        L_0x01ae:
            boolean r7 = r3 instanceof char[]
            if (r7 == 0) goto L_0x01b9
            char[] r3 = (char[]) r3
            r11.putCharArray(r5, r3)
            goto L_0x027f
        L_0x01b9:
            boolean r7 = r3 instanceof double[]
            if (r7 == 0) goto L_0x01c4
            double[] r3 = (double[]) r3
            r11.putDoubleArray(r5, r3)
            goto L_0x027f
        L_0x01c4:
            boolean r7 = r3 instanceof float[]
            if (r7 == 0) goto L_0x01cf
            float[] r3 = (float[]) r3
            r11.putFloatArray(r5, r3)
            goto L_0x027f
        L_0x01cf:
            boolean r7 = r3 instanceof int[]
            if (r7 == 0) goto L_0x01da
            int[] r3 = (int[]) r3
            r11.putIntArray(r5, r3)
            goto L_0x027f
        L_0x01da:
            boolean r7 = r3 instanceof long[]
            if (r7 == 0) goto L_0x01e5
            long[] r3 = (long[]) r3
            r11.putLongArray(r5, r3)
            goto L_0x027f
        L_0x01e5:
            boolean r7 = r3 instanceof short[]
            if (r7 == 0) goto L_0x01f0
            short[] r3 = (short[]) r3
            r11.putShortArray(r5, r3)
            goto L_0x027f
        L_0x01f0:
            boolean r7 = r3 instanceof java.lang.Object[]
            r8 = 34
            java.lang.String r9 = " for key \""
            if (r7 == 0) goto L_0x025d
            java.lang.Class r7 = r3.getClass()
            java.lang.Class r7 = r7.getComponentType()
            f1.g.b(r7)
            java.lang.Class<android.os.Parcelable> r10 = android.os.Parcelable.class
            boolean r10 = r10.isAssignableFrom(r7)
            if (r10 == 0) goto L_0x0212
            android.os.Parcelable[] r3 = (android.os.Parcelable[]) r3
            r11.putParcelableArray(r5, r3)
            goto L_0x027f
        L_0x0212:
            java.lang.Class<java.lang.String> r10 = java.lang.String.class
            boolean r10 = r10.isAssignableFrom(r7)
            if (r10 == 0) goto L_0x0220
            java.lang.String[] r3 = (java.lang.String[]) r3
            r11.putStringArray(r5, r3)
            goto L_0x027f
        L_0x0220:
            java.lang.Class<java.lang.CharSequence> r10 = java.lang.CharSequence.class
            boolean r10 = r10.isAssignableFrom(r7)
            if (r10 == 0) goto L_0x022e
            java.lang.CharSequence[] r3 = (java.lang.CharSequence[]) r3
            r11.putCharSequenceArray(r5, r3)
            goto L_0x027f
        L_0x022e:
            java.lang.Class<java.io.Serializable> r10 = java.io.Serializable.class
            boolean r10 = r10.isAssignableFrom(r7)
            if (r10 == 0) goto L_0x023c
        L_0x0236:
            java.io.Serializable r3 = (java.io.Serializable) r3
            r11.putSerializable(r5, r3)
            goto L_0x027f
        L_0x023c:
            java.lang.String r11 = r7.getCanonicalName()
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Illegal value array type "
            r1.<init>(r2)
            r1.append(r11)
            r1.append(r9)
            r1.append(r5)
            r1.append(r8)
            java.lang.String r11 = r1.toString()
            r0.<init>(r11)
            throw r0
        L_0x025d:
            boolean r7 = r3 instanceof java.io.Serializable
            if (r7 == 0) goto L_0x0262
            goto L_0x0236
        L_0x0262:
            boolean r7 = r3 instanceof android.os.IBinder
            if (r7 == 0) goto L_0x026c
            android.os.IBinder r3 = (android.os.IBinder) r3
            r11.putBinder(r5, r3)
            goto L_0x027f
        L_0x026c:
            boolean r7 = r3 instanceof android.util.Size
            if (r7 == 0) goto L_0x0276
            android.util.Size r3 = (android.util.Size) r3
            G.c.a(r11, r5, r3)
            goto L_0x027f
        L_0x0276:
            boolean r7 = r3 instanceof android.util.SizeF
            if (r7 == 0) goto L_0x0282
            android.util.SizeF r3 = (android.util.SizeF) r3
            G.c.b(r11, r5, r3)
        L_0x027f:
            int r1 = r1 + r2
            goto L_0x00ee
        L_0x0282:
            java.lang.Class r11 = r3.getClass()
            java.lang.String r11 = r11.getCanonicalName()
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Illegal value type "
            r1.<init>(r2)
            r1.append(r11)
            r1.append(r9)
            r1.append(r5)
            r1.append(r8)
            java.lang.String r11 = r1.toString()
            r0.<init>(r11)
            throw r0
        L_0x02a7:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.L.a(androidx.lifecycle.L):android.os.Bundle");
    }

    public L(HashMap hashMap) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.f3416a = linkedHashMap;
        this.f3417b = new LinkedHashMap();
        this.f3418c = new LinkedHashMap();
        this.f3419d = new LinkedHashMap();
        this.f3420e = new f(this, 1);
        linkedHashMap.putAll(hashMap);
    }
}
