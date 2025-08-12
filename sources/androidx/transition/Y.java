package androidx.transition;

import android.animation.Animator;
import android.view.View;
import android.view.ViewGroup;
import java.util.HashMap;

public abstract class Y extends C0284y {
    public static final int MODE_IN = 1;
    public static final int MODE_OUT = 2;
    private static final String PROPNAME_PARENT = "android:visibility:parent";
    private static final String PROPNAME_SCREEN_LOCATION = "android:visibility:screenLocation";
    static final String PROPNAME_VISIBILITY = "android:visibility:visibility";
    private static final String[] sTransitionProperties = {PROPNAME_VISIBILITY, PROPNAME_PARENT};
    private int mMode = 3;

    public static void u(J j2) {
        int visibility = j2.f3796b.getVisibility();
        HashMap hashMap = j2.f3795a;
        hashMap.put(PROPNAME_VISIBILITY, Integer.valueOf(visibility));
        hashMap.put(PROPNAME_PARENT, j2.f3796b.getParent());
        int[] iArr = new int[2];
        j2.f3796b.getLocationOnScreen(iArr);
        hashMap.put(PROPNAME_SCREEN_LOCATION, iArr);
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [java.lang.Object, androidx.transition.X] */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0070, code lost:
        if (r9 == 0) goto L_0x0072;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x007c, code lost:
        if (r0.f3823e == null) goto L_0x0072;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x008a, code lost:
        if (r0.f3821c == 0) goto L_0x006b;
     */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0058 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0088  */
    /* JADX WARNING: Removed duplicated region for block: B:7:0x0035  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static androidx.transition.X v(androidx.transition.J r8, androidx.transition.J r9) {
        /*
            androidx.transition.X r0 = new androidx.transition.X
            r0.<init>()
            r1 = 0
            r0.f3819a = r1
            r0.f3820b = r1
            r2 = 0
            r3 = -1
            java.lang.String r4 = "android:visibility:parent"
            java.lang.String r5 = "android:visibility:visibility"
            if (r8 == 0) goto L_0x002f
            java.util.HashMap r6 = r8.f3795a
            boolean r7 = r6.containsKey(r5)
            if (r7 == 0) goto L_0x002f
            java.lang.Object r7 = r6.get(r5)
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r7 = r7.intValue()
            r0.f3821c = r7
            java.lang.Object r6 = r6.get(r4)
            android.view.ViewGroup r6 = (android.view.ViewGroup) r6
            r0.f3823e = r6
            goto L_0x0033
        L_0x002f:
            r0.f3821c = r3
            r0.f3823e = r2
        L_0x0033:
            if (r9 == 0) goto L_0x0052
            java.util.HashMap r6 = r9.f3795a
            boolean r7 = r6.containsKey(r5)
            if (r7 == 0) goto L_0x0052
            java.lang.Object r2 = r6.get(r5)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            r0.f3822d = r2
            java.lang.Object r2 = r6.get(r4)
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2
        L_0x004f:
            r0.f3824f = r2
            goto L_0x0055
        L_0x0052:
            r0.f3822d = r3
            goto L_0x004f
        L_0x0055:
            r2 = 1
            if (r8 == 0) goto L_0x007f
            if (r9 == 0) goto L_0x007f
            int r8 = r0.f3821c
            int r9 = r0.f3822d
            if (r8 != r9) goto L_0x0067
            android.view.ViewGroup r3 = r0.f3823e
            android.view.ViewGroup r4 = r0.f3824f
            if (r3 != r4) goto L_0x0067
            return r0
        L_0x0067:
            if (r8 == r9) goto L_0x0075
            if (r8 != 0) goto L_0x0070
        L_0x006b:
            r0.f3820b = r1
        L_0x006d:
            r0.f3819a = r2
            goto L_0x008d
        L_0x0070:
            if (r9 != 0) goto L_0x008d
        L_0x0072:
            r0.f3820b = r2
            goto L_0x006d
        L_0x0075:
            android.view.ViewGroup r8 = r0.f3824f
            if (r8 != 0) goto L_0x007a
            goto L_0x006b
        L_0x007a:
            android.view.ViewGroup r8 = r0.f3823e
            if (r8 != 0) goto L_0x008d
            goto L_0x0072
        L_0x007f:
            if (r8 != 0) goto L_0x0086
            int r8 = r0.f3822d
            if (r8 != 0) goto L_0x0086
            goto L_0x0072
        L_0x0086:
            if (r9 != 0) goto L_0x008d
            int r8 = r0.f3821c
            if (r8 != 0) goto L_0x008d
            goto L_0x006b
        L_0x008d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Y.v(androidx.transition.J, androidx.transition.J):androidx.transition.X");
    }

    public void captureEndValues(J j2) {
        u(j2);
    }

    public void captureStartValues(J j2) {
        u(j2);
    }

    public Animator createAnimator(ViewGroup viewGroup, J j2, J j3) {
        X v2 = v(j2, j3);
        if (!v2.f3819a) {
            return null;
        }
        if (v2.f3823e == null && v2.f3824f == null) {
            return null;
        }
        if (v2.f3820b) {
            return onAppear(viewGroup, j2, v2.f3821c, j3, v2.f3822d);
        }
        return onDisappear(viewGroup, j2, v2.f3821c, j3, v2.f3822d);
    }

    public int getMode() {
        return this.mMode;
    }

    public String[] getTransitionProperties() {
        return sTransitionProperties;
    }

    public boolean isTransitionRequired(J j2, J j3) {
        if (j2 == null && j3 == null) {
            return false;
        }
        if (j2 != null && j3 != null && j3.f3795a.containsKey(PROPNAME_VISIBILITY) != j2.f3795a.containsKey(PROPNAME_VISIBILITY)) {
            return false;
        }
        X v2 = v(j2, j3);
        if (v2.f3819a) {
            return v2.f3821c == 0 || v2.f3822d == 0;
        }
        return false;
    }

    public boolean isVisible(J j2) {
        if (j2 == null) {
            return false;
        }
        HashMap hashMap = j2.f3795a;
        return ((Integer) hashMap.get(PROPNAME_VISIBILITY)).intValue() == 0 && ((View) hashMap.get(PROPNAME_PARENT)) != null;
    }

    public abstract Animator onAppear(ViewGroup viewGroup, View view, J j2, J j3);

    public Animator onAppear(ViewGroup viewGroup, J j2, int i2, J j3, int i3) {
        if ((this.mMode & 1) != 1 || j3 == null) {
            return null;
        }
        if (j2 == null) {
            View view = (View) j3.f3796b.getParent();
            if (v(getMatchedTransitionValues(view, false), getTransitionValues(view, false)).f3819a) {
                return null;
            }
        }
        return onAppear(viewGroup, j3.f3796b, j2, j3);
    }

    public abstract Animator onDisappear(ViewGroup viewGroup, View view, J j2, J j3);

    /* JADX WARNING: type inference failed for: r16v4, types: [android.view.ViewParent] */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x01aa, code lost:
        if (r0.mCanRemoveViews != false) goto L_0x01ac;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0048  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x0173  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public android.animation.Animator onDisappear(android.view.ViewGroup r19, androidx.transition.J r20, int r21, androidx.transition.J r22, int r23) {
        /*
            r18 = this;
            r0 = r18
            r1 = r19
            r2 = r20
            r3 = r22
            r4 = r23
            int r5 = r0.mMode
            r6 = 2
            r5 = r5 & r6
            r7 = 0
            if (r5 == r6) goto L_0x0012
            return r7
        L_0x0012:
            if (r2 != 0) goto L_0x0015
            return r7
        L_0x0015:
            android.view.View r5 = r2.f3796b
            if (r3 == 0) goto L_0x001c
            android.view.View r8 = r3.f3796b
            goto L_0x001d
        L_0x001c:
            r8 = r7
        L_0x001d:
            r9 = 2131297527(0x7f0904f7, float:1.8213001E38)
            java.lang.Object r10 = r5.getTag(r9)
            android.view.View r10 = (android.view.View) r10
            r12 = 1
            if (r10 == 0) goto L_0x002b
            goto L_0x01b5
        L_0x002b:
            if (r8 == 0) goto L_0x0042
            android.view.ViewParent r10 = r8.getParent()
            if (r10 != 0) goto L_0x0034
            goto L_0x0042
        L_0x0034:
            r10 = 4
            if (r4 != r10) goto L_0x0038
            goto L_0x003a
        L_0x0038:
            if (r5 != r8) goto L_0x003e
        L_0x003a:
            r10 = r8
            r13 = 0
            r8 = r7
            goto L_0x0046
        L_0x003e:
            r8 = r7
            r10 = r8
            r13 = r12
            goto L_0x0046
        L_0x0042:
            if (r8 == 0) goto L_0x003e
            r10 = r7
            r13 = 0
        L_0x0046:
            if (r13 == 0) goto L_0x01b1
            android.view.ViewParent r13 = r5.getParent()
            if (r13 != 0) goto L_0x0052
            r17 = r10
            goto L_0x01ac
        L_0x0052:
            android.view.ViewParent r13 = r5.getParent()
            boolean r13 = r13 instanceof android.view.View
            if (r13 == 0) goto L_0x01b1
            android.view.ViewParent r13 = r5.getParent()
            android.view.View r13 = (android.view.View) r13
            androidx.transition.J r14 = r0.getTransitionValues(r13, r12)
            androidx.transition.J r15 = r0.getMatchedTransitionValues(r13, r12)
            androidx.transition.X r14 = v(r14, r15)
            boolean r14 = r14.f3819a
            if (r14 != 0) goto L_0x0191
            boolean r8 = androidx.transition.I.f3794a
            android.graphics.Matrix r8 = new android.graphics.Matrix
            r8.<init>()
            int r14 = r13.getScrollX()
            int r14 = -r14
            float r14 = (float) r14
            int r13 = r13.getScrollY()
            int r13 = -r13
            float r13 = (float) r13
            r8.setTranslate(r14, r13)
            androidx.transition.T r13 = androidx.transition.M.f3802a
            r13.G(r5, r8)
            r13.H(r1, r8)
            android.graphics.RectF r13 = new android.graphics.RectF
            int r14 = r5.getWidth()
            float r14 = (float) r14
            int r15 = r5.getHeight()
            float r15 = (float) r15
            r7 = 0
            r13.<init>(r7, r7, r14, r15)
            r8.mapRect(r13)
            float r7 = r13.left
            int r7 = java.lang.Math.round(r7)
            float r14 = r13.top
            int r14 = java.lang.Math.round(r14)
            float r15 = r13.right
            int r15 = java.lang.Math.round(r15)
            float r9 = r13.bottom
            int r9 = java.lang.Math.round(r9)
            android.widget.ImageView r6 = new android.widget.ImageView
            android.content.Context r11 = r5.getContext()
            r6.<init>(r11)
            android.widget.ImageView$ScaleType r11 = android.widget.ImageView.ScaleType.CENTER_CROP
            r6.setScaleType(r11)
            boolean r11 = r5.isAttachedToWindow()
            r11 = r11 ^ r12
            if (r1 == 0) goto L_0x00d7
            boolean r16 = r19.isAttachedToWindow()
            if (r16 == 0) goto L_0x00d7
            r16 = r12
            goto L_0x00d9
        L_0x00d7:
            r16 = 0
        L_0x00d9:
            if (r11 == 0) goto L_0x00fa
            if (r16 != 0) goto L_0x00e2
            r17 = r10
            r0 = 0
            goto L_0x0171
        L_0x00e2:
            android.view.ViewParent r16 = r5.getParent()
            r12 = r16
            android.view.ViewGroup r12 = (android.view.ViewGroup) r12
            int r16 = r12.indexOfChild(r5)
            r17 = r10
            android.view.ViewGroupOverlay r10 = r19.getOverlay()
            r10.add(r5)
            r10 = r16
            goto L_0x00fe
        L_0x00fa:
            r17 = r10
            r10 = 0
            r12 = 0
        L_0x00fe:
            float r16 = r13.width()
            int r4 = java.lang.Math.round(r16)
            float r16 = r13.height()
            int r3 = java.lang.Math.round(r16)
            if (r4 <= 0) goto L_0x0164
            if (r3 <= 0) goto L_0x0164
            int r2 = r4 * r3
            float r2 = (float) r2
            r16 = 1233125376(0x49800000, float:1048576.0)
            float r2 = r16 / r2
            r0 = 1065353216(0x3f800000, float:1.0)
            float r0 = java.lang.Math.min(r0, r2)
            float r2 = (float) r4
            float r2 = r2 * r0
            int r2 = java.lang.Math.round(r2)
            float r3 = (float) r3
            float r3 = r3 * r0
            int r3 = java.lang.Math.round(r3)
            float r4 = r13.left
            float r4 = -r4
            float r13 = r13.top
            float r13 = -r13
            r8.postTranslate(r4, r13)
            r8.postScale(r0, r0)
            boolean r0 = androidx.transition.I.f3794a
            if (r0 == 0) goto L_0x0152
            android.graphics.Picture r0 = new android.graphics.Picture
            r0.<init>()
            android.graphics.Canvas r2 = r0.beginRecording(r2, r3)
            r2.concat(r8)
            r5.draw(r2)
            r0.endRecording()
            android.graphics.Bitmap r0 = androidx.transition.H.a(r0)
            goto L_0x0165
        L_0x0152:
            android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.ARGB_8888
            android.graphics.Bitmap r0 = android.graphics.Bitmap.createBitmap(r2, r3, r0)
            android.graphics.Canvas r2 = new android.graphics.Canvas
            r2.<init>(r0)
            r2.concat(r8)
            r5.draw(r2)
            goto L_0x0165
        L_0x0164:
            r0 = 0
        L_0x0165:
            if (r11 == 0) goto L_0x0171
            android.view.ViewGroupOverlay r2 = r19.getOverlay()
            r2.remove(r5)
            r12.addView(r5, r10)
        L_0x0171:
            if (r0 == 0) goto L_0x0176
            r6.setImageBitmap(r0)
        L_0x0176:
            int r0 = r15 - r7
            r2 = 1073741824(0x40000000, float:2.0)
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r2)
            int r3 = r9 - r14
            int r2 = android.view.View.MeasureSpec.makeMeasureSpec(r3, r2)
            r6.measure(r0, r2)
            r6.layout(r7, r14, r15, r9)
            r0 = r18
            r10 = r6
        L_0x018d:
            r7 = r17
            r12 = 0
            goto L_0x01b5
        L_0x0191:
            r17 = r10
            int r0 = r13.getId()
            android.view.ViewParent r2 = r13.getParent()
            if (r2 != 0) goto L_0x01ae
            r2 = -1
            if (r0 == r2) goto L_0x01ae
            android.view.View r0 = r1.findViewById(r0)
            if (r0 == 0) goto L_0x01ae
            r0 = r18
            boolean r2 = r0.mCanRemoveViews
            if (r2 == 0) goto L_0x01b3
        L_0x01ac:
            r10 = r5
            goto L_0x018d
        L_0x01ae:
            r0 = r18
            goto L_0x01b3
        L_0x01b1:
            r17 = r10
        L_0x01b3:
            r10 = r8
            goto L_0x018d
        L_0x01b5:
            r2 = r20
            if (r10 == 0) goto L_0x0219
            if (r12 != 0) goto L_0x01ee
            java.util.HashMap r3 = r2.f3795a
            java.lang.String r4 = "android:visibility:screenLocation"
            java.lang.Object r3 = r3.get(r4)
            int[] r3 = (int[]) r3
            r4 = 0
            r6 = r3[r4]
            r7 = 1
            r3 = r3[r7]
            r8 = 2
            int[] r8 = new int[r8]
            r1.getLocationOnScreen(r8)
            r4 = r8[r4]
            int r6 = r6 - r4
            int r4 = r10.getLeft()
            int r6 = r6 - r4
            r10.offsetLeftAndRight(r6)
            r4 = r8[r7]
            int r3 = r3 - r4
            int r4 = r10.getTop()
            int r3 = r3 - r4
            r10.offsetTopAndBottom(r3)
            android.view.ViewGroupOverlay r3 = r19.getOverlay()
            r3.add(r10)
        L_0x01ee:
            r3 = r22
            android.animation.Animator r2 = r0.onDisappear(r1, r10, r2, r3)
            if (r12 != 0) goto L_0x0218
            if (r2 != 0) goto L_0x0200
            android.view.ViewGroupOverlay r1 = r19.getOverlay()
            r1.remove(r10)
            goto L_0x0218
        L_0x0200:
            r3 = 2131297527(0x7f0904f7, float:1.8213001E38)
            r5.setTag(r3, r10)
            androidx.transition.W r3 = new androidx.transition.W
            r3.<init>(r0, r1, r10, r5)
            r2.addListener(r3)
            r2.addPauseListener(r3)
            androidx.transition.y r1 = r18.getRootTransition()
            r1.addListener(r3)
        L_0x0218:
            return r2
        L_0x0219:
            r3 = r22
            if (r7 == 0) goto L_0x0241
            int r4 = r7.getVisibility()
            r5 = 0
            androidx.transition.M.b(r7, r5)
            android.animation.Animator r1 = r0.onDisappear(r1, r7, r2, r3)
            if (r1 == 0) goto L_0x023d
            androidx.transition.V r2 = new androidx.transition.V
            r3 = r23
            r2.<init>(r3, r7)
            r1.addListener(r2)
            androidx.transition.y r3 = r18.getRootTransition()
            r3.addListener(r2)
            goto L_0x0240
        L_0x023d:
            androidx.transition.M.b(r7, r4)
        L_0x0240:
            return r1
        L_0x0241:
            r1 = 0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Y.onDisappear(android.view.ViewGroup, androidx.transition.J, int, androidx.transition.J, int):android.animation.Animator");
    }

    public void setMode(int i2) {
        if ((i2 & -4) == 0) {
            this.mMode = i2;
            return;
        }
        throw new IllegalArgumentException("Only MODE_IN and MODE_OUT flags are allowed");
    }
}
