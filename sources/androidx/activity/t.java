package androidx.activity;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import e1.a;
import e1.l;
import f1.g;

public final class t implements OnBackAnimationCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ l f1991a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ l f1992b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ a f1993c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ a f1994d;

    public t(l lVar, l lVar2, a aVar, a aVar2) {
        this.f1991a = lVar;
        this.f1992b = lVar2;
        this.f1993c = aVar;
        this.f1994d = aVar2;
    }

    public final void onBackCancelled() {
        this.f1994d.a();
    }

    public final void onBackInvoked() {
        this.f1993c.a();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        g.e(backEvent, "backEvent");
        this.f1992b.f(new b(backEvent));
    }

    public final void onBackStarted(BackEvent backEvent) {
        g.e(backEvent, "backEvent");
        this.f1991a.f(new b(backEvent));
    }
}
