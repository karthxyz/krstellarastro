package androidx.lifecycle;

import a0.C0076c;
import f1.g;

public class V implements X {

    /* renamed from: c  reason: collision with root package name */
    public static final V f3451c = new Object();

    /* renamed from: d  reason: collision with root package name */
    public static final V f3452d = new Object();

    /* renamed from: f  reason: collision with root package name */
    public static V f3453f;

    public U a(Class cls) {
        try {
            Object newInstance = cls.getDeclaredConstructor((Class[]) null).newInstance((Object[]) null);
            g.d(newInstance, "{\n                modelC…wInstance()\n            }");
            return (U) newInstance;
        } catch (NoSuchMethodException e2) {
            throw new RuntimeException("Cannot create an instance of " + cls, e2);
        } catch (InstantiationException e3) {
            throw new RuntimeException("Cannot create an instance of " + cls, e3);
        } catch (IllegalAccessException e4) {
            throw new RuntimeException("Cannot create an instance of " + cls, e4);
        }
    }

    public U n(Class cls, C0076c cVar) {
        return a(cls);
    }
}
