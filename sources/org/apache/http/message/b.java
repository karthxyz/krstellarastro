package org.apache.http.message;

import V1.a;
import java.io.Serializable;
import v1.c;

public final class b implements c, Cloneable, Serializable {

    /* renamed from: c  reason: collision with root package name */
    public final String f6509c;

    /* renamed from: d  reason: collision with root package name */
    public final String f6510d;

    public b(String str, String str2) {
        android.support.v4.media.session.b.v(str, "Name");
        this.f6509c = str;
        this.f6510d = str2;
    }

    public final Object clone() {
        return super.clone();
    }

    public final String getName() {
        return this.f6509c;
    }

    public final String getValue() {
        return this.f6510d;
    }

    public final String toString() {
        return e.f6516a.b((a) null, this).toString();
    }
}
