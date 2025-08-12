package f;

import C0.m;
import android.content.Context;
import android.content.IntentFilter;
import android.os.PowerManager;
import androidx.appcompat.view.menu.C0081d;

public final class A extends C0081d {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f4673c = 1;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ D f4674d;

    /* renamed from: e  reason: collision with root package name */
    public final Object f4675e;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public A(D d2, m mVar) {
        super(d2);
        this.f4674d = d2;
        this.f4675e = mVar;
    }

    public final IntentFilter d() {
        switch (this.f4673c) {
            case 0:
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
                return intentFilter;
            default:
                IntentFilter intentFilter2 = new IntentFilter();
                intentFilter2.addAction("android.intent.action.TIME_SET");
                intentFilter2.addAction("android.intent.action.TIMEZONE_CHANGED");
                intentFilter2.addAction("android.intent.action.TIME_TICK");
                return intentFilter2;
        }
    }

    /* JADX WARNING: type inference failed for: r0v22, types: [f.L, java.lang.Object] */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x0109 A[ORIG_RETURN, RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int e() {
        /*
            r21 = this;
            r1 = r21
            int r0 = r1.f4673c
            switch(r0) {
                case 0: goto L_0x010b;
                default: goto L_0x0007;
            }
        L_0x0007:
            java.lang.Object r0 = r1.f4675e
            C0.m r0 = (C0.m) r0
            java.lang.Object r2 = r0.f147d
            f.M r2 = (f.M) r2
            long r3 = r2.f4752b
            long r5 = java.lang.System.currentTimeMillis()
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            r4 = 1
            if (r3 <= 0) goto L_0x001e
            boolean r0 = r2.f4751a
            goto L_0x00f0
        L_0x001e:
            java.lang.Object r3 = r0.f145b
            android.content.Context r3 = (android.content.Context) r3
            java.lang.String r5 = "android.permission.ACCESS_COARSE_LOCATION"
            int r5 = C0.f.k(r3, r5)
            java.lang.String r6 = "Failed to get last known location"
            java.lang.String r7 = "TwilightManager"
            r8 = 0
            java.lang.Object r0 = r0.f146c
            r9 = r0
            android.location.LocationManager r9 = (android.location.LocationManager) r9
            if (r5 != 0) goto L_0x0048
            java.lang.String r0 = "network"
            boolean r5 = r9.isProviderEnabled(r0)     // Catch:{ Exception -> 0x0041 }
            if (r5 == 0) goto L_0x0045
            android.location.Location r0 = r9.getLastKnownLocation(r0)     // Catch:{ Exception -> 0x0041 }
            goto L_0x0046
        L_0x0041:
            r0 = move-exception
            android.util.Log.d(r7, r6, r0)
        L_0x0045:
            r0 = r8
        L_0x0046:
            r5 = r0
            goto L_0x0049
        L_0x0048:
            r5 = r8
        L_0x0049:
            java.lang.String r0 = "android.permission.ACCESS_FINE_LOCATION"
            int r0 = C0.f.k(r3, r0)
            if (r0 != 0) goto L_0x0062
            java.lang.String r0 = "gps"
            boolean r3 = r9.isProviderEnabled(r0)     // Catch:{ Exception -> 0x005e }
            if (r3 == 0) goto L_0x0062
            android.location.Location r8 = r9.getLastKnownLocation(r0)     // Catch:{ Exception -> 0x005e }
            goto L_0x0062
        L_0x005e:
            r0 = move-exception
            android.util.Log.d(r7, r6, r0)
        L_0x0062:
            if (r8 == 0) goto L_0x0074
            if (r5 == 0) goto L_0x0074
            long r9 = r8.getTime()
            long r11 = r5.getTime()
            int r0 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r0 <= 0) goto L_0x0077
        L_0x0072:
            r5 = r8
            goto L_0x0077
        L_0x0074:
            if (r8 == 0) goto L_0x0077
            goto L_0x0072
        L_0x0077:
            if (r5 == 0) goto L_0x00f3
            long r6 = java.lang.System.currentTimeMillis()
            f.L r0 = f.L.f4747d
            if (r0 != 0) goto L_0x0088
            f.L r0 = new f.L
            r0.<init>()
            f.L.f4747d = r0
        L_0x0088:
            f.L r0 = f.L.f4747d
            r15 = 86400000(0x5265c00, double:4.2687272E-316)
            long r13 = r6 - r15
            double r9 = r5.getLatitude()
            double r11 = r5.getLongitude()
            r8 = r0
            r8.a(r9, r11, r13)
            double r9 = r5.getLatitude()
            double r11 = r5.getLongitude()
            r13 = r6
            r8.a(r9, r11, r13)
            int r3 = r0.f4750c
            if (r3 != r4) goto L_0x00ad
            r3 = r4
            goto L_0x00ae
        L_0x00ad:
            r3 = 0
        L_0x00ae:
            long r13 = r0.f4749b
            long r11 = r0.f4748a
            long r15 = r15 + r6
            double r9 = r5.getLatitude()
            double r17 = r5.getLongitude()
            r8 = r0
            r19 = r11
            r11 = r17
            r17 = r13
            r13 = r15
            r8.a(r9, r11, r13)
            long r13 = r0.f4749b
            r8 = -1
            int r0 = (r17 > r8 ? 1 : (r17 == r8 ? 0 : -1))
            if (r0 == 0) goto L_0x00e6
            int r0 = (r19 > r8 ? 1 : (r19 == r8 ? 0 : -1))
            if (r0 != 0) goto L_0x00d3
            goto L_0x00e6
        L_0x00d3:
            int r0 = (r6 > r19 ? 1 : (r6 == r19 ? 0 : -1))
            if (r0 <= 0) goto L_0x00d8
            goto L_0x00e1
        L_0x00d8:
            int r0 = (r6 > r17 ? 1 : (r6 == r17 ? 0 : -1))
            if (r0 <= 0) goto L_0x00df
            r13 = r19
            goto L_0x00e1
        L_0x00df:
            r13 = r17
        L_0x00e1:
            r5 = 60000(0xea60, double:2.9644E-319)
            long r13 = r13 + r5
            goto L_0x00eb
        L_0x00e6:
            r8 = 43200000(0x2932e00, double:2.1343636E-316)
            long r13 = r6 + r8
        L_0x00eb:
            r2.f4751a = r3
            r2.f4752b = r13
            r0 = r3
        L_0x00f0:
            if (r0 == 0) goto L_0x010a
            goto L_0x0109
        L_0x00f3:
            java.lang.String r0 = "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values."
            android.util.Log.i(r7, r0)
            java.util.Calendar r0 = java.util.Calendar.getInstance()
            r2 = 11
            int r0 = r0.get(r2)
            r2 = 6
            if (r0 < r2) goto L_0x0109
            r2 = 22
            if (r0 < r2) goto L_0x010a
        L_0x0109:
            r4 = 2
        L_0x010a:
            return r4
        L_0x010b:
            java.lang.Object r0 = r1.f4675e
            android.os.PowerManager r0 = (android.os.PowerManager) r0
            boolean r0 = f.w.a(r0)
            if (r0 == 0) goto L_0x0117
            r0 = 2
            goto L_0x0118
        L_0x0117:
            r0 = 1
        L_0x0118:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: f.A.e():int");
    }

    public final void g() {
        switch (this.f4673c) {
            case 0:
                this.f4674d.p(true, true);
                return;
            default:
                this.f4674d.p(true, true);
                return;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public A(D d2, Context context) {
        super(d2);
        this.f4674d = d2;
        this.f4675e = (PowerManager) context.getApplicationContext().getSystemService("power");
    }
}
