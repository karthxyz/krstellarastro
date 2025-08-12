package androidx.lifecycle;

import T0.i;
import android.content.Context;
import e1.a;
import f1.h;
import g0.t;
import java.io.File;
import l0.d;
import l0.g;
import y0.C0476c;

public final class O extends h implements a {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f3429d;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ Object f3430f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ O(Object obj, int i2) {
        super(0);
        this.f3429d = i2;
        this.f3430f = obj;
    }

    public final Object a() {
        g gVar;
        switch (this.f3429d) {
            case 0:
                return N.f((Z) this.f3430f);
            case 1:
                return ((t) this.f3430f).d();
            case 2:
                l0.h hVar = (l0.h) this.f3430f;
                if (hVar.f5216d == null || !hVar.g) {
                    gVar = new g(hVar.f5215c, hVar.f5216d, new d(), hVar.f5217f, hVar.f5218i);
                } else {
                    Context context = hVar.f5215c;
                    f1.g.e(context, "context");
                    File noBackupFilesDir = context.getNoBackupFilesDir();
                    f1.g.d(noBackupFilesDir, "context.noBackupFilesDir");
                    gVar = new g(hVar.f5215c, new File(noBackupFilesDir, hVar.f5216d).getAbsolutePath(), new d(), hVar.f5217f, hVar.f5218i);
                }
                gVar.setWriteAheadLoggingEnabled(hVar.f5220o);
                return gVar;
            case 3:
                ((a) this.f3430f).a();
                return i.f1776a;
            default:
                return new C0476c[((p1.g[]) this.f3430f).length];
        }
    }
}
