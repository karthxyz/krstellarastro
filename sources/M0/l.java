package M0;

import A.a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.TreeMap;
import s.f;

public final class l {

    /* renamed from: c  reason: collision with root package name */
    public static final List f1709c;

    /* renamed from: d  reason: collision with root package name */
    public static final l f1710d = a.d(1);

    /* renamed from: e  reason: collision with root package name */
    public static final l f1711e = a.d(3);

    /* renamed from: f  reason: collision with root package name */
    public static final l f1712f = a.d(4);
    public static final l g = a.d(6);

    /* renamed from: h  reason: collision with root package name */
    public static final l f1713h = a.d(8);

    /* renamed from: i  reason: collision with root package name */
    public static final l f1714i = a.d(17);

    /* renamed from: j  reason: collision with root package name */
    public static final l f1715j = a.d(10);

    /* renamed from: k  reason: collision with root package name */
    public static final l f1716k = a.d(15);

    /* renamed from: a  reason: collision with root package name */
    public final int f1717a;

    /* renamed from: b  reason: collision with root package name */
    public final String f1718b = null;

    static {
        TreeMap treeMap = new TreeMap();
        int[] e2 = f.e(17);
        int length = e2.length;
        int i2 = 0;
        while (i2 < length) {
            int i3 = e2[i2];
            l lVar = (l) treeMap.put(Integer.valueOf(f.d(i3)), new l(i3));
            if (lVar == null) {
                i2++;
            } else {
                throw new IllegalStateException("Code value duplication between " + a.F(lVar.f1717a) + " & " + a.F(i3));
            }
        }
        f1709c = Collections.unmodifiableList(new ArrayList(treeMap.values()));
        a.d(2);
        a.d(5);
        a.d(7);
        a.d(9);
        a.d(11);
        a.d(12);
        a.d(13);
        a.d(14);
        a.d(16);
    }

    public l(int i2) {
        a.u(i2, "canonicalCode");
        this.f1717a = i2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        if (this.f1717a == lVar.f1717a) {
            String str = this.f1718b;
            String str2 = lVar.f1718b;
            if (str == null) {
                if (str2 == null) {
                    return true;
                }
            } else if (str.equals(str2)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{f.a(this.f1717a), this.f1718b});
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Status{canonicalCode=");
        sb.append(a.G(this.f1717a));
        sb.append(", description=");
        return com.google.common.math.a.j(sb, this.f1718b, "}");
    }
}
