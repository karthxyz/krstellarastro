package u0;

import C0.j;
import java.util.Iterator;

/* renamed from: u0.e  reason: case insensitive filesystem */
public final /* synthetic */ class C0431e implements Runnable {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ C0432f f5722c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ j f5723d;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ boolean f5724f = false;

    public /* synthetic */ C0431e(C0432f fVar, j jVar) {
        this.f5722c = fVar;
        this.f5723d = jVar;
    }

    public final void run() {
        C0432f fVar = this.f5722c;
        j jVar = this.f5723d;
        boolean z2 = this.f5724f;
        synchronized (fVar.f5735k) {
            try {
                Iterator it = fVar.f5734j.iterator();
                while (it.hasNext()) {
                    ((C0428b) it.next()).e(jVar, z2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
