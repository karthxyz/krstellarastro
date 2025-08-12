package androidx.fragment.app;

import A.a;
import p.C0384k;

public final class Q {

    /* renamed from: b  reason: collision with root package name */
    public static final C0384k f3175b = new C0384k();

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ X f3176a;

    public Q(X x2) {
        this.f3176a = x2;
    }

    public static Class a(ClassLoader classLoader, String str) {
        C0384k kVar = f3175b;
        C0384k kVar2 = (C0384k) kVar.get(classLoader);
        if (kVar2 == null) {
            kVar2 = new C0384k();
            kVar.put(classLoader, kVar2);
        }
        Class cls = (Class) kVar2.get(str);
        if (cls != null) {
            return cls;
        }
        Class<?> cls2 = Class.forName(str, false, classLoader);
        kVar2.put(str, cls2);
        return cls2;
    }

    public static Class b(ClassLoader classLoader, String str) {
        try {
            return a(classLoader, str);
        } catch (ClassNotFoundException e2) {
            throw new RuntimeException(a.s("Unable to instantiate fragment ", str, ": make sure class name exists"), e2);
        } catch (ClassCastException e3) {
            throw new RuntimeException(a.s("Unable to instantiate fragment ", str, ": make sure class is a valid subclass of Fragment"), e3);
        }
    }
}
