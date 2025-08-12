package g0;

import android.content.Context;
import com.google.common.math.a;
import f1.g;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import k0.b;

public final class e {

    /* renamed from: a  reason: collision with root package name */
    public final Context f4936a;

    /* renamed from: b  reason: collision with root package name */
    public final String f4937b;

    /* renamed from: c  reason: collision with root package name */
    public final b f4938c;

    /* renamed from: d  reason: collision with root package name */
    public final q f4939d;

    /* renamed from: e  reason: collision with root package name */
    public final List f4940e;

    /* renamed from: f  reason: collision with root package name */
    public final boolean f4941f;
    public final int g;

    /* renamed from: h  reason: collision with root package name */
    public final Executor f4942h;

    /* renamed from: i  reason: collision with root package name */
    public final Executor f4943i;

    /* renamed from: j  reason: collision with root package name */
    public final boolean f4944j;

    /* renamed from: k  reason: collision with root package name */
    public final boolean f4945k;

    /* renamed from: l  reason: collision with root package name */
    public final Set f4946l;

    /* renamed from: m  reason: collision with root package name */
    public final List f4947m;
    public final List n;

    public e(Context context, String str, b bVar, q qVar, ArrayList arrayList, boolean z2, int i2, Executor executor, Executor executor2, boolean z3, boolean z4, LinkedHashSet linkedHashSet, ArrayList arrayList2, ArrayList arrayList3) {
        g.e(context, "context");
        g.e(qVar, "migrationContainer");
        a.l(i2, "journalMode");
        g.e(arrayList2, "typeConverters");
        g.e(arrayList3, "autoMigrationSpecs");
        this.f4936a = context;
        this.f4937b = str;
        this.f4938c = bVar;
        this.f4939d = qVar;
        this.f4940e = arrayList;
        this.f4941f = z2;
        this.g = i2;
        this.f4942h = executor;
        this.f4943i = executor2;
        this.f4944j = z3;
        this.f4945k = z4;
        this.f4946l = linkedHashSet;
        this.f4947m = arrayList2;
        this.n = arrayList3;
    }

    public final boolean a(int i2, int i3) {
        if ((i2 > i3 && this.f4945k) || !this.f4944j) {
            return false;
        }
        Set set = this.f4946l;
        if (set == null || !set.contains(Integer.valueOf(i2))) {
            return true;
        }
        return false;
    }
}
