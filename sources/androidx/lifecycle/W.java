package androidx.lifecycle;

import a0.C0076c;
import android.app.Application;
import f1.g;
import java.lang.reflect.InvocationTargetException;

public final class W extends V {

    /* renamed from: i  reason: collision with root package name */
    public static W f3454i;
    public final Application g;

    public W(Application application) {
        this.g = application;
    }

    public final U a(Class cls) {
        Application application = this.g;
        if (application != null) {
            return b(cls, application);
        }
        throw new UnsupportedOperationException("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
    }

    public final U b(Class cls, Application application) {
        if (!C0207a.class.isAssignableFrom(cls)) {
            return super.a(cls);
        }
        try {
            U u2 = (U) cls.getConstructor(new Class[]{Application.class}).newInstance(new Object[]{application});
            g.d(u2, "{\n                try {\n…          }\n            }");
            return u2;
        } catch (NoSuchMethodException e2) {
            throw new RuntimeException("Cannot create an instance of " + cls, e2);
        } catch (IllegalAccessException e3) {
            throw new RuntimeException("Cannot create an instance of " + cls, e3);
        } catch (InstantiationException e4) {
            throw new RuntimeException("Cannot create an instance of " + cls, e4);
        } catch (InvocationTargetException e5) {
            throw new RuntimeException("Cannot create an instance of " + cls, e5);
        }
    }

    public final U n(Class cls, C0076c cVar) {
        if (this.g != null) {
            return a(cls);
        }
        Application application = (Application) cVar.f1878a.get(V.f3451c);
        if (application != null) {
            return b(cls, application);
        }
        if (!C0207a.class.isAssignableFrom(cls)) {
            return super.a(cls);
        }
        throw new IllegalArgumentException("CreationExtras must have an application by `APPLICATION_KEY`");
    }
}
