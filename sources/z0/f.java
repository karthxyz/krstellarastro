package z0;

import A0.h;
import C0.o;
import android.os.Build;
import f1.g;
import t0.x;
import y0.C0481h;

public final class f extends C0491c {

    /* renamed from: c  reason: collision with root package name */
    public static final String f5989c;

    /* renamed from: b  reason: collision with root package name */
    public final int f5990b = 7;

    static {
        String g = x.g("NetworkMeteredCtrlr");
        g.d(g, "tagWithPrefix(\"NetworkMeteredCtrlr\")");
        f5989c = g;
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public f(h hVar) {
        super(hVar);
        g.e(hVar, "tracker");
    }

    public final boolean c(o oVar) {
        g.e(oVar, "workSpec");
        if (oVar.f159j.f5463a == 5) {
            return true;
        }
        return false;
    }

    public final int d() {
        return this.f5990b;
    }

    public final boolean e(Object obj) {
        C0481h hVar = (C0481h) obj;
        g.e(hVar, "value");
        int i2 = Build.VERSION.SDK_INT;
        boolean z2 = hVar.f5929a;
        if (i2 < 26) {
            x.e().a(f5989c, "Metered network constraint is not supported before API 26, only checking for connected state.");
            if (z2) {
                return false;
            }
        } else if (z2 && hVar.f5931c) {
            return false;
        }
        return true;
    }
}
