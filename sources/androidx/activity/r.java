package androidx.activity;

import android.window.OnBackInvokedCallback;
import com.google.android.material.motion.MaterialBackHandler;
import e1.a;
import f.D;
import f1.g;

public final /* synthetic */ class r implements OnBackInvokedCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1966a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f1967b;

    public /* synthetic */ r(Object obj, int i2) {
        this.f1966a = i2;
        this.f1967b = obj;
    }

    public final void onBackInvoked() {
        switch (this.f1966a) {
            case 0:
                a aVar = (a) this.f1967b;
                g.e(aVar, "$onBackInvoked");
                aVar.a();
                return;
            case 1:
                ((Runnable) this.f1967b).run();
                return;
            case 2:
                ((MaterialBackHandler) this.f1967b).handleBackInvoked();
                return;
            default:
                ((D) this.f1967b).G();
                return;
        }
    }
}
