package org.mortbay.jetty.handler;

import S0.a;
import S0.b;
import T1.g;
import Y1.D;
import Y1.f;
import c2.h;
import c2.i;
import java.io.IOException;

public final class c extends b {

    /* renamed from: d  reason: collision with root package name */
    public static /* synthetic */ Class f6528d;

    /* renamed from: c  reason: collision with root package name */
    public a[] f6529c;

    public static /* synthetic */ Class f() {
        return f.class;
    }

    public final void doStart() {
        i iVar = new i();
        if (this.f6529c != null) {
            int i2 = 0;
            while (true) {
                a[] aVarArr = this.f6529c;
                if (i2 >= aVarArr.length) {
                    break;
                }
                try {
                    aVarArr[i2].start();
                } catch (Throwable th) {
                    iVar.a(th);
                }
                i2++;
            }
        }
        super.doStart();
        iVar.b();
    }

    public final void doStop() {
        i iVar = new i();
        try {
            super.doStop();
        } catch (Throwable th) {
            iVar.a(th);
        }
        a[] aVarArr = this.f6529c;
        if (aVarArr != null) {
            int length = aVarArr.length;
            while (true) {
                int i2 = length - 1;
                if (length <= 0) {
                    break;
                }
                try {
                    this.f6529c[i2].stop();
                } catch (Throwable th2) {
                    iVar.a(th2);
                }
                length = i2;
            }
        }
        iVar.b();
    }

    public final void g(a[] aVarArr) {
        a[] aVarArr2;
        a[] aVarArr3 = this.f6529c;
        if (aVarArr3 == null) {
            aVarArr2 = null;
        } else {
            aVarArr2 = (a[]) aVarArr3.clone();
        }
        if (getServer() != null) {
            g gVar = getServer().g;
            synchronized (gVar) {
                gVar.o(this, aVarArr2, aVarArr, "handler");
            }
        }
        D server = getServer();
        i iVar = new i();
        for (int i2 = 0; i2 < aVarArr.length; i2++) {
            if (aVarArr[i2].getServer() != server) {
                aVarArr[i2].setServer(server);
            }
        }
        this.f6529c = aVarArr;
        int i3 = 0;
        while (aVarArr2 != null && i3 < aVarArr2.length) {
            a aVar = aVarArr2[i3];
            if (aVar != null) {
                try {
                    if (aVar.isStarted()) {
                        aVarArr2[i3].stop();
                    }
                } catch (Throwable th) {
                    iVar.a(th);
                }
            }
            i3++;
        }
        int s2 = h.s(iVar.f6333c);
        if (s2 == 0) {
            return;
        }
        if (s2 == 1) {
            Throwable th2 = (Throwable) h.r(iVar.f6333c, 0);
            if (th2 instanceof Error) {
                throw ((Error) th2);
            } else if (th2 instanceof RuntimeException) {
                throw ((RuntimeException) th2);
            } else {
                throw new RuntimeException(th2);
            }
        } else {
            throw new RuntimeException(iVar);
        }
    }

    public final void handle(String str, a aVar, b bVar, int i2) {
        if (this.f6529c != null && isStarted()) {
            i iVar = null;
            int i3 = 0;
            while (true) {
                a[] aVarArr = this.f6529c;
                if (i3 >= aVarArr.length) {
                    break;
                }
                try {
                    aVarArr[i3].handle(str, aVar, bVar, 1);
                } catch (IOException e2) {
                    throw e2;
                } catch (RuntimeException e3) {
                    throw e3;
                } catch (Exception e4) {
                    if (iVar == null) {
                        iVar = new i();
                    }
                    iVar.a(e4);
                }
                i3++;
            }
            if (iVar == null) {
                return;
            }
            if (h.s(iVar.f6333c) == 1) {
                throw new Exception((Throwable) h.r(iVar.f6333c, 0));
            }
            throw new Exception(iVar);
        }
    }

    public final void setServer(D d2) {
        D server = getServer();
        super.setServer(d2);
        a[] aVarArr = this.f6529c;
        int i2 = 0;
        while (aVarArr != null && i2 < aVarArr.length) {
            aVarArr[i2].setServer(d2);
            i2++;
        }
        if (d2 != null && d2 != server) {
            a[] aVarArr2 = this.f6529c;
            g gVar = d2.g;
            synchronized (gVar) {
                gVar.o(this, (Object[]) null, aVarArr2, "handler");
            }
        }
    }
}
