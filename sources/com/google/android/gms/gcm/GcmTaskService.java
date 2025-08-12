package com.google.android.gms.gcm;

import android.annotation.TargetApi;
import android.app.Service;
import android.content.ComponentName;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcelable;
import android.util.Log;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.common.util.UidVerifier;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.gcm.zzg;
import com.google.android.gms.internal.gcm.zzj;
import com.google.android.gms.internal.gcm.zzl;
import com.google.android.gms.internal.gcm.zzm;
import com.google.android.gms.internal.gcm.zzq;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;

public abstract class GcmTaskService extends Service {
    public static final String SERVICE_ACTION_EXECUTE_TASK = "com.google.android.gms.gcm.ACTION_TASK_READY";
    public static final String SERVICE_ACTION_INITIALIZE = "com.google.android.gms.gcm.SERVICE_ACTION_INITIALIZE";
    public static final String SERVICE_PERMISSION = "com.google.android.gms.permission.BIND_NETWORK_TASK_SERVICE";
    /* access modifiers changed from: private */
    public ComponentName componentName;
    /* access modifiers changed from: private */
    public final Object lock = new Object();
    /* access modifiers changed from: private */
    public zzl zzg;
    /* access modifiers changed from: private */
    public int zzu;
    private ExecutorService zzv;
    private Messenger zzw;
    /* access modifiers changed from: private */
    public GcmNetworkManager zzx;

    @TargetApi(21)
    @VisibleForTesting
    public class zzd extends zzj {
        public zzd(Looper looper) {
            super(looper);
        }

        public final void handleMessage(Message message) {
            Messenger messenger;
            if (!UidVerifier.uidHasPackageName(GcmTaskService.this, message.sendingUid, "com.google.android.gms")) {
                Log.e("GcmTaskService", "unable to verify presence of Google Play Services");
                return;
            }
            int i2 = message.what;
            if (i2 == 1) {
                Bundle data = message.getData();
                if (!data.isEmpty() && (messenger = message.replyTo) != null) {
                    String string = data.getString("tag");
                    ArrayList parcelableArrayList = data.getParcelableArrayList("triggered_uris");
                    long j2 = data.getLong("max_exec_duration", 180);
                    if (!GcmTaskService.this.zzg(string)) {
                        GcmTaskService.this.zzd(new zze(string, messenger, data.getBundle("extras"), j2, (List<Uri>) parcelableArrayList));
                    }
                }
            } else if (i2 != 2) {
                if (i2 != 4) {
                    String valueOf = String.valueOf(message);
                    StringBuilder sb = new StringBuilder(valueOf.length() + 31);
                    sb.append("Unrecognized message received: ");
                    sb.append(valueOf);
                    Log.e("GcmTaskService", sb.toString());
                    return;
                }
                GcmTaskService.this.onInitializeTasks();
            } else if (Log.isLoggable("GcmTaskService", 3)) {
                String valueOf2 = String.valueOf(message);
                StringBuilder sb2 = new StringBuilder(valueOf2.length() + 45);
                sb2.append("ignoring unimplemented stop message for now: ");
                sb2.append(valueOf2);
                Log.d("GcmTaskService", sb2.toString());
            }
        }
    }

    public class zze implements Runnable {
        private final Bundle extras;
        private final String tag;
        private final List<Uri> zzaa;
        private final long zzab;
        private final zzg zzac;
        private final Messenger zzad;

        public zze(String str, IBinder iBinder, Bundle bundle, long j2, List<Uri> list) {
            zzg zzg;
            this.tag = str;
            if (iBinder == null) {
                zzg = null;
            } else {
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.gcm.INetworkTaskCallback");
                zzg = queryLocalInterface instanceof zzg ? (zzg) queryLocalInterface : new zzh(iBinder);
            }
            this.zzac = zzg;
            this.extras = bundle;
            this.zzab = j2;
            this.zzaa = list;
            this.zzad = null;
        }

