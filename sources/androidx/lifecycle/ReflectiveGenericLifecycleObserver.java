package androidx.lifecycle;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.List;

@Deprecated
class ReflectiveGenericLifecycleObserver implements r {

    /* renamed from: c  reason: collision with root package name */
    public final Object f3436c;

    /* renamed from: d  reason: collision with root package name */
    public final C0208b f3437d;

    public ReflectiveGenericLifecycleObserver(Object obj) {
        this.f3436c = obj;
        C0210d dVar = C0210d.f3460c;
        Class<?> cls = obj.getClass();
        C0208b bVar = (C0208b) dVar.f3461a.get(cls);
        this.f3437d = bVar == null ? dVar.a(cls, (Method[]) null) : bVar;
    }

    public final void a(C0225t tVar, C0219m mVar) {
        HashMap hashMap = this.f3437d.f3456a;
        Object obj = this.f3436c;
        C0208b.a((List) hashMap.get(mVar), tVar, mVar, obj);
        C0208b.a((List) hashMap.get(C0219m.ON_ANY), tVar, mVar, obj);
    }
}
