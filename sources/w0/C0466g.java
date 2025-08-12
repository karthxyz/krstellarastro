package w0;

import D0.o;
import D0.q;
import E0.a;
import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import t0.x;

/* renamed from: w0.g  reason: case insensitive filesystem */
public final class C0466g implements Runnable {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f5886c;

    /* renamed from: d  reason: collision with root package name */
    public final C0468i f5887d;

    public /* synthetic */ C0466g(C0468i iVar, int i2) {
        this.f5886c = i2;
        this.f5887d = iVar;
    }

    private final void a() {
        a aVar;
        C0466g gVar;
        synchronized (this.f5887d.f5894o) {
            C0468i iVar = this.f5887d;
            iVar.f5895p = (Intent) iVar.f5894o.get(0);
        }
        Intent intent = this.f5887d.f5895p;
        if (intent != null) {
            String action = intent.getAction();
            int intExtra = this.f5887d.f5895p.getIntExtra("KEY_START_ID", 0);
            x e2 = x.e();
            String str = C0468i.f5888s;
            e2.a(str, "Processing command " + this.f5887d.f5895p + ", " + intExtra);
            Context context = this.f5887d.f5889c;
            PowerManager.WakeLock a3 = q.a(context, action + " (" + intExtra + ")");
            try {
                x e3 = x.e();
                e3.a(str, "Acquiring operation wake lock (" + action + ") " + a3);
                a3.acquire();
                C0468i iVar2 = this.f5887d;
                iVar2.f5893j.b(iVar2.f5895p, intExtra, iVar2);
                x e4 = x.e();
                e4.a(str, "Releasing operation wake lock (" + action + ") " + a3);
                a3.release();
                C0468i iVar3 = this.f5887d;
                aVar = (a) iVar3.f5890d.g;
                gVar = new C0466g(iVar3, 1);
            } catch (Throwable th) {
                x e5 = x.e();
                String str2 = C0468i.f5888s;
                e5.a(str2, "Releasing operation wake lock (" + action + ") " + a3);
                a3.release();
                C0468i iVar4 = this.f5887d;
                ((a) iVar4.f5890d.g).execute(new C0466g(iVar4, 1));
                throw th;
            }
            aVar.execute(gVar);
        }
    }

    public final void run() {
        switch (this.f5886c) {
            case 0:
                a();
                return;
            default:
                C0468i iVar = this.f5887d;
                iVar.getClass();
                x e2 = x.e();
                String str = C0468i.f5888s;
                e2.a(str, "Checking if commands are complete.");
                C0468i.b();
                synchronized (iVar.f5894o) {
                    try {
                        if (iVar.f5895p != null) {
                            x e3 = x.e();
                            e3.a(str, "Removing command " + iVar.f5895p);
                            if (((Intent) iVar.f5894o.remove(0)).equals(iVar.f5895p)) {
                                iVar.f5895p = null;
                            } else {
                                throw new IllegalStateException("Dequeue-d command is not the first.");
                            }
                        }
                        o oVar = (o) iVar.f5890d.f137c;
                        if (!iVar.f5893j.a() && iVar.f5894o.isEmpty() && !oVar.c()) {
                            x.e().a(str, "No more commands & intents.");
                            C0467h hVar = iVar.f5896q;
                            if (hVar != null) {
                                ((SystemAlarmService) hVar).a();
                            }
                        } else if (!iVar.f5894o.isEmpty()) {
                            iVar.d();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
        }
    }
}
