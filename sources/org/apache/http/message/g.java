package org.apache.http.message;

import V1.a;
import android.support.v4.media.session.b;
import java.io.Serializable;
import v1.n;
import v1.p;

public final class g implements p, Cloneable, Serializable {

    /* renamed from: c  reason: collision with root package name */
    public final n f6520c;

    /* renamed from: d  reason: collision with root package name */
    public final String f6521d;

    /* renamed from: f  reason: collision with root package name */
    public final String f6522f;

    public g(String str, String str2, n nVar) {
        b.v(str, "Method");
        this.f6521d = str;
        b.v(str2, "URI");
        this.f6522f = str2;
        b.v(nVar, "Version");
        this.f6520c = nVar;
    }

    public final Object clone() {
        return super.clone();
    }

    public final String toString() {
        return e.f6516a.c((a) null, this).toString();
    }
}
