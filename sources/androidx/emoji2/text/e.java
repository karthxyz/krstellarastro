package androidx.emoji2.text;

import C0.i;
import C0.m;
import T1.g;
import a.C0073a;
import android.os.Build;
import android.support.v4.media.session.b;
import java.util.Set;

public final class e extends C0073a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ f f3092a;

    public e(f fVar) {
        this.f3092a = fVar;
    }

    public final void t(Throwable th) {
        this.f3092a.f3093a.d(th);
    }

    public final void u(i iVar) {
        Set<int[]> set;
        f fVar = this.f3092a;
        fVar.f3095c = iVar;
        i iVar2 = fVar.f3095c;
        j jVar = fVar.f3093a;
        g gVar = jVar.g;
        d dVar = jVar.f3105i;
        if (Build.VERSION.SDK_INT >= 34) {
            set = m.a();
        } else {
            set = b.p();
        }
        fVar.f3094b = new m(iVar2, gVar, dVar, (Set) set);
        fVar.f3093a.e();
    }
}
