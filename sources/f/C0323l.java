package f;

import android.os.Bundle;
import f1.g;
import j0.C0350c;
import j0.C0351d;
import java.util.ArrayList;
import java.util.LinkedHashSet;

/* renamed from: f.l  reason: case insensitive filesystem */
public final class C0323l implements C0350c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4875a = 0;

    /* renamed from: b  reason: collision with root package name */
    public final Object f4876b;

    public C0323l(C0325n nVar) {
        this.f4876b = nVar;
    }

    public final Bundle a() {
        switch (this.f4875a) {
            case 0:
                Bundle bundle = new Bundle();
                ((C0325n) this.f4876b).d().getClass();
                return bundle;
            default:
                Bundle bundle2 = new Bundle();
                bundle2.putStringArrayList("classes_to_restore", new ArrayList((LinkedHashSet) this.f4876b));
                return bundle2;
        }
    }

    public C0323l(C0351d dVar) {
        g.e(dVar, "registry");
        this.f4876b = new LinkedHashSet();
        dVar.d("androidx.savedstate.Restarter", this);
    }
}
