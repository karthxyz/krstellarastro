package androidx.fragment.app;

import android.os.Bundle;
import androidx.lifecycle.C0219m;
import j0.C0350c;

public final /* synthetic */ class A implements C0350c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3143a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f3144b;

    public /* synthetic */ A(Object obj, int i2) {
        this.f3143a = i2;
        this.f3144b = obj;
    }

    public final Bundle a() {
        switch (this.f3143a) {
            case 0:
                E e2 = (E) this.f3144b;
                e2.markFragmentsCreated();
                e2.mFragmentLifecycleRegistry.e(C0219m.ON_STOP);
                return new Bundle();
            default:
                return ((X) this.f3144b).U();
        }
    }
}
