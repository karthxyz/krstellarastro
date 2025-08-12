package androidx.customview.widget;

import K.l;
import K.o;
import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;

public final class a extends o {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ b f3025b;

    public a(b bVar) {
        this.f3025b = bVar;
    }

    public final l a(int i2) {
        return new l(AccessibilityNodeInfo.obtain(this.f3025b.obtainAccessibilityNodeInfo(i2).f1686a));
    }

    public final l b(int i2) {
        int i3;
        b bVar = this.f3025b;
        if (i2 == 2) {
            i3 = bVar.mAccessibilityFocusedVirtualViewId;
        } else {
            i3 = bVar.mKeyboardFocusedVirtualViewId;
        }
        if (i3 == Integer.MIN_VALUE) {
            return null;
        }
        return a(i3);
    }

    public final boolean c(int i2, int i3, Bundle bundle) {
        return this.f3025b.performAction(i2, i3, bundle);
    }
}
