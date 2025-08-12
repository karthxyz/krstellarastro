package androidx.core.view;

import android.view.WindowInsetsController;
import java.util.concurrent.atomic.AtomicBoolean;

public final /* synthetic */ class D implements WindowInsetsController.OnControllableInsetsChangedListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AtomicBoolean f2871a;

    public /* synthetic */ D(AtomicBoolean atomicBoolean) {
        this.f2871a = atomicBoolean;
    }

    public final void onControllableInsetsChanged(WindowInsetsController windowInsetsController, int i2) {
        boolean z2;
        AtomicBoolean atomicBoolean = this.f2871a;
        if ((i2 & 8) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        atomicBoolean.set(z2);
    }
}
