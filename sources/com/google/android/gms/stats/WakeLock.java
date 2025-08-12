package com.google.android.gms.stats;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.PowerManager;
import android.os.WorkSource;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.providers.PooledExecutorsProvider;
import com.google.android.gms.common.util.Strings;
import com.google.android.gms.common.util.WorkSourceUtil;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicInteger;

@ShowFirstParty
@KeepForSdk
public class WakeLock {
    private static ScheduledExecutorService zzn;
    private static volatile zza zzo = new zza();
    private final Object zza;
    private final PowerManager.WakeLock zzb;
    private WorkSource zzc;
    private final int zzd;
    private final String zze;
    private final String zzf;
    private final String zzg;
    private final Context zzh;
    private boolean zzi;
    private final Map<String, Integer[]> zzj;
    private final Set<Future<?>> zzk;
    private int zzl;
    private AtomicInteger zzm;

    public interface zza {
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @KeepForSdk
    public WakeLock(Context context, int i2, String str) {
        this(context, i2, str, (String) null, context == null ? null : context.getPackageName());
    }

    private final String zza(String str) {
        if (this.zzi) {
            return !TextUtils.isEmpty(str) ? str : this.zzf;
        }
        return this.zzf;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0061, code lost:
        if (r1.zzl == 0) goto L_0x0063;
     */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0036 A[Catch:{ all -> 0x0020 }] */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x005f A[Catch:{ all -> 0x0020 }] */
    @com.google.android.gms.common.annotation.KeepForSdk
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void acquire(long r17) {
        /*
            r16 = this;
            r1 = r16
            r13 = r17
            r0 = 1
            r2 = 0
            java.util.concurrent.atomic.AtomicInteger r3 = r1.zzm
            r3.incrementAndGet()
            r3 = 0
            java.lang.String r7 = r1.zza((java.lang.String) r3)
            java.lang.Object r15 = r1.zza
            monitor-enter(r15)
            java.util.Map<java.lang.String, java.lang.Integer[]> r3 = r1.zzj     // Catch:{ all -> 0x0020 }
            boolean r3 = r3.isEmpty()     // Catch:{ all -> 0x0020 }
            if (r3 == 0) goto L_0x0023
            int r3 = r1.zzl     // Catch:{ all -> 0x0020 }
            if (r3 <= 0) goto L_0x0032
            goto L_0x0023
        L_0x0020:
            r0 = move-exception
            goto L_0x009c
        L_0x0023:
            android.os.PowerManager$WakeLock r3 = r1.zzb     // Catch:{ all -> 0x0020 }
            boolean r3 = r3.isHeld()     // Catch:{ all -> 0x0020 }
            if (r3 != 0) goto L_0x0032
            java.util.Map<java.lang.String, java.lang.Integer[]> r3 = r1.zzj     // Catch:{ all -> 0x0020 }
            r3.clear()     // Catch:{ all -> 0x0020 }
            r1.zzl = r2     // Catch:{ all -> 0x0020 }
        L_0x0032:
            boolean r3 = r1.zzi     // Catch:{ all -> 0x0020 }
            if (r3 == 0) goto L_0x005b
            java.util.Map<java.lang.String, java.lang.Integer[]> r3 = r1.zzj     // Catch:{ all -> 0x0020 }
            java.lang.Object r3 = r3.get(r7)     // Catch:{ all -> 0x0020 }
            java.lang.Integer[] r3 = (java.lang.Integer[]) r3     // Catch:{ all -> 0x0020 }
            if (r3 != 0) goto L_0x004e
            java.util.Map<java.lang.String, java.lang.Integer[]> r3 = r1.zzj     // Catch:{ all -> 0x0020 }
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)     // Catch:{ all -> 0x0020 }
            java.lang.Integer[] r5 = new java.lang.Integer[r0]     // Catch:{ all -> 0x0020 }
            r5[r2] = r4     // Catch:{ all -> 0x0020 }
            r3.put(r7, r5)     // Catch:{ all -> 0x0020 }
            goto L_0x0063
        L_0x004e:
            r4 = r3[r2]     // Catch:{ all -> 0x0020 }
            int r4 = r4.intValue()     // Catch:{ all -> 0x0020 }
            int r4 = r4 + r0
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch:{ all -> 0x0020 }
            r3[r2] = r4     // Catch:{ all -> 0x0020 }
        L_0x005b:
            boolean r2 = r1.zzi     // Catch:{ all -> 0x0020 }
            if (r2 != 0) goto L_0x0083
            int r2 = r1.zzl     // Catch:{ all -> 0x0020 }
            if (r2 != 0) goto L_0x0083
        L_0x0063:
            com.google.android.gms.common.stats.WakeLockTracker r2 = com.google.android.gms.common.stats.WakeLockTracker.getInstance()     // Catch:{ all -> 0x0020 }
            android.content.Context r3 = r1.zzh     // Catch:{ all -> 0x0020 }
            android.os.PowerManager$WakeLock r4 = r1.zzb     // Catch:{ all -> 0x0020 }
            java.lang.String r4 = com.google.android.gms.common.stats.StatsUtils.getEventKey(r4, r7)     // Catch:{ all -> 0x0020 }
            java.lang.String r6 = r1.zze     // Catch:{ all -> 0x0020 }
            int r9 = r1.zzd     // Catch:{ all -> 0x0020 }
            java.util.List r10 = r16.zza()     // Catch:{ all -> 0x0020 }
            r5 = 7
            r8 = 0
            r11 = r17
            r2.registerEvent(r3, r4, r5, r6, r7, r8, r9, r10, r11)     // Catch:{ all -> 0x0020 }
            int r2 = r1.zzl     // Catch:{ all -> 0x0020 }
            int r2 = r2 + r0
            r1.zzl = r2     // Catch:{ all -> 0x0020 }
        L_0x0083:
            monitor-exit(r15)     // Catch:{ all -> 0x0020 }
            android.os.PowerManager$WakeLock r0 = r1.zzb
            r0.acquire()
            r2 = 0
            int r0 = (r13 > r2 ? 1 : (r13 == r2 ? 0 : -1))
            if (r0 <= 0) goto L_0x009b
            java.util.concurrent.ScheduledExecutorService r0 = zzn
            com.google.android.gms.stats.zzb r2 = new com.google.android.gms.stats.zzb
            r2.<init>(r1)
            java.util.concurrent.TimeUnit r3 = java.util.concurrent.TimeUnit.MILLISECONDS
            r0.schedule(r2, r13, r3)
        L_0x009b:
            return
        L_0x009c:
            monitor-exit(r15)     // Catch:{ all -> 0x0020 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.stats.WakeLock.acquire(long):void");
    }

    @KeepForSdk
    public boolean isHeld() {
        return this.zzb.isHeld();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0055, code lost:
        if (r12.zzl == 1) goto L_0x0057;
     */
    @com.google.android.gms.common.annotation.KeepForSdk
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void release() {
        /*
            r12 = this;
            java.util.concurrent.atomic.AtomicInteger r0 = r12.zzm
            int r0 = r0.decrementAndGet()
            if (r0 >= 0) goto L_0x0019
            java.lang.String r0 = "WakeLock"
            java.lang.String r1 = r12.zze
            java.lang.String r1 = java.lang.String.valueOf(r1)
            java.lang.String r2 = " release without a matched acquire!"
            java.lang.String r1 = r1.concat(r2)
            android.util.Log.e(r0, r1)
        L_0x0019:
            r0 = 0
            java.lang.String r6 = r12.zza((java.lang.String) r0)
            java.lang.Object r0 = r12.zza
            monitor-enter(r0)
            boolean r1 = r12.zzi     // Catch:{ all -> 0x0040 }
            r10 = 1
            r11 = 0
            if (r1 == 0) goto L_0x004f
            java.util.Map<java.lang.String, java.lang.Integer[]> r1 = r12.zzj     // Catch:{ all -> 0x0040 }
            java.lang.Object r1 = r1.get(r6)     // Catch:{ all -> 0x0040 }
            java.lang.Integer[] r1 = (java.lang.Integer[]) r1     // Catch:{ all -> 0x0040 }
            if (r1 != 0) goto L_0x0032
            goto L_0x004f
        L_0x0032:
            r2 = r1[r11]     // Catch:{ all -> 0x0040 }
            int r2 = r2.intValue()     // Catch:{ all -> 0x0040 }
            if (r2 != r10) goto L_0x0042
            java.util.Map<java.lang.String, java.lang.Integer[]> r1 = r12.zzj     // Catch:{ all -> 0x0040 }
            r1.remove(r6)     // Catch:{ all -> 0x0040 }
            goto L_0x0057
        L_0x0040:
            r1 = move-exception
            goto L_0x007b
        L_0x0042:
            r2 = r1[r11]     // Catch:{ all -> 0x0040 }
            int r2 = r2.intValue()     // Catch:{ all -> 0x0040 }
            int r2 = r2 - r10
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ all -> 0x0040 }
            r1[r11] = r2     // Catch:{ all -> 0x0040 }
        L_0x004f:
            boolean r1 = r12.zzi     // Catch:{ all -> 0x0040 }
            if (r1 != 0) goto L_0x0076
            int r1 = r12.zzl     // Catch:{ all -> 0x0040 }
            if (r1 != r10) goto L_0x0076
        L_0x0057:
            com.google.android.gms.common.stats.WakeLockTracker r1 = com.google.android.gms.common.stats.WakeLockTracker.getInstance()     // Catch:{ all -> 0x0040 }
            android.content.Context r2 = r12.zzh     // Catch:{ all -> 0x0040 }
            android.os.PowerManager$WakeLock r3 = r12.zzb     // Catch:{ all -> 0x0040 }
            java.lang.String r3 = com.google.android.gms.common.stats.StatsUtils.getEventKey(r3, r6)     // Catch:{ all -> 0x0040 }
            java.lang.String r5 = r12.zze     // Catch:{ all -> 0x0040 }
            int r8 = r12.zzd     // Catch:{ all -> 0x0040 }
            java.util.List r9 = r12.zza()     // Catch:{ all -> 0x0040 }
            r4 = 8
            r7 = 0
            r1.registerEvent(r2, r3, r4, r5, r6, r7, r8, r9)     // Catch:{ all -> 0x0040 }
            int r1 = r12.zzl     // Catch:{ all -> 0x0040 }
            int r1 = r1 - r10
            r12.zzl = r1     // Catch:{ all -> 0x0040 }
        L_0x0076:
            monitor-exit(r0)     // Catch:{ all -> 0x0040 }
            r12.zza((int) r11)
            return
        L_0x007b:
            monitor-exit(r0)     // Catch:{ all -> 0x0040 }
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.stats.WakeLock.release():void");
    }

    @KeepForSdk
    public void setReferenceCounted(boolean z2) {
        this.zzb.setReferenceCounted(z2);
        this.zzi = z2;
    }

    private WakeLock(Context context, int i2, String str, String str2, String str3) {
        this(context, i2, str, (String) null, str3, (String) null);
    }

    private final List<String> zza() {
        return WorkSourceUtil.getNames(this.zzc);
    }

    @SuppressLint({"UnwrappedWakeLock"})
    private WakeLock(Context context, int i2, String str, String str2, String str3, String str4) {
        this.zza = this;
        this.zzi = true;
        this.zzj = new HashMap();
        this.zzk = Collections.synchronizedSet(new HashSet());
        this.zzm = new AtomicInteger(0);
        Preconditions.checkNotNull(context, "WakeLock: context must not be null");
        Preconditions.checkNotEmpty(str, "WakeLock: wakeLockName must not be empty");
        this.zzd = i2;
        this.zzf = null;
        this.zzg = null;
        Context applicationContext = context.getApplicationContext();
        this.zzh = applicationContext;
        if (!"com.google.android.gms".equals(context.getPackageName())) {
            String valueOf = String.valueOf(str);
            this.zze = valueOf.length() != 0 ? "*gcore*:".concat(valueOf) : new String("*gcore*:");
        } else {
            this.zze = str;
        }
        PowerManager.WakeLock newWakeLock = ((PowerManager) context.getSystemService("power")).newWakeLock(i2, str);
        this.zzb = newWakeLock;
        if (WorkSourceUtil.hasWorkSourcePermission(context)) {
            WorkSource fromPackage = WorkSourceUtil.fromPackage(context, Strings.isEmptyOrWhitespace(str3) ? context.getPackageName() : str3);
            this.zzc = fromPackage;
            if (fromPackage != null && WorkSourceUtil.hasWorkSourcePermission(applicationContext)) {
                WorkSource workSource = this.zzc;
                if (workSource != null) {
                    workSource.add(fromPackage);
                } else {
                    this.zzc = fromPackage;
                }
                try {
                    newWakeLock.setWorkSource(this.zzc);
                } catch (ArrayIndexOutOfBoundsException | IllegalArgumentException e2) {
                    Log.wtf("WakeLock", e2.toString());
                }
            }
        }
        if (zzn == null) {
            zzn = PooledExecutorsProvider.getInstance().newSingleThreadScheduledExecutor();
        }
    }

    /* access modifiers changed from: private */
    public final void zza(int i2) {
        if (this.zzb.isHeld()) {
            try {
                this.zzb.release();
            } catch (RuntimeException e2) {
                if (e2.getClass().equals(RuntimeException.class)) {
                    Log.e("WakeLock", String.valueOf(this.zze).concat(" was already released!"), e2);
                } else {
                    throw e2;
                }
            }
            this.zzb.isHeld();
        }
    }
}
