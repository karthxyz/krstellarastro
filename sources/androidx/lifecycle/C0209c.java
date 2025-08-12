package androidx.lifecycle;

import java.lang.reflect.Method;

/* renamed from: androidx.lifecycle.c  reason: case insensitive filesystem */
public final class C0209c {

    /* renamed from: a  reason: collision with root package name */
    public final int f3458a;

    /* renamed from: b  reason: collision with root package name */
    public final Method f3459b;

    public C0209c(Method method, int i2) {
        this.f3458a = i2;
        this.f3459b = method;
        method.setAccessible(true);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0209c)) {
            return false;
        }
        C0209c cVar = (C0209c) obj;
        return this.f3458a == cVar.f3458a && this.f3459b.getName().equals(cVar.f3459b.getName());
    }

    public final int hashCode() {
        return this.f3459b.getName().hashCode() + (this.f3458a * 31);
    }
}
