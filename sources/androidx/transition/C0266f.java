package androidx.transition;

import android.graphics.PointF;
import android.graphics.Rect;
import android.view.View;
import java.util.HashMap;

/* renamed from: androidx.transition.f  reason: case insensitive filesystem */
public final class C0266f extends C0284y {

    /* renamed from: c  reason: collision with root package name */
    public static final String[] f3834c = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};

    /* renamed from: d  reason: collision with root package name */
    public static final C0262b f3835d;

    /* renamed from: f  reason: collision with root package name */
    public static final C0262b f3836f;
    public static final C0262b g;

    /* renamed from: i  reason: collision with root package name */
    public static final C0262b f3837i;

    /* renamed from: j  reason: collision with root package name */
    public static final C0262b f3838j;

    static {
        Class<PointF> cls = PointF.class;
        f3835d = new C0262b("topLeft", 0, cls);
        f3836f = new C0262b("bottomRight", 1, cls);
        g = new C0262b("bottomRight", 2, cls);
        f3837i = new C0262b("topLeft", 3, cls);
        f3838j = new C0262b("position", 4, cls);
    }

    public static void u(J j2) {
        View view = j2.f3796b;
        if (view.isLaidOut() || view.getWidth() != 0 || view.getHeight() != 0) {
            HashMap hashMap = j2.f3795a;
            hashMap.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
            hashMap.put("android:changeBounds:parent", j2.f3796b.getParent());
        }
    }

    public final void captureEndValues(J j2) {
        u(j2);
    }

    public final void captureStartValues(J j2) {
        u(j2);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v8, resolved type: android.animation.ObjectAnimator} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v14, resolved type: android.animation.ObjectAnimator} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v8, resolved type: android.animation.AnimatorSet} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v16, resolved type: android.animation.ObjectAnimator} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x0113  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.animation.Animator createAnimator(android.view.ViewGroup r19, androidx.transition.J r20, androidx.transition.J r21) {
        /*
            r18 = this;
            r0 = r20
            r1 = r21
            if (r0 == 0) goto L_0x0008
            if (r1 != 0) goto L_0x000b
        L_0x0008:
            r0 = 0
            goto L_0x012b
        L_0x000b:
            java.util.HashMap r0 = r0.f3795a
            java.util.HashMap r6 = r1.f3795a
            java.lang.String r7 = "android:changeBounds:parent"
            java.lang.Object r8 = r0.get(r7)
            android.view.ViewGroup r8 = (android.view.ViewGroup) r8
            java.lang.Object r7 = r6.get(r7)
            android.view.ViewGroup r7 = (android.view.ViewGroup) r7
            if (r8 == 0) goto L_0x0021
            if (r7 != 0) goto L_0x0024
        L_0x0021:
            r0 = 0
            goto L_0x012b
        L_0x0024:
            android.view.View r1 = r1.f3796b
            java.lang.String r7 = "android:changeBounds:bounds"
            java.lang.Object r8 = r0.get(r7)
            android.graphics.Rect r8 = (android.graphics.Rect) r8
            java.lang.Object r7 = r6.get(r7)
            android.graphics.Rect r7 = (android.graphics.Rect) r7
            int r9 = r8.left
            int r10 = r7.left
            int r11 = r8.top
            int r12 = r7.top
            int r13 = r8.right
            int r14 = r7.right
            int r8 = r8.bottom
            int r7 = r7.bottom
            int r15 = r13 - r9
            int r5 = r8 - r11
            int r3 = r14 - r10
            int r2 = r7 - r12
            java.lang.String r4 = "android:changeBounds:clip"
            java.lang.Object r0 = r0.get(r4)
            android.graphics.Rect r0 = (android.graphics.Rect) r0
            java.lang.Object r4 = r6.get(r4)
            android.graphics.Rect r4 = (android.graphics.Rect) r4
            if (r15 == 0) goto L_0x005e
            if (r5 != 0) goto L_0x0062
        L_0x005e:
            if (r3 == 0) goto L_0x0073
            if (r2 == 0) goto L_0x0073
        L_0x0062:
            if (r9 != r10) goto L_0x0069
            if (r11 == r12) goto L_0x0067
            goto L_0x0069
        L_0x0067:
            r6 = 0
            goto L_0x006a
        L_0x0069:
            r6 = 1
        L_0x006a:
            if (r13 != r14) goto L_0x006e
            if (r8 == r7) goto L_0x0074
        L_0x006e:
            r16 = 1
            int r6 = r6 + 1
            goto L_0x0074
        L_0x0073:
            r6 = 0
        L_0x0074:
            if (r0 == 0) goto L_0x007f
            boolean r17 = r0.equals(r4)
            if (r17 == 0) goto L_0x007d
            goto L_0x007f
        L_0x007d:
            r0 = 1
            goto L_0x0084
        L_0x007f:
            if (r0 != 0) goto L_0x0085
            if (r4 == 0) goto L_0x0085
            goto L_0x007d
        L_0x0084:
            int r6 = r6 + r0
        L_0x0085:
            if (r6 <= 0) goto L_0x012a
            androidx.transition.M.a(r1, r9, r11, r13, r8)
            r0 = 2
            if (r6 != r0) goto L_0x00e8
            if (r15 != r3) goto L_0x00a4
            if (r5 != r2) goto L_0x00a4
            androidx.transition.o r0 = r18.getPathMotion()
            float r2 = (float) r9
            float r3 = (float) r11
            float r4 = (float) r10
            float r5 = (float) r12
            android.graphics.Path r0 = r0.getPath(r2, r3, r4, r5)
            androidx.transition.b r2 = f3838j
        L_0x009f:
            android.animation.ObjectAnimator r0 = androidx.transition.C0274n.a(r1, r2, r0)
            goto L_0x010b
        L_0x00a4:
            androidx.transition.e r0 = new androidx.transition.e
            r0.<init>(r1)
            androidx.transition.o r2 = r18.getPathMotion()
            float r3 = (float) r9
            float r4 = (float) r11
            float r5 = (float) r10
            float r6 = (float) r12
            android.graphics.Path r2 = r2.getPath(r3, r4, r5, r6)
            androidx.transition.b r3 = f3835d
            android.animation.ObjectAnimator r2 = androidx.transition.C0274n.a(r0, r3, r2)
            androidx.transition.o r3 = r18.getPathMotion()
            float r4 = (float) r13
            float r5 = (float) r8
            float r6 = (float) r14
            float r7 = (float) r7
            android.graphics.Path r3 = r3.getPath(r4, r5, r6, r7)
            androidx.transition.b r4 = f3836f
            android.animation.ObjectAnimator r3 = androidx.transition.C0274n.a(r0, r4, r3)
            android.animation.AnimatorSet r4 = new android.animation.AnimatorSet
            r4.<init>()
            r5 = 2
            android.animation.Animator[] r5 = new android.animation.Animator[r5]
            r6 = 0
            r5[r6] = r2
            r2 = 1
            r5[r2] = r3
            r4.playTogether(r5)
            androidx.transition.c r2 = new androidx.transition.c
            r2.<init>(r0)
            r4.addListener(r2)
            r0 = r4
            goto L_0x010b
        L_0x00e8:
            if (r9 != r10) goto L_0x00fc
            if (r11 == r12) goto L_0x00ed
            goto L_0x00fc
        L_0x00ed:
            androidx.transition.o r0 = r18.getPathMotion()
            float r2 = (float) r13
            float r3 = (float) r8
            float r4 = (float) r14
            float r5 = (float) r7
            android.graphics.Path r0 = r0.getPath(r2, r3, r4, r5)
            androidx.transition.b r2 = g
            goto L_0x009f
        L_0x00fc:
            androidx.transition.o r0 = r18.getPathMotion()
            float r2 = (float) r9
            float r3 = (float) r11
            float r4 = (float) r10
            float r5 = (float) r12
            android.graphics.Path r0 = r0.getPath(r2, r3, r4, r5)
            androidx.transition.b r2 = f3837i
            goto L_0x009f
        L_0x010b:
            android.view.ViewParent r2 = r1.getParent()
            boolean r2 = r2 instanceof android.view.ViewGroup
            if (r2 == 0) goto L_0x0129
            android.view.ViewParent r1 = r1.getParent()
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
            r2 = 1
            android.support.v4.media.session.b.E(r1, r2)
            androidx.transition.y r2 = r18.getRootTransition()
            androidx.transition.d r3 = new androidx.transition.d
            r3.<init>(r1)
            r2.addListener(r3)
        L_0x0129:
            return r0
        L_0x012a:
            r0 = 0
        L_0x012b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.C0266f.createAnimator(android.view.ViewGroup, androidx.transition.J, androidx.transition.J):android.animation.Animator");
    }

    public final String[] getTransitionProperties() {
        return f3834c;
    }

    public final boolean isSeekingSupported() {
        return true;
    }
}
