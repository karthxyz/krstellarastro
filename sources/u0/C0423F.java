package u0;

import C0.f;
import T0.i;
import android.os.Build;
import android.os.Trace;
import e1.l;
import f1.h;
import o0.C0373a;
import t0.k;
import t0.w;

/* renamed from: u0.F  reason: case insensitive filesystem */
public final class C0423F extends h implements l {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ w f5688d;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ boolean f5689f;
    public final /* synthetic */ String g;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ C0425H f5690i;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0423F(w wVar, boolean z2, String str, C0425H h2) {
        super(1);
        this.f5688d = wVar;
        this.f5689f = z2;
        this.g = str;
        this.f5690i = h2;
    }

    public final Object f(Object obj) {
        String str;
        Throwable th = (Throwable) obj;
        if (th instanceof v) {
            this.f5688d.f5501c.compareAndSet(-256, ((v) th).f5774c);
        }
        if (this.f5689f && (str = this.g) != null) {
            C0425H h2 = this.f5690i;
            k kVar = h2.f5699e.f5457m;
            int hashCode = h2.f5695a.hashCode();
            kVar.getClass();
            int i2 = Build.VERSION.SDK_INT;
            String D2 = f.D(str);
            if (i2 >= 29) {
                C0373a.b(D2, hashCode);
            } else {
                try {
                    if (f.f132d == null) {
                        f.f132d = Trace.class.getMethod("asyncTraceEnd", new Class[]{Long.TYPE, String.class, Integer.TYPE});
                    }
                    f.f132d.invoke((Object) null, new Object[]{Long.valueOf(f.f129a), D2, Integer.valueOf(hashCode)});
                } catch (Exception e2) {
                    f.q("asyncTraceEnd", e2);
                }
            }
        }
        return i.f1776a;
    }
}
