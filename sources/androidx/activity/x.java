package androidx.activity;

import U0.d;
import android.os.Build;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.fragment.app.O;
import androidx.fragment.app.X;
import androidx.lifecycle.C0220n;
import androidx.lifecycle.C0221o;
import androidx.lifecycle.C0225t;
import androidx.lifecycle.C0227v;
import f1.g;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;

public final class x {

    /* renamed from: a  reason: collision with root package name */
    public final Runnable f1999a;

    /* renamed from: b  reason: collision with root package name */
    public final d f2000b = new d();

    /* renamed from: c  reason: collision with root package name */
    public O f2001c;

    /* renamed from: d  reason: collision with root package name */
    public final OnBackInvokedCallback f2002d;

    /* renamed from: e  reason: collision with root package name */
    public OnBackInvokedDispatcher f2003e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f2004f;
    public boolean g;

    public x(Runnable runnable) {
        OnBackInvokedCallback onBackInvokedCallback;
        this.f1999a = runnable;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 33) {
            if (i2 >= 34) {
                onBackInvokedCallback = u.f1995a.a(new p(this, 0), new p(this, 1), new q(this, 0), new q(this, 1));
            } else {
                onBackInvokedCallback = s.f1990a.a(new q(this, 2));
            }
            this.f2002d = onBackInvokedCallback;
        }
    }

    public final void a(C0225t tVar, O o2) {
        g.e(o2, "onBackPressedCallback");
        C0221o lifecycle = tVar.getLifecycle();
        if (((C0227v) lifecycle).f3475c != C0220n.f3465c) {
            o2.f3171b.add(new OnBackPressedDispatcher$LifecycleOnBackPressedCancellable(this, lifecycle, o2));
            d();
            o2.f3172c = new w(0, this, x.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, 0);
        }
    }

    public final void b() {
        Object obj;
        d dVar = this.f2000b;
        ListIterator listIterator = dVar.listIterator(dVar.a());
        while (true) {
            if (!listIterator.hasPrevious()) {
                obj = null;
                break;
            }
            obj = listIterator.previous();
            if (((O) obj).f3170a) {
                break;
            }
        }
        O o2 = (O) obj;
        this.f2001c = null;
        if (o2 != null) {
            X x2 = o2.f3173d;
            x2.x(true);
            if (x2.f3203h.f3170a) {
                x2.N();
            } else {
                x2.g.b();
            }
        } else {
            Runnable runnable = this.f1999a;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public final void c(boolean z2) {
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.f2003e;
        OnBackInvokedCallback onBackInvokedCallback = this.f2002d;
        if (onBackInvokedDispatcher != null && onBackInvokedCallback != null) {
            s sVar = s.f1990a;
            if (z2 && !this.f2004f) {
                sVar.b(onBackInvokedDispatcher, 0, onBackInvokedCallback);
                this.f2004f = true;
            } else if (!z2 && this.f2004f) {
                sVar.c(onBackInvokedDispatcher, onBackInvokedCallback);
                this.f2004f = false;
            }
        }
    }

    public final void d() {
        boolean z2 = this.g;
        d dVar = this.f2000b;
        boolean z3 = false;
        if (!(dVar instanceof Collection) || !dVar.isEmpty()) {
            Iterator it = dVar.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (((O) it.next()).f3170a) {
                        z3 = true;
                        break;
                    }
                } else {
                    break;
                }
            }
        }
        this.g = z3;
        if (z3 != z2 && Build.VERSION.SDK_INT >= 33) {
            c(z3);
        }
    }
}
