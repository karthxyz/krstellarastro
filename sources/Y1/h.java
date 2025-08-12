package Y1;

import R0.b;
import W1.a;
import W1.c;
import java.io.EOFException;
import java.io.IOException;
import java.io.OutputStreamWriter;

public final class h extends b {

    /* renamed from: c  reason: collision with root package name */
    public final C0518c f6115c;

    /* renamed from: d  reason: collision with root package name */
    public final W1.h f6116d = new W1.h(C0518c.f6096s, 0, 2);

    /* renamed from: f  reason: collision with root package name */
    public boolean f6117f;
    public String g;

    /* renamed from: i  reason: collision with root package name */
    public OutputStreamWriter f6118i;

    /* renamed from: j  reason: collision with root package name */
    public char[] f6119j;

    /* renamed from: o  reason: collision with root package name */
    public c2.b f6120o;

    /* renamed from: p  reason: collision with root package name */
    public final /* synthetic */ j f6121p;

    public h(j jVar) {
        this.f6121p = jVar;
        o oVar = jVar.f6136m;
        int i2 = jVar.f6129e.f6279t;
        this.f6115c = oVar;
    }

    public final void a() {
        C0518c cVar = this.f6115c;
        cVar.f6109l.getClass();
        try {
            flush();
        } catch (IOException e2) {
            cVar.f6109l.a();
            throw e2;
        }
    }

    public final void b() {
        C0518c cVar = this.f6115c;
        c cVar2 = cVar.f6113q;
        c cVar3 = cVar.f6112p;
        if ((cVar2 != null && ((a) cVar2).s() > 0) || ((cVar3 != null && ((a) cVar3).s() > 0) || cVar.c())) {
            ((o) cVar).k();
            while (true) {
                if (((cVar2 != null && ((a) cVar2).s() > 0) || (cVar3 != null && ((a) cVar3).s() > 0)) && cVar.f6109l.d()) {
                    a();
                } else {
                    return;
                }
            }
        }
    }

    public final void close() {
        if (!this.f6117f) {
            j jVar = this.f6121p;
            jVar.getClass();
            if (!this.f6115c.d()) {
                jVar.a(true);
            } else {
                jVar.c();
            }
            this.f6117f = true;
        }
    }

    public final void e(W1.h hVar) {
        if (!this.f6117f) {
            C0518c cVar = this.f6115c;
            if (cVar.f6109l.d()) {
                while (cVar.c()) {
                    a();
                    if (this.f6117f) {
                        throw new IOException("Closed");
                    } else if (!cVar.f6109l.d()) {
                        throw new EOFException();
                    }
                }
                ((o) cVar).i(hVar, false);
                if (cVar.c()) {
                    flush();
                }
                if (cVar.f()) {
                    flush();
                    close();
                }
                while (hVar.s() > 0 && cVar.f6109l.d()) {
                    a();
                }
                return;
            }
            throw new EOFException();
        }
        throw new IOException("Closed");
    }

    public final void flush() {
        if (!this.f6115c.d()) {
            this.f6121p.a(false);
        }
        b();
    }

    public final void write(int i2) {
        if (!this.f6117f) {
            C0518c cVar = this.f6115c;
            if (cVar.f6109l.d()) {
                while (cVar.c()) {
                    a();
                    if (this.f6117f) {
                        throw new IOException("Closed");
                    } else if (!cVar.f6109l.d()) {
                        throw new EOFException();
                    }
                }
                byte b3 = (byte) i2;
                o oVar = (o) cVar;
                if (!oVar.f6106i) {
                    if (oVar.g || oVar.f6099a == 4) {
                        a2.b.a(new Byte(b3), "Ignoring extra content {}");
                    } else {
                        c cVar2 = oVar.f6113q;
                        if ((cVar2 != null && ((a) cVar2).s() > 0) || oVar.f6176y) {
                            oVar.k();
                            c cVar3 = oVar.f6113q;
                            if ((cVar3 != null && ((a) cVar3).s() > 0) || oVar.f6176y) {
                                throw new IllegalStateException("FULL");
                            }
                        }
                        oVar.f6103e++;
                        if (!oVar.f6105h) {
                            if (oVar.f6112p == null) {
                                oVar.f6112p = oVar.f6108k.k(oVar.n);
                            }
                            ((a) oVar.f6112p).w(b3);
                            if (oVar.f6112p.i() <= (oVar.f6104f == -2 ? o.f6171H : 0)) {
                                flush();
                            }
                        }
                    }
                    if (cVar.f()) {
                        flush();
                        close();
                        return;
                    }
                    return;
                }
                throw new IllegalStateException("NO CONTENT");
            }
            throw new EOFException();
        }
        throw new IOException("Closed");
    }

    public final void write(byte[] bArr) {
        W1.h hVar = this.f6116d;
        hVar.C(bArr);
        e(hVar);
        hVar.C(C0518c.f6096s);
    }

    public final void write(byte[] bArr, int i2, int i3) {
        W1.h hVar = this.f6116d;
        if (hVar.j()) {
            throw new IllegalStateException("READONLY");
        } else if (!hVar.r()) {
            hVar.f6074t = bArr;
            hVar.clear();
            hVar.x(i2);
            hVar.y(i2 + i3);
            e(hVar);
            hVar.C(C0518c.f6096s);
        } else {
            throw new IllegalStateException("IMMUTABLE");
        }
    }
}
