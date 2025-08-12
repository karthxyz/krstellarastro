package K;

import android.view.accessibility.AccessibilityNodeInfo;

public final class j {

    /* renamed from: a  reason: collision with root package name */
    public final Object f1683a;

    public /* synthetic */ j(Object obj) {
        this.f1683a = obj;
    }

    public static j a(int i2, int i3, int i4, boolean z2) {
        return new j(AccessibilityNodeInfo.CollectionInfo.obtain(i2, i3, z2, i4));
    }
}
