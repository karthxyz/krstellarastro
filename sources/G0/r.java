package g0;

import f1.g;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import k0.d;
import k0.e;

public final class r implements e, d {

    /* renamed from: q  reason: collision with root package name */
    public static final TreeMap f4989q = new TreeMap();

    /* renamed from: c  reason: collision with root package name */
    public final int f4990c;

    /* renamed from: d  reason: collision with root package name */
    public volatile String f4991d;

    /* renamed from: f  reason: collision with root package name */
    public final long[] f4992f;
    public final double[] g;

    /* renamed from: i  reason: collision with root package name */
    public final String[] f4993i;

    /* renamed from: j  reason: collision with root package name */
    public final byte[][] f4994j;

    /* renamed from: o  reason: collision with root package name */
    public final int[] f4995o;

    /* renamed from: p  reason: collision with root package name */
    public int f4996p;

    public r(int i2) {
        this.f4990c = i2;
        int i3 = i2 + 1;
        this.f4995o = new int[i3];
        this.f4992f = new long[i3];
        this.g = new double[i3];
        this.f4993i = new String[i3];
        this.f4994j = new byte[i3][];
    }

    public static final r b(int i2, String str) {
        TreeMap treeMap = f4989q;
        synchronized (treeMap) {
            Map.Entry ceilingEntry = treeMap.ceilingEntry(Integer.valueOf(i2));
            if (ceilingEntry != null) {
                treeMap.remove(ceilingEntry.getKey());
                r rVar = (r) ceilingEntry.getValue();
                rVar.f4991d = str;
                rVar.f4996p = i2;
                return rVar;
            }
            r rVar2 = new r(i2);
            rVar2.f4991d = str;
            rVar2.f4996p = i2;
            return rVar2;
        }
    }

    public final void a(d dVar) {
        int i2 = this.f4996p;
        if (1 <= i2) {
            int i3 = 1;
            while (true) {
                int i4 = this.f4995o[i3];
                if (i4 == 1) {
                    dVar.h(i3);
                } else if (i4 == 2) {
                    dVar.i(i3, this.f4992f[i3]);
                } else if (i4 == 3) {
                    dVar.d(this.g[i3], i3);
                } else if (i4 == 4) {
                    String str = this.f4993i[i3];
                    if (str != null) {
                        dVar.c(i3, str);
                    } else {
                        throw new IllegalArgumentException("Required value was null.".toString());
                    }
                } else if (i4 == 5) {
                    byte[] bArr = this.f4994j[i3];
                    if (bArr != null) {
                        dVar.k(i3, bArr);
                    } else {
                        throw new IllegalArgumentException("Required value was null.".toString());
                    }
                }
                if (i3 != i2) {
                    i3++;
                } else {
                    return;
                }
            }
        }
    }

    public final void c(int i2, String str) {
        g.e(str, "value");
        this.f4995o[i2] = 4;
        this.f4993i[i2] = str;
    }

    public final void d(double d2, int i2) {
        this.f4995o[i2] = 3;
        this.g[i2] = d2;
    }

    public final String e() {
        String str = this.f4991d;
        if (str != null) {
            return str;
        }
        throw new IllegalStateException("Required value was null.".toString());
    }

    public final void h(int i2) {
        this.f4995o[i2] = 1;
    }

    public final void i(int i2, long j2) {
        this.f4995o[i2] = 2;
        this.f4992f[i2] = j2;
    }

    public final void k(int i2, byte[] bArr) {
        this.f4995o[i2] = 5;
        this.f4994j[i2] = bArr;
    }

    public final void release() {
        TreeMap treeMap = f4989q;
        synchronized (treeMap) {
            treeMap.put(Integer.valueOf(this.f4990c), this);
            if (treeMap.size() > 15) {
                int size = treeMap.size() - 10;
                Iterator it = treeMap.descendingKeySet().iterator();
                g.d(it, "queryPool.descendingKeySet().iterator()");
                while (true) {
                    int i2 = size - 1;
                    if (size <= 0) {
                        break;
                    }
                    it.next();
                    it.remove();
                    size = i2;
                }
            }
        }
    }

    public final void close() {
    }
}
