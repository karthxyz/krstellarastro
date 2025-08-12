package org.apache.http.message;

import V1.a;
import android.support.v4.media.session.b;
import java.io.Serializable;
import v1.n;

public final class h implements Cloneable, Serializable {

    /* renamed from: c  reason: collision with root package name */
    public final n f6523c;

    /* renamed from: d  reason: collision with root package name */
    public final int f6524d;

    /* renamed from: f  reason: collision with root package name */
    public final String f6525f;

    public h(n nVar, int i2, String str) {
        b.v(nVar, "Version");
        this.f6523c = nVar;
        b.u(i2, "Status code");
        this.f6524d = i2;
        this.f6525f = str;
    }

    public final Object clone() {
        return super.clone();
    }

    public final String toString() {
        a aVar = new a(64);
        n nVar = this.f6523c;
        int length = nVar.f6735c.length() + 9;
        String str = this.f6525f;
        if (str != null) {
            length += str.length();
        }
        aVar.c(length);
        e.a(aVar, nVar);
        aVar.a(' ');
        aVar.b(Integer.toString(this.f6524d));
        aVar.a(' ');
        if (str != null) {
            aVar.b(str);
        }
        return aVar.toString();
    }
}
