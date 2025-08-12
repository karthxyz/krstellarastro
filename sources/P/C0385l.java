package p;

import U0.e;
import f1.g;
import java.util.Arrays;
import q.C0387a;

/* renamed from: p.l  reason: case insensitive filesystem */
public final class C0385l implements Cloneable {

    /* renamed from: c  reason: collision with root package name */
    public /* synthetic */ int[] f5283c;

    /* renamed from: d  reason: collision with root package name */
    public /* synthetic */ Object[] f5284d;

    /* renamed from: f  reason: collision with root package name */
    public /* synthetic */ int f5285f;

    public C0385l() {
        int i2;
        int i3 = 4;
        while (true) {
            i2 = 40;
            if (i3 >= 32) {
                break;
            }
            int i4 = (1 << i3) - 12;
            if (40 <= i4) {
                i2 = i4;
                break;
            }
            i3++;
        }
        int i5 = i2 / 4;
        this.f5283c = new int[i5];
        this.f5284d = new Object[i5];
    }

    public final void b(int i2, Object obj) {
        int i3 = this.f5285f;
        if (i3 == 0 || i2 > this.f5283c[i3 - 1]) {
            if (i3 >= this.f5283c.length) {
                int i4 = (i3 + 1) * 4;
                int i5 = 4;
                while (true) {
                    if (i5 >= 32) {
                        break;
                    }
                    int i6 = (1 << i5) - 12;
                    if (i4 <= i6) {
                        i4 = i6;
                        break;
                    }
                    i5++;
                }
                int i7 = i4 / 4;
                int[] copyOf = Arrays.copyOf(this.f5283c, i7);
                g.d(copyOf, "copyOf(this, newSize)");
                this.f5283c = copyOf;
                Object[] copyOf2 = Arrays.copyOf(this.f5284d, i7);
                g.d(copyOf2, "copyOf(this, newSize)");
                this.f5284d = copyOf2;
            }
            this.f5283c[i3] = i2;
            this.f5284d[i3] = obj;
            this.f5285f = i3 + 1;
            return;
        }
        s(i2, obj);
    }

    /* renamed from: h */
    public final C0385l clone() {
        Object clone = super.clone();
        g.c(clone, "null cannot be cast to non-null type androidx.collection.SparseArrayCompat<E of androidx.collection.SparseArrayCompat>");
        C0385l lVar = (C0385l) clone;
        lVar.f5283c = (int[]) this.f5283c.clone();
        lVar.f5284d = (Object[]) this.f5284d.clone();
        return lVar;
    }

    public final Object r(int i2) {
        Object obj;
        int a3 = C0387a.a(this.f5285f, i2, this.f5283c);
        if (a3 < 0 || (obj = this.f5284d[a3]) == C0382i.f5279b) {
            return null;
        }
        return obj;
    }

    public final void s(int i2, Object obj) {
        int a3 = C0387a.a(this.f5285f, i2, this.f5283c);
        if (a3 >= 0) {
            this.f5284d[a3] = obj;
            return;
        }
        int i3 = ~a3;
        int i4 = this.f5285f;
        if (i3 < i4) {
            Object[] objArr = this.f5284d;
            if (objArr[i3] == C0382i.f5279b) {
                this.f5283c[i3] = i2;
                objArr[i3] = obj;
                return;
            }
        }
        if (i4 >= this.f5283c.length) {
            int i5 = (i4 + 1) * 4;
            int i6 = 4;
            while (true) {
                if (i6 >= 32) {
                    break;
                }
                int i7 = (1 << i6) - 12;
                if (i5 <= i7) {
                    i5 = i7;
                    break;
                }
                i6++;
            }
            int i8 = i5 / 4;
            int[] copyOf = Arrays.copyOf(this.f5283c, i8);
            g.d(copyOf, "copyOf(this, newSize)");
            this.f5283c = copyOf;
            Object[] copyOf2 = Arrays.copyOf(this.f5284d, i8);
            g.d(copyOf2, "copyOf(this, newSize)");
            this.f5284d = copyOf2;
        }
        int i9 = this.f5285f;
        if (i9 - i3 != 0) {
            int[] iArr = this.f5283c;
            int i10 = i3 + 1;
            e.G(i10, i3, iArr, iArr, i9);
            Object[] objArr2 = this.f5284d;
            e.H(objArr2, i10, objArr2, i3, this.f5285f);
        }
        this.f5283c[i3] = i2;
        this.f5284d[i3] = obj;
        this.f5285f++;
    }

    public final String toString() {
        int i2 = this.f5285f;
        if (i2 <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(i2 * 28);
        sb.append('{');
        int i3 = this.f5285f;
        for (int i4 = 0; i4 < i3; i4++) {
            if (i4 > 0) {
                sb.append(", ");
            }
            sb.append(this.f5283c[i4]);
            sb.append('=');
            Object obj = this.f5284d[i4];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String sb2 = sb.toString();
        g.d(sb2, "buffer.toString()");
        return sb2;
    }
}
