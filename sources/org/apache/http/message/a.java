package org.apache.http.message;

import S1.c;
import android.support.v4.media.session.b;
import java.util.ArrayList;
import java.util.Collections;
import v1.d;
import v1.h;

public abstract class a implements h {
    protected j headergroup = new j();
    @Deprecated
    protected c params = null;

    public void addHeader(String str, String str2) {
        b.v(str, "Header name");
        j jVar = this.headergroup;
        jVar.f6527c.add(new b(str, str2));
    }

    public boolean containsHeader(String str) {
        j jVar = this.headergroup;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = jVar.f6527c;
            if (i2 >= arrayList.size()) {
                return false;
            }
            if (((v1.c) arrayList.get(i2)).getName().equalsIgnoreCase(str)) {
                return true;
            }
            i2++;
        }
    }

    public v1.c[] getAllHeaders() {
        ArrayList arrayList = this.headergroup.f6527c;
        return (v1.c[]) arrayList.toArray(new v1.c[arrayList.size()]);
    }

    public v1.c getFirstHeader(String str) {
        j jVar = this.headergroup;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = jVar.f6527c;
            if (i2 >= arrayList.size()) {
                return null;
            }
            v1.c cVar = (v1.c) arrayList.get(i2);
            if (cVar.getName().equalsIgnoreCase(str)) {
                return cVar;
            }
            i2++;
        }
    }

    public v1.c[] getHeaders(String str) {
        j jVar = this.headergroup;
        ArrayList arrayList = null;
        int i2 = 0;
        while (true) {
            ArrayList arrayList2 = jVar.f6527c;
            if (i2 >= arrayList2.size()) {
                break;
            }
            v1.c cVar = (v1.c) arrayList2.get(i2);
            if (cVar.getName().equalsIgnoreCase(str)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(cVar);
            }
            i2++;
        }
        if (arrayList != null) {
            return (v1.c[]) arrayList.toArray(new v1.c[arrayList.size()]);
        }
        return j.f6526d;
    }

    public v1.c getLastHeader(String str) {
        ArrayList arrayList = this.headergroup.f6527c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            v1.c cVar = (v1.c) arrayList.get(size);
            if (cVar.getName().equalsIgnoreCase(str)) {
                return cVar;
            }
        }
        return null;
    }

    @Deprecated
    public c getParams() {
        if (this.params == null) {
            this.params = new S1.b();
        }
        return this.params;
    }

    public d headerIterator() {
        return new f(this.headergroup.f6527c, (String) null);
    }

    public void removeHeader(v1.c cVar) {
        j jVar = this.headergroup;
        if (cVar == null) {
            jVar.getClass();
        } else {
            jVar.f6527c.remove(cVar);
        }
    }

    public void removeHeaders(String str) {
        if (str != null) {
            f fVar = new f(this.headergroup.f6527c, (String) null);
            while (fVar.hasNext()) {
                if (str.equalsIgnoreCase(fVar.b().getName())) {
                    fVar.remove();
                }
            }
        }
    }

    public void setHeader(String str, String str2) {
        b.v(str, "Header name");
        this.headergroup.b(new b(str, str2));
    }

    public void setHeaders(v1.c[] cVarArr) {
        ArrayList arrayList = this.headergroup.f6527c;
        arrayList.clear();
        if (cVarArr != null) {
            Collections.addAll(arrayList, cVarArr);
        }
    }

    @Deprecated
    public void setParams(c cVar) {
        b.v(cVar, "HTTP parameters");
        this.params = cVar;
    }

    public void setHeader(v1.c cVar) {
        this.headergroup.b(cVar);
    }

    public void addHeader(v1.c cVar) {
        j jVar = this.headergroup;
        if (cVar == null) {
            jVar.getClass();
        } else {
            jVar.f6527c.add(cVar);
        }
    }

    public d headerIterator(String str) {
        return new f(this.headergroup.f6527c, str);
    }
}
