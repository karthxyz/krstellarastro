package Y1;

import W1.c;
import W1.h;
import Z1.a;
import Z1.b;
import c2.p;
import java.lang.reflect.Field;

/* renamed from: Y1.c  reason: case insensitive filesystem */
public abstract class C0518c {

    /* renamed from: s  reason: collision with root package name */
    public static final byte[] f6096s = new byte[0];

    /* renamed from: t  reason: collision with root package name */
    public static final c[] f6097t = new c[505];

    /* renamed from: u  reason: collision with root package name */
    public static final /* synthetic */ Class f6098u;

    /* renamed from: a  reason: collision with root package name */
    public int f6099a;

    /* renamed from: b  reason: collision with root package name */
    public int f6100b;

    /* renamed from: c  reason: collision with root package name */
    public int f6101c;

    /* renamed from: d  reason: collision with root package name */
    public c f6102d;

    /* renamed from: e  reason: collision with root package name */
    public long f6103e;

    /* renamed from: f  reason: collision with root package name */
    public long f6104f;
    public boolean g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f6105h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f6106i;

    /* renamed from: j  reason: collision with root package name */
    public boolean f6107j;

    /* renamed from: k  reason: collision with root package name */
    public b f6108k;

    /* renamed from: l  reason: collision with root package name */
    public a f6109l;

    /* renamed from: m  reason: collision with root package name */
    public int f6110m;
    public int n;

    /* renamed from: o  reason: collision with root package name */
    public c f6111o;

    /* renamed from: p  reason: collision with root package name */
    public c f6112p;

    /* renamed from: q  reason: collision with root package name */
    public c f6113q;

    /* renamed from: r  reason: collision with root package name */
    public boolean f6114r;

    static {
        Class<S0.b> cls = f6098u;
        if (cls == null) {
            cls = S0.b.class;
            f6098u = cls;
        }
        Field[] declaredFields = cls.getDeclaredFields();
        for (int i2 = 0; i2 < declaredFields.length; i2++) {
            if ((declaredFields[i2].getModifiers() & 8) != 0 && declaredFields[i2].getName().startsWith("SC_")) {
                try {
                    int i3 = declaredFields[i2].getInt((Object) null);
                    c[] cVarArr = f6097t;
                    if (i3 < cVarArr.length) {
                        cVarArr[i3] = new h(declaredFields[i2].getName().substring(3));
                    }
                } catch (IllegalAccessException unused) {
                }
            }
        }
    }

    public static String b(int i2) {
        c cVar;
        if (i2 < 505) {
            cVar = f6097t[i2];
        } else {
            cVar = null;
        }
        if (cVar != null) {
            return cVar.toString();
        }
        if (i2 < 0) {
            int i3 = p.f6357a;
        } else if (i2 < p.f6357a) {
            String[] strArr = p.f6358b;
            if (strArr[i2] == null) {
                strArr[i2] = Integer.toString(i2);
            }
            return strArr[i2];
        }
        if (i2 == -1) {
            return "-1";
        }
        return Integer.toString(i2);
    }

    public abstract void a();

    public abstract boolean c();

    public final boolean d() {
        if (this.f6099a != 0) {
            return true;
        }
        return false;
    }

    public final boolean e() {
        if (this.f6099a == 4) {
            return true;
        }
        return false;
    }

    public final boolean f() {
        long j2 = this.f6104f;
        if (j2 < 0 || this.f6103e < j2) {
            return false;
        }
        return true;
    }

    public final void g(int i2, String str) {
        this.f6107j = true;
        if (!d()) {
            h(i2, str);
            ((o) this).j((n) null, false);
            a();
        }
    }

    public final void h(int i2, String str) {
        if (this.f6099a == 0) {
            this.f6100b = i2;
            if (str != null) {
                int length = str.length();
                int i3 = this.f6110m;
                if (length > i3 / 2) {
                    length = i3 / 2;
                }
                this.f6102d = new h(length);
                for (int i4 = 0; i4 < length; i4++) {
                    char charAt = str.charAt(i4);
                    if (charAt == 13 || charAt == 10) {
                        ((W1.a) this.f6102d).w((byte) 32);
                    } else {
                        ((W1.a) this.f6102d).w((byte) charAt);
                    }
                }
                return;
            }
            return;
        }
        throw new IllegalStateException("STATE!=START");
    }
}
