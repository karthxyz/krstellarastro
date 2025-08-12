package org.apache.http.message;

import M1.a;
import android.support.v4.media.session.b;
import java.util.Locale;
import v1.e;
import v1.k;
import v1.m;
import v1.n;
import v1.o;

public final class d extends a implements k {

    /* renamed from: c  reason: collision with root package name */
    public h f6511c = null;

    /* renamed from: d  reason: collision with root package name */
    public final n f6512d;

    /* renamed from: f  reason: collision with root package name */
    public final int f6513f;
    public final String g;

    /* renamed from: i  reason: collision with root package name */
    public final o f6514i;

    /* renamed from: j  reason: collision with root package name */
    public final Locale f6515j;

    public d(m mVar, int i2) {
        b.u(i2, "Status code");
        this.f6512d = mVar;
        this.f6513f = i2;
        this.g = null;
        this.f6514i = null;
        this.f6515j = null;
    }

    public final h b() {
        boolean z2;
        if (this.f6511c == null) {
            n nVar = this.f6512d;
            if (nVar == null) {
                nVar = m.g;
            }
            int i2 = this.f6513f;
            String str = this.g;
            if (str == null) {
                String str2 = null;
                if (this.f6514i != null) {
                    if (this.f6515j == null) {
                        Locale.getDefault();
                    }
                    if (i2 < 100 || i2 >= 600) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    b.d("Unknown category for status code " + i2, z2);
                    int i3 = i2 / 100;
                    int i4 = i2 - (i3 * 100);
                    String[] strArr = a.f6037a[i3];
                    if (strArr.length > i4) {
                        str2 = strArr[i4];
                    }
                }
                str = str2;
            }
            this.f6511c = new h(nVar, i2, str);
        }
        return this.f6511c;
    }

    public final e getEntity() {
        return null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(b());
        sb.append(' ');
        sb.append(this.headergroup);
        return sb.toString();
    }
}
