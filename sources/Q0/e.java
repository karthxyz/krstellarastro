package q0;

import H0.X;
import K.l;
import android.os.Bundle;
import android.view.View;
import androidx.core.view.C0143b;
import androidx.viewpager.widget.ViewPager;

public final class e extends C0143b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ViewPager f5309a;

    public e(ViewPager viewPager) {
        this.f5309a = viewPager;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0017, code lost:
        if (((H0.X) r0).f646h > 1) goto L_0x001b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onInitializeAccessibilityEvent(android.view.View r3, android.view.accessibility.AccessibilityEvent r4) {
        /*
            r2 = this;
            super.onInitializeAccessibilityEvent(r3, r4)
            java.lang.Class<androidx.viewpager.widget.ViewPager> r3 = androidx.viewpager.widget.ViewPager.class
            java.lang.String r3 = r3.getName()
            r4.setClassName(r3)
            androidx.viewpager.widget.ViewPager r3 = r2.f5309a
            q0.a r0 = r3.f3988i
            if (r0 == 0) goto L_0x001a
            H0.X r0 = (H0.X) r0
            int r0 = r0.f646h
            r1 = 1
            if (r0 <= r1) goto L_0x001a
            goto L_0x001b
        L_0x001a:
            r1 = 0
        L_0x001b:
            r4.setScrollable(r1)
            int r0 = r4.getEventType()
            r1 = 4096(0x1000, float:5.74E-42)
            if (r0 != r1) goto L_0x003b
            q0.a r0 = r3.f3988i
            if (r0 == 0) goto L_0x003b
            H0.X r0 = (H0.X) r0
            int r0 = r0.f646h
            r4.setItemCount(r0)
            int r0 = r3.f3989j
            r4.setFromIndex(r0)
            int r3 = r3.f3989j
            r4.setToIndex(r3)
        L_0x003b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: q0.e.onInitializeAccessibilityEvent(android.view.View, android.view.accessibility.AccessibilityEvent):void");
    }

    public final void onInitializeAccessibilityNodeInfo(View view, l lVar) {
        boolean z2;
        super.onInitializeAccessibilityNodeInfo(view, lVar);
        lVar.i(ViewPager.class.getName());
        ViewPager viewPager = this.f5309a;
        C0388a aVar = viewPager.f3988i;
        if (aVar == null || ((X) aVar).f646h <= 1) {
            z2 = false;
        } else {
            z2 = true;
        }
        lVar.m(z2);
        if (viewPager.canScrollHorizontally(1)) {
            lVar.a(4096);
        }
        if (viewPager.canScrollHorizontally(-1)) {
            lVar.a(8192);
        }
    }

    public final boolean performAccessibilityAction(View view, int i2, Bundle bundle) {
        int i3;
        if (super.performAccessibilityAction(view, i2, bundle)) {
            return true;
        }
        ViewPager viewPager = this.f5309a;
        if (i2 != 4096) {
            if (i2 != 8192 || !viewPager.canScrollHorizontally(-1)) {
                return false;
            }
            i3 = viewPager.f3989j - 1;
        } else if (!viewPager.canScrollHorizontally(1)) {
            return false;
        } else {
            i3 = viewPager.f3989j + 1;
        }
        viewPager.setCurrentItem(i3);
        return true;
    }
}
