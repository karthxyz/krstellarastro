package Y1;

import C.j;
import T1.g;
import W1.f;
import Z1.b;
import a2.c;
import c2.i;
import java.util.ArrayList;
import java.util.Iterator;
import org.mortbay.jetty.handler.d;

public final class D extends d {

    /* renamed from: p  reason: collision with root package name */
    public static final String f6087p;

    /* renamed from: q  reason: collision with root package name */
    public static final /* synthetic */ Class f6088q;

    /* renamed from: d  reason: collision with root package name */
    public b2.d f6089d;

    /* renamed from: f  reason: collision with root package name */
    public b[] f6090f;
    public g g;

    /* renamed from: i  reason: collision with root package name */
    public boolean f6091i;

    /* renamed from: j  reason: collision with root package name */
    public j f6092j;

    /* renamed from: o  reason: collision with root package name */
    public ArrayList f6093o;

    /* JADX WARNING: type inference failed for: r0v0, types: [Y1.C, java.lang.Thread] */
    static {
        String str;
        new Thread().f6086c = new ArrayList();
        Class<D> cls = f6088q;
        Class<D> cls2 = D.class;
        if (cls == null) {
            g();
            f6088q = cls2;
            cls = cls2;
        }
        if (cls.getPackage() != null) {
            Class<D> cls3 = f6088q;
            if (cls3 == null) {
                g();
                f6088q = cls2;
                cls3 = cls2;
            }
            if (cls3.getPackage().getImplementationVersion() != null) {
                Class<D> cls4 = f6088q;
                if (cls4 == null) {
                    g();
                    f6088q = cls2;
                } else {
                    cls2 = cls4;
                }
                str = cls2.getPackage().getImplementationVersion();
                f6087p = str;
            }
        }
        str = "6.1.x";
        f6087p = str;
    }

    public static /* synthetic */ Class g() {
        return D.class;
    }

    public final void doStart() {
        StringBuffer stringBuffer = new StringBuffer("jetty-");
        String str = f6087p;
        stringBuffer.append(str);
        String stringBuffer2 = stringBuffer.toString();
        c cVar = a2.b.f6292f;
        if (cVar != null) {
            ((a2.d) cVar).f((Object) null, stringBuffer2, (String) null);
        }
        byte[] bArr = o.f6172z;
        StringBuffer stringBuffer3 = new StringBuffer("Server: Jetty(");
        stringBuffer3.append(str);
        stringBuffer3.append(")\r\n");
        o.f6170G = f.a(stringBuffer3.toString());
        i iVar = new i();
        Iterator it = this.f6093o.iterator();
        while (it.hasNext()) {
            try {
                ((org.mortbay.component.c) it.next()).start();
            } catch (Throwable th) {
                iVar.a(th);
            }
        }
        if (this.f6089d == null) {
            b2.c cVar2 = new b2.c();
            g gVar = this.g;
            b2.d dVar = this.f6089d;
            synchronized (gVar) {
                if (dVar != null) {
                    try {
                        if (!dVar.equals(cVar2)) {
                            g.l(this, "threadpool", dVar);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (!cVar2.equals(dVar)) {
                    g.d(this, "threadpool", cVar2);
                }
            }
            this.f6089d = cVar2;
        }
        try {
            b2.d dVar2 = this.f6089d;
            if (dVar2 instanceof org.mortbay.component.c) {
                ((org.mortbay.component.c) dVar2).start();
            }
        } catch (Throwable th3) {
            iVar.a(th3);
        }
        try {
            super.doStart();
        } catch (Throwable th4) {
            a2.b.h("Error starting handlers", th4);
        }
        if (this.f6090f != null) {
            int i2 = 0;
            while (true) {
                b[] bVarArr = this.f6090f;
                if (i2 >= bVarArr.length) {
                    break;
                }
                try {
                    bVarArr[i2].start();
                } catch (Throwable th5) {
                    iVar.a(th5);
                }
                i2++;
            }
        }
        iVar.b();
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x002a A[Catch:{ all -> 0x0030 }] */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x003c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void doStop() {
        /*
            r3 = this;
            c2.i r0 = new c2.i
            r0.<init>()
            Z1.b[] r1 = r3.f6090f
            if (r1 == 0) goto L_0x001c
            int r1 = r1.length
        L_0x000a:
            int r2 = r1 + -1
            if (r1 <= 0) goto L_0x001c
            Z1.b[] r1 = r3.f6090f     // Catch:{ all -> 0x0016 }
            r1 = r1[r2]     // Catch:{ all -> 0x0016 }
            r1.stop()     // Catch:{ all -> 0x0016 }
            goto L_0x001a
        L_0x0016:
            r1 = move-exception
            r0.a(r1)
        L_0x001a:
            r1 = r2
            goto L_0x000a
        L_0x001c:
            super.doStop()     // Catch:{ all -> 0x0020 }
            goto L_0x0024
        L_0x0020:
            r1 = move-exception
            r0.a(r1)
        L_0x0024:
            b2.d r1 = r3.f6089d     // Catch:{ all -> 0x0030 }
            boolean r2 = r1 instanceof org.mortbay.component.c     // Catch:{ all -> 0x0030 }
            if (r2 == 0) goto L_0x0034
            org.mortbay.component.c r1 = (org.mortbay.component.c) r1     // Catch:{ all -> 0x0030 }
            r1.stop()     // Catch:{ all -> 0x0030 }
            goto L_0x0034
        L_0x0030:
            r1 = move-exception
            r0.a(r1)
        L_0x0034:
            java.util.ArrayList r1 = r3.f6093o
            boolean r2 = r1.isEmpty()
            if (r2 != 0) goto L_0x0059
            int r2 = r1.size()
            java.util.ListIterator r1 = r1.listIterator(r2)
        L_0x0044:
            boolean r2 = r1.hasPrevious()
            if (r2 == 0) goto L_0x0059
            java.lang.Object r2 = r1.previous()     // Catch:{ all -> 0x0054 }
            org.mortbay.component.c r2 = (org.mortbay.component.c) r2     // Catch:{ all -> 0x0054 }
            r2.stop()     // Catch:{ all -> 0x0054 }
            goto L_0x0044
        L_0x0054:
            r2 = move-exception
            r0.a(r2)
            goto L_0x0044
        L_0x0059:
            r0.b()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y1.D.doStop():void");
    }

    public final void h(j jVar) {
        String str = jVar.f6134k.f6245h;
        boolean e2 = a2.b.e();
        z zVar = jVar.f6134k;
        B b3 = jVar.f6137o;
        if (e2) {
            StringBuffer stringBuffer = new StringBuffer("REQUEST ");
            stringBuffer.append(str);
            stringBuffer.append(" on ");
            stringBuffer.append(jVar);
            a2.b.b(stringBuffer.toString());
            handle(str, zVar, b3, 1);
            StringBuffer stringBuffer2 = new StringBuffer("RESPONSE ");
            stringBuffer2.append(str);
            stringBuffer2.append("  ");
            stringBuffer2.append(b3.f6079b);
            a2.b.b(stringBuffer2.toString());
            return;
        }
        handle(str, zVar, b3, 1);
    }
}
