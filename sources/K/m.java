package K;

import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import java.util.List;

public class m extends AccessibilityNodeProvider {

    /* renamed from: a  reason: collision with root package name */
    public final o f1689a;

    public m(o oVar) {
        this.f1689a = oVar;
    }

    public final AccessibilityNodeInfo createAccessibilityNodeInfo(int i2) {
        l a3 = this.f1689a.a(i2);
        if (a3 == null) {
            return null;
        }
        return a3.f1686a;
    }

    public final List findAccessibilityNodeInfosByText(String str, int i2) {
        this.f1689a.getClass();
        return null;
    }

    public final AccessibilityNodeInfo findFocus(int i2) {
        l b3 = this.f1689a.b(i2);
        if (b3 == null) {
            return null;
        }
        return b3.f1686a;
    }

    public final boolean performAction(int i2, int i3, Bundle bundle) {
        return this.f1689a.c(i2, i3, bundle);
    }
}
