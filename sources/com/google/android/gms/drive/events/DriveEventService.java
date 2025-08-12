package com.google.android.gms.drive.events;

import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import android.os.Message;
import com.google.android.gms.common.internal.GmsLogger;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.util.UidVerifier;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.drive.zzet;
import com.google.android.gms.internal.drive.zzfp;
import com.google.android.gms.internal.drive.zzir;
import java.lang.ref.WeakReference;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

public class DriveEventService extends Service implements ChangeListener, CompletionListener, zzd, zzi {
    public static final String ACTION_HANDLE_EVENT = "com.google.android.gms.drive.events.HANDLE_EVENT";
    /* access modifiers changed from: private */
    public static final GmsLogger zzbz = new GmsLogger("DriveEventService", "");
    private final String name;
    /* access modifiers changed from: private */
    public CountDownLatch zzcj;
    @VisibleForTesting
    zza zzck;
    boolean zzcl;
    @VisibleForTesting
    private int zzcm;

    public static final class zza extends zzir {
        private final WeakReference<DriveEventService> zzcp;

        private zza(DriveEventService driveEventService) {
            this.zzcp = new WeakReference<>(driveEventService);
        }

        /* access modifiers changed from: private */
        public final Message zzb(zzfp zzfp) {
            return obtainMessage(1, zzfp);
        }

        /* access modifiers changed from: private */
        public final Message zzy() {
            return obtainMessage(2);
        }

        public final void handleMessage(Message message) {
            int i2 = message.what;
            if (i2 == 1) {
                DriveEventService driveEventService = this.zzcp.get();
                if (driveEventService != null) {
                    driveEventService.zza((zzfp) message.obj);
                } else {
                    getLooper().quit();
                }
            } else if (i2 != 2) {
                DriveEventService.zzbz.wfmt("DriveEventService", "Unexpected message type: %s", Integer.valueOf(message.what));
            } else {
                getLooper().quit();
            }
        }

        public /* synthetic */ zza(DriveEventService driveEventService, zzh zzh) {
            this(driveEventService);
        }
    }

    @VisibleForTesting
    public final class zzb extends zzet {
        private zzb() {
        }

        public final void zzc(zzfp zzfp) {
            synchronized (DriveEventService.this) {
                try {
                    DriveEventService.this.zzw();
                    zza zza = DriveEventService.this.zzck;
                    if (zza != null) {
                        DriveEventService.this.zzck.sendMessage(zza.zzb(zzfp));
                    } else {
                        DriveEventService.zzbz.e("DriveEventService", "Receiving event before initialize is completed.");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public /* synthetic */ zzb(DriveEventService driveEventService, zzh zzh) {
            this();
        }
    }

    public DriveEventService() {
        this("DriveEventService");
    }

    /* access modifiers changed from: private */
    public final void zzw() {
        int callingUid = getCallingUid();
        if (callingUid != this.zzcm) {
            if (UidVerifier.isGooglePlayServicesUid(this, callingUid)) {
                this.zzcm = callingUid;
                return;
            }
            throw new SecurityException("Caller is not GooglePlayServices");
        }
    }

    @VisibleForTesting
    public int getCallingUid() {
        return Binder.getCallingUid();
    }

    public final synchronized IBinder onBind(Intent intent) {
        if (!ACTION_HANDLE_EVENT.equals(intent.getAction())) {
            return null;
        }
        if (this.zzck == null && !this.zzcl) {
            this.zzcl = true;
            CountDownLatch countDownLatch = new CountDownLatch(1);
            this.zzcj = new CountDownLatch(1);
            new zzh(this, countDownLatch).start();
            try {
                if (!countDownLatch.await(5000, TimeUnit.MILLISECONDS)) {
                    zzbz.e("DriveEventService", "Failed to synchronously initialize event handler.");
                }
            } catch (InterruptedException e2) {
                throw new RuntimeException("Unable to start event handler", e2);
            }
        }
        return new zzb(this, (zzh) null).asBinder();
    }

    public void onChange(ChangeEvent changeEvent) {
        zzbz.wfmt("DriveEventService", "Unhandled change event in %s: %s", this.name, changeEvent);
    }

    public void onCompletion(CompletionEvent completionEvent) {
        zzbz.wfmt("DriveEventService", "Unhandled completion event in %s: %s", this.name, completionEvent);
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(6:4|5|6|(1:8)|10|11) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:10:0x0029 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized void onDestroy() {
        /*
            r5 = this;
            monitor-enter(r5)
            com.google.android.gms.drive.events.DriveEventService$zza r0 = r5.zzck     // Catch:{ all -> 0x0027 }
            if (r0 == 0) goto L_0x002b
            android.os.Message r0 = r0.zzy()     // Catch:{ all -> 0x0027 }
            com.google.android.gms.drive.events.DriveEventService$zza r1 = r5.zzck     // Catch:{ all -> 0x0027 }
            r1.sendMessage(r0)     // Catch:{ all -> 0x0027 }
            r0 = 0
            r5.zzck = r0     // Catch:{ all -> 0x0027 }
            java.util.concurrent.CountDownLatch r1 = r5.zzcj     // Catch:{ InterruptedException -> 0x0029 }
            java.util.concurrent.TimeUnit r2 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch:{ InterruptedException -> 0x0029 }
            r3 = 5000(0x1388, double:2.4703E-320)
            boolean r1 = r1.await(r3, r2)     // Catch:{ InterruptedException -> 0x0029 }
            if (r1 != 0) goto L_0x0029
            com.google.android.gms.common.internal.GmsLogger r1 = zzbz     // Catch:{ InterruptedException -> 0x0029 }
            java.lang.String r2 = "DriveEventService"
            java.lang.String r3 = "Failed to synchronously quit event handler. Will quit itself"
            r1.w(r2, r3)     // Catch:{ InterruptedException -> 0x0029 }
            goto L_0x0029
        L_0x0027:
            r0 = move-exception
            goto L_0x0030
        L_0x0029:
            r5.zzcj = r0     // Catch:{ all -> 0x0027 }
        L_0x002b:
            super.onDestroy()     // Catch:{ all -> 0x0027 }
            monitor-exit(r5)
            return
        L_0x0030:
            monitor-exit(r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.drive.events.DriveEventService.onDestroy():void");
    }

    public boolean onUnbind(Intent intent) {
        return true;
    }

    public DriveEventService(String str) {
        this.zzcl = false;
        this.zzcm = -1;
        this.name = str;
    }

    @ShowFirstParty
    public final void zza(zzb zzb2) {
        zzbz.wfmt("DriveEventService", "Unhandled changes available event in %s: %s", this.name, zzb2);
    }

    /* access modifiers changed from: private */
    public final void zza(zzfp zzfp) {
        DriveEvent zzat = zzfp.zzat();
        try {
            int type = zzat.getType();
            if (type == 1) {
                onChange((ChangeEvent) zzat);
            } else if (type == 2) {
                onCompletion((CompletionEvent) zzat);
            } else if (type == 4) {
                zza((zzb) zzat);
            } else if (type != 7) {
                zzbz.wfmt("DriveEventService", "Unhandled event: %s", zzat);
            } else {
                zzbz.wfmt("DriveEventService", "Unhandled transfer state event in %s: %s", this.name, (zzv) zzat);
            }
        } catch (Exception e2) {
            GmsLogger gmsLogger = zzbz;
            String str = this.name;
            gmsLogger.e("DriveEventService", "Error handling event in " + str, e2);
        }
    }
}
