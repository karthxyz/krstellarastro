package A0;

import C0.i;
import android.content.Context;
import android.content.IntentFilter;

public final class a extends e {
    public final /* synthetic */ int g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(Context context, i iVar, int i2) {
        super(context, iVar);
        this.g = i2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0036, code lost:
        if (r0.equals("android.intent.action.DEVICE_STORAGE_OK") == false) goto L_0x003f;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object a() {
        /*
            r5 = this;
            int r0 = r5.g
            switch(r0) {
                case 0: goto L_0x008a;
                case 1: goto L_0x0045;
                default: goto L_0x0005;
            }
        L_0x0005:
            android.content.IntentFilter r0 = r5.e()
            android.content.Context r1 = r5.f12b
            r2 = 0
            android.content.Intent r0 = r1.registerReceiver(r2, r0)
            r1 = 1
            if (r0 == 0) goto L_0x0040
            java.lang.String r2 = r0.getAction()
            if (r2 != 0) goto L_0x001a
            goto L_0x0040
        L_0x001a:
            java.lang.String r0 = r0.getAction()
            r2 = 0
            if (r0 == 0) goto L_0x003f
            int r3 = r0.hashCode()
            r4 = -1181163412(0xffffffffb998e06c, float:-2.9158907E-4)
            if (r3 == r4) goto L_0x0039
            r4 = -730838620(0xffffffffd47049a4, float:-4.12811054E12)
            if (r3 == r4) goto L_0x0030
            goto L_0x003f
        L_0x0030:
            java.lang.String r3 = "android.intent.action.DEVICE_STORAGE_OK"
            boolean r0 = r0.equals(r3)
            if (r0 != 0) goto L_0x0040
            goto L_0x003f
        L_0x0039:
            java.lang.String r1 = "android.intent.action.DEVICE_STORAGE_LOW"
            boolean r0 = r0.equals(r1)
        L_0x003f:
            r1 = r2
        L_0x0040:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            return r0
        L_0x0045:
            android.content.IntentFilter r0 = new android.content.IntentFilter
            java.lang.String r1 = "android.intent.action.BATTERY_CHANGED"
            r0.<init>(r1)
            r1 = 0
            android.content.Context r2 = r5.f12b
            android.content.Intent r0 = r2.registerReceiver(r1, r0)
            if (r0 != 0) goto L_0x0063
            t0.x r0 = t0.x.e()
            java.lang.String r1 = A0.c.f3a
            java.lang.String r2 = "getInitialState - null intent received"
            r0.c(r1, r2)
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            goto L_0x0089
        L_0x0063:
            java.lang.String r1 = "status"
            r2 = -1
            int r1 = r0.getIntExtra(r1, r2)
            java.lang.String r3 = "level"
            int r3 = r0.getIntExtra(r3, r2)
            java.lang.String r4 = "scale"
            int r0 = r0.getIntExtra(r4, r2)
            float r2 = (float) r3
            float r0 = (float) r0
            float r2 = r2 / r0
            r0 = 1
            if (r1 == r0) goto L_0x0085
            r1 = 1041865114(0x3e19999a, float:0.15)
            int r1 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r1 <= 0) goto L_0x0084
            goto L_0x0085
        L_0x0084:
            r0 = 0
        L_0x0085:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
        L_0x0089:
            return r0
        L_0x008a:
            android.content.IntentFilter r0 = new android.content.IntentFilter
            java.lang.String r1 = "android.intent.action.BATTERY_CHANGED"
            r0.<init>(r1)
            r1 = 0
            android.content.Context r2 = r5.f12b
            android.content.Intent r0 = r2.registerReceiver(r1, r0)
            if (r0 != 0) goto L_0x00a8
            t0.x r0 = t0.x.e()
            java.lang.String r1 = A0.b.f2a
            java.lang.String r2 = "getInitialState - null intent received"
            r0.c(r1, r2)
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            goto L_0x00bd
        L_0x00a8:
            java.lang.String r1 = "status"
            r2 = -1
            int r0 = r0.getIntExtra(r1, r2)
            r1 = 2
            if (r0 == r1) goto L_0x00b8
            r1 = 5
            if (r0 != r1) goto L_0x00b6
            goto L_0x00b8
        L_0x00b6:
            r0 = 0
            goto L_0x00b9
        L_0x00b8:
            r0 = 1
        L_0x00b9:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
        L_0x00bd:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: A0.a.a():java.lang.Object");
    }

    public final IntentFilter e() {
        switch (this.g) {
            case 0:
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.os.action.CHARGING");
                intentFilter.addAction("android.os.action.DISCHARGING");
                return intentFilter;
            case 1:
                IntentFilter intentFilter2 = new IntentFilter();
                intentFilter2.addAction("android.intent.action.BATTERY_OKAY");
                intentFilter2.addAction("android.intent.action.BATTERY_LOW");
                return intentFilter2;
            default:
                IntentFilter intentFilter3 = new IntentFilter();
                intentFilter3.addAction("android.intent.action.DEVICE_STORAGE_OK");
                intentFilter3.addAction("android.intent.action.DEVICE_STORAGE_LOW");
                return intentFilter3;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:38:0x00e1, code lost:
        r5 = java.lang.Boolean.TRUE;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x00e3, code lost:
        b(r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x00f9, code lost:
        r5 = java.lang.Boolean.FALSE;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void f(android.content.Intent r5) {
        /*
            r4 = this;
            int r0 = r4.g
            switch(r0) {
                case 0: goto L_0x00b5;
                case 1: goto L_0x005d;
                default: goto L_0x0005;
            }
        L_0x0005:
            java.lang.String r0 = "intent"
            f1.g.e(r5, r0)
            java.lang.String r0 = r5.getAction()
            if (r0 != 0) goto L_0x0011
            goto L_0x005c
        L_0x0011:
            t0.x r0 = t0.x.e()
            java.lang.String r1 = A0.n.f22a
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Received "
            r2.<init>(r3)
            java.lang.String r3 = r5.getAction()
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r0.a(r1, r2)
            java.lang.String r5 = r5.getAction()
            if (r5 == 0) goto L_0x005c
            int r0 = r5.hashCode()
            r1 = -1181163412(0xffffffffb998e06c, float:-2.9158907E-4)
            if (r0 == r1) goto L_0x0050
            r1 = -730838620(0xffffffffd47049a4, float:-4.12811054E12)
            if (r0 == r1) goto L_0x0041
            goto L_0x005c
        L_0x0041:
            java.lang.String r0 = "android.intent.action.DEVICE_STORAGE_OK"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L_0x004a
            goto L_0x005c
        L_0x004a:
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
        L_0x004c:
            r4.b(r5)
            goto L_0x005c
        L_0x0050:
            java.lang.String r0 = "android.intent.action.DEVICE_STORAGE_LOW"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L_0x0059
            goto L_0x005c
        L_0x0059:
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            goto L_0x004c
        L_0x005c:
            return
        L_0x005d:
            java.lang.String r0 = "intent"
            f1.g.e(r5, r0)
            java.lang.String r0 = r5.getAction()
            if (r0 != 0) goto L_0x0069
            goto L_0x00b4
        L_0x0069:
            t0.x r0 = t0.x.e()
            java.lang.String r1 = A0.c.f3a
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Received "
            r2.<init>(r3)
            java.lang.String r3 = r5.getAction()
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r0.a(r1, r2)
            java.lang.String r5 = r5.getAction()
            if (r5 == 0) goto L_0x00b4
            int r0 = r5.hashCode()
            r1 = -1980154005(0xffffffff89f93f6b, float:-6.0004207E-33)
            if (r0 == r1) goto L_0x00a8
            r1 = 490310653(0x1d398bfd, float:2.4556918E-21)
            if (r0 == r1) goto L_0x0099
            goto L_0x00b4
        L_0x0099:
            java.lang.String r0 = "android.intent.action.BATTERY_LOW"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L_0x00a2
            goto L_0x00b4
        L_0x00a2:
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
        L_0x00a4:
            r4.b(r5)
            goto L_0x00b4
        L_0x00a8:
            java.lang.String r0 = "android.intent.action.BATTERY_OKAY"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L_0x00b1
            goto L_0x00b4
        L_0x00b1:
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            goto L_0x00a4
        L_0x00b4:
            return
        L_0x00b5:
            java.lang.String r0 = "intent"
            f1.g.e(r5, r0)
            java.lang.String r5 = r5.getAction()
            if (r5 != 0) goto L_0x00c1
            goto L_0x0104
        L_0x00c1:
            t0.x r0 = t0.x.e()
            java.lang.String r1 = A0.b.f2a
            java.lang.String r2 = "Received "
            java.lang.String r2 = r2.concat(r5)
            r0.a(r1, r2)
            int r0 = r5.hashCode()
            switch(r0) {
                case -1886648615: goto L_0x00fc;
                case -54942926: goto L_0x00f0;
                case 948344062: goto L_0x00e7;
                case 1019184907: goto L_0x00d8;
                default: goto L_0x00d7;
            }
        L_0x00d7:
            goto L_0x0104
        L_0x00d8:
            java.lang.String r0 = "android.intent.action.ACTION_POWER_CONNECTED"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L_0x00e1
            goto L_0x0104
        L_0x00e1:
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
        L_0x00e3:
            r4.b(r5)
            goto L_0x0104
        L_0x00e7:
            java.lang.String r0 = "android.os.action.CHARGING"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L_0x00e1
            goto L_0x0104
        L_0x00f0:
            java.lang.String r0 = "android.os.action.DISCHARGING"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L_0x00f9
            goto L_0x0104
        L_0x00f9:
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            goto L_0x00e3
        L_0x00fc:
            java.lang.String r0 = "android.intent.action.ACTION_POWER_DISCONNECTED"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L_0x00f9
        L_0x0104:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: A0.a.f(android.content.Intent):void");
    }
}
