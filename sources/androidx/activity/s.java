package androidx.activity;

import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import e1.a;
import f1.g;

public final class s {

    /* renamed from: a  reason: collision with root package name */
    public static final s f1990a = new Object();

    public final OnBackInvokedCallback a(a aVar) {
        g.e(aVar, "onBackInvoked");
        return new r(aVar, 0);
    }

    public final void b(Object obj, int i2, Object obj2) {
        g.e(obj, "dispatcher");
        g.e(obj2, "callback");
        ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(i2, (OnBackInvokedCallback) obj2);
    }

    public final void c(Object obj, Object obj2) {
        g.e(obj, "dispatcher");
        g.e(obj2, "callback");
        ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
    }
}
