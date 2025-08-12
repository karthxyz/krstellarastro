package androidx.core.view;

import C.f;
import android.view.WindowInsetsAnimation;

/* renamed from: androidx.core.view.o0  reason: case insensitive filesystem */
public final class C0170o0 {

    /* renamed from: a  reason: collision with root package name */
    public final f f2955a;

    /* renamed from: b  reason: collision with root package name */
    public final f f2956b;

    public C0170o0(f fVar, f fVar2) {
        this.f2955a = fVar;
        this.f2956b = fVar2;
    }

    public final String toString() {
        return "Bounds{lower=" + this.f2955a + " upper=" + this.f2956b + "}";
    }

    public C0170o0(WindowInsetsAnimation.Bounds bounds) {
        this.f2955a = f.c(bounds.getLowerBound());
        this.f2956b = f.c(bounds.getUpperBound());
    }
}
