package e0;

import android.content.Context;

public final /* synthetic */ class h implements Runnable {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f4661c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Context f4662d;

    public /* synthetic */ h(Context context, int i2) {
        this.f4661c = i2;
        this.f4662d = context;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x003e, code lost:
        if (r2 != null) goto L_0x0043;
     */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x004b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void run() {
        /*
            r11 = this;
            int r0 = r11.f4661c
            switch(r0) {
                case 0: goto L_0x0077;
                case 1: goto L_0x0068;
                case 2: goto L_0x000b;
                default: goto L_0x0005;
            }
        L_0x0005:
            android.content.Context r0 = r11.f4662d
            f.s.o(r0)
            return
        L_0x000b:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 1
            r2 = 33
            if (r0 < r2) goto L_0x0065
            android.content.ComponentName r3 = new android.content.ComponentName
            android.content.Context r4 = r11.f4662d
            java.lang.String r5 = "androidx.appcompat.app.AppLocalesMetadataHolderService"
            r3.<init>(r4, r5)
            android.content.pm.PackageManager r5 = r4.getPackageManager()
            int r5 = r5.getComponentEnabledSetting(r3)
            if (r5 == r1) goto L_0x0065
            if (r0 < r2) goto L_0x003c
            java.lang.Object r0 = f.s.b()
            if (r0 == 0) goto L_0x0041
            android.os.LocaleList r0 = f.C0328q.a(r0)
            G.j r2 = new G.j
            G.m r5 = new G.m
            r5.<init>(r0)
            r2.<init>(r5)
            goto L_0x0043
        L_0x003c:
            G.j r2 = f.s.f4881f
            if (r2 == 0) goto L_0x0041
            goto L_0x0043
        L_0x0041:
            G.j r2 = G.j.f283b
        L_0x0043:
            G.l r0 = r2.f284a
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L_0x005e
            java.lang.String r0 = z.i.e(r4)
            java.lang.String r2 = "locale"
            java.lang.Object r2 = r4.getSystemService(r2)
            if (r2 == 0) goto L_0x005e
            android.os.LocaleList r0 = f.C0327p.a(r0)
            f.C0328q.b(r2, r0)
        L_0x005e:
            android.content.pm.PackageManager r0 = r4.getPackageManager()
            r0.setComponentEnabledSetting(r3, r1, r1)
        L_0x0065:
            f.s.f4883j = r1
            return
        L_0x0068:
            e0.d r0 = new e0.d
            r1 = 0
            r0.<init>(r1)
            T1.g r1 = e0.f.f4650a
            r2 = 0
            android.content.Context r3 = r11.f4662d
            e0.f.u(r3, r0, r1, r2)
            return
        L_0x0077:
            java.util.concurrent.ThreadPoolExecutor r0 = new java.util.concurrent.ThreadPoolExecutor
            java.util.concurrent.TimeUnit r9 = java.util.concurrent.TimeUnit.MILLISECONDS
            java.util.concurrent.LinkedBlockingQueue r10 = new java.util.concurrent.LinkedBlockingQueue
            r10.<init>()
            r5 = 0
            r6 = 1
            r7 = 0
            r4 = r0
            r4.<init>(r5, r6, r7, r9, r10)
            e0.h r1 = new e0.h
            android.content.Context r2 = r11.f4662d
            r3 = 1
            r1.<init>(r2, r3)
            r0.execute(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: e0.h.run():void");
    }
}
