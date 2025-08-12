package C0;

import B0.b;
import C.j;
import D0.p;
import H.a;
import T1.c;
import T1.g;
import a.C0073a;
import android.database.Cursor;
import android.os.Handler;
import android.text.Spannable;
import android.text.SpannableString;
import android.view.MenuItem;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.o;
import androidx.core.view.C0144b0;
import androidx.core.view.C0164l0;
import androidx.core.view.M;
import androidx.emoji2.text.n;
import androidx.emoji2.text.u;
import androidx.emoji2.text.v;
import androidx.emoji2.text.x;
import androidx.work.impl.WorkDatabase;
import f.C0326o;
import f.D;
import g0.r;
import java.util.WeakHashMap;
import k.C0354a;
import k.C0355b;
import s.f;
import u0.C0432f;
import u0.C0437k;

public final class e implements c, n, C0354a {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f126c;

    /* renamed from: d  reason: collision with root package name */
    public Object f127d;

    /* renamed from: f  reason: collision with root package name */
    public Object f128f;

    public /* synthetic */ e() {
        this.f126c = 2;
    }

    public boolean a(C0355b bVar, MenuItem menuItem) {
        return ((C0354a) this.f127d).a(bVar, menuItem);
    }

    public boolean b(CharSequence charSequence, int i2, int i3, u uVar) {
        Spannable spannable;
        if ((uVar.f3135c & 4) > 0) {
            return true;
        }
        if (((x) this.f127d) == null) {
            if (charSequence instanceof Spannable) {
                spannable = (Spannable) charSequence;
            } else {
                spannable = new SpannableString(charSequence);
            }
            this.f127d = new x(spannable);
        }
        ((g) this.f128f).getClass();
        ((x) this.f127d).setSpan(new v(uVar), i2, i3, 33);
        return true;
    }

    public boolean c(C0355b bVar, o oVar) {
        ViewGroup viewGroup = ((D) this.f128f).f4701I;
        WeakHashMap weakHashMap = C0144b0.f2916a;
        M.c(viewGroup);
        return ((C0354a) this.f127d).c(bVar, oVar);
    }

    public void d(Object obj, String str) {
        ((c) this.f127d).d(obj, str);
    }

    public boolean e(C0355b bVar, o oVar) {
        return ((C0354a) this.f127d).e(bVar, oVar);
    }

    public void f(C0355b bVar) {
        ((C0354a) this.f127d).f(bVar);
        D d2 = (D) this.f128f;
        if (d2.f4698E != null) {
            d2.f4735t.getDecorView().removeCallbacks(d2.F);
        }
        if (d2.f4697D != null) {
            C0164l0 l0Var = d2.f4699G;
            if (l0Var != null) {
                l0Var.b();
            }
            C0164l0 a3 = C0144b0.a(d2.f4697D);
            a3.a(0.0f);
            d2.f4699G = a3;
            a3.d(new f.v(this, 2));
        }
        C0326o oVar = d2.f4737v;
        if (oVar != null) {
            oVar.onSupportActionModeFinished(d2.f4696C);
        }
        d2.f4696C = null;
        ViewGroup viewGroup = d2.f4701I;
        WeakHashMap weakHashMap = C0144b0.f2916a;
        M.c(viewGroup);
        d2.L();
    }

    public Long g(String str) {
        r b3 = r.b(1, "SELECT long_value FROM Preference where `key`=?");
        b3.c(1, str);
        WorkDatabase workDatabase = (WorkDatabase) this.f127d;
        workDatabase.b();
        Cursor v2 = C0073a.v(workDatabase, b3);
        try {
            Long l2 = null;
            if (v2.moveToFirst()) {
                if (!v2.isNull(0)) {
                    l2 = Long.valueOf(v2.getLong(0));
                }
            }
            return l2;
        } finally {
            v2.close();
            b3.release();
        }
    }

    public Object getResult() {
        return (x) this.f127d;
    }

    public void h(d dVar) {
        WorkDatabase workDatabase = (WorkDatabase) this.f127d;
        workDatabase.b();
        workDatabase.c();
        try {
            ((b) this.f128f).h(dVar);
            workDatabase.o();
        } finally {
            workDatabase.k();
        }
    }

    public void i(H.g gVar) {
        int i2 = gVar.f312b;
        Handler handler = (Handler) this.f128f;
        j jVar = (j) this.f127d;
        if (i2 == 0) {
            handler.post(new b(jVar, 2, gVar.f311a, false));
        } else {
            handler.post(new a(i2, 0, (Object) jVar));
        }
    }

    public void j(C0437k kVar, int i2) {
        f1.g.e(kVar, "workSpecId");
        ((i) this.f128f).d(new p((C0432f) this.f127d, kVar, false, i2));
    }

    public String toString() {
        switch (this.f126c) {
            case 3:
                return "[local: " + ((c) this.f127d) + "defaults: " + ((c) this.f128f) + "]";
            case 6:
                String str = "[ ";
                if (((s.g) this.f127d) != null) {
                    for (int i2 = 0; i2 < 9; i2++) {
                        StringBuilder b3 = f.b(str);
                        b3.append(((s.g) this.f127d).f5387p[i2]);
                        b3.append(" ");
                        str = b3.toString();
                    }
                }
                StringBuilder c3 = f.c(str, "] ");
                c3.append((s.g) this.f127d);
                return c3.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ e(int i2, Object obj, Object obj2) {
        this.f126c = i2;
        this.f127d = obj;
        this.f128f = obj2;
    }

    public e(c cVar, c cVar2) {
        this.f126c = 3;
        android.support.v4.media.session.b.v(cVar, "HTTP context");
        this.f127d = cVar;
        this.f128f = cVar2;
    }

    public e(WorkDatabase workDatabase) {
        this.f126c = 0;
        this.f127d = workDatabase;
        this.f128f = new b(workDatabase, 1);
    }

    public e(D d2, i iVar) {
        this.f126c = 5;
        this.f128f = d2;
        this.f127d = iVar;
    }

    public e(s.e eVar) {
        this.f126c = 6;
        this.f128f = eVar;
    }

    public e(C0432f fVar, i iVar) {
        this.f126c = 7;
        f1.g.e(fVar, "processor");
        f1.g.e(iVar, "workTaskExecutor");
        this.f127d = fVar;
        this.f128f = iVar;
    }
}