        /* access modifiers changed from: private */
        /* JADX WARNING: Code restructure failed: missing block: B:11:0x005a, code lost:
            r6 = move-exception;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:14:0x005e, code lost:
            return;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:19:0x008e, code lost:
            r6 = move-exception;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:45:0x0129, code lost:
            com.google.android.gms.gcm.GcmTaskService.zzg(r5.zzz).zze(r5.tag, com.google.android.gms.gcm.GcmTaskService.zzf(r5.zzz).getClassName());
         */
        /* JADX WARNING: Code restructure failed: missing block: B:49:0x015a, code lost:
            r1 = r5.zzz;
            r1.stopSelf(com.google.android.gms.gcm.GcmTaskService.zzh(r1));
         */
        /* JADX WARNING: Code restructure failed: missing block: B:50:0x0163, code lost:
            throw r6;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:52:0x0165, code lost:
            throw r6;
         */
        /* JADX WARNING: Exception block dominator not found, dom blocks: [B:5:0x001f, B:31:0x00d5] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void zze(int r6) {
            /*
                r5 = this;
                com.google.android.gms.gcm.GcmTaskService r0 = com.google.android.gms.gcm.GcmTaskService.this
                java.lang.Object r0 = r0.lock
                monitor-enter(r0)
                com.google.android.gms.gcm.GcmTaskService r1 = com.google.android.gms.gcm.GcmTaskService.this     // Catch:{ RemoteException -> 0x00d1 }
                com.google.android.gms.gcm.GcmNetworkManager r1 = r1.zzx     // Catch:{ RemoteException -> 0x00d1 }
                java.lang.String r2 = r5.tag     // Catch:{ RemoteException -> 0x00d1 }
                com.google.android.gms.gcm.GcmTaskService r3 = com.google.android.gms.gcm.GcmTaskService.this     // Catch:{ RemoteException -> 0x00d1 }
                android.content.ComponentName r3 = r3.componentName     // Catch:{ RemoteException -> 0x00d1 }
                java.lang.String r3 = r3.getClassName()     // Catch:{ RemoteException -> 0x00d1 }
                boolean r1 = r1.zzf(r2, r3)     // Catch:{ RemoteException -> 0x00d1 }
                if (r1 == 0) goto L_0x005f
                com.google.android.gms.gcm.GcmTaskService r6 = com.google.android.gms.gcm.GcmTaskService.this     // Catch:{ all -> 0x005a }
                com.google.android.gms.gcm.GcmNetworkManager r6 = r6.zzx     // Catch:{ all -> 0x005a }
                java.lang.String r1 = r5.tag     // Catch:{ all -> 0x005a }
                com.google.android.gms.gcm.GcmTaskService r2 = com.google.android.gms.gcm.GcmTaskService.this     // Catch:{ all -> 0x005a }
                android.content.ComponentName r2 = r2.componentName     // Catch:{ all -> 0x005a }
                java.lang.String r2 = r2.getClassName()     // Catch:{ all -> 0x005a }
                r6.zze(r1, r2)     // Catch:{ all -> 0x005a }
                boolean r6 = r5.zzg()     // Catch:{ all -> 0x005a }
                if (r6 != 0) goto L_0x005d
                com.google.android.gms.gcm.GcmTaskService r6 = com.google.android.gms.gcm.GcmTaskService.this     // Catch:{ all -> 0x005a }
                com.google.android.gms.gcm.GcmNetworkManager r6 = r6.zzx     // Catch:{ all -> 0x005a }
                com.google.android.gms.gcm.GcmTaskService r1 = com.google.android.gms.gcm.GcmTaskService.this     // Catch:{ all -> 0x005a }
                android.content.ComponentName r1 = r1.componentName     // Catch:{ all -> 0x005a }
                java.lang.String r1 = r1.getClassName()     // Catch:{ all -> 0x005a }
                boolean r6 = r6.zzf(r1)     // Catch:{ all -> 0x005a }
                if (r6 != 0) goto L_0x005d
                com.google.android.gms.gcm.GcmTaskService r6 = com.google.android.gms.gcm.GcmTaskService.this     // Catch:{ all -> 0x005a }
                int r1 = r6.zzu     // Catch:{ all -> 0x005a }
                r6.stopSelf(r1)     // Catch:{ all -> 0x005a }
                goto L_0x005d
            L_0x005a:
                r6 = move-exception
                goto L_0x0164
            L_0x005d:
                monitor-exit(r0)     // Catch:{ all -> 0x005a }
                return
            L_0x005f:
                boolean r1 = r5.zzg()     // Catch:{ RemoteException -> 0x00d1 }
                if (r1 == 0) goto L_0x0091
                android.os.Messenger r1 = r5.zzad     // Catch:{ RemoteException -> 0x00d1 }
                android.os.Message r2 = android.os.Message.obtain()     // Catch:{ RemoteException -> 0x00d1 }
                r3 = 3
                r2.what = r3     // Catch:{ RemoteException -> 0x00d1 }
                r2.arg1 = r6     // Catch:{ RemoteException -> 0x00d1 }
                android.os.Bundle r6 = new android.os.Bundle     // Catch:{ RemoteException -> 0x00d1 }
                r6.<init>()     // Catch:{ RemoteException -> 0x00d1 }
                java.lang.String r3 = "component"
                com.google.android.gms.gcm.GcmTaskService r4 = com.google.android.gms.gcm.GcmTaskService.this     // Catch:{ RemoteException -> 0x00d1 }
                android.content.ComponentName r4 = r4.componentName     // Catch:{ RemoteException -> 0x00d1 }
                r6.putParcelable(r3, r4)     // Catch:{ RemoteException -> 0x00d1 }
                java.lang.String r3 = "tag"
                java.lang.String r4 = r5.tag     // Catch:{ RemoteException -> 0x00d1 }
                r6.putString(r3, r4)     // Catch:{ RemoteException -> 0x00d1 }
                r2.setData(r6)     // Catch:{ RemoteException -> 0x00d1 }
                r1.send(r2)     // Catch:{ RemoteException -> 0x00d1 }
                goto L_0x0096
            L_0x008e:
                r6 = move-exception
                goto L_0x0129
            L_0x0091:
                com.google.android.gms.gcm.zzg r1 = r5.zzac     // Catch:{ RemoteException -> 0x00d1 }
                r1.zzf(r6)     // Catch:{ RemoteException -> 0x00d1 }
            L_0x0096:
                com.google.android.gms.gcm.GcmTaskService r6 = com.google.android.gms.gcm.GcmTaskService.this     // Catch:{ all -> 0x005a }
                com.google.android.gms.gcm.GcmNetworkManager r6 = r6.zzx     // Catch:{ all -> 0x005a }
                java.lang.String r1 = r5.tag     // Catch:{ all -> 0x005a }
                com.google.android.gms.gcm.GcmTaskService r2 = com.google.android.gms.gcm.GcmTaskService.this     // Catch:{ all -> 0x005a }
                android.content.ComponentName r2 = r2.componentName     // Catch:{ all -> 0x005a }
                java.lang.String r2 = r2.getClassName()     // Catch:{ all -> 0x005a }
                r6.zze(r1, r2)     // Catch:{ all -> 0x005a }
                boolean r6 = r5.zzg()     // Catch:{ all -> 0x005a }
                if (r6 != 0) goto L_0x0127
                com.google.android.gms.gcm.GcmTaskService r6 = com.google.android.gms.gcm.GcmTaskService.this     // Catch:{ all -> 0x005a }
                com.google.android.gms.gcm.GcmNetworkManager r6 = r6.zzx     // Catch:{ all -> 0x005a }
                com.google.android.gms.gcm.GcmTaskService r1 = com.google.android.gms.gcm.GcmTaskService.this     // Catch:{ all -> 0x005a }
                android.content.ComponentName r1 = r1.componentName     // Catch:{ all -> 0x005a }
                java.lang.String r1 = r1.getClassName()     // Catch:{ all -> 0x005a }
                boolean r6 = r6.zzf(r1)     // Catch:{ all -> 0x005a }
                if (r6 != 0) goto L_0x0127
                com.google.android.gms.gcm.GcmTaskService r6 = com.google.android.gms.gcm.GcmTaskService.this     // Catch:{ all -> 0x005a }
                int r1 = r6.zzu     // Catch:{ all -> 0x005a }
            L_0x00cd:
                r6.stopSelf(r1)     // Catch:{ all -> 0x005a }
                goto L_0x0127
            L_0x00d1:
                java.lang.String r6 = "GcmTaskService"
                java.lang.String r1 = "Error reporting result of operation to scheduler for "
                java.lang.String r2 = r5.tag     // Catch:{ all -> 0x008e }
                java.lang.String r2 = java.lang.String.valueOf(r2)     // Catch:{ all -> 0x008e }
                int r3 = r2.length()     // Catch:{ all -> 0x008e }
                if (r3 == 0) goto L_0x00e6
                java.lang.String r1 = r1.concat(r2)     // Catch:{ all -> 0x008e }
                goto L_0x00ec
            L_0x00e6:
                java.lang.String r2 = new java.lang.String     // Catch:{ all -> 0x008e }
                r2.<init>(r1)     // Catch:{ all -> 0x008e }
                r1 = r2
            L_0x00ec:
                android.util.Log.e(r6, r1)     // Catch:{ all -> 0x008e }
                com.google.android.gms.gcm.GcmTaskService r6 = com.google.android.gms.gcm.GcmTaskService.this     // Catch:{ all -> 0x005a }
                com.google.android.gms.gcm.GcmNetworkManager r6 = r6.zzx     // Catch:{ all -> 0x005a }
                java.lang.String r1 = r5.tag     // Catch:{ all -> 0x005a }
                com.google.android.gms.gcm.GcmTaskService r2 = com.google.android.gms.gcm.GcmTaskService.this     // Catch:{ all -> 0x005a }
                android.content.ComponentName r2 = r2.componentName     // Catch:{ all -> 0x005a }
                java.lang.String r2 = r2.getClassName()     // Catch:{ all -> 0x005a }
                r6.zze(r1, r2)     // Catch:{ all -> 0x005a }
                boolean r6 = r5.zzg()     // Catch:{ all -> 0x005a }
                if (r6 != 0) goto L_0x0127
                com.google.android.gms.gcm.GcmTaskService r6 = com.google.android.gms.gcm.GcmTaskService.this     // Catch:{ all -> 0x005a }
                com.google.android.gms.gcm.GcmNetworkManager r6 = r6.zzx     // Catch:{ all -> 0x005a }
                com.google.android.gms.gcm.GcmTaskService r1 = com.google.android.gms.gcm.GcmTaskService.this     // Catch:{ all -> 0x005a }
                android.content.ComponentName r1 = r1.componentName     // Catch:{ all -> 0x005a }
                java.lang.String r1 = r1.getClassName()     // Catch:{ all -> 0x005a }
                boolean r6 = r6.zzf(r1)     // Catch:{ all -> 0x005a }
                if (r6 != 0) goto L_0x0127
                com.google.android.gms.gcm.GcmTaskService r6 = com.google.android.gms.gcm.GcmTaskService.this     // Catch:{ all -> 0x005a }
                int r1 = r6.zzu     // Catch:{ all -> 0x005a }
                goto L_0x00cd
            L_0x0127:
                monitor-exit(r0)     // Catch:{ all -> 0x005a }
                return
            L_0x0129:
                com.google.android.gms.gcm.GcmTaskService r1 = com.google.android.gms.gcm.GcmTaskService.this     // Catch:{ all -> 0x005a }
                com.google.android.gms.gcm.GcmNetworkManager r1 = r1.zzx     // Catch:{ all -> 0x005a }
                java.lang.String r2 = r5.tag     // Catch:{ all -> 0x005a }
                com.google.android.gms.gcm.GcmTaskService r3 = com.google.android.gms.gcm.GcmTaskService.this     // Catch:{ all -> 0x005a }
                android.content.ComponentName r3 = r3.componentName     // Catch:{ all -> 0x005a }
                java.lang.String r3 = r3.getClassName()     // Catch:{ all -> 0x005a }
                r1.zze(r2, r3)     // Catch:{ all -> 0x005a }
                boolean r1 = r5.zzg()     // Catch:{ all -> 0x005a }
                if (r1 != 0) goto L_0x0163
                com.google.android.gms.gcm.GcmTaskService r1 = com.google.android.gms.gcm.GcmTaskService.this     // Catch:{ all -> 0x005a }
                com.google.android.gms.gcm.GcmNetworkManager r1 = r1.zzx     // Catch:{ all -> 0x005a }
                com.google.android.gms.gcm.GcmTaskService r2 = com.google.android.gms.gcm.GcmTaskService.this     // Catch:{ all -> 0x005a }
                android.content.ComponentName r2 = r2.componentName     // Catch:{ all -> 0x005a }
                java.lang.String r2 = r2.getClassName()     // Catch:{ all -> 0x005a }
                boolean r1 = r1.zzf(r2)     // Catch:{ all -> 0x005a }
                if (r1 != 0) goto L_0x0163
                com.google.android.gms.gcm.GcmTaskService r1 = com.google.android.gms.gcm.GcmTaskService.this     // Catch:{ all -> 0x005a }
                int r2 = r1.zzu     // Catch:{ all -> 0x005a }
                r1.stopSelf(r2)     // Catch:{ all -> 0x005a }
            L_0x0163:
                throw r6     // Catch:{ all -> 0x005a }
            L_0x0164:
                monitor-exit(r0)     // Catch:{ all -> 0x005a }
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.gcm.GcmTaskService.zze.zze(int):void");
        }

        private final boolean zzg() {
            return this.zzad != null;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:22:0x004d, code lost:
            r2 = move-exception;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:23:0x004e, code lost:
            zzd(r1, r0);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:24:0x0051, code lost:
            throw r2;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void run() {
            /*
                r8 = this;
                com.google.android.gms.gcm.zzp r0 = new com.google.android.gms.gcm.zzp
                java.lang.String r1 = r8.tag
                java.lang.String r1 = java.lang.String.valueOf(r1)
                int r2 = r1.length()
                java.lang.String r3 = "nts:client:onRunTask:"
                if (r2 == 0) goto L_0x0015
                java.lang.String r1 = r3.concat(r1)
                goto L_0x001a
            L_0x0015:
                java.lang.String r1 = new java.lang.String
                r1.<init>(r3)
            L_0x001a:
                r0.<init>(r1)
                com.google.android.gms.gcm.TaskParams r1 = new com.google.android.gms.gcm.TaskParams     // Catch:{ all -> 0x0046 }
                java.lang.String r3 = r8.tag     // Catch:{ all -> 0x0046 }
                android.os.Bundle r4 = r8.extras     // Catch:{ all -> 0x0046 }
                long r5 = r8.zzab     // Catch:{ all -> 0x0046 }
                java.util.List<android.net.Uri> r7 = r8.zzaa     // Catch:{ all -> 0x0046 }
                r2 = r1
                r2.<init>(r3, r4, r5, r7)     // Catch:{ all -> 0x0046 }
                com.google.android.gms.gcm.GcmTaskService r2 = com.google.android.gms.gcm.GcmTaskService.this     // Catch:{ all -> 0x0046 }
                com.google.android.gms.internal.gcm.zzl r2 = r2.zzg     // Catch:{ all -> 0x0046 }
                java.lang.String r3 = "onRunTask"
                int r4 = com.google.android.gms.internal.gcm.zzp.zzdo     // Catch:{ all -> 0x0046 }
                r2.zzd(r3, r4)     // Catch:{ all -> 0x0046 }
                com.google.android.gms.gcm.GcmTaskService r2 = com.google.android.gms.gcm.GcmTaskService.this     // Catch:{ all -> 0x0048 }
                int r1 = r2.onRunTask(r1)     // Catch:{ all -> 0x0048 }
                r8.zze(r1)     // Catch:{ all -> 0x0046 }
                r1 = 0
                zzd((java.lang.Throwable) r1, (com.google.android.gms.gcm.zzp) r0)
                return
            L_0x0046:
                r1 = move-exception
                goto L_0x004c
            L_0x0048:
                r1 = move-exception
                throw r1     // Catch:{ all -> 0x004a }
            L_0x004a:
                r1 = move-exception
                throw r1     // Catch:{ all -> 0x0046 }
            L_0x004c:
                throw r1     // Catch:{ all -> 0x004d }
            L_0x004d:
                r2 = move-exception
                zzd((java.lang.Throwable) r1, (com.google.android.gms.gcm.zzp) r0)
                throw r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.gcm.GcmTaskService.zze.run():void");
        }

        public zze(String str, Messenger messenger, Bundle bundle, long j2, List<Uri> list) {
            this.tag = str;
            this.zzad = messenger;
            this.extras = bundle;
            this.zzab = j2;
            this.zzaa = list;
            this.zzac = null;
        }

        private static /* synthetic */ void zzd(Throwable th, zzp zzp) {
            if (th != null) {
                try {
                    zzp.close();
                } catch (Throwable th2) {
                    zzq.zzd(th, th2);
                }
            } else {
                zzp.close();
            }
        }
    }

