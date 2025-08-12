package g0;

import android.content.Context;
import androidx.work.impl.WorkDatabase;
import f1.g;
import h0.C0339a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.concurrent.Executor;
import k0.b;

public final class p {

    /* renamed from: a  reason: collision with root package name */
    public final Context f4973a;

    /* renamed from: b  reason: collision with root package name */
    public final Class f4974b = WorkDatabase.class;

    /* renamed from: c  reason: collision with root package name */
    public final String f4975c;

    /* renamed from: d  reason: collision with root package name */
    public final ArrayList f4976d;

    /* renamed from: e  reason: collision with root package name */
    public final ArrayList f4977e;

    /* renamed from: f  reason: collision with root package name */
    public final ArrayList f4978f;
    public Executor g;

    /* renamed from: h  reason: collision with root package name */
    public Executor f4979h;

    /* renamed from: i  reason: collision with root package name */
    public b f4980i;

    /* renamed from: j  reason: collision with root package name */
    public boolean f4981j;

    /* renamed from: k  reason: collision with root package name */
    public final int f4982k;

    /* renamed from: l  reason: collision with root package name */
    public boolean f4983l;

    /* renamed from: m  reason: collision with root package name */
    public boolean f4984m;
    public final long n;

    /* renamed from: o  reason: collision with root package name */
    public final q f4985o;

    /* renamed from: p  reason: collision with root package name */
    public final LinkedHashSet f4986p;

    /* renamed from: q  reason: collision with root package name */
    public HashSet f4987q;

    public p(Context context, String str) {
        this.f4973a = context;
        this.f4975c = str;
        this.f4976d = new ArrayList();
        this.f4977e = new ArrayList();
        this.f4978f = new ArrayList();
        this.f4982k = 1;
        this.f4983l = true;
        this.n = -1;
        this.f4985o = new q(0);
        this.f4986p = new LinkedHashSet();
    }

    public final void a(C0339a... aVarArr) {
        if (this.f4987q == null) {
            this.f4987q = new HashSet();
        }
        for (C0339a aVar : aVarArr) {
            HashSet hashSet = this.f4987q;
            g.b(hashSet);
            hashSet.add(Integer.valueOf(aVar.f5074a));
            HashSet hashSet2 = this.f4987q;
            g.b(hashSet2);
            hashSet2.add(Integer.valueOf(aVar.f5075b));
        }
        this.f4985o.e((C0339a[]) Arrays.copyOf(aVarArr, aVarArr.length));
    }
}
