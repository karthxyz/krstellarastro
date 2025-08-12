package U;

import T1.g;
import android.os.Build;
import android.view.View;
import androidx.core.view.C0141a;
import androidx.core.view.C0143b;
import androidx.core.view.C0144b0;
import java.nio.ByteBuffer;

public abstract class c {

    /* renamed from: a  reason: collision with root package name */
    public int f1777a;

    /* renamed from: b  reason: collision with root package name */
    public int f1778b;

    /* renamed from: c  reason: collision with root package name */
    public int f1779c;

    /* renamed from: d  reason: collision with root package name */
    public Object f1780d;

    public c() {
        if (g.f6055d == null) {
            g.f6055d = new g(2);
        }
    }

    public int a(int i2) {
        if (i2 < this.f1779c) {
            return ((ByteBuffer) this.f1780d).getShort(this.f1778b + i2);
        }
        return 0;
    }

    public abstract Object b(View view);

    public abstract void c(View view, Object obj);

    public Object d(View view) {
        if (Build.VERSION.SDK_INT >= this.f1778b) {
            return b(view);
        }
        Object tag = view.getTag(this.f1777a);
        if (((Class) this.f1780d).isInstance(tag)) {
            return tag;
        }
        return null;
    }

    public void e(View view, Object obj) {
        C0143b bVar;
        if (Build.VERSION.SDK_INT >= this.f1778b) {
            c(view, obj);
        } else if (f(d(view), obj)) {
            View.AccessibilityDelegate d2 = C0144b0.d(view);
            if (d2 == null) {
                bVar = null;
            } else if (d2 instanceof C0141a) {
                bVar = ((C0141a) d2).f2911a;
            } else {
                bVar = new C0143b(d2);
            }
            if (bVar == null) {
                bVar = new C0143b();
            }
            C0144b0.o(view, bVar);
            view.setTag(this.f1777a, obj);
            C0144b0.i(this.f1779c, view);
        }
    }

    public abstract boolean f(Object obj, Object obj2);
}
