package androidx.lifecycle;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* renamed from: androidx.lifecycle.d  reason: case insensitive filesystem */
public final class C0210d {

    /* renamed from: c  reason: collision with root package name */
    public static final C0210d f3460c = new C0210d();

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f3461a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    public final HashMap f3462b = new HashMap();

    public static void b(HashMap hashMap, C0209c cVar, C0219m mVar, Class cls) {
        C0219m mVar2 = (C0219m) hashMap.get(cVar);
        if (mVar2 != null && mVar != mVar2) {
            Method method = cVar.f3459b;
            throw new IllegalArgumentException("Method " + method.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + mVar2 + ", new value " + mVar);
        } else if (mVar2 == null) {
            hashMap.put(cVar, mVar);
        }
    }

    public final C0208b a(Class cls, Method[] methodArr) {
        int i2;
        Class superclass = cls.getSuperclass();
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = this.f3461a;
        if (superclass != null) {
            C0208b bVar = (C0208b) hashMap2.get(superclass);
            if (bVar == null) {
                bVar = a(superclass, (Method[]) null);
            }
            hashMap.putAll(bVar.f3457b);
        }
        for (Class cls2 : cls.getInterfaces()) {
            C0208b bVar2 = (C0208b) hashMap2.get(cls2);
            if (bVar2 == null) {
                bVar2 = a(cls2, (Method[]) null);
            }
            for (Map.Entry entry : bVar2.f3457b.entrySet()) {
                b(hashMap, (C0209c) entry.getKey(), (C0219m) entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            try {
                methodArr = cls.getDeclaredMethods();
            } catch (NoClassDefFoundError e2) {
                throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e2);
            }
        }
        boolean z2 = false;
        for (Method method : methodArr) {
            D d2 = (D) method.getAnnotation(D.class);
            if (d2 != null) {
                Class[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i2 = 0;
                } else if (C0225t.class.isAssignableFrom(parameterTypes[0])) {
                    i2 = 1;
                } else {
                    throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
                }
                C0219m value = d2.value();
                if (parameterTypes.length > 1) {
                    if (!C0219m.class.isAssignableFrom(parameterTypes[1])) {
                        throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
                    } else if (value == C0219m.ON_ANY) {
                        i2 = 2;
                    } else {
                        throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
                    }
                }
                if (parameterTypes.length <= 2) {
                    b(hashMap, new C0209c(method, i2), value, cls);
                    z2 = true;
                } else {
                    throw new IllegalArgumentException("cannot have more than 2 params");
                }
            }
        }
        C0208b bVar3 = new C0208b(hashMap);
        hashMap2.put(cls, bVar3);
        this.f3462b.put(cls, Boolean.valueOf(z2));
        return bVar3;
    }
}
