package androidx.activity;

import android.os.Bundle;
import androidx.lifecycle.L;
import j0.C0350c;

public final /* synthetic */ class f implements C0350c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1946a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f1947b;

    public /* synthetic */ f(Object obj, int i2) {
        this.f1946a = i2;
        this.f1947b = obj;
    }

    public final Bundle a() {
        switch (this.f1946a) {
            case 0:
                return ComponentActivity.b((ComponentActivity) this.f1947b);
            default:
                return L.a((L) this.f1947b);
        }
    }
}
