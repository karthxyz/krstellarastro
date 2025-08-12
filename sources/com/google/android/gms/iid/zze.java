package com.google.android.gms.iid;

import Z.a;
import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import android.util.Log;
import com.google.android.gms.common.util.concurrent.NamedThreadFactory;
import com.google.android.gms.internal.gcm.zzg;
import java.util.concurrent.ExecutorService;

public abstract class zze extends Service {
    private final Object lock = new Object();
    final ExecutorService zzbb = zzg.zzaa().zzd(new NamedThreadFactory("EnhancedIntentService"), 9);
    private Binder zzbc;
    private int zzbd;
    private int zzbe = 0;

    /* access modifiers changed from: private */
    public final void zzf(Intent intent) {
        if (intent != null) {
            a.completeWakefulIntent(intent);
        }
        synchronized (this.lock) {
            try {
                int i2 = this.zzbe - 1;
                this.zzbe = i2;
                if (i2 == 0) {
                    stopSelfResult(this.zzbd);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract void handleIntent(Intent intent);

    public final synchronized IBinder onBind(Intent intent) {
        try {
            if (Log.isLoggable("EnhancedIntentService", 3)) {
                Log.d("EnhancedIntentService", "Service received bind request");
            }
            if (this.zzbc == null) {
                this.zzbc = new zzi(this);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.zzbc;
    }

    public final int onStartCommand(Intent intent, int i2, int i3) {
        synchronized (this.lock) {
            this.zzbd = i3;
            this.zzbe++;
        }
        if (intent == null) {
            zzf(intent);
            return 2;
        }
        this.zzbb.execute(new zzf(this, intent, intent));
        return 3;
    }
}
