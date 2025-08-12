package z0;

import A0.h;
import C0.o;
import android.os.Build;
import t0.x;
import y0.C0481h;

public final class g extends C0491c {

    /* renamed from: c  reason: collision with root package name */
    public static final String f5991c;

    /* renamed from: b  reason: collision with root package name */
    public final int f5992b = 7;

    static {
        String g = x.g("NetworkNotRoamingCtrlr");
        f1.g.d(g, "tagWithPrefix(\"NetworkNotRoamingCtrlr\")");
        f5991c = g;
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public g(h hVar) {
        super(hVar);
        f1.g.e(hVar, "tracker");
    }

    public final boolean c(o oVar) {
        f1.g.e(oVar, "workSpec");
        if (oVar.f159j.f5463a == 4) {
            return true;
        }
        return false;
    }

    public final int d() {
        return this.f5992b;
    }

    public final boolean e(Object obj) {
        C0481h hVar = (C0481h) obj;
        f1.g.e(hVar, "value");
        int i2 = Build.VERSION.SDK_INT;
        boolean z2 = hVar.f5929a;
        if (i2 < 24) {
            x.e().a(f5991c, "Not-roaming network constraint is not supported before API 24, only checking for connected state.");
            if (z2) {
                return false;
            }
        } else if (z2 && hVar.f5932d) {
            return false;
        }
        return true;
    }
}
