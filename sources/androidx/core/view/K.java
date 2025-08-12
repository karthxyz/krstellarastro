package androidx.core.view;

import U.c;
import android.text.TextUtils;
import android.view.View;

public final class K extends c {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f2897e;

    public K(int i2, Class cls, int i3, int i4, int i5) {
        this.f2897e = i5;
        this.f1777a = i2;
        this.f1780d = cls;
        this.f1779c = i3;
        this.f1778b = i4;
    }

    public final Object b(View view) {
        switch (this.f2897e) {
            case 0:
                return Boolean.valueOf(U.d(view));
            case 1:
                return U.b(view);
            case 2:
                return W.b(view);
            default:
                return Boolean.valueOf(U.c(view));
        }
    }

    public final void c(View view, Object obj) {
        switch (this.f2897e) {
            case 0:
                U.j(view, ((Boolean) obj).booleanValue());
                return;
            case 1:
                U.h(view, (CharSequence) obj);
                return;
            case 2:
                W.f(view, (CharSequence) obj);
                return;
            default:
                U.g(view, ((Boolean) obj).booleanValue());
                return;
        }
    }

    public final boolean f(Object obj, Object obj2) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        switch (this.f2897e) {
            case 0:
                Boolean bool = (Boolean) obj;
                Boolean bool2 = (Boolean) obj2;
                boolean z6 = false;
                if (bool == null || !bool.booleanValue()) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (bool2 == null || !bool2.booleanValue()) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                if (z2 == z3) {
                    z6 = true;
                }
                return !z6;
            case 1:
                return !TextUtils.equals((CharSequence) obj, (CharSequence) obj2);
            case 2:
                return !TextUtils.equals((CharSequence) obj, (CharSequence) obj2);
            default:
                Boolean bool3 = (Boolean) obj;
                Boolean bool4 = (Boolean) obj2;
                boolean z7 = false;
                if (bool3 == null || !bool3.booleanValue()) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                if (bool4 == null || !bool4.booleanValue()) {
                    z5 = false;
                } else {
                    z5 = true;
                }
                if (z4 == z5) {
                    z7 = true;
                }
                return !z7;
        }
    }
}
