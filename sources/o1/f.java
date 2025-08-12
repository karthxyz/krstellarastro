package O1;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import v1.k;
import z1.c;

public final class f implements InvocationHandler {

    /* renamed from: b  reason: collision with root package name */
    public static final Constructor f6044b;

    /* renamed from: a  reason: collision with root package name */
    public final k f6045a;

    static {
        try {
            f6044b = Proxy.getProxyClass(f.class.getClassLoader(), new Class[]{c.class}).getConstructor(new Class[]{InvocationHandler.class});
        } catch (NoSuchMethodException e2) {
            throw new IllegalStateException(e2);
        }
    }

    public f(k kVar) {
        this.f6045a = kVar;
    }

    public final Object invoke(Object obj, Method method, Object[] objArr) {
        boolean equals = method.getName().equals("close");
        k kVar = this.f6045a;
        if (equals) {
            C0.f.m(kVar.getEntity());
            return null;
        }
        try {
            return method.invoke(kVar, objArr);
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause != null) {
                throw cause;
            }
            throw e2;
        }
    }
}
