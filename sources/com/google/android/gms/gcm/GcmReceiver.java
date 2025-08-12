package com.google.android.gms.gcm;

import Z.a;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import android.util.Log;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.drive.DriveFile;
import com.google.android.gms.iid.zzk;
import com.google.api.client.http.HttpStatusCodes;

@Deprecated
public class GcmReceiver extends a {
    private static boolean zzr = false;
    private static zzk zzs;
    private static zzk zzt;

    private final int zzd(Context context, Intent intent) {
        if (Log.isLoggable("GcmReceiver", 3)) {
            Log.d("GcmReceiver", "Binding to service");
        }
        if (isOrderedBroadcast()) {
            setResultCode(-1);
        }
        zzd(context, intent.getAction()).zzd(intent, goAsync());
        return -1;
    }

    /* JADX WARNING: Removed duplicated region for block: B:32:0x00ad A[Catch:{ SecurityException -> 0x00b4, IllegalStateException -> 0x00b2 }] */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00b6 A[Catch:{ SecurityException -> 0x00b4, IllegalStateException -> 0x00b2 }] */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x00c1 A[Catch:{ SecurityException -> 0x00b4, IllegalStateException -> 0x00b2 }] */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00c9 A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static int zze(android.content.Context r5, android.content.Intent r6) {
        /*
            java.lang.String r0 = "GcmReceiver"
            r1 = 3
            boolean r2 = android.util.Log.isLoggable(r0, r1)
            if (r2 == 0) goto L_0x000e
            java.lang.String r2 = "Starting service"
            android.util.Log.d(r0, r2)
        L_0x000e:
            android.content.pm.PackageManager r2 = r5.getPackageManager()
            r3 = 0
            android.content.pm.ResolveInfo r2 = r2.resolveService(r6, r3)
            if (r2 == 0) goto L_0x00a2
            android.content.pm.ServiceInfo r2 = r2.serviceInfo
            if (r2 != 0) goto L_0x001f
            goto L_0x00a2
        L_0x001f:
            java.lang.String r3 = r5.getPackageName()
            java.lang.String r4 = r2.packageName
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L_0x0077
            java.lang.String r3 = r2.name
            if (r3 != 0) goto L_0x0030
            goto L_0x0077
        L_0x0030:
            java.lang.String r2 = "."
            boolean r2 = r3.startsWith(r2)
            if (r2 == 0) goto L_0x0050
            java.lang.String r2 = r5.getPackageName()
            java.lang.String r2 = java.lang.String.valueOf(r2)
            int r4 = r3.length()
            if (r4 == 0) goto L_0x004b
            java.lang.String r3 = r2.concat(r3)
            goto L_0x0050
        L_0x004b:
            java.lang.String r3 = new java.lang.String
            r3.<init>(r2)
        L_0x0050:
            boolean r1 = android.util.Log.isLoggable(r0, r1)
            if (r1 == 0) goto L_0x006f
            java.lang.String r1 = java.lang.String.valueOf(r3)
            int r2 = r1.length()
            java.lang.String r4 = "Restricting intent to a specific service: "
            if (r2 == 0) goto L_0x0067
            java.lang.String r1 = r4.concat(r1)
            goto L_0x006c
        L_0x0067:
            java.lang.String r1 = new java.lang.String
            r1.<init>(r4)
        L_0x006c:
            android.util.Log.d(r0, r1)
        L_0x006f:
            java.lang.String r1 = r5.getPackageName()
            r6.setClassName(r1, r3)
            goto L_0x00a5
        L_0x0077:
            java.lang.String r1 = r2.packageName
            java.lang.String r2 = r2.name
            r3 = 94
            int r3 = A.a.k(r3, r1)
            int r3 = A.a.k(r3, r2)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>(r3)
            java.lang.String r3 = "Error resolving target intent service, skipping classname enforcement. Resolved service was: "
            r4.append(r3)
            r4.append(r1)
            java.lang.String r1 = "/"
            r4.append(r1)
            r4.append(r2)
            java.lang.String r1 = r4.toString()
        L_0x009e:
            android.util.Log.e(r0, r1)
            goto L_0x00a5
        L_0x00a2:
            java.lang.String r1 = "Failed to resolve target intent service, skipping classname enforcement"
            goto L_0x009e
        L_0x00a5:
            java.lang.String r1 = "android.permission.WAKE_LOCK"
            int r1 = r5.checkCallingOrSelfPermission(r1)     // Catch:{ SecurityException -> 0x00b4, IllegalStateException -> 0x00b2 }
            if (r1 != 0) goto L_0x00b6
            android.content.ComponentName r5 = Z.a.startWakefulService(r5, r6)     // Catch:{ SecurityException -> 0x00b4, IllegalStateException -> 0x00b2 }
            goto L_0x00bf
        L_0x00b2:
            r5 = move-exception
            goto L_0x00cb
        L_0x00b4:
            r5 = move-exception
            goto L_0x00ec
        L_0x00b6:
            android.content.ComponentName r5 = r5.startService(r6)     // Catch:{ SecurityException -> 0x00b4, IllegalStateException -> 0x00b2 }
            java.lang.String r6 = "Missing wake lock permission, service start may be delayed"
            android.util.Log.d(r0, r6)     // Catch:{ SecurityException -> 0x00b4, IllegalStateException -> 0x00b2 }
        L_0x00bf:
            if (r5 != 0) goto L_0x00c9
            java.lang.String r5 = "Error while delivering the message: ServiceIntent not found."
            android.util.Log.e(r0, r5)     // Catch:{ SecurityException -> 0x00b4, IllegalStateException -> 0x00b2 }
            r5 = 404(0x194, float:5.66E-43)
            return r5
        L_0x00c9:
            r5 = -1
            return r5
        L_0x00cb:
            java.lang.String r5 = java.lang.String.valueOf(r5)
            int r6 = r5.length()
            int r6 = r6 + 45
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r6)
            java.lang.String r6 = "Failed to start service while in background: "
            r1.append(r6)
            r1.append(r5)
            java.lang.String r5 = r1.toString()
            android.util.Log.e(r0, r5)
            r5 = 402(0x192, float:5.63E-43)
            return r5
        L_0x00ec:
            java.lang.String r6 = "Error while delivering the message to the serviceIntent"
            android.util.Log.e(r0, r6, r5)
            r5 = 401(0x191, float:5.62E-43)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.gcm.GcmReceiver.zze(android.content.Context, android.content.Intent):int");
    }

    public void onReceive(Context context, Intent intent) {
        int i2;
        if (Log.isLoggable("GcmReceiver", 3)) {
            Log.d("GcmReceiver", "received new intent");
        }
        intent.setComponent((ComponentName) null);
        intent.setPackage(context.getPackageName());
        if ("google.com/iid".equals(intent.getStringExtra("from"))) {
            intent.setAction("com.google.android.gms.iid.InstanceID");
        }
        String stringExtra = intent.getStringExtra("gcm.rawData64");
        boolean z2 = false;
        if (stringExtra != null) {
            intent.putExtra("rawData", Base64.decode(stringExtra, 0));
            intent.removeExtra("gcm.rawData64");
        }
        if (isOrderedBroadcast()) {
            setResultCode(500);
        }
        boolean z3 = PlatformVersion.isAtLeastO() && context.getApplicationInfo().targetSdkVersion >= 26;
        if ((intent.getFlags() & DriveFile.MODE_READ_ONLY) != 0) {
            z2 = true;
        }
        if (!z3 || z2) {
            boolean equals = "com.google.android.c2dm.intent.RECEIVE".equals(intent.getAction());
            int zze = zze(context, intent);
            if (!PlatformVersion.isAtLeastO() || zze != 402) {
                i2 = zze;
            } else {
                zzd(context, intent);
                i2 = HttpStatusCodes.STATUS_CODE_FORBIDDEN;
            }
        } else {
            i2 = zzd(context, intent);
        }
        if (isOrderedBroadcast()) {
            setResultCode(i2);
        }
    }

    private final synchronized zzk zzd(Context context, String str) {
        try {
            if ("com.google.android.c2dm.intent.RECEIVE".equals(str)) {
                if (zzt == null) {
                    zzt = new zzk(context, str);
                }
                return zzt;
            }
            if (zzs == null) {
                zzs = new zzk(context, str);
            }
            return zzs;
        } catch (Throwable th) {
            throw th;
        }
    }
}
