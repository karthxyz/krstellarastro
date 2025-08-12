package t0;

import C0.f;
import android.os.Trace;
import androidx.lifecycle.B;
import e1.a;
import f1.g;
import r.i;

/* renamed from: t0.E  reason: case insensitive filesystem */
public final /* synthetic */ class C0400E implements Runnable {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ k f5430c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ String f5431d;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ a f5432f;
    public final /* synthetic */ B g;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ i f5433i;

    public /* synthetic */ C0400E(k kVar, String str, a aVar, B b3, i iVar) {
        this.f5430c = kVar;
        this.f5431d = str;
        this.f5432f = aVar;
        this.g = b3;
        this.f5433i = iVar;
    }

    public final void run() {
        String str = this.f5431d;
        a aVar = this.f5432f;
        B b3 = this.g;
        i iVar = this.f5433i;
        this.f5430c.getClass();
        boolean t2 = f.t();
        if (t2) {
            try {
                g.e(str, "label");
                Trace.beginSection(f.D(str));
            } catch (Throwable th) {
                if (t2) {
                    Trace.endSection();
                }
                throw th;
            }
        }
        aVar.a();
        C0397B b4 = C0398C.f5423b;
        b3.j(b4);
        iVar.a(b4);
        if (t2) {
            Trace.endSection();
        }
    }
}
