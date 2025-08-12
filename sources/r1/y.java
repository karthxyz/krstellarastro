package r1;

import f1.g;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import m1.G;
import m1.H;

public class y {

    /* renamed from: b  reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f6678b = AtomicIntegerFieldUpdater.newUpdater(y.class, "_size");
    private volatile int _size;

    /* renamed from: a  reason: collision with root package name */
    public G[] f6679a;

    public final void a(G g) {
        g.e((H) this);
        G[] gArr = this.f6679a;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f6678b;
        if (gArr == null) {
            gArr = new G[4];
            this.f6679a = gArr;
        } else if (atomicIntegerFieldUpdater.get(this) >= gArr.length) {
            Object[] copyOf = Arrays.copyOf(gArr, atomicIntegerFieldUpdater.get(this) * 2);
            g.d(copyOf, "copyOf(this, newSize)");
            gArr = (G[]) copyOf;
            this.f6679a = gArr;
        }
        int i2 = atomicIntegerFieldUpdater.get(this);
        atomicIntegerFieldUpdater.set(this, i2 + 1);
        gArr[i2] = g;
        g.f6378d = i2;
        e(i2);
    }

    public final G b() {
        G g;
        synchronized (this) {
            G[] gArr = this.f6679a;
            if (gArr != null) {
                g = gArr[0];
            } else {
                g = null;
            }
        }
        return g;
    }

    public final void c(G g) {
        synchronized (this) {
            if (g.a() != null) {
                d(g.f6378d);
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0060, code lost:
        if (r6.compareTo(r7) < 0) goto L_0x0064;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final m1.G d(int r9) {
        /*
            r8 = this;
            m1.G[] r0 = r8.f6679a
            f1.g.b(r0)
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r1 = f6678b
            int r2 = r1.get(r8)
            r3 = -1
            int r2 = r2 + r3
            r1.set(r8, r2)
            int r2 = r1.get(r8)
            if (r9 >= r2) goto L_0x007a
            int r2 = r1.get(r8)
            r8.f(r9, r2)
            int r2 = r9 + -1
            int r2 = r2 / 2
            if (r9 <= 0) goto L_0x003a
            r4 = r0[r9]
            f1.g.b(r4)
            r5 = r0[r2]
            f1.g.b(r5)
            int r4 = r4.compareTo(r5)
            if (r4 >= 0) goto L_0x003a
            r8.f(r9, r2)
            r8.e(r2)
            goto L_0x007a
        L_0x003a:
            int r2 = r9 * 2
            int r4 = r2 + 1
            int r5 = r1.get(r8)
            if (r4 < r5) goto L_0x0045
            goto L_0x007a
        L_0x0045:
            m1.G[] r5 = r8.f6679a
            f1.g.b(r5)
            int r2 = r2 + 2
            int r6 = r1.get(r8)
            if (r2 >= r6) goto L_0x0063
            r6 = r5[r2]
            f1.g.b(r6)
            r7 = r5[r4]
            f1.g.b(r7)
            int r6 = r6.compareTo(r7)
            if (r6 >= 0) goto L_0x0063
            goto L_0x0064
        L_0x0063:
            r2 = r4
        L_0x0064:
            r4 = r5[r9]
            f1.g.b(r4)
            r5 = r5[r2]
            f1.g.b(r5)
            int r4 = r4.compareTo(r5)
            if (r4 > 0) goto L_0x0075
            goto L_0x007a
        L_0x0075:
            r8.f(r9, r2)
            r9 = r2
            goto L_0x003a
        L_0x007a:
            int r9 = r1.get(r8)
            r9 = r0[r9]
            f1.g.b(r9)
            r2 = 0
            r9.e(r2)
            r9.f6378d = r3
            int r1 = r1.get(r8)
            r0[r1] = r2
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: r1.y.d(int):m1.G");
    }

    public final void e(int i2) {
        while (i2 > 0) {
            G[] gArr = this.f6679a;
            g.b(gArr);
            int i3 = (i2 - 1) / 2;
            G g = gArr[i3];
            g.b(g);
            G g2 = gArr[i2];
            g.b(g2);
            if (g.compareTo(g2) > 0) {
                f(i2, i3);
                i2 = i3;
            } else {
                return;
            }
        }
    }

    public final void f(int i2, int i3) {
        G[] gArr = this.f6679a;
        g.b(gArr);
        G g = gArr[i3];
        g.b(g);
        G g2 = gArr[i2];
        g.b(g2);
        gArr[i2] = g;
        gArr[i3] = g2;
        g.f6378d = i2;
        g2.f6378d = i3;
    }
}
