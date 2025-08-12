package androidx.fragment.app;

import J.a;
import android.content.Intent;
import android.content.res.Configuration;

public final /* synthetic */ class B implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3145a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ E f3146b;

    public /* synthetic */ B(E e2, int i2) {
        this.f3145a = i2;
        this.f3146b = e2;
    }

    public final void accept(Object obj) {
        switch (this.f3145a) {
            case 0:
                Configuration configuration = (Configuration) obj;
                this.f3146b.mFragments.a();
                return;
            default:
                Intent intent = (Intent) obj;
                this.f3146b.mFragments.a();
                return;
        }
    }
}
