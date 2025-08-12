package c2;

import java.io.PrintStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class i extends Exception {

    /* renamed from: c  reason: collision with root package name */
    public Object f6333c;

    public i() {
        super("Multiple exceptions");
    }

    public final void a(Throwable th) {
        if (th instanceof i) {
            i iVar = (i) th;
            for (int i2 = 0; i2 < h.s(iVar.f6333c); i2++) {
                this.f6333c = h.b(this.f6333c, h.r(iVar.f6333c, i2));
            }
            return;
        }
        this.f6333c = h.b(this.f6333c, th);
    }

    public final void b() {
        int s2 = h.s(this.f6333c);
        if (s2 != 0) {
            if (s2 == 1) {
                Throwable th = (Throwable) h.r(this.f6333c, 0);
                if (th instanceof Error) {
                    throw ((Error) th);
                } else if (th instanceof Exception) {
                    throw ((Exception) th);
                }
            }
            throw this;
        }
    }

    public final void printStackTrace() {
        super.printStackTrace();
        for (int i2 = 0; i2 < h.s(this.f6333c); i2++) {
            ((Throwable) h.r(this.f6333c, i2)).printStackTrace();
        }
    }

    public final String toString() {
        List list;
        if (h.s(this.f6333c) <= 0) {
            return "org.mortbay.util.MultiException[]";
        }
        StringBuffer stringBuffer = new StringBuffer("org.mortbay.util.MultiException");
        Object obj = this.f6333c;
        if (obj == null) {
            list = Collections.EMPTY_LIST;
        } else if (obj instanceof List) {
            list = (List) obj;
        } else {
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(obj);
            list = arrayList;
        }
        stringBuffer.append(list);
        return stringBuffer.toString();
    }

    public final void printStackTrace(PrintStream printStream) {
        super.printStackTrace(printStream);
        for (int i2 = 0; i2 < h.s(this.f6333c); i2++) {
            ((Throwable) h.r(this.f6333c, i2)).printStackTrace(printStream);
        }
    }

    public final void printStackTrace(PrintWriter printWriter) {
        super.printStackTrace(printWriter);
        for (int i2 = 0; i2 < h.s(this.f6333c); i2++) {
            ((Throwable) h.r(this.f6333c, i2)).printStackTrace(printWriter);
        }
    }
}
