package B0;

import C.j;
import C0.f;
import C0.m;
import D0.o;
import J.a;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.util.Log;
import c0.C0297a;
import com.guruvashishta.brahmaved.Welcome;
import java.lang.reflect.Method;
import m1.C0525e;
import m1.C0526f;
import m1.C0541v;
import m1.r;
import n1.d;
import r1.i;
import t0.x;
import v0.C0455a;
import y0.n;
import z.g;
import z.h;

public final class b implements Runnable {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f77c;

    /* renamed from: d  reason: collision with root package name */
    public Object f78d;

    /* renamed from: f  reason: collision with root package name */
    public final Object f79f;

    public /* synthetic */ b(int i2, Object obj, Object obj2) {
        this.f77c = i2;
        this.f79f = obj;
        this.f78d = obj2;
    }

    private final void a() {
        try {
            ((Runnable) this.f79f).run();
            synchronized (((o) this.f78d).f211d) {
                ((o) this.f78d).d();
            }
        } catch (Throwable th) {
            synchronized (((o) this.f78d).f211d) {
                ((o) this.f78d).d();
                throw th;
            }
        }
    }

    public final void run() {
        int i2 = 0;
        switch (this.f77c) {
            case 0:
                C0.o c3 = ((d) this.f79f).f81c.f5769u.c((String) this.f78d);
                if (c3 != null && c3.e()) {
                    synchronized (((d) this.f79f).f83f) {
                        ((d) this.f79f).f85j.put(f.p(c3), c3);
                        d dVar = (d) this.f79f;
                        ((d) this.f79f).f86o.put(f.p(c3), n.a(dVar.f87p, c3, (r) dVar.f82d.f138d, dVar));
                    }
                    return;
                }
                return;
            case 1:
                a();
                return;
            case 2:
                B.o oVar = (B.o) ((j) this.f78d).f101d;
                if (oVar != null) {
                    oVar.onFontRetrieved((Typeface) this.f79f);
                    return;
                }
                return;
            case 3:
                ((a) this.f78d).accept(this.f79f);
                return;
            case 4:
                Welcome welcome = (Welcome) this.f79f;
                try {
                    Context applicationContext = welcome.getApplicationContext();
                    m mVar = (m) this.f78d;
                    String m02 = mVar.m0("encoded");
                    String str = "com.guruvashishta.brahmaved.Locked";
                    if (m02 != null) {
                        if (!m02.isEmpty()) {
                            if (mVar.p(m02)) {
                                str = "com.guruvashishta.brahmaved.choice";
                            }
                        }
                    }
                    welcome.startActivity(new Intent(applicationContext, Class.forName(str)));
                    welcome.finish();
                    return;
                } catch (ClassNotFoundException e2) {
                    e2.printStackTrace();
                    return;
                }
            case 5:
                C0297a aVar = (C0297a) this.f79f;
                Object obj = this.f78d;
                if (aVar.f4107f.get()) {
                    aVar.f4109j.dispatchOnCancelled(aVar, obj);
                } else {
                    aVar.f4109j.dispatchOnLoadComplete(aVar, obj);
                }
                aVar.f4106d = 3;
                return;
            case 6:
                ((C0526f) ((C0525e) this.f79f)).z((r) this.f78d);
                return;
            case 7:
                ((C0526f) ((C0525e) this.f78d)).z((d) this.f79f);
                return;
            case 8:
                break;
            case 9:
                x e3 = x.e();
                String str2 = C0455a.f5831e;
                StringBuilder sb = new StringBuilder("Scheduling work ");
                C0.o oVar2 = (C0.o) this.f78d;
                sb.append(oVar2.f151a);
                e3.a(str2, sb.toString());
                ((C0455a) this.f79f).f5832a.b(oVar2);
                return;
            case 10:
                ((g) this.f78d).f5947c = this.f79f;
                return;
            case 11:
                ((Application) this.f78d).unregisterActivityLifecycleCallbacks((g) this.f79f);
                return;
            default:
                try {
                    Method method = h.f5955d;
                    Object obj2 = this.f79f;
                    Object obj3 = this.f78d;
                    if (method != null) {
                        method.invoke(obj3, new Object[]{obj2, Boolean.FALSE, "AppCompat recreation"});
                        return;
                    }
                    h.f5956e.invoke(obj3, new Object[]{obj2, Boolean.FALSE});
                    return;
                } catch (RuntimeException e4) {
                    if (e4.getClass() == RuntimeException.class && e4.getMessage() != null && e4.getMessage().startsWith("Unable to stop")) {
                        throw e4;
                    }
                    return;
                } catch (Throwable th) {
                    Log.e("ActivityRecreator", "Exception while invoking performStopActivity", th);
                    return;
                }
        }
        while (true) {
            try {
                ((Runnable) this.f78d).run();
            } catch (Throwable th2) {
                C0541v.j(W0.j.f1848c, th2);
            }
            i iVar = (i) this.f79f;
            Runnable q2 = iVar.q();
            if (q2 != null) {
                this.f78d = q2;
                i2++;
                if (i2 >= 16 && iVar.f6652f.p(iVar)) {
                    iVar.f6652f.n(iVar, this);
                    return;
                }
            } else {
                return;
            }
        }
    }

    public /* synthetic */ b(Object obj, int i2, Object obj2, boolean z2) {
        this.f77c = i2;
        this.f78d = obj;
        this.f79f = obj2;
    }
}
