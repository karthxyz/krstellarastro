package androidx.dynamicanimation.animation;

import C0.m;
import android.view.Choreographer;

public final class a implements Choreographer.FrameCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ m f3050a;

    public a(m mVar) {
        this.f3050a = mVar;
    }

    /* JADX WARNING: Removed duplicated region for block: B:33:0x0138  */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x019a A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void doFrame(long r31) {
        /*
            r30 = this;
            r0 = r30
            C0.m r1 = r0.f3050a
            java.lang.Object r1 = r1.f145b
            C.j r1 = (C.j) r1
            r1.getClass()
            long r2 = android.os.SystemClock.uptimeMillis()
            java.lang.Object r1 = r1.f101d
            androidx.dynamicanimation.animation.b r1 = (androidx.dynamicanimation.animation.b) r1
            r1.getClass()
            long r4 = android.os.SystemClock.uptimeMillis()
            r6 = 0
            r7 = r6
        L_0x001c:
            java.util.ArrayList r8 = r1.f3053b
            int r9 = r8.size()
            if (r7 >= r9) goto L_0x019f
            java.lang.Object r8 = r8.get(r7)
            androidx.dynamicanimation.animation.h r8 = (androidx.dynamicanimation.animation.h) r8
            if (r8 != 0) goto L_0x0030
        L_0x002c:
            r29 = r7
            goto L_0x019a
        L_0x0030:
            p.k r9 = r1.f3052a
            java.lang.Object r11 = r9.get(r8)
            java.lang.Long r11 = (java.lang.Long) r11
            if (r11 != 0) goto L_0x003b
            goto L_0x0046
        L_0x003b:
            long r11 = r11.longValue()
            int r11 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            if (r11 >= 0) goto L_0x002c
            r9.remove(r8)
        L_0x0046:
            long r11 = r8.g
            r13 = 0
            int r9 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r9 != 0) goto L_0x0056
            r8.g = r2
            float r9 = r8.f3067b
            r8.a(r9)
            goto L_0x002c
        L_0x0056:
            long r20 = r2 - r11
            r8.g = r2
            boolean r9 = r8.f3077m
            r12 = 2139095039(0x7f7fffff, float:3.4028235E38)
            r15 = 0
            if (r9 == 0) goto L_0x007f
            float r9 = r8.f3076l
            int r16 = (r9 > r12 ? 1 : (r9 == r12 ? 0 : -1))
            if (r16 == 0) goto L_0x006f
            androidx.dynamicanimation.animation.i r13 = r8.f3075k
            double r10 = (double) r9
            r13.f3085i = r10
            r8.f3076l = r12
        L_0x006f:
            androidx.dynamicanimation.animation.i r9 = r8.f3075k
            double r9 = r9.f3085i
            float r9 = (float) r9
            r8.f3067b = r9
            r8.f3066a = r15
            r8.f3077m = r6
            r29 = r7
        L_0x007c:
            r14 = 1
            goto L_0x011f
        L_0x007f:
            float r9 = r8.f3076l
            int r9 = (r9 > r12 ? 1 : (r9 == r12 ? 0 : -1))
            if (r9 == 0) goto L_0x00c6
            androidx.dynamicanimation.animation.i r9 = r8.f3075k
            double r10 = r9.f3085i
            float r10 = r8.f3067b
            double r10 = (double) r10
            float r13 = r8.f3066a
            double r14 = (double) r13
            r17 = 2
            long r17 = r20 / r17
            r22 = r9
            r23 = r10
            r25 = r14
            r27 = r17
            androidx.dynamicanimation.animation.d r9 = r22.a(r23, r25, r27)
            androidx.dynamicanimation.animation.i r10 = r8.f3075k
            float r11 = r8.f3076l
            double r13 = (double) r11
            r10.f3085i = r13
            r8.f3076l = r12
            float r11 = r9.f3058a
            double r13 = (double) r11
            float r9 = r9.f3059b
            r29 = r7
            double r6 = (double) r9
            r22 = r10
            r23 = r13
            r25 = r6
            r27 = r17
            androidx.dynamicanimation.animation.d r6 = r22.a(r23, r25, r27)
            float r7 = r6.f3058a
            r8.f3067b = r7
            float r6 = r6.f3059b
            r8.f3066a = r6
            r13 = 0
            goto L_0x00e1
        L_0x00c6:
            r29 = r7
            androidx.dynamicanimation.animation.i r15 = r8.f3075k
            float r6 = r8.f3067b
            double r6 = (double) r6
            float r9 = r8.f3066a
            double r9 = (double) r9
            r13 = 0
            r16 = r6
            r18 = r9
            androidx.dynamicanimation.animation.d r6 = r15.a(r16, r18, r20)
            float r7 = r6.f3058a
            r8.f3067b = r7
            float r6 = r6.f3059b
            r8.f3066a = r6
        L_0x00e1:
            float r6 = r8.f3067b
            r7 = -8388609(0xffffffffff7fffff, float:-3.4028235E38)
            float r6 = java.lang.Math.max(r6, r7)
            r8.f3067b = r6
            float r6 = java.lang.Math.min(r6, r12)
            r8.f3067b = r6
            float r7 = r8.f3066a
            androidx.dynamicanimation.animation.i r9 = r8.f3075k
            r9.getClass()
            float r7 = java.lang.Math.abs(r7)
            double r14 = (double) r7
            double r11 = r9.f3082e
            int r11 = (r14 > r11 ? 1 : (r14 == r11 ? 0 : -1))
            if (r11 >= 0) goto L_0x011e
            double r11 = r9.f3085i
            float r11 = (float) r11
            float r6 = r6 - r11
            float r6 = java.lang.Math.abs(r6)
            double r11 = (double) r6
            double r14 = r9.f3081d
            int r6 = (r11 > r14 ? 1 : (r11 == r14 ? 0 : -1))
            if (r6 >= 0) goto L_0x011e
            androidx.dynamicanimation.animation.i r6 = r8.f3075k
            double r11 = r6.f3085i
            float r6 = (float) r11
            r8.f3067b = r6
            r8.f3066a = r13
            goto L_0x007c
        L_0x011e:
            r14 = 0
        L_0x011f:
            float r6 = r8.f3067b
            r7 = 2139095039(0x7f7fffff, float:3.4028235E38)
            float r6 = java.lang.Math.min(r6, r7)
            r8.f3067b = r6
            r7 = -8388609(0xffffffffff7fffff, float:-3.4028235E38)
            float r6 = java.lang.Math.max(r6, r7)
            r8.f3067b = r6
            r8.a(r6)
            if (r14 == 0) goto L_0x019a
            r6 = 0
            r8.f3071f = r6
            java.lang.ThreadLocal r6 = androidx.dynamicanimation.animation.b.f3051f
            java.lang.Object r7 = r6.get()
            if (r7 != 0) goto L_0x014b
            androidx.dynamicanimation.animation.b r7 = new androidx.dynamicanimation.animation.b
            r7.<init>()
            r6.set(r7)
        L_0x014b:
            java.lang.Object r6 = r6.get()
            androidx.dynamicanimation.animation.b r6 = (androidx.dynamicanimation.animation.b) r6
            p.k r7 = r6.f3052a
            r7.remove(r8)
            java.util.ArrayList r7 = r6.f3053b
            int r9 = r7.indexOf(r8)
            r10 = 0
            if (r9 < 0) goto L_0x0165
            r7.set(r9, r10)
            r7 = 1
            r6.f3056e = r7
        L_0x0165:
            r6 = 0
            r8.g = r6
            r6 = 0
            r8.f3068c = r6
            r6 = 0
        L_0x016d:
            java.util.ArrayList r7 = r8.f3073i
            int r9 = r7.size()
            if (r6 >= r9) goto L_0x0186
            java.lang.Object r9 = r7.get(r6)
            if (r9 != 0) goto L_0x017e
            int r6 = r6 + 1
            goto L_0x016d
        L_0x017e:
            java.lang.Object r1 = r7.get(r6)
            com.google.common.math.a.n(r1)
            throw r10
        L_0x0186:
            int r6 = r7.size()
            r8 = 1
            int r6 = r6 - r8
        L_0x018c:
            if (r6 < 0) goto L_0x019a
            java.lang.Object r8 = r7.get(r6)
            if (r8 != 0) goto L_0x0197
            r7.remove(r6)
        L_0x0197:
            int r6 = r6 + -1
            goto L_0x018c
        L_0x019a:
            int r7 = r29 + 1
            r6 = 0
            goto L_0x001c
        L_0x019f:
            boolean r2 = r1.f3056e
            if (r2 == 0) goto L_0x01ba
            int r2 = r8.size()
            r3 = 1
            int r2 = r2 - r3
        L_0x01a9:
            if (r2 < 0) goto L_0x01b7
            java.lang.Object r3 = r8.get(r2)
            if (r3 != 0) goto L_0x01b4
            r8.remove(r2)
        L_0x01b4:
            int r2 = r2 + -1
            goto L_0x01a9
        L_0x01b7:
            r2 = 0
            r1.f3056e = r2
        L_0x01ba:
            int r2 = r8.size()
            if (r2 <= 0) goto L_0x01da
            C0.m r2 = r1.f3055d
            if (r2 != 0) goto L_0x01cd
            C0.m r2 = new C0.m
            C.j r3 = r1.f3054c
            r2.<init>((C.j) r3)
            r1.f3055d = r2
        L_0x01cd:
            C0.m r1 = r1.f3055d
            java.lang.Object r2 = r1.f147d
            androidx.dynamicanimation.animation.a r2 = (androidx.dynamicanimation.animation.a) r2
            java.lang.Object r1 = r1.f146c
            android.view.Choreographer r1 = (android.view.Choreographer) r1
            r1.postFrameCallback(r2)
        L_0x01da:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.dynamicanimation.animation.a.doFrame(long):void");
    }
}
