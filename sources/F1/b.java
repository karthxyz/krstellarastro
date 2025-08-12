package f1;

import j1.a;
import java.io.Serializable;

public abstract class b implements a, Serializable {

    /* renamed from: c  reason: collision with root package name */
    public transient a f4899c;

    /* renamed from: d  reason: collision with root package name */
    public final Object f4900d;

    /* renamed from: f  reason: collision with root package name */
    public final Class f4901f;
    public final String g;

    /* renamed from: i  reason: collision with root package name */
    public final String f4902i;

    /* renamed from: j  reason: collision with root package name */
    public final boolean f4903j;

    public b(Object obj, Class cls, String str, String str2, boolean z2) {
        this.f4900d = obj;
        this.f4901f = cls;
        this.g = str;
        this.f4902i = str2;
        this.f4903j = z2;
    }

    public final c b() {
        Class cls = this.f4901f;
        if (cls == null) {
            return null;
        }
        if (!this.f4903j) {
            return l.a(cls);
        }
        l.f4915a.getClass();
        return new i(cls);
    }
}
