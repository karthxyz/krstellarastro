package z0;

import A0.a;
import A0.h;
import C0.o;
import android.os.Build;
import f1.g;
import y0.C0481h;

public final class d extends C0491c {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f5987b;

    /* renamed from: c  reason: collision with root package name */
    public final int f5988c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public d(a aVar) {
        super(aVar);
        this.f5987b = 1;
        g.e(aVar, "tracker");
        this.f5988c = 5;
    }

    public final boolean c(o oVar) {
        switch (this.f5987b) {
            case 0:
                g.e(oVar, "workSpec");
                return oVar.f159j.f5465c;
            case 1:
                g.e(oVar, "workSpec");
                return oVar.f159j.f5467e;
            case 2:
                g.e(oVar, "workSpec");
                if (oVar.f159j.f5463a == 2) {
                    return true;
                }
                return false;
            case 3:
                g.e(oVar, "workSpec");
                int i2 = oVar.f159j.f5463a;
                if (i2 == 3 || (Build.VERSION.SDK_INT >= 30 && i2 == 6)) {
                    return true;
                }
                return false;
            default:
                g.e(oVar, "workSpec");
                return oVar.f159j.f5468f;
        }
    }

    public final int d() {
        switch (this.f5987b) {
            case 0:
                return this.f5988c;
            case 1:
                return this.f5988c;
            case 2:
                return this.f5988c;
            case 3:
                return this.f5988c;
            default:
                return this.f5988c;
        }
    }

    public final boolean e(Object obj) {
        switch (this.f5987b) {
            case 0:
                return !((Boolean) obj).booleanValue();
            case 1:
                return !((Boolean) obj).booleanValue();
            case 2:
                C0481h hVar = (C0481h) obj;
                g.e(hVar, "value");
                int i2 = Build.VERSION.SDK_INT;
                boolean z2 = hVar.f5929a;
                if (i2 >= 26) {
                    if (!z2 || !hVar.f5930b) {
                        return true;
                    }
                } else if (!z2) {
                    return true;
                }
                return false;
            case 3:
                C0481h hVar2 = (C0481h) obj;
                g.e(hVar2, "value");
                if (!hVar2.f5929a || hVar2.f5931c) {
                    return true;
                }
                return false;
            default:
                return !((Boolean) obj).booleanValue();
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public d(h hVar, int i2) {
        super(hVar);
        this.f5987b = i2;
        switch (i2) {
            case 2:
                g.e(hVar, "tracker");
                super(hVar);
                this.f5988c = 7;
                return;
            case 3:
                g.e(hVar, "tracker");
                super(hVar);
                this.f5988c = 7;
                return;
            case 4:
                g.e(hVar, "tracker");
                super(hVar);
                this.f5988c = 9;
                return;
            default:
                g.e(hVar, "tracker");
                this.f5988c = 6;
                return;
        }
    }
}
