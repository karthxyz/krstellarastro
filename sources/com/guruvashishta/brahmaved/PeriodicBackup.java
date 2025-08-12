package com.guruvashishta.brahmaved;

import C0.m;
import H0.C0016f0;
import android.content.Context;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import t0.u;

public class PeriodicBackup extends Worker {

    /* renamed from: e  reason: collision with root package name */
    public m f4490e;

    /* renamed from: f  reason: collision with root package name */
    public final Context f4491f;

    public PeriodicBackup(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        this.f4491f = context;
    }

    public final u c() {
        this.f4490e = new m(this.f4491f);
        new Thread(new C0016f0(this, 0)).start();
        return new u();
    }
}