    public IBinder onBind(Intent intent) {
        if (intent == null || !PlatformVersion.isAtLeastLollipop() || !SERVICE_ACTION_EXECUTE_TASK.equals(intent.getAction())) {
            return null;
        }
        return this.zzw.getBinder();
    }

    public void onCreate() {
        super.onCreate();
        this.zzx = GcmNetworkManager.getInstance(this);
        this.zzv = zzg.zzaa().zzd(10, new zze(this), 10);
        this.zzw = new Messenger(new zzd(Looper.getMainLooper()));
        this.componentName = new ComponentName(this, getClass());
        zzm.zzab();
        this.zzg = zzm.zzdk;
    }

    public void onDestroy() {
        super.onDestroy();
        List<Runnable> shutdownNow = this.zzv.shutdownNow();
        if (!shutdownNow.isEmpty()) {
            int size = shutdownNow.size();
            StringBuilder sb = new StringBuilder(79);
            sb.append("Shutting down, but not all tasks are finished executing. Remaining: ");
            sb.append(size);
            Log.e("GcmTaskService", sb.toString());
        }
    }

    public void onInitializeTasks() {
    }

    public abstract int onRunTask(TaskParams taskParams);

    public int onStartCommand(Intent intent, int i2, int i3) {
        if (intent == null) {
            zzd(i3);
            return 2;
        }
        try {
            intent.setExtrasClassLoader(PendingCallback.class.getClassLoader());
            String action = intent.getAction();
            if (SERVICE_ACTION_EXECUTE_TASK.equals(action)) {
                String stringExtra = intent.getStringExtra("tag");
                Parcelable parcelableExtra = intent.getParcelableExtra("callback");
                Bundle bundleExtra = intent.getBundleExtra("extras");
                ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra("triggered_uris");
                long longExtra = intent.getLongExtra("max_exec_duration", 180);
                if (!(parcelableExtra instanceof PendingCallback)) {
                    String packageName = getPackageName();
                    StringBuilder sb = new StringBuilder(String.valueOf(packageName).length() + 47 + String.valueOf(stringExtra).length());
                    sb.append(packageName);
                    sb.append(" ");
                    sb.append(stringExtra);
                    sb.append(": Could not process request, invalid callback.");
                    Log.e("GcmTaskService", sb.toString());
                    return 2;
                } else if (zzg(stringExtra)) {
                    zzd(i3);
                    return 2;
                } else {
                    zzd(new zze(stringExtra, ((PendingCallback) parcelableExtra).zzan, bundleExtra, longExtra, (List<Uri>) parcelableArrayListExtra));
                }
            } else if (SERVICE_ACTION_INITIALIZE.equals(action)) {
                onInitializeTasks();
            } else {
                StringBuilder sb2 = new StringBuilder(String.valueOf(action).length() + 37);
                sb2.append("Unknown action received ");
                sb2.append(action);
                sb2.append(", terminating");
                Log.e("GcmTaskService", sb2.toString());
            }
            zzd(i3);
            return 2;
        } finally {
            zzd(i3);
        }
    }

    private final void zzd(int i2) {
        synchronized (this.lock) {
            try {
                this.zzu = i2;
                if (!this.zzx.zzf(this.componentName.getClassName())) {
                    stopSelf(this.zzu);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* access modifiers changed from: private */
    public final boolean zzg(String str) {
        boolean z2;
        synchronized (this.lock) {
            try {
                z2 = !this.zzx.zzd(str, this.componentName.getClassName());
                if (z2) {
                    String packageName = getPackageName();
                    StringBuilder sb = new StringBuilder(String.valueOf(packageName).length() + 44 + String.valueOf(str).length());
                    sb.append(packageName);
                    sb.append(" ");
                    sb.append(str);
                    sb.append(": Task already running, won't start another");
                    Log.w("GcmTaskService", sb.toString());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z2;
    }

    /* access modifiers changed from: private */
    public final void zzd(zze zze2) {
        try {
            this.zzv.execute(zze2);
        } catch (RejectedExecutionException e2) {
            Log.e("GcmTaskService", "Executor is shutdown. onDestroy was called but main looper had an unprocessed start task message. The task will be retried with backoff delay.", e2);
            zze2.zze(1);
        }
    }
}
