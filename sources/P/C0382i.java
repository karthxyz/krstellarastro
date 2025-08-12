package p;

import f1.g;
import java.util.ConcurrentModificationException;
import q.C0387a;

/* renamed from: p.i  reason: case insensitive filesystem */
public abstract class C0382i {

    /* renamed from: a  reason: collision with root package name */
    public static final Object f5278a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public static final Object f5279b = new Object();

    public static final void a(C0380g gVar, int i2) {
        g.e(gVar, "<this>");
        gVar.f5272c = new int[i2];
        gVar.f5273d = new Object[i2];
    }

    public static final int b(C0380g gVar, Object obj, int i2) {
        g.e(gVar, "<this>");
        int i3 = gVar.f5274f;
        if (i3 == 0) {
            return -1;
        }
        try {
            int a3 = C0387a.a(gVar.f5274f, i2, gVar.f5272c);
            if (a3 < 0 || g.a(obj, gVar.f5273d[a3])) {
                return a3;
            }
            int i4 = a3 + 1;
            while (i4 < i3 && gVar.f5272c[i4] == i2) {
                if (g.a(obj, gVar.f5273d[i4])) {
                    return i4;
                }
                i4++;
            }
            int i5 = a3 - 1;
            while (i5 >= 0 && gVar.f5272c[i5] == i2) {
                if (g.a(obj, gVar.f5273d[i5])) {
                    return i5;
                }
                i5--;
            }
            return ~i4;
        } catch (IndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }
}
