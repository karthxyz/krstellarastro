package com.google.android.gms.common.util;

import A.i;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Process;
import android.os.WorkSource;
import android.util.Log;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.wrappers.Wrappers;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

@KeepForSdk
public class WorkSourceUtil {
    private static final int zza = Process.myUid();
    private static final Method zzb;
    private static final Method zzc;
    private static final Method zzd;
    private static final Method zze;
    private static final Method zzf;
    private static final Method zzg;
    private static final Method zzh;
    private static final Method zzi;
    private static Boolean zzj = null;

    /* JADX WARNING: Removed duplicated region for block: B:23:0x0054  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x006c  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x0082  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x00a6  */
    static {
        /*
            r0 = 2
            r1 = 0
            r2 = 1
            java.lang.String r3 = "add"
            java.lang.Class<android.os.WorkSource> r4 = android.os.WorkSource.class
            int r5 = android.os.Process.myUid()
            zza = r5
            r5 = 0
            java.lang.Class[] r6 = new java.lang.Class[r2]     // Catch:{ Exception -> 0x0019 }
            java.lang.Class r7 = java.lang.Integer.TYPE     // Catch:{ Exception -> 0x0019 }
            r6[r1] = r7     // Catch:{ Exception -> 0x0019 }
            java.lang.reflect.Method r6 = r4.getMethod(r3, r6)     // Catch:{ Exception -> 0x0019 }
            goto L_0x001a
        L_0x0019:
            r6 = r5
        L_0x001a:
            zzb = r6
            boolean r6 = com.google.android.gms.common.util.PlatformVersion.isAtLeastJellyBeanMR2()
            java.lang.Class<java.lang.String> r7 = java.lang.String.class
            if (r6 == 0) goto L_0x0031
            java.lang.Class[] r6 = new java.lang.Class[r0]     // Catch:{ Exception -> 0x0031 }
            java.lang.Class r8 = java.lang.Integer.TYPE     // Catch:{ Exception -> 0x0031 }
            r6[r1] = r8     // Catch:{ Exception -> 0x0031 }
            r6[r2] = r7     // Catch:{ Exception -> 0x0031 }
            java.lang.reflect.Method r3 = r4.getMethod(r3, r6)     // Catch:{ Exception -> 0x0031 }
            goto L_0x0032
        L_0x0031:
            r3 = r5
        L_0x0032:
            zzc = r3
            java.lang.String r3 = "size"
            java.lang.reflect.Method r3 = r4.getMethod(r3, r5)     // Catch:{ Exception -> 0x003b }
            goto L_0x003c
        L_0x003b:
            r3 = r5
        L_0x003c:
            zzd = r3
            java.lang.String r3 = "get"
            java.lang.Class[] r6 = new java.lang.Class[r2]     // Catch:{ Exception -> 0x004b }
            java.lang.Class r8 = java.lang.Integer.TYPE     // Catch:{ Exception -> 0x004b }
            r6[r1] = r8     // Catch:{ Exception -> 0x004b }
            java.lang.reflect.Method r3 = r4.getMethod(r3, r6)     // Catch:{ Exception -> 0x004b }
            goto L_0x004c
        L_0x004b:
            r3 = r5
        L_0x004c:
            zze = r3
            boolean r3 = com.google.android.gms.common.util.PlatformVersion.isAtLeastJellyBeanMR2()
            if (r3 == 0) goto L_0x0061
            java.lang.String r3 = "getName"
            java.lang.Class[] r6 = new java.lang.Class[r2]     // Catch:{ Exception -> 0x0061 }
            java.lang.Class r8 = java.lang.Integer.TYPE     // Catch:{ Exception -> 0x0061 }
            r6[r1] = r8     // Catch:{ Exception -> 0x0061 }
            java.lang.reflect.Method r3 = r4.getMethod(r3, r6)     // Catch:{ Exception -> 0x0061 }
            goto L_0x0062
        L_0x0061:
            r3 = r5
        L_0x0062:
            zzf = r3
            boolean r3 = com.google.android.gms.common.util.PlatformVersion.isAtLeastP()
            java.lang.String r6 = "WorkSourceUtil"
            if (r3 == 0) goto L_0x0079
            java.lang.String r3 = "createWorkChain"
            java.lang.reflect.Method r3 = r4.getMethod(r3, r5)     // Catch:{ Exception -> 0x0073 }
            goto L_0x007a
        L_0x0073:
            r3 = move-exception
            java.lang.String r8 = "Missing WorkChain API createWorkChain"
            android.util.Log.w(r6, r8, r3)
        L_0x0079:
            r3 = r5
        L_0x007a:
            zzg = r3
            boolean r3 = com.google.android.gms.common.util.PlatformVersion.isAtLeastP()
            if (r3 == 0) goto L_0x009d
            java.lang.String r3 = "android.os.WorkSource$WorkChain"
            java.lang.Class r3 = java.lang.Class.forName(r3)     // Catch:{ Exception -> 0x0097 }
            java.lang.String r8 = "addNode"
            java.lang.Class[] r0 = new java.lang.Class[r0]     // Catch:{ Exception -> 0x0097 }
            java.lang.Class r9 = java.lang.Integer.TYPE     // Catch:{ Exception -> 0x0097 }
            r0[r1] = r9     // Catch:{ Exception -> 0x0097 }
            r0[r2] = r7     // Catch:{ Exception -> 0x0097 }
            java.lang.reflect.Method r0 = r3.getMethod(r8, r0)     // Catch:{ Exception -> 0x0097 }
            goto L_0x009e
        L_0x0097:
            r0 = move-exception
            java.lang.String r1 = "Missing WorkChain class"
            android.util.Log.w(r6, r1, r0)
        L_0x009d:
            r0 = r5
        L_0x009e:
            zzh = r0
            boolean r0 = com.google.android.gms.common.util.PlatformVersion.isAtLeastP()
            if (r0 == 0) goto L_0x00b0
            java.lang.String r0 = "isEmpty"
            java.lang.reflect.Method r0 = r4.getMethod(r0, r5)     // Catch:{ Exception -> 0x00b0 }
            r0.setAccessible(r2)     // Catch:{ Exception -> 0x00b1 }
            goto L_0x00b1
        L_0x00b0:
            r0 = r5
        L_0x00b1:
            zzi = r0
            zzj = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.util.WorkSourceUtil.<clinit>():void");
    }

    private WorkSourceUtil() {
    }

    @KeepForSdk
    public static void add(WorkSource workSource, int i2, String str) {
        Method method = zzc;
        if (method != null) {
            if (str == null) {
                str = "";
            }
            try {
                method.invoke(workSource, new Object[]{Integer.valueOf(i2), str});
            } catch (Exception e2) {
                Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", e2);
            }
        } else {
            Method method2 = zzb;
            if (method2 != null) {
                try {
                    method2.invoke(workSource, new Object[]{Integer.valueOf(i2)});
                } catch (Exception e3) {
                    Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", e3);
                }
            }
        }
    }

    @KeepForSdk
    public static WorkSource fromPackage(Context context, String str) {
        String str2;
        if (context == null || context.getPackageManager() == null || str == null) {
            return null;
        }
        try {
            ApplicationInfo applicationInfo = Wrappers.packageManager(context).getApplicationInfo(str, 0);
            if (applicationInfo == null) {
                str2 = "Could not get applicationInfo from package: ";
                Log.e("WorkSourceUtil", str2.concat(str));
                return null;
            }
            int i2 = applicationInfo.uid;
            WorkSource workSource = new WorkSource();
            add(workSource, i2, str);
            return workSource;
        } catch (PackageManager.NameNotFoundException unused) {
            str2 = "Could not find package: ";
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0030 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0031  */
    @com.google.android.gms.common.annotation.KeepForSdk
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static android.os.WorkSource fromPackageAndModuleExperimentalPi(android.content.Context r9, java.lang.String r10, java.lang.String r11) {
        /*
            r0 = 1
            r1 = 2
            r2 = 0
            r3 = 0
            java.lang.String r4 = "WorkSourceUtil"
            if (r9 == 0) goto L_0x006f
            android.content.pm.PackageManager r5 = r9.getPackageManager()
            if (r5 == 0) goto L_0x006f
            if (r11 == 0) goto L_0x006f
            if (r10 != 0) goto L_0x0013
            goto L_0x006f
        L_0x0013:
            r5 = -1
            com.google.android.gms.common.wrappers.PackageManagerWrapper r9 = com.google.android.gms.common.wrappers.Wrappers.packageManager(r9)     // Catch:{ NameNotFoundException -> 0x002b }
            android.content.pm.ApplicationInfo r9 = r9.getApplicationInfo(r10, r2)     // Catch:{ NameNotFoundException -> 0x002b }
            if (r9 != 0) goto L_0x0028
            java.lang.String r9 = "Could not get applicationInfo from package: "
        L_0x0020:
            java.lang.String r9 = r9.concat(r10)
            android.util.Log.e(r4, r9)
            goto L_0x002e
        L_0x0028:
            int r5 = r9.uid
            goto L_0x002e
        L_0x002b:
            java.lang.String r9 = "Could not find package: "
            goto L_0x0020
        L_0x002e:
            if (r5 >= 0) goto L_0x0031
            return r3
        L_0x0031:
            android.os.WorkSource r9 = new android.os.WorkSource
            r9.<init>()
            java.lang.reflect.Method r6 = zzg
            if (r6 == 0) goto L_0x006b
            java.lang.reflect.Method r7 = zzh
            if (r7 != 0) goto L_0x003f
            goto L_0x006b
        L_0x003f:
            java.lang.Object r3 = r6.invoke(r9, r3)     // Catch:{ Exception -> 0x0055 }
            int r6 = zza     // Catch:{ Exception -> 0x0055 }
            if (r5 == r6) goto L_0x0057
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)     // Catch:{ Exception -> 0x0055 }
            java.lang.Object[] r8 = new java.lang.Object[r1]     // Catch:{ Exception -> 0x0055 }
            r8[r2] = r5     // Catch:{ Exception -> 0x0055 }
            r8[r0] = r10     // Catch:{ Exception -> 0x0055 }
            r7.invoke(r3, r8)     // Catch:{ Exception -> 0x0055 }
            goto L_0x0057
        L_0x0055:
            r10 = move-exception
            goto L_0x0065
        L_0x0057:
            java.lang.Integer r10 = java.lang.Integer.valueOf(r6)     // Catch:{ Exception -> 0x0055 }
            java.lang.Object[] r1 = new java.lang.Object[r1]     // Catch:{ Exception -> 0x0055 }
            r1[r2] = r10     // Catch:{ Exception -> 0x0055 }
            r1[r0] = r11     // Catch:{ Exception -> 0x0055 }
            r7.invoke(r3, r1)     // Catch:{ Exception -> 0x0055 }
            goto L_0x006e
        L_0x0065:
            java.lang.String r11 = "Unable to assign chained blame through WorkSource"
            android.util.Log.w(r4, r11, r10)
            goto L_0x006e
        L_0x006b:
            add(r9, r5, r10)
        L_0x006e:
            return r9
        L_0x006f:
            java.lang.String r9 = "Unexpected null arguments"
            android.util.Log.w(r4, r9)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.util.WorkSourceUtil.fromPackageAndModuleExperimentalPi(android.content.Context, java.lang.String, java.lang.String):android.os.WorkSource");
    }

    @KeepForSdk
    public static int get(WorkSource workSource, int i2) {
        Method method = zze;
        if (method != null) {
            try {
                Object invoke = method.invoke(workSource, new Object[]{Integer.valueOf(i2)});
                Preconditions.checkNotNull(invoke);
                return ((Integer) invoke).intValue();
            } catch (Exception e2) {
                Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", e2);
            }
        }
        return 0;
    }

    @KeepForSdk
    public static String getName(WorkSource workSource, int i2) {
        Method method = zzf;
        if (method == null) {
            return null;
        }
        try {
            return (String) method.invoke(workSource, new Object[]{Integer.valueOf(i2)});
        } catch (Exception e2) {
            Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", e2);
            return null;
        }
    }

    @KeepForSdk
    public static List<String> getNames(WorkSource workSource) {
        ArrayList arrayList = new ArrayList();
        int size = workSource == null ? 0 : size(workSource);
        if (size != 0) {
            for (int i2 = 0; i2 < size; i2++) {
                String name = getName(workSource, i2);
                if (!Strings.isEmptyOrWhitespace(name)) {
                    Preconditions.checkNotNull(name);
                    arrayList.add(name);
                }
            }
        }
        return arrayList;
    }

    @KeepForSdk
    public static synchronized boolean hasWorkSourcePermission(Context context) {
        synchronized (WorkSourceUtil.class) {
            Boolean bool = zzj;
            if (bool != null) {
                boolean booleanValue = bool.booleanValue();
                return booleanValue;
            }
            boolean z2 = false;
            if (context == null) {
                return false;
            }
            if (i.checkSelfPermission(context, "android.permission.UPDATE_DEVICE_STATS") == 0) {
                z2 = true;
            }
            zzj = Boolean.valueOf(z2);
            return z2;
        }
    }

    @KeepForSdk
    public static boolean isEmpty(WorkSource workSource) {
        Method method = zzi;
        if (method != null) {
            try {
                Object invoke = method.invoke(workSource, (Object[]) null);
                Preconditions.checkNotNull(invoke);
                return ((Boolean) invoke).booleanValue();
            } catch (Exception e2) {
                Log.e("WorkSourceUtil", "Unable to check WorkSource emptiness", e2);
            }
        }
        return size(workSource) == 0;
    }

    @KeepForSdk
    public static int size(WorkSource workSource) {
        Method method = zzd;
        if (method == null) {
            return 0;
        }
        try {
            Object invoke = method.invoke(workSource, (Object[]) null);
            Preconditions.checkNotNull(invoke);
            return ((Integer) invoke).intValue();
        } catch (Exception e2) {
            Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", e2);
            return 0;
        }
    }
}
