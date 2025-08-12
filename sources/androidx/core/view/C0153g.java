package androidx.core.view;

import H0.C0000a;
import android.content.Context;
import android.view.VelocityTracker;
import com.google.android.gms.common.api.Api;

/* renamed from: androidx.core.view.g  reason: case insensitive filesystem */
public final class C0153g {

    /* renamed from: a  reason: collision with root package name */
    public final Context f2929a;

    /* renamed from: b  reason: collision with root package name */
    public final C0155h f2930b;

    /* renamed from: c  reason: collision with root package name */
    public final C0000a f2931c;

    /* renamed from: d  reason: collision with root package name */
    public final C0000a f2932d;

    /* renamed from: e  reason: collision with root package name */
    public VelocityTracker f2933e;

    /* renamed from: f  reason: collision with root package name */
    public float f2934f;
    public int g = -1;

    /* renamed from: h  reason: collision with root package name */
    public int f2935h = -1;

    /* renamed from: i  reason: collision with root package name */
    public int f2936i = -1;

    /* renamed from: j  reason: collision with root package name */
    public final int[] f2937j = {Api.BaseClientBuilder.API_PRIORITY_OTHER, 0};

    public C0153g(Context context, C0155h hVar) {
        C0000a aVar = new C0000a(21);
        C0000a aVar2 = new C0000a(21);
        this.f2929a = context;
        this.f2930b = hVar;
        this.f2931c = aVar;
        this.f2932d = aVar2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:140:0x02a1, code lost:
        if (r1 != 0.0f) goto L_0x02a5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0074, code lost:
        if (r3 >= 0) goto L_0x0047;
     */
    /* JADX WARNING: Removed duplicated region for block: B:115:0x023f  */
    /* JADX WARNING: Removed duplicated region for block: B:117:0x0247  */
    /* JADX WARNING: Removed duplicated region for block: B:145:0x02b4 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:146:0x02b5  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(android.view.MotionEvent r27, int r28) {
        /*
            r26 = this;
            r0 = r26
            r1 = r27
            r2 = r28
            int r5 = r27.getSource()
            int r6 = r27.getDeviceId()
            int r7 = r0.f2935h
            r10 = 34
            r11 = 4194304(0x400000, float:5.877472E-39)
            int[] r13 = r0.f2937j
            if (r7 != r5) goto L_0x0025
            int r7 = r0.f2936i
            if (r7 != r6) goto L_0x0025
            int r7 = r0.g
            if (r7 == r2) goto L_0x0021
            goto L_0x0025
        L_0x0021:
            r3 = 0
            r15 = 0
            goto L_0x00d8
        L_0x0025:
            H0.a r7 = r0.f2931c
            r7.getClass()
            android.content.Context r7 = r0.f2929a
            android.view.ViewConfiguration r14 = android.view.ViewConfiguration.get(r7)
            int r15 = r27.getDeviceId()
            int r3 = r27.getSource()
            int r9 = android.os.Build.VERSION.SDK_INT
            java.lang.String r4 = "android"
            java.lang.String r8 = "dimen"
            r12 = -1
            if (r9 < r10) goto L_0x0049
            java.lang.reflect.Method r18 = androidx.core.view.C0152f0.f2928a
            int r3 = androidx.core.view.C0150e0.b(r14, r15, r2, r3)
        L_0x0047:
            r15 = 0
            goto L_0x0080
        L_0x0049:
            java.lang.reflect.Method r18 = androidx.core.view.C0152f0.f2928a
            android.view.InputDevice r15 = android.view.InputDevice.getDevice(r15)
            if (r15 == 0) goto L_0x007c
            android.view.InputDevice$MotionRange r15 = r15.getMotionRange(r2, r3)
            if (r15 == 0) goto L_0x007c
            android.content.res.Resources r15 = r7.getResources()
            if (r3 != r11) goto L_0x0068
            r3 = 26
            if (r2 != r3) goto L_0x0068
            java.lang.String r3 = "config_viewMinRotaryEncoderFlingVelocity"
            int r3 = r15.getIdentifier(r3, r8, r4)
            goto L_0x0069
        L_0x0068:
            r3 = r12
        L_0x0069:
            java.util.Objects.requireNonNull(r14)
            if (r3 == r12) goto L_0x0077
            if (r3 == 0) goto L_0x007c
            int r3 = r15.getDimensionPixelSize(r3)
            if (r3 >= 0) goto L_0x0047
            goto L_0x007c
        L_0x0077:
            int r3 = r14.getScaledMinimumFlingVelocity()
            goto L_0x0047
        L_0x007c:
            r3 = 2147483647(0x7fffffff, float:NaN)
            goto L_0x0047
        L_0x0080:
            r13[r15] = r3
            int r3 = r27.getDeviceId()
            int r15 = r27.getSource()
            if (r9 < r10) goto L_0x0092
            int r3 = androidx.core.view.C0150e0.a(r14, r3, r2, r15)
        L_0x0090:
            r4 = 1
            goto L_0x00ce
        L_0x0092:
            android.view.InputDevice r3 = android.view.InputDevice.getDevice(r3)
            if (r3 == 0) goto L_0x00a0
            android.view.InputDevice$MotionRange r3 = r3.getMotionRange(r2, r15)
            if (r3 == 0) goto L_0x00a0
            r3 = 1
            goto L_0x00a1
        L_0x00a0:
            r3 = 0
        L_0x00a1:
            r9 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r3 != 0) goto L_0x00a7
        L_0x00a5:
            r3 = r9
            goto L_0x0090
        L_0x00a7:
            android.content.res.Resources r3 = r7.getResources()
            if (r15 != r11) goto L_0x00b8
            r7 = 26
            if (r2 != r7) goto L_0x00b8
            java.lang.String r7 = "config_viewMaxRotaryEncoderFlingVelocity"
            int r4 = r3.getIdentifier(r7, r8, r4)
            goto L_0x00b9
        L_0x00b8:
            r4 = r12
        L_0x00b9:
            java.util.Objects.requireNonNull(r14)
            if (r4 == r12) goto L_0x00c9
            if (r4 == 0) goto L_0x00a5
            int r3 = r3.getDimensionPixelSize(r4)
            if (r3 >= 0) goto L_0x00c7
            goto L_0x00a5
        L_0x00c7:
            r9 = r3
            goto L_0x00a5
        L_0x00c9:
            int r3 = r14.getScaledMaximumFlingVelocity()
            goto L_0x0090
        L_0x00ce:
            r13[r4] = r3
            r0.f2935h = r5
            r0.f2936i = r6
            r0.g = r2
            r3 = 0
            r15 = 1
        L_0x00d8:
            r4 = r13[r3]
            r3 = 2147483647(0x7fffffff, float:NaN)
            if (r4 != r3) goto L_0x00ea
            android.view.VelocityTracker r1 = r0.f2933e
            if (r1 == 0) goto L_0x00e9
            r1.recycle()
            r1 = 0
            r0.f2933e = r1
        L_0x00e9:
            return
        L_0x00ea:
            android.view.VelocityTracker r3 = r0.f2933e
            if (r3 != 0) goto L_0x00f4
            android.view.VelocityTracker r3 = android.view.VelocityTracker.obtain()
            r0.f2933e = r3
        L_0x00f4:
            android.view.VelocityTracker r3 = r0.f2933e
            H0.a r4 = r0.f2932d
            r4.getClass()
            java.util.Map r4 = androidx.core.view.H.f2888a
            r3.addMovement(r1)
            int r4 = android.os.Build.VERSION.SDK_INT
            r5 = 0
            if (r4 < r10) goto L_0x0106
            goto L_0x015e
        L_0x0106:
            int r4 = r27.getSource()
            if (r4 != r11) goto L_0x015e
            java.util.Map r4 = androidx.core.view.H.f2888a
            boolean r6 = r4.containsKey(r3)
            if (r6 != 0) goto L_0x011c
            androidx.core.view.I r6 = new androidx.core.view.I
            r6.<init>()
            r4.put(r3, r6)
        L_0x011c:
            java.lang.Object r4 = r4.get(r3)
            androidx.core.view.I r4 = (androidx.core.view.I) r4
            r4.getClass()
            long r6 = r27.getEventTime()
            int r8 = r4.f2893d
            long[] r9 = r4.f2891b
            if (r8 == 0) goto L_0x0140
            int r8 = r4.f2894e
            r11 = r9[r8]
            long r11 = r6 - r11
            r18 = 40
            int r8 = (r11 > r18 ? 1 : (r11 == r18 ? 0 : -1))
            if (r8 <= 0) goto L_0x0140
            r8 = 0
            r4.f2893d = r8
            r4.f2892c = r5
        L_0x0140:
            int r8 = r4.f2894e
            r11 = 1
            int r8 = r8 + r11
            r12 = 20
            int r8 = r8 % r12
            r4.f2894e = r8
            int r14 = r4.f2893d
            if (r14 == r12) goto L_0x0150
            int r14 = r14 + r11
            r4.f2893d = r14
        L_0x0150:
            r11 = 26
            float r1 = r1.getAxisValue(r11)
            float[] r11 = r4.f2890a
            r11[r8] = r1
            int r1 = r4.f2894e
            r9[r1] = r6
        L_0x015e:
            r1 = 1000(0x3e8, float:1.401E-42)
            r4 = 2139095039(0x7f7fffff, float:3.4028235E38)
            r3.computeCurrentVelocity(r1, r4)
            java.util.Map r6 = androidx.core.view.H.f2888a
            java.lang.Object r6 = r6.get(r3)
            androidx.core.view.I r6 = (androidx.core.view.I) r6
            if (r6 == 0) goto L_0x0256
            int r7 = r6.f2893d
            r8 = 2
            if (r7 >= r8) goto L_0x0179
        L_0x0175:
            r7 = r5
        L_0x0176:
            r4 = r6
            goto L_0x022f
        L_0x0179:
            int r9 = r6.f2894e
            r11 = 20
            int r12 = r9 + 20
            r14 = 1
            int r7 = r7 - r14
            int r12 = r12 - r7
            int r12 = r12 % r11
            long[] r7 = r6.f2891b
            r18 = r7[r9]
        L_0x0187:
            r20 = r7[r12]
            long r22 = r18 - r20
            r24 = 100
            int r9 = (r22 > r24 ? 1 : (r22 == r24 ? 0 : -1))
            if (r9 <= 0) goto L_0x019c
            int r9 = r6.f2893d
            r11 = 1
            int r9 = r9 - r11
            r6.f2893d = r9
            int r12 = r12 + r11
            r9 = 20
            int r12 = r12 % r9
            goto L_0x0187
        L_0x019c:
            r9 = 20
            r11 = 1
            int r14 = r6.f2893d
            if (r14 >= r8) goto L_0x01a4
            goto L_0x0175
        L_0x01a4:
            float[] r10 = r6.f2890a
            if (r14 != r8) goto L_0x01b8
            int r12 = r12 + r11
            int r12 = r12 % r9
            r8 = r7[r12]
            int r7 = (r20 > r8 ? 1 : (r20 == r8 ? 0 : -1))
            if (r7 != 0) goto L_0x01b1
            goto L_0x0175
        L_0x01b1:
            r7 = r10[r12]
            long r8 = r8 - r20
            float r8 = (float) r8
            float r7 = r7 / r8
            goto L_0x0176
        L_0x01b8:
            r11 = r5
            r8 = 0
            r9 = 0
        L_0x01bb:
            int r14 = r6.f2893d
            r17 = 1
            int r14 = r14 + -1
            r18 = 1073741824(0x40000000, float:2.0)
            r19 = 1065353216(0x3f800000, float:1.0)
            r20 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r8 >= r14) goto L_0x0217
            int r14 = r8 + r12
            r16 = 20
            int r21 = r14 % 20
            r21 = r7[r21]
            int r14 = r14 + 1
            int r14 = r14 % 20
            r23 = r7[r14]
            int r23 = (r23 > r21 ? 1 : (r23 == r21 ? 0 : -1))
            if (r23 != 0) goto L_0x01df
            r4 = r6
            r1 = r17
            goto L_0x020c
        L_0x01df:
            int r9 = r9 + 1
            int r23 = (r11 > r5 ? 1 : (r11 == r5 ? 0 : -1))
            if (r23 >= 0) goto L_0x01e7
            r19 = r20
        L_0x01e7:
            float r20 = java.lang.Math.abs(r11)
            float r4 = r20 * r18
            double r1 = (double) r4
            double r1 = java.lang.Math.sqrt(r1)
            float r1 = (float) r1
            float r19 = r19 * r1
            r1 = r10[r14]
            r24 = r7[r14]
            r4 = r6
            long r5 = r24 - r21
            float r5 = (float) r5
            float r1 = r1 / r5
            float r5 = r1 - r19
            float r1 = java.lang.Math.abs(r1)
            float r1 = r1 * r5
            float r11 = r11 + r1
            r1 = 1
            if (r9 != r1) goto L_0x020c
            r5 = 1056964608(0x3f000000, float:0.5)
            float r11 = r11 * r5
        L_0x020c:
            int r8 = r8 + r1
            r2 = r28
            r6 = r4
            r1 = 1000(0x3e8, float:1.401E-42)
            r4 = 2139095039(0x7f7fffff, float:3.4028235E38)
            r5 = 0
            goto L_0x01bb
        L_0x0217:
            r1 = r5
            r4 = r6
            int r5 = (r11 > r1 ? 1 : (r11 == r1 ? 0 : -1))
            if (r5 >= 0) goto L_0x021f
            r19 = r20
        L_0x021f:
            float r1 = java.lang.Math.abs(r11)
            float r1 = r1 * r18
            double r5 = (double) r1
            double r5 = java.lang.Math.sqrt(r5)
            float r1 = (float) r5
            float r7 = r19 * r1
            r1 = 1000(0x3e8, float:1.401E-42)
        L_0x022f:
            float r1 = (float) r1
            float r7 = r7 * r1
            r4.f2892c = r7
            r1 = 2139095039(0x7f7fffff, float:3.4028235E38)
            float r5 = java.lang.Math.abs(r1)
            float r5 = -r5
            int r5 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r5 >= 0) goto L_0x0247
            float r1 = java.lang.Math.abs(r1)
            float r1 = -r1
        L_0x0244:
            r4.f2892c = r1
            goto L_0x0256
        L_0x0247:
            float r5 = r4.f2892c
            float r6 = java.lang.Math.abs(r1)
            int r5 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r5 <= 0) goto L_0x0256
            float r1 = java.lang.Math.abs(r1)
            goto L_0x0244
        L_0x0256:
            int r1 = android.os.Build.VERSION.SDK_INT
            r4 = 34
            if (r1 < r4) goto L_0x0263
            r1 = r28
            float r1 = androidx.core.view.G.a(r3, r1)
            goto L_0x0287
        L_0x0263:
            r1 = r28
            if (r1 != 0) goto L_0x026c
            float r1 = r3.getXVelocity()
            goto L_0x0287
        L_0x026c:
            r4 = 1
            if (r1 != r4) goto L_0x0274
            float r1 = r3.getYVelocity()
            goto L_0x0287
        L_0x0274:
            java.util.Map r4 = androidx.core.view.H.f2888a
            java.lang.Object r3 = r4.get(r3)
            androidx.core.view.I r3 = (androidx.core.view.I) r3
            if (r3 == 0) goto L_0x0286
            r4 = 26
            if (r1 == r4) goto L_0x0283
            goto L_0x0286
        L_0x0283:
            float r1 = r3.f2892c
            goto L_0x0287
        L_0x0286:
            r1 = 0
        L_0x0287:
            androidx.core.view.h r3 = r0.f2930b
            float r4 = r3.o()
            float r4 = r4 * r1
            float r1 = java.lang.Math.signum(r4)
            if (r15 != 0) goto L_0x02a4
            float r5 = r0.f2934f
            float r5 = java.lang.Math.signum(r5)
            int r5 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            r2 = 0
            if (r5 == 0) goto L_0x02a8
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 == 0) goto L_0x02a8
            goto L_0x02a5
        L_0x02a4:
            r2 = 0
        L_0x02a5:
            r3.p()
        L_0x02a8:
            float r1 = java.lang.Math.abs(r4)
            r5 = 0
            r5 = r13[r5]
            float r5 = (float) r5
            int r1 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r1 >= 0) goto L_0x02b5
            return
        L_0x02b5:
            r1 = 1
            r1 = r13[r1]
            int r5 = -r1
            float r5 = (float) r5
            float r1 = (float) r1
            float r1 = java.lang.Math.min(r4, r1)
            float r1 = java.lang.Math.max(r5, r1)
            boolean r3 = r3.f(r1)
            if (r3 == 0) goto L_0x02cb
            r5 = r1
            goto L_0x02cc
        L_0x02cb:
            r5 = r2
        L_0x02cc:
            r0.f2934f = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.C0153g.a(android.view.MotionEvent, int):void");
    }
}
