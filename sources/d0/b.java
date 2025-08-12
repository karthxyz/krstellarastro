package D0;

import C0.e;
import C0.f;
import C0.j;
import C0.q;
import C0.s;
import K1.C0512d;
import a.C0073a;
import android.content.Context;
import android.database.Cursor;
import androidx.emoji2.text.k;
import androidx.emoji2.text.p;
import androidx.work.impl.WorkDatabase;
import com.google.common.util.concurrent.ListenableFuture;
import g0.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import t0.x;
import u0.C0425H;
import u0.C0428b;
import u0.C0432f;
import u0.C0437k;
import u0.u;

public final /* synthetic */ class b implements Runnable {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f191c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Object f192d;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ Object f193f;
    public final /* synthetic */ Object g;

    public /* synthetic */ b(Object obj, int i2, Object obj2, Object obj3) {
        this.f191c = i2;
        this.f192d = obj;
        this.f193f = obj2;
        this.g = obj3;
    }

    private final void a() {
        boolean z2;
        C0432f fVar = (C0432f) this.f192d;
        ListenableFuture listenableFuture = (ListenableFuture) this.f193f;
        C0425H h2 = (C0425H) this.g;
        fVar.getClass();
        try {
            z2 = ((Boolean) listenableFuture.get()).booleanValue();
        } catch (InterruptedException | ExecutionException unused) {
            z2 = true;
        }
        synchronized (fVar.f5735k) {
            try {
                j p2 = f.p(h2.f5695a);
                String str = p2.f140a;
                if (fVar.d(str) == h2) {
                    fVar.b(str);
                }
                x e2 = x.e();
                String str2 = C0432f.f5725l;
                e2.a(str2, C0432f.class.getSimpleName() + " " + str + " executed; reschedule = " + z2);
                Iterator it = fVar.f5734j.iterator();
                while (it.hasNext()) {
                    ((C0428b) it.next()).e(p2, z2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: finally extract failed */
    public final void run() {
        switch (this.f191c) {
            case 0:
                q t2 = ((WorkDatabase) this.f192d).t();
                t2.getClass();
                r b3 = r.b(1, "SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM workname WHERE name=?)");
                b3.c(1, (String) this.f193f);
                WorkDatabase workDatabase = t2.f175a;
                workDatabase.b();
                Cursor v2 = C0073a.v(workDatabase, b3);
                try {
                    ArrayList arrayList = new ArrayList(v2.getCount());
                    while (v2.moveToNext()) {
                        arrayList.add(v2.getString(0));
                    }
                    v2.close();
                    b3.release();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        l.a((u) this.g, (String) it.next());
                    }
                    return;
                } catch (Throwable th) {
                    v2.close();
                    b3.release();
                    throw th;
                }
            case 1:
                C.j jVar = (C.j) this.f192d;
                C0073a aVar = (C0073a) this.f193f;
                ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) this.g;
                jVar.getClass();
                try {
                    androidx.emoji2.text.q g2 = C0512d.g((Context) jVar.f101d);
                    if (g2 != null) {
                        p pVar = (p) g2.f3123a;
                        synchronized (pVar.g) {
                            pVar.f3119j = threadPoolExecutor;
                        }
                        g2.f3123a.g(new k(aVar, threadPoolExecutor));
                        return;
                    }
                    throw new RuntimeException("EmojiCompat font provider not available on this device.");
                } catch (Throwable th2) {
                    aVar.t(th2);
                    threadPoolExecutor.shutdown();
                    return;
                }
            case 2:
                a();
                return;
            default:
                ((C0432f) ((e) this.f192d).f127d).h((C0437k) this.f193f, (s) this.g);
                return;
        }
    }
}
