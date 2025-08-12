package androidx.profileinstaller;

import android.content.BroadcastReceiver;

public class ProfileInstallReceiver extends BroadcastReceiver {
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x00f4, code lost:
        if (r7 == 23) goto L_0x00ed;
     */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x00fd  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x0103  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onReceive(android.content.Context r6, android.content.Intent r7) {
        /*
            r5 = this;
            if (r7 != 0) goto L_0x0003
            return
        L_0x0003:
            java.lang.String r0 = r7.getAction()
            java.lang.String r1 = "androidx.profileinstaller.action.INSTALL_PROFILE"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L_0x0022
            e0.d r7 = new e0.d
            r0 = 0
            r7.<init>(r0)
            C.j r0 = new C.j
            r1 = 29
            r0.<init>((java.lang.Object) r5, (int) r1)
            r1 = 1
            e0.f.u(r6, r7, r0, r1)
            goto L_0x010b
        L_0x0022:
            java.lang.String r1 = "androidx.profileinstaller.action.SKIP_FILE"
            boolean r1 = r1.equals(r0)
            r2 = 10
            r3 = 0
            if (r1 == 0) goto L_0x0090
            android.os.Bundle r7 = r7.getExtras()
            if (r7 == 0) goto L_0x010b
            java.lang.String r0 = "EXTRA_SKIP_FILE_OPERATION"
            java.lang.String r7 = r7.getString(r0)
            java.lang.String r0 = "WRITE_SKIP_FILE"
            boolean r0 = r0.equals(r7)
            if (r0 == 0) goto L_0x006c
            C.j r7 = new C.j
            r0 = 29
            r7.<init>((java.lang.Object) r5, (int) r0)
            android.content.Context r0 = r6.getApplicationContext()
            java.lang.String r0 = r0.getPackageName()
            android.content.pm.PackageManager r1 = r6.getPackageManager()
            r4 = 0
            android.content.pm.PackageInfo r0 = r1.getPackageInfo(r0, r4)     // Catch:{ NameNotFoundException -> 0x0065 }
            java.io.File r6 = r6.getFilesDir()
            e0.f.f(r0, r6)
            r7.k(r2, r3)
            goto L_0x010b
        L_0x0065:
            r6 = move-exception
            r0 = 7
            r7.k(r0, r6)
            goto L_0x010b
        L_0x006c:
            java.lang.String r0 = "DELETE_SKIP_FILE"
            boolean r7 = r0.equals(r7)
            if (r7 == 0) goto L_0x010b
            java.io.File r6 = r6.getFilesDir()
            java.io.File r7 = new java.io.File
            java.lang.String r0 = "profileinstaller_profileWrittenFor_lastUpdateTime.dat"
            r7.<init>(r6, r0)
            r7.delete()
            java.lang.String r6 = "ProfileInstaller"
            java.lang.String r7 = "RESULT_DELETE_SKIP_FILE_SUCCESS"
            android.util.Log.d(r6, r7)
            r6 = 11
            r5.setResultCode(r6)
            goto L_0x010b
        L_0x0090:
            java.lang.String r1 = "androidx.profileinstaller.action.SAVE_PROFILE"
            boolean r1 = r1.equals(r0)
            r4 = 24
            if (r1 == 0) goto L_0x00b5
            C.j r6 = new C.j
            r7 = 29
            r6.<init>((java.lang.Object) r5, (int) r7)
            int r7 = android.os.Build.VERSION.SDK_INT
            if (r7 < r4) goto L_0x00b2
            int r7 = android.os.Process.myPid()
            android.os.Process.sendSignal(r7, r2)
            r7 = 12
        L_0x00ae:
            r6.k(r7, r3)
            goto L_0x010b
        L_0x00b2:
            r7 = 13
            goto L_0x00ae
        L_0x00b5:
            java.lang.String r1 = "androidx.profileinstaller.action.BENCHMARK_OPERATION"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L_0x010b
            android.os.Bundle r7 = r7.getExtras()
            if (r7 == 0) goto L_0x010b
            java.lang.String r0 = "EXTRA_BENCHMARK_OPERATION"
            java.lang.String r7 = r7.getString(r0)
            C.j r0 = new C.j
            r1 = 29
            r0.<init>((java.lang.Object) r5, (int) r1)
            java.lang.String r1 = "DROP_SHADER_CACHE"
            boolean r7 = r1.equals(r7)
            if (r7 == 0) goto L_0x0106
            int r7 = android.os.Build.VERSION.SDK_INT
            r1 = 34
            if (r7 < r1) goto L_0x00e7
            android.content.Context r6 = r6.createDeviceProtectedStorageContext()
        L_0x00e2:
            java.io.File r6 = r6.getCacheDir()
            goto L_0x00f7
        L_0x00e7:
            if (r7 < r4) goto L_0x00f2
            android.content.Context r6 = r6.createDeviceProtectedStorageContext()
        L_0x00ed:
            java.io.File r6 = r6.getCodeCacheDir()
            goto L_0x00f7
        L_0x00f2:
            r1 = 23
            if (r7 != r1) goto L_0x00e2
            goto L_0x00ed
        L_0x00f7:
            boolean r6 = e0.f.c(r6)
            if (r6 == 0) goto L_0x0103
            r6 = 14
        L_0x00ff:
            r0.k(r6, r3)
            goto L_0x010b
        L_0x0103:
            r6 = 15
            goto L_0x00ff
        L_0x0106:
            r6 = 16
            r0.k(r6, r3)
        L_0x010b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.profileinstaller.ProfileInstallReceiver.onReceive(android.content.Context, android.content.Intent):void");
    }
}
