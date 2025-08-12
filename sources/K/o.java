package K;

import android.os.Build;
import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeProvider;

public class o {

    /* renamed from: a  reason: collision with root package name */
    public final Object f1690a;

    public o() {
        m mVar;
        if (Build.VERSION.SDK_INT >= 26) {
            mVar = new m(this);
        } else {
            mVar = new m(this);
        }
        this.f1690a = mVar;
    }

    public l a(int i2) {
        return null;
    }

    public l b(int i2) {
        return null;
    }

    public boolean c(int i2, int i3, Bundle bundle) {
        return false;
    }

    public o(AccessibilityNodeProvider accessibilityNodeProvider) {
        this.f1690a = accessibilityNodeProvider;
    }
}
