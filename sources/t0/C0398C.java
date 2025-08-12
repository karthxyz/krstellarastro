package t0;

import androidx.lifecycle.B;
import f1.d;
import f1.g;
import f1.l;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: t0.C  reason: case insensitive filesystem */
public final class C0398C {

    /* renamed from: b  reason: collision with root package name */
    public static final C0397B f5423b = new C0397B(1);

    /* renamed from: c  reason: collision with root package name */
    public static final C0397B f5424c = new C0397B(0);

    /* renamed from: a  reason: collision with root package name */
    public final Object f5425a;

    public C0398C() {
        this.f5425a = new LinkedHashMap();
    }

    public void a(HashMap hashMap) {
        Object[] objArr;
        g.e(hashMap, "values");
        for (Map.Entry entry : hashMap.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            g.e(str, "key");
            LinkedHashMap linkedHashMap = (LinkedHashMap) this.f5425a;
            if (value == null) {
                value = null;
            } else {
                d a3 = l.a(value.getClass());
                if (!g.a(a3, l.a(Boolean.TYPE)) && !g.a(a3, l.a(Byte.TYPE)) && !g.a(a3, l.a(Integer.TYPE)) && !g.a(a3, l.a(Long.TYPE)) && !g.a(a3, l.a(Float.TYPE)) && !g.a(a3, l.a(Double.TYPE)) && !g.a(a3, l.a(String.class)) && !g.a(a3, l.a(Boolean[].class)) && !g.a(a3, l.a(Byte[].class)) && !g.a(a3, l.a(Integer[].class)) && !g.a(a3, l.a(Long[].class)) && !g.a(a3, l.a(Float[].class)) && !g.a(a3, l.a(Double[].class)) && !g.a(a3, l.a(String[].class))) {
                    int i2 = 0;
                    if (g.a(a3, l.a(boolean[].class))) {
                        boolean[] zArr = (boolean[]) value;
                        String str2 = C0414j.f5479a;
                        int length = zArr.length;
                        objArr = new Boolean[length];
                        while (i2 < length) {
                            objArr[i2] = Boolean.valueOf(zArr[i2]);
                            i2++;
                        }
                    } else if (g.a(a3, l.a(byte[].class))) {
                        byte[] bArr = (byte[]) value;
                        String str3 = C0414j.f5479a;
                        int length2 = bArr.length;
                        objArr = new Byte[length2];
                        while (i2 < length2) {
                            objArr[i2] = Byte.valueOf(bArr[i2]);
                            i2++;
                        }
                    } else if (g.a(a3, l.a(int[].class))) {
                        int[] iArr = (int[]) value;
                        String str4 = C0414j.f5479a;
                        int length3 = iArr.length;
                        objArr = new Integer[length3];
                        while (i2 < length3) {
                            objArr[i2] = Integer.valueOf(iArr[i2]);
                            i2++;
                        }
                    } else if (g.a(a3, l.a(long[].class))) {
                        long[] jArr = (long[]) value;
                        String str5 = C0414j.f5479a;
                        int length4 = jArr.length;
                        objArr = new Long[length4];
                        while (i2 < length4) {
                            objArr[i2] = Long.valueOf(jArr[i2]);
                            i2++;
                        }
                    } else if (g.a(a3, l.a(float[].class))) {
                        float[] fArr = (float[]) value;
                        String str6 = C0414j.f5479a;
                        int length5 = fArr.length;
                        objArr = new Float[length5];
                        while (i2 < length5) {
                            objArr[i2] = Float.valueOf(fArr[i2]);
                            i2++;
                        }
                    } else if (g.a(a3, l.a(double[].class))) {
                        double[] dArr = (double[]) value;
                        String str7 = C0414j.f5479a;
                        int length6 = dArr.length;
                        objArr = new Double[length6];
                        while (i2 < length6) {
                            objArr[i2] = Double.valueOf(dArr[i2]);
                            i2++;
                        }
                    } else {
                        throw new IllegalArgumentException("Key " + str + " has invalid type " + a3);
                    }
                    value = objArr;
                }
            }
            linkedHashMap.put(str, value);
        }
    }

    public C0398C(B b3, r.l lVar) {
        this.f5425a = lVar;
    }
}
