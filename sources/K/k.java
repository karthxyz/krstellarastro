package K;

import android.view.accessibility.AccessibilityNodeInfo;

public final class k {

    /* renamed from: a  reason: collision with root package name */
    public final Object f1684a;

    public k(AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo) {
        this.f1684a = collectionItemInfo;
    }

    public static k a(int i2, int i3, int i4, int i5, boolean z2, boolean z3) {
        return new k(AccessibilityNodeInfo.CollectionItemInfo.obtain(i2, i3, i4, i5, z2, z3));
    }
}
