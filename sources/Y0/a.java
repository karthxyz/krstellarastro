package Y0;

import C0.m;
import K1.C0512d;
import W0.d;
import com.fasterxml.jackson.core.JsonPointer;
import f1.g;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

public abstract class a implements d, d, Serializable {

    /* renamed from: c  reason: collision with root package name */
    public final d f1869c;

    public a(d dVar) {
        this.f1869c = dVar;
    }

    public d d() {
        d dVar = this.f1869c;
        if (dVar instanceof d) {
            return (d) dVar;
        }
        return null;
    }

    public final void i(Object obj) {
        d dVar = this;
        while (true) {
            a aVar = (a) dVar;
            d dVar2 = aVar.f1869c;
            g.b(dVar2);
            try {
                obj = aVar.m(obj);
                if (obj == X0.a.f1858c) {
                    return;
                }
            } catch (Throwable th) {
                obj = C0512d.h(th);
            }
            aVar.n();
            if (dVar2 instanceof a) {
                dVar = dVar2;
            } else {
                dVar2.i(obj);
                return;
            }
        }
    }

    public d k(d dVar, Object obj) {
        g.e(dVar, "completion");
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    public StackTraceElement l() {
        int i2;
        String str;
        Object obj;
        Object obj2;
        Object obj3;
        Integer num;
        int i3;
        e eVar = (e) getClass().getAnnotation(e.class);
        String str2 = null;
        if (eVar == null) {
            return null;
        }
        int v2 = eVar.v();
        if (v2 <= 1) {
            int i4 = -1;
            try {
                Field declaredField = getClass().getDeclaredField("label");
                declaredField.setAccessible(true);
                Object obj4 = declaredField.get(this);
                if (obj4 instanceof Integer) {
                    num = (Integer) obj4;
                } else {
                    num = null;
                }
                if (num != null) {
                    i3 = num.intValue();
                } else {
                    i3 = 0;
                }
                i2 = i3 - 1;
            } catch (Exception unused) {
                i2 = -1;
            }
            if (i2 >= 0) {
                i4 = eVar.l()[i2];
            }
            m mVar = f.f1874b;
            m mVar2 = f.f1873a;
            if (mVar == null) {
                try {
                    m mVar3 = new m((Object) Class.class.getDeclaredMethod("getModule", (Class[]) null), 6, (Object) getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", (Class[]) null), (Object) getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", (Class[]) null));
                    f.f1874b = mVar3;
                    mVar = mVar3;
                } catch (Exception unused2) {
                    f.f1874b = mVar2;
                    mVar = mVar2;
                }
            }
            if (mVar != mVar2) {
                Method method = (Method) mVar.f145b;
                if (method != null) {
                    obj = method.invoke(getClass(), (Object[]) null);
                } else {
                    obj = null;
                }
                if (obj != null) {
                    Method method2 = (Method) mVar.f146c;
                    if (method2 != null) {
                        obj2 = method2.invoke(obj, (Object[]) null);
                    } else {
                        obj2 = null;
                    }
                    if (obj2 != null) {
                        Method method3 = (Method) mVar.f147d;
                        if (method3 != null) {
                            obj3 = method3.invoke(obj2, (Object[]) null);
                        } else {
                            obj3 = null;
                        }
                        if (obj3 instanceof String) {
                            str2 = (String) obj3;
                        }
                    }
                }
            }
            if (str2 == null) {
                str = eVar.c();
            } else {
                str = str2 + JsonPointer.SEPARATOR + eVar.c();
            }
            return new StackTraceElement(str, eVar.m(), eVar.f(), i4);
        }
        throw new IllegalStateException(("Debug metadata version mismatch. Expected: 1, got " + v2 + ". Please update the Kotlin standard library.").toString());
    }

    public abstract Object m(Object obj);

    public String toString() {
        StringBuilder sb = new StringBuilder("Continuation at ");
        Object l2 = l();
        if (l2 == null) {
            l2 = getClass().getName();
        }
        sb.append(l2);
        return sb.toString();
    }

    public void n() {
    }
}
