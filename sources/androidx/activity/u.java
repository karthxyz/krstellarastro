package androidx.activity;

import android.window.OnBackInvokedCallback;
import e1.a;
import e1.l;
import f1.g;

public final class u {

    /* renamed from: a  reason: collision with root package name */
    public static final u f1995a = new Object();

    public final OnBackInvokedCallback a(l lVar, l lVar2, a aVar, a aVar2) {
        g.e(lVar, "onBackStarted");
        g.e(lVar2, "onBackProgressed");
        g.e(aVar, "onBackInvoked");
        g.e(aVar2, "onBackCancelled");
        return new t(lVar, lVar2, aVar, aVar2);
    }
}
