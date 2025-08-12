package J;

import f1.g;

public class d implements c {

    /* renamed from: a  reason: collision with root package name */
    public final Object[] f1648a;

    /* renamed from: b  reason: collision with root package name */
    public int f1649b;

    public d() {
        this.f1648a = new Object[256];
    }

    public boolean a(Object obj) {
        Object[] objArr;
        boolean z2;
        g.e(obj, "instance");
        int i2 = this.f1649b;
        int i3 = 0;
        while (true) {
            objArr = this.f1648a;
            if (i3 >= i2) {
                z2 = false;
                break;
            } else if (objArr[i3] == obj) {
                z2 = true;
                break;
            } else {
                i3++;
            }
        }
        if (!z2) {
            int i4 = this.f1649b;
            if (i4 >= objArr.length) {
                return false;
            }
            objArr[i4] = obj;
            this.f1649b = i4 + 1;
            return true;
        }
        throw new IllegalStateException("Already in the pool!".toString());
    }

    public Object b() {
        int i2 = this.f1649b;
        if (i2 <= 0) {
            return null;
        }
        int i3 = i2 - 1;
        Object[] objArr = this.f1648a;
        Object obj = objArr[i3];
        g.c(obj, "null cannot be cast to non-null type T of androidx.core.util.Pools.SimplePool");
        objArr[i3] = null;
        this.f1649b--;
        return obj;
    }

    public void c(Object obj) {
        int i2 = this.f1649b;
        Object[] objArr = this.f1648a;
        if (i2 < objArr.length) {
            objArr[i2] = obj;
            this.f1649b = i2 + 1;
        }
    }

    public d(int i2) {
        if (i2 > 0) {
            this.f1648a = new Object[i2];
            return;
        }
        throw new IllegalArgumentException("The max pool size must be > 0".toString());
    }
}
