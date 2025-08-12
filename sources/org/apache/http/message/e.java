package org.apache.http.message;

import V1.a;
import android.support.v4.media.session.b;
import com.fasterxml.jackson.core.JsonPointer;
import v1.c;
import v1.n;
import v1.p;

public final class e {

    /* renamed from: a  reason: collision with root package name */
    public static final e f6516a = new Object();

    public static void a(a aVar, n nVar) {
        b.v(nVar, "Protocol version");
        String str = nVar.f6735c;
        aVar.c(str.length() + 4);
        aVar.b(str);
        aVar.a(JsonPointer.SEPARATOR);
        aVar.b(Integer.toString(nVar.f6736d));
        aVar.a('.');
        aVar.b(Integer.toString(nVar.f6737f));
    }

    public final a b(a aVar, c cVar) {
        b.v(cVar, "Header");
        if (cVar instanceof i) {
            ((i) cVar).getClass();
            return null;
        }
        if (aVar != null) {
            aVar.f6058d = 0;
        } else {
            aVar = new a(64);
        }
        String name = cVar.getName();
        String value = cVar.getValue();
        int length = name.length() + 2;
        if (value != null) {
            length += value.length();
        }
        aVar.c(length);
        aVar.b(name);
        aVar.b(": ");
        if (value == null) {
            return aVar;
        }
        aVar.c(value.length() + aVar.f6058d);
        for (int i2 = 0; i2 < value.length(); i2++) {
            char charAt = value.charAt(i2);
            if (charAt == 13 || charAt == 10 || charAt == 12 || charAt == 11) {
                charAt = ' ';
            }
            aVar.a(charAt);
        }
        return aVar;
    }

    public final a c(a aVar, p pVar) {
        b.v(pVar, "Request line");
        if (aVar != null) {
            aVar.f6058d = 0;
        } else {
            aVar = new a(64);
        }
        g gVar = (g) pVar;
        String str = gVar.f6521d;
        String str2 = gVar.f6522f;
        int length = str2.length();
        n nVar = gVar.f6520c;
        aVar.c(nVar.f6735c.length() + 4 + length + str.length() + 1 + 1);
        aVar.b(str);
        aVar.a(' ');
        aVar.b(str2);
        aVar.a(' ');
        a(aVar, nVar);
        return aVar;
    }
}
