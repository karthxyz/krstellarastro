package com.google.android.gms.gcm;

import A.a;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import java.util.MissingFormatArgumentException;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;

final class zzd {
    static zzd zzk;
    private final Context zzl;
    private String zzm;
    private final AtomicInteger zzn = new AtomicInteger((int) SystemClock.elapsedRealtime());

    private zzd(Context context) {
        this.zzl = context.getApplicationContext();
    }

    public static synchronized zzd zzd(Context context) {
        zzd zzd;
        synchronized (zzd.class) {
            try {
                if (zzk == null) {
                    zzk = new zzd(context);
                }
                zzd = zzk;
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzd;
    }

    private final String zze(Bundle bundle, String str) {
        Bundle bundle2 = bundle;
        String zzd = zzd(bundle, str);
        if (!TextUtils.isEmpty(zzd)) {
            return zzd;
        }
        String valueOf = String.valueOf(str);
        String zzd2 = zzd(bundle2, "_loc_key".length() != 0 ? valueOf.concat("_loc_key") : new String(valueOf));
        if (TextUtils.isEmpty(zzd2)) {
            return null;
        }
        Resources resources = this.zzl.getResources();
        int identifier = resources.getIdentifier(zzd2, "string", this.zzl.getPackageName());
        if (identifier == 0) {
            String valueOf2 = String.valueOf(str);
            String substring = ("_loc_key".length() != 0 ? valueOf2.concat("_loc_key") : new String(valueOf2)).substring(6);
            StringBuilder sb = new StringBuilder(a.k(a.k(49, substring), zzd2));
            sb.append(substring);
            sb.append(" resource not found: ");
            sb.append(zzd2);
            sb.append(" Default value will be used.");
            Log.w("GcmNotification", sb.toString());
            return null;
        }
        String valueOf3 = String.valueOf(str);
        String zzd3 = zzd(bundle2, "_loc_args".length() != 0 ? valueOf3.concat("_loc_args") : new String(valueOf3));
        if (TextUtils.isEmpty(zzd3)) {
            return resources.getString(identifier);
        }
        try {
            JSONArray jSONArray = new JSONArray(zzd3);
            int length = jSONArray.length();
            Object[] objArr = new String[length];
            for (int i2 = 0; i2 < length; i2++) {
                objArr[i2] = jSONArray.opt(i2);
            }
            return resources.getString(identifier, objArr);
        } catch (JSONException unused) {
            String valueOf4 = String.valueOf(str);
            String substring2 = ("_loc_args".length() != 0 ? valueOf4.concat("_loc_args") : new String(valueOf4)).substring(6);
            StringBuilder sb2 = new StringBuilder(a.k(a.k(41, substring2), zzd3));
            sb2.append("Malformed ");
            sb2.append(substring2);
            sb2.append(": ");
            sb2.append(zzd3);
            sb2.append("  Default value will be used.");
            Log.w("GcmNotification", sb2.toString());
            return null;
        } catch (MissingFormatArgumentException e2) {
            StringBuilder sb3 = new StringBuilder(a.k(a.k(58, zzd2), zzd3));
            sb3.append("Missing format argument for ");
            sb3.append(zzd2);
            sb3.append(": ");
            sb3.append(zzd3);
            sb3.append(" Default value will be used.");
            Log.w("GcmNotification", sb3.toString(), e2);
            return null;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0016, code lost:
        r0 = r0.metaData;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final android.os.Bundle zzf() {
        /*
            r3 = this;
            android.content.Context r0 = r3.zzl     // Catch:{ NameNotFoundException -> 0x0013 }
            android.content.pm.PackageManager r0 = r0.getPackageManager()     // Catch:{ NameNotFoundException -> 0x0013 }
            android.content.Context r1 = r3.zzl     // Catch:{ NameNotFoundException -> 0x0013 }
            java.lang.String r1 = r1.getPackageName()     // Catch:{ NameNotFoundException -> 0x0013 }
            r2 = 128(0x80, float:1.794E-43)
            android.content.pm.ApplicationInfo r0 = r0.getApplicationInfo(r1, r2)     // Catch:{ NameNotFoundException -> 0x0013 }
            goto L_0x0014
        L_0x0013:
            r0 = 0
        L_0x0014:
            if (r0 == 0) goto L_0x001b
            android.os.Bundle r0 = r0.metaData
            if (r0 == 0) goto L_0x001b
            return r0
        L_0x001b:
            android.os.Bundle r0 = android.os.Bundle.EMPTY
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.gcm.zzd.zzf():android.os.Bundle");
    }

    public static String zzd(Bundle bundle, String str) {
        String string = bundle.getString(str);
        return string == null ? bundle.getString(str.replace("gcm.n.", "gcm.notification.")) : string;
    }

    /* JADX WARNING: type inference failed for: r0v9, types: [java.lang.Object, C0.s] */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0094  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0096  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x00f1  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0105  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0137  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x0189  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x01b5  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x020e  */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x021a  */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x0234  */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x023c  */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x0259  */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x025d  */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x0270  */
    /* JADX WARNING: Removed duplicated region for block: B:82:0x0285  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean zze(android.os.Bundle r12) {
        /*
            r11 = this;
            java.lang.String r0 = "gcm.n.title"
            java.lang.String r0 = r11.zze(r12, r0)
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 == 0) goto L_0x001c
            android.content.Context r0 = r11.zzl
            android.content.pm.ApplicationInfo r0 = r0.getApplicationInfo()
            android.content.Context r1 = r11.zzl
            android.content.pm.PackageManager r1 = r1.getPackageManager()
            java.lang.CharSequence r0 = r0.loadLabel(r1)
        L_0x001c:
            java.lang.String r1 = "gcm.n.body"
            java.lang.String r1 = r11.zze(r12, r1)
            java.lang.String r2 = "gcm.n.icon"
            java.lang.String r2 = zzd(r12, r2)
            boolean r3 = android.text.TextUtils.isEmpty(r2)
            java.lang.String r4 = "GcmNotification"
            if (r3 != 0) goto L_0x0073
            android.content.Context r3 = r11.zzl
            android.content.res.Resources r3 = r3.getResources()
            android.content.Context r5 = r11.zzl
            java.lang.String r5 = r5.getPackageName()
            java.lang.String r6 = "drawable"
            int r5 = r3.getIdentifier(r2, r6, r5)
            if (r5 == 0) goto L_0x0045
            goto L_0x0081
        L_0x0045:
            android.content.Context r5 = r11.zzl
            java.lang.String r5 = r5.getPackageName()
            java.lang.String r6 = "mipmap"
            int r5 = r3.getIdentifier(r2, r6, r5)
            if (r5 == 0) goto L_0x0054
            goto L_0x0081
        L_0x0054:
            r3 = 57
            int r3 = A.a.k(r3, r2)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>(r3)
            java.lang.String r3 = "Icon resource "
            r5.append(r3)
            r5.append(r2)
            java.lang.String r2 = " not found. Notification will use app icon."
            r5.append(r2)
            java.lang.String r2 = r5.toString()
            android.util.Log.w(r4, r2)
        L_0x0073:
            android.content.Context r2 = r11.zzl
            android.content.pm.ApplicationInfo r2 = r2.getApplicationInfo()
            int r2 = r2.icon
            if (r2 != 0) goto L_0x0080
            r2 = 17301651(0x1080093, float:2.4979667E-38)
        L_0x0080:
            r5 = r2
        L_0x0081:
            java.lang.String r2 = "gcm.n.color"
            java.lang.String r2 = zzd(r12, r2)
            java.lang.String r3 = "gcm.n.sound2"
            java.lang.String r3 = zzd(r12, r3)
            boolean r6 = android.text.TextUtils.isEmpty(r3)
            r7 = 0
            if (r6 == 0) goto L_0x0096
            r3 = r7
            goto L_0x00e5
        L_0x0096:
            java.lang.String r6 = "default"
            boolean r6 = r6.equals(r3)
            if (r6 != 0) goto L_0x00e0
            android.content.Context r6 = r11.zzl
            android.content.res.Resources r6 = r6.getResources()
            android.content.Context r8 = r11.zzl
            java.lang.String r8 = r8.getPackageName()
            java.lang.String r9 = "raw"
            int r6 = r6.getIdentifier(r3, r9, r8)
            if (r6 == 0) goto L_0x00e0
            android.content.Context r6 = r11.zzl
            java.lang.String r6 = r6.getPackageName()
            r8 = 24
            int r8 = A.a.k(r8, r6)
            int r8 = A.a.k(r8, r3)
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>(r8)
            java.lang.String r8 = "android.resource://"
            r9.append(r8)
            r9.append(r6)
            java.lang.String r6 = "/raw/"
            r9.append(r6)
            r9.append(r3)
            java.lang.String r3 = r9.toString()
            android.net.Uri r3 = android.net.Uri.parse(r3)
            goto L_0x00e5
        L_0x00e0:
            r3 = 2
            android.net.Uri r3 = android.media.RingtoneManager.getDefaultUri(r3)
        L_0x00e5:
            java.lang.String r6 = "gcm.n.click_action"
            java.lang.String r6 = zzd(r12, r6)
            boolean r8 = android.text.TextUtils.isEmpty(r6)
            if (r8 != 0) goto L_0x0105
            android.content.Intent r8 = new android.content.Intent
            r8.<init>(r6)
            android.content.Context r6 = r11.zzl
            java.lang.String r6 = r6.getPackageName()
            r8.setPackage(r6)
            r6 = 268435456(0x10000000, float:2.5243549E-29)
            r8.setFlags(r6)
            goto L_0x011e
        L_0x0105:
            android.content.Context r6 = r11.zzl
            android.content.pm.PackageManager r6 = r6.getPackageManager()
            android.content.Context r8 = r11.zzl
            java.lang.String r8 = r8.getPackageName()
            android.content.Intent r8 = r6.getLaunchIntentForPackage(r8)
            if (r8 != 0) goto L_0x011e
            java.lang.String r6 = "No activity found to launch app"
            android.util.Log.w(r4, r6)
            r6 = r7
            goto L_0x015f
        L_0x011e:
            android.os.Bundle r6 = new android.os.Bundle
            r6.<init>(r12)
            com.google.android.gms.gcm.GcmListenerService.zzd(r6)
            r8.putExtras(r6)
            java.util.Set r6 = r6.keySet()
            java.util.Iterator r6 = r6.iterator()
        L_0x0131:
            boolean r9 = r6.hasNext()
            if (r9 == 0) goto L_0x0151
            java.lang.Object r9 = r6.next()
            java.lang.String r9 = (java.lang.String) r9
            java.lang.String r10 = "gcm.n."
            boolean r10 = r9.startsWith(r10)
            if (r10 != 0) goto L_0x014d
            java.lang.String r10 = "gcm.notification."
            boolean r10 = r9.startsWith(r10)
            if (r10 == 0) goto L_0x0131
        L_0x014d:
            r8.removeExtra(r9)
            goto L_0x0131
        L_0x0151:
            android.content.Context r6 = r11.zzl
            java.util.concurrent.atomic.AtomicInteger r9 = r11.zzn
            int r9 = r9.getAndIncrement()
            r10 = 1073741824(0x40000000, float:2.0)
            android.app.PendingIntent r6 = android.app.PendingIntent.getActivity(r6, r9, r8, r10)
        L_0x015f:
            java.lang.String r8 = "gcm.n.android_channel_id"
            java.lang.String r8 = zzd(r12, r8)
            boolean r9 = com.google.android.gms.common.util.PlatformVersion.isAtLeastO()
            if (r9 == 0) goto L_0x01f7
            android.content.Context r9 = r11.zzl
            android.content.pm.ApplicationInfo r9 = r9.getApplicationInfo()
            int r9 = r9.targetSdkVersion
            r10 = 26
            if (r9 >= r10) goto L_0x0179
            goto L_0x01f7
        L_0x0179:
            android.content.Context r7 = r11.zzl
            java.lang.Class<android.app.NotificationManager> r9 = android.app.NotificationManager.class
            java.lang.Object r7 = r7.getSystemService(r9)
            android.app.NotificationManager r7 = (android.app.NotificationManager) r7
            boolean r9 = android.text.TextUtils.isEmpty(r8)
            if (r9 != 0) goto L_0x01b0
            android.app.NotificationChannel r9 = r7.getNotificationChannel(r8)
            if (r9 == 0) goto L_0x0191
        L_0x018f:
            r7 = r8
            goto L_0x01f7
        L_0x0191:
            r9 = 122(0x7a, float:1.71E-43)
            int r9 = A.a.k(r9, r8)
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>(r9)
            java.lang.String r9 = "Notification Channel requested ("
            r10.append(r9)
            r10.append(r8)
            java.lang.String r8 = ") has not been created by the app. Manifest configuration, or default, value will be used."
            r10.append(r8)
            java.lang.String r8 = r10.toString()
            android.util.Log.w(r4, r8)
        L_0x01b0:
            java.lang.String r8 = r11.zzm
            if (r8 == 0) goto L_0x01b5
            goto L_0x018f
        L_0x01b5:
            android.os.Bundle r8 = r11.zzf()
            java.lang.String r9 = "com.google.android.gms.gcm.default_notification_channel_id"
            java.lang.String r8 = r8.getString(r9)
            r11.zzm = r8
            boolean r8 = android.text.TextUtils.isEmpty(r8)
            if (r8 != 0) goto L_0x01d8
            java.lang.String r8 = r11.zzm
            android.app.NotificationChannel r8 = r7.getNotificationChannel(r8)
            if (r8 == 0) goto L_0x01d2
            java.lang.String r7 = r11.zzm
            goto L_0x01f7
        L_0x01d2:
            java.lang.String r8 = "Notification Channel set in AndroidManifest.xml has not been created by the app. Default value will be used."
        L_0x01d4:
            android.util.Log.w(r4, r8)
            goto L_0x01db
        L_0x01d8:
            java.lang.String r8 = "Missing Default Notification Channel metadata in AndroidManifest. Default value will be used."
            goto L_0x01d4
        L_0x01db:
            android.app.NotificationChannel r8 = r7.getNotificationChannel("fcm_fallback_notification_channel")
            if (r8 != 0) goto L_0x01f3
            I.f.l()
            android.content.Context r8 = r11.zzl
            int r9 = com.google.android.gms.gcm.R.string.gcm_fallback_notification_channel_label
            java.lang.String r8 = r8.getString(r9)
            android.app.NotificationChannel r8 = I.f.B(r8)
            r7.createNotificationChannel(r8)
        L_0x01f3:
            java.lang.String r7 = "fcm_fallback_notification_channel"
            r11.zzm = r7
        L_0x01f7:
            z.r r8 = new z.r
            android.content.Context r9 = r11.zzl
            r8.<init>(r9)
            android.app.Notification r9 = r8.f5979p
            int r10 = r9.flags
            r10 = r10 | 16
            r9.flags = r10
            r9.icon = r5
            boolean r5 = android.text.TextUtils.isEmpty(r0)
            if (r5 != 0) goto L_0x0214
            java.lang.CharSequence r0 = z.r.b(r0)
            r8.f5970e = r0
        L_0x0214:
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L_0x022e
            java.lang.CharSequence r0 = z.r.b(r1)
            r8.f5971f = r0
            C0.s r0 = new C0.s
            r0.<init>()
            java.lang.CharSequence r1 = z.r.b(r1)
            r0.f190b = r1
            r8.c(r0)
        L_0x022e:
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 != 0) goto L_0x023a
            int r0 = android.graphics.Color.parseColor(r2)
            r8.f5977m = r0
        L_0x023a:
            if (r3 == 0) goto L_0x0257
            android.app.Notification r0 = r8.f5979p
            r0.sound = r3
            r1 = -1
            r0.audioStreamType = r1
            android.media.AudioAttributes$Builder r1 = z.q.b()
            r2 = 4
            android.media.AudioAttributes$Builder r1 = z.q.c(r1, r2)
            r2 = 5
            android.media.AudioAttributes$Builder r1 = z.q.e(r1, r2)
            android.media.AudioAttributes r1 = z.q.a(r1)
            r0.audioAttributes = r1
        L_0x0257:
            if (r6 == 0) goto L_0x025b
            r8.g = r6
        L_0x025b:
            if (r7 == 0) goto L_0x025f
            r8.n = r7
        L_0x025f:
            android.app.Notification r0 = r8.a()
            java.lang.String r1 = "gcm.n.tag"
            java.lang.String r12 = zzd(r12, r1)
            r1 = 3
            boolean r1 = android.util.Log.isLoggable(r4, r1)
            if (r1 == 0) goto L_0x0275
            java.lang.String r1 = "Showing notification"
            android.util.Log.d(r4, r1)
        L_0x0275:
            android.content.Context r1 = r11.zzl
            java.lang.String r2 = "notification"
            java.lang.Object r1 = r1.getSystemService(r2)
            android.app.NotificationManager r1 = (android.app.NotificationManager) r1
            boolean r2 = android.text.TextUtils.isEmpty(r12)
            if (r2 == 0) goto L_0x029c
            long r2 = android.os.SystemClock.uptimeMillis()
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r4 = 37
            r12.<init>(r4)
            java.lang.String r4 = "GCM-Notification:"
            r12.append(r4)
            r12.append(r2)
            java.lang.String r12 = r12.toString()
        L_0x029c:
            r2 = 0
            r1.notify(r12, r2, r0)
            r12 = 1
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.gcm.zzd.zze(android.os.Bundle):boolean");
    }
}
