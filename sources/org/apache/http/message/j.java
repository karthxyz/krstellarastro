package org.apache.http.message;

import java.io.Serializable;
import java.util.ArrayList;
import v1.c;

public final class j implements Cloneable, Serializable {

    /* renamed from: d  reason: collision with root package name */
    public static final c[] f6526d = new c[0];

    /* renamed from: c  reason: collision with root package name */
    public final ArrayList f6527c = new ArrayList(16);

    public final void b(c cVar) {
        if (cVar != null) {
            int i2 = 0;
            while (true) {
                ArrayList arrayList = this.f6527c;
                if (i2 >= arrayList.size()) {
                    arrayList.add(cVar);
                    return;
                } else if (((c) arrayList.get(i2)).getName().equalsIgnoreCase(cVar.getName())) {
                    arrayList.set(i2, cVar);
                    return;
                } else {
                    i2++;
                }
            }
        }
    }

    public final Object clone() {
        return super.clone();
    }

    public final String toString() {
        return this.f6527c.toString();
    }
}
