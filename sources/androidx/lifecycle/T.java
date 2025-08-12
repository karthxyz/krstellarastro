package androidx.lifecycle;

import U0.c;
import U0.g;
import U0.n;
import android.app.Application;
import android.support.v4.media.session.b;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public abstract class T {

    /* renamed from: a  reason: collision with root package name */
    public static final List f3446a;

    /* renamed from: b  reason: collision with root package name */
    public static final List f3447b;

    static {
        Class<L> cls = L.class;
        f3446a = g.I(Application.class, cls);
        f3447b = b.s(cls);
    }

    public static final Constructor a(Class cls, List list) {
        List list2;
        f1.g.e(list, "signature");
        Constructor[] constructors = cls.getConstructors();
        f1.g.d(constructors, "modelClass.constructors");
        int length = constructors.length;
        int i2 = 0;
        while (i2 < length) {
            Constructor constructor = constructors[i2];
            Class[] parameterTypes = constructor.getParameterTypes();
            f1.g.d(parameterTypes, "constructor.parameterTypes");
            int length2 = parameterTypes.length;
            if (length2 == 0) {
                list2 = n.f1787c;
            } else if (length2 != 1) {
                list2 = new ArrayList(new c(parameterTypes, false));
            } else {
                list2 = b.s(parameterTypes[0]);
            }
            if (f1.g.a(list, list2)) {
                return constructor;
            }
            if (list.size() != list2.size() || !list2.containsAll(list)) {
                i2++;
            } else {
                throw new UnsupportedOperationException("Class " + cls.getSimpleName() + " must have parameters in the proper order: " + list);
            }
        }
        return null;
    }

    public static final U b(Class cls, Constructor constructor, Object... objArr) {
        try {
            return (U) constructor.newInstance(Arrays.copyOf(objArr, objArr.length));
        } catch (IllegalAccessException e2) {
            throw new RuntimeException("Failed to access " + cls, e2);
        } catch (InstantiationException e3) {
            throw new RuntimeException("A " + cls + " cannot be instantiated.", e3);
        } catch (InvocationTargetException e4) {
            throw new RuntimeException("An exception happened in constructor of " + cls, e4.getCause());
        }
    }
}
