package i0;

import com.google.common.math.a;
import f1.g;
import java.util.Locale;
import l1.k;

/* renamed from: i0.a  reason: case insensitive filesystem */
public final class C0342a {

    /* renamed from: a  reason: collision with root package name */
    public final String f5079a;

    /* renamed from: b  reason: collision with root package name */
    public final String f5080b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f5081c;

    /* renamed from: d  reason: collision with root package name */
    public final int f5082d;

    /* renamed from: e  reason: collision with root package name */
    public final String f5083e;

    /* renamed from: f  reason: collision with root package name */
    public final int f5084f;
    public final int g;

    public C0342a(String str, int i2, String str2, String str3, int i3, boolean z2) {
        int i4;
        this.f5079a = str;
        this.f5080b = str2;
        this.f5081c = z2;
        this.f5082d = i2;
        this.f5083e = str3;
        this.f5084f = i3;
        Locale locale = Locale.US;
        g.d(locale, "US");
        String upperCase = str2.toUpperCase(locale);
        g.d(upperCase, "this as java.lang.String).toUpperCase(locale)");
        if (k.G(upperCase, "INT")) {
            i4 = 3;
        } else if (k.G(upperCase, "CHAR") || k.G(upperCase, "CLOB") || k.G(upperCase, "TEXT")) {
            i4 = 2;
        } else if (k.G(upperCase, "BLOB")) {
            i4 = 5;
        } else if (k.G(upperCase, "REAL") || k.G(upperCase, "FLOA") || k.G(upperCase, "DOUB")) {
            i4 = 4;
        } else {
            i4 = 1;
        }
        this.g = i4;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x000a, code lost:
        r9 = (i0.C0342a) r9;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean equals(java.lang.Object r9) {
        /*
            r8 = this;
            r0 = 1
            if (r8 != r9) goto L_0x0004
            return r0
        L_0x0004:
            boolean r1 = r9 instanceof i0.C0342a
            r2 = 0
            if (r1 != 0) goto L_0x000a
            return r2
        L_0x000a:
            i0.a r9 = (i0.C0342a) r9
            int r1 = r9.f5082d
            int r3 = r8.f5082d
            if (r3 == r1) goto L_0x0013
            return r2
        L_0x0013:
            java.lang.String r1 = r9.f5079a
            java.lang.String r3 = r8.f5079a
            boolean r1 = f1.g.a(r3, r1)
            if (r1 != 0) goto L_0x001e
            return r2
        L_0x001e:
            boolean r1 = r8.f5081c
            boolean r3 = r9.f5081c
            if (r1 == r3) goto L_0x0025
            return r2
        L_0x0025:
            int r1 = r9.f5084f
            java.lang.String r3 = r9.f5083e
            r4 = 2
            java.lang.String r5 = r8.f5083e
            int r6 = r8.f5084f
            if (r6 != r0) goto L_0x003b
            if (r1 != r4) goto L_0x003b
            if (r5 == 0) goto L_0x003b
            boolean r7 = android.support.v4.media.session.b.j(r5, r3)
            if (r7 != 0) goto L_0x003b
            return r2
        L_0x003b:
            if (r6 != r4) goto L_0x0048
            if (r1 != r0) goto L_0x0048
            if (r3 == 0) goto L_0x0048
            boolean r4 = android.support.v4.media.session.b.j(r3, r5)
            if (r4 != 0) goto L_0x0048
            return r2
        L_0x0048:
            if (r6 == 0) goto L_0x0058
            if (r6 != r1) goto L_0x0058
            if (r5 == 0) goto L_0x0055
            boolean r1 = android.support.v4.media.session.b.j(r5, r3)
            if (r1 != 0) goto L_0x0058
            goto L_0x0057
        L_0x0055:
            if (r3 == 0) goto L_0x0058
        L_0x0057:
            return r2
        L_0x0058:
            int r1 = r8.g
            int r9 = r9.g
            if (r1 != r9) goto L_0x005f
            goto L_0x0060
        L_0x005f:
            r0 = r2
        L_0x0060:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: i0.C0342a.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        int i2;
        int hashCode = ((this.f5079a.hashCode() * 31) + this.g) * 31;
        if (this.f5081c) {
            i2 = 1231;
        } else {
            i2 = 1237;
        }
        return ((hashCode + i2) * 31) + this.f5082d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Column{name='");
        sb.append(this.f5079a);
        sb.append("', type='");
        sb.append(this.f5080b);
        sb.append("', affinity='");
        sb.append(this.g);
        sb.append("', notNull=");
        sb.append(this.f5081c);
        sb.append(", primaryKeyPosition=");
        sb.append(this.f5082d);
        sb.append(", defaultValue='");
        String str = this.f5083e;
        if (str == null) {
            str = "undefined";
        }
        return a.j(sb, str, "'}");
    }
}
