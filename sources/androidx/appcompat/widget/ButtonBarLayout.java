package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.core.view.C0144b0;
import com.guruvashishta.brahmaved.R;
import e.C0310a;

public class ButtonBarLayout extends LinearLayout {

    /* renamed from: c  reason: collision with root package name */
    public boolean f2255c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f2256d;

    /* renamed from: f  reason: collision with root package name */
    public int f2257f = -1;

    public ButtonBarLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        int[] iArr = C0310a.f4616k;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr);
        C0144b0.n(this, context, iArr, attributeSet, obtainStyledAttributes, 0);
        this.f2255c = obtainStyledAttributes.getBoolean(0, true);
        obtainStyledAttributes.recycle();
        if (getOrientation() == 1) {
            setStacked(this.f2255c);
        }
    }

    private void setStacked(boolean z2) {
        if (this.f2256d == z2) {
            return;
        }
        if (!z2 || this.f2255c) {
            this.f2256d = z2;
            setOrientation(z2 ? 1 : 0);
            setGravity(z2 ? 8388613 : 80);
            View findViewById = findViewById(R.id.spacer);
            if (findViewById != null) {
                findViewById.setVisibility(z2 ? 8 : 4);
            }
            for (int childCount = getChildCount() - 2; childCount >= 0; childCount--) {
                bringChildToFront(getChildAt(childCount));
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0047, code lost:
        if (r2 != false) goto L_0x0049;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onMeasure(int r7, int r8) {
        /*
            r6 = this;
            r0 = 1
            int r1 = android.view.View.MeasureSpec.getSize(r7)
            boolean r2 = r6.f2255c
            r3 = 0
            if (r2 == 0) goto L_0x0017
            int r2 = r6.f2257f
            if (r1 <= r2) goto L_0x0015
            boolean r2 = r6.f2256d
            if (r2 == 0) goto L_0x0015
            r6.setStacked(r3)
        L_0x0015:
            r6.f2257f = r1
        L_0x0017:
            boolean r2 = r6.f2256d
            if (r2 != 0) goto L_0x002b
            int r2 = android.view.View.MeasureSpec.getMode(r7)
            r4 = 1073741824(0x40000000, float:2.0)
            if (r2 != r4) goto L_0x002b
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            int r1 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r2)
            r2 = r0
            goto L_0x002d
        L_0x002b:
            r1 = r7
            r2 = r3
        L_0x002d:
            super.onMeasure(r1, r8)
            boolean r1 = r6.f2255c
            if (r1 == 0) goto L_0x0047
            boolean r1 = r6.f2256d
            if (r1 != 0) goto L_0x0047
            int r1 = r6.getMeasuredWidthAndState()
            r4 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            r1 = r1 & r4
            r4 = 16777216(0x1000000, float:2.3509887E-38)
            if (r1 != r4) goto L_0x0047
            r6.setStacked(r0)
            goto L_0x0049
        L_0x0047:
            if (r2 == 0) goto L_0x004c
        L_0x0049:
            super.onMeasure(r7, r8)
        L_0x004c:
            int r1 = r6.getChildCount()
            r2 = r3
        L_0x0051:
            r4 = -1
            if (r2 >= r1) goto L_0x0061
            android.view.View r5 = r6.getChildAt(r2)
            int r5 = r5.getVisibility()
            if (r5 != 0) goto L_0x005f
            goto L_0x0062
        L_0x005f:
            int r2 = r2 + r0
            goto L_0x0051
        L_0x0061:
            r2 = r4
        L_0x0062:
            if (r2 < 0) goto L_0x00ba
            android.view.View r1 = r6.getChildAt(r2)
            android.view.ViewGroup$LayoutParams r3 = r1.getLayoutParams()
            android.widget.LinearLayout$LayoutParams r3 = (android.widget.LinearLayout.LayoutParams) r3
            int r5 = r6.getPaddingTop()
            int r1 = r1.getMeasuredHeight()
            int r1 = r1 + r5
            int r5 = r3.topMargin
            int r1 = r1 + r5
            int r3 = r3.bottomMargin
            int r1 = r1 + r3
            boolean r3 = r6.f2256d
            if (r3 == 0) goto L_0x00b4
            int r2 = r2 + r0
            int r3 = r6.getChildCount()
        L_0x0086:
            if (r2 >= r3) goto L_0x0096
            android.view.View r5 = r6.getChildAt(r2)
            int r5 = r5.getVisibility()
            if (r5 != 0) goto L_0x0094
            r4 = r2
            goto L_0x0096
        L_0x0094:
            int r2 = r2 + r0
            goto L_0x0086
        L_0x0096:
            if (r4 < 0) goto L_0x00b2
            android.view.View r0 = r6.getChildAt(r4)
            int r0 = r0.getPaddingTop()
            android.content.res.Resources r2 = r6.getResources()
            android.util.DisplayMetrics r2 = r2.getDisplayMetrics()
            float r2 = r2.density
            r3 = 1098907648(0x41800000, float:16.0)
            float r2 = r2 * r3
            int r2 = (int) r2
            int r0 = r0 + r2
            int r0 = r0 + r1
            r3 = r0
            goto L_0x00ba
        L_0x00b2:
            r3 = r1
            goto L_0x00ba
        L_0x00b4:
            int r0 = r6.getPaddingBottom()
            int r3 = r0 + r1
        L_0x00ba:
            java.util.WeakHashMap r0 = androidx.core.view.C0144b0.f2916a
            int r0 = r6.getMinimumHeight()
            if (r0 == r3) goto L_0x00ca
            r6.setMinimumHeight(r3)
            if (r8 != 0) goto L_0x00ca
            super.onMeasure(r7, r8)
        L_0x00ca:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ButtonBarLayout.onMeasure(int, int):void");
    }

    public void setAllowStacking(boolean z2) {
        if (this.f2255c != z2) {
            this.f2255c = z2;
            if (!z2 && this.f2256d) {
                setStacked(false);
            }
            requestLayout();
        }
    }
}
