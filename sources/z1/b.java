package Z1;

import W1.h;
import Y1.C0516a;
import Y1.C0517b;
import Y1.D;
import Y1.j;
import b2.d;
import java.io.IOException;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.HashSet;
import java.util.Iterator;
import org.mortbay.component.a;
import org.mortbay.component.c;

public final class b extends a {

    /* renamed from: A  reason: collision with root package name */
    public transient int f6262A;

    /* renamed from: B  reason: collision with root package name */
    public transient int f6263B;

    /* renamed from: C  reason: collision with root package name */
    public transient long f6264C;

    /* renamed from: D  reason: collision with root package name */
    public transient long f6265D;

    /* renamed from: E  reason: collision with root package name */
    public transient int f6266E;
    public transient int F;

    /* renamed from: G  reason: collision with root package name */
    public ServerSocket f6267G;

    /* renamed from: H  reason: collision with root package name */
    public HashSet f6268H;

    /* renamed from: c  reason: collision with root package name */
    public final int f6269c = 4096;

    /* renamed from: d  reason: collision with root package name */
    public final int f6270d = 8192;

    /* renamed from: f  reason: collision with root package name */
    public final int f6271f = 24576;
    public final int[] g = {2, 1, 1, 2};

    /* renamed from: i  reason: collision with root package name */
    public final C0516a f6272i = new C0516a(this);

    /* renamed from: j  reason: collision with root package name */
    public D f6273j;

    /* renamed from: o  reason: collision with root package name */
    public d f6274o;

    /* renamed from: p  reason: collision with root package name */
    public String f6275p;

    /* renamed from: q  reason: collision with root package name */
    public int f6276q = 0;

    /* renamed from: r  reason: collision with root package name */
    public final int f6277r = 1;

    /* renamed from: s  reason: collision with root package name */
    public final boolean f6278s = true;

    /* renamed from: t  reason: collision with root package name */
    public final int f6279t = 200000;

    /* renamed from: u  reason: collision with root package name */
    public final int f6280u = -1;

    /* renamed from: v  reason: collision with root package name */
    public final int f6281v = -1;

    /* renamed from: w  reason: collision with root package name */
    public transient Thread[] f6282w;

    /* renamed from: x  reason: collision with root package name */
    public final Object f6283x = new Object();

    /* renamed from: y  reason: collision with root package name */
    public final transient long f6284y = -1;

    /* renamed from: z  reason: collision with root package name */
    public transient int f6285z;

    public static void g(b bVar) {
        if (bVar.f6284y != -1) {
            synchronized (bVar.f6283x) {
                try {
                    int i2 = bVar.f6285z + 1;
                    bVar.f6285z = i2;
                    if (i2 > bVar.f6263B) {
                        bVar.f6263B = i2;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static void h(b bVar, j jVar) {
        if (bVar.f6284y >= 0) {
            long currentTimeMillis = System.currentTimeMillis() - jVar.f6125a;
            int i2 = jVar.f6126b;
            synchronized (bVar.f6283x) {
                try {
                    int i3 = bVar.f6285z - 1;
                    bVar.f6285z = i3;
                    if (i3 < 0) {
                        bVar.f6285z = 0;
                    }
                    int i4 = bVar.f6285z;
                    if (i4 < bVar.f6262A) {
                        bVar.f6262A = i4;
                    }
                    long j2 = bVar.f6264C;
                    if (j2 == 0 || currentTimeMillis < j2) {
                        bVar.f6264C = currentTimeMillis;
                    }
                    if (currentTimeMillis > bVar.f6265D) {
                        bVar.f6265D = currentTimeMillis;
                    }
                    int i5 = bVar.f6266E;
                    if (i5 == 0 || i2 < i5) {
                        bVar.f6266E = i2;
                    }
                    if (i2 > bVar.F) {
                        bVar.F = i2;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        jVar.b();
    }

    public final void doStart() {
        ServerSocket serverSocket;
        this.f6268H = new HashSet();
        if (this.f6273j != null) {
            ServerSocket serverSocket2 = this.f6267G;
            int i2 = 0;
            if (serverSocket2 == null || serverSocket2.isClosed()) {
                String str = this.f6275p;
                int i3 = this.f6276q;
                if (str == null) {
                    serverSocket = new ServerSocket(i3, 0);
                } else {
                    serverSocket = new ServerSocket(i3, 0, InetAddress.getByName(str));
                }
                this.f6267G = serverSocket;
            }
            this.f6267G.setReuseAddress(this.f6278s);
            int i4 = this.f6271f;
            int[] iArr = this.g;
            int i5 = this.f6269c;
            int i6 = this.f6270d;
            if (i5 == i6 && i5 == i4) {
                iArr[0] = iArr[1] + iArr[2] + iArr[0];
                iArr[1] = 0;
                iArr[2] = 0;
            } else if (i5 == i6) {
                iArr[0] = iArr[0] + iArr[1];
                iArr[1] = 0;
            } else if (i5 == i4) {
                iArr[0] = iArr[0] + iArr[2];
                iArr[2] = 0;
            } else if (i6 == i4) {
                iArr[2] = iArr[2] + iArr[1];
                iArr[1] = 0;
            }
            if (this.f6274o == null) {
                this.f6274o = this.f6273j.f6089d;
            }
            d dVar = this.f6274o;
            if (dVar != this.f6273j.f6089d && (dVar instanceof c)) {
                ((c) dVar).start();
            }
            synchronized (this) {
                try {
                    this.f6282w = new Thread[this.f6277r];
                    while (true) {
                        if (i2 >= this.f6282w.length) {
                            break;
                        }
                        if (!((b2.c) this.f6274o).f(new H.a(i2, 1, (Object) this))) {
                            a2.c cVar = a2.b.f6292f;
                            if (cVar != null) {
                                ((a2.d) cVar).h(this, "insufficient maxThreads configured for {}");
                            }
                        } else {
                            i2++;
                        }
                    }
                } catch (Throwable th) {
                    while (true) {
                        throw th;
                    }
                }
            }
            a2.c cVar2 = a2.b.f6292f;
            if (cVar2 != null) {
                ((a2.d) cVar2).f(this, "Started {}", (String) null);
                return;
            }
            return;
        }
        throw new IllegalStateException("No server");
    }

    public final void doStop() {
        HashSet hashSet;
        j();
        synchronized (this.f6268H) {
            hashSet = new HashSet(this.f6268H);
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((a) it.next()).a();
        }
    }

    public final void f() {
        Socket accept = this.f6267G.accept();
        try {
            accept.setTcpNoDelay(true);
            int i2 = this.f6279t;
            if (i2 >= 0) {
                accept.setSoTimeout(i2);
            }
            int i3 = this.f6281v;
            if (i3 >= 0) {
                accept.setSoLinger(true, i3 / 1000);
            } else {
                accept.setSoLinger(false, 0);
            }
        } catch (Exception e2) {
            a2.b.d(e2);
        }
        a aVar = new a(this, accept);
        d dVar = this.f6274o;
        if (dVar == null || !((b2.c) dVar).f(aVar)) {
            j jVar = aVar.f6258i;
            a2.c cVar = a2.b.f6292f;
            if (cVar != null) {
                ((a2.d) cVar).h(jVar, "dispatch failed for {}");
            }
            aVar.a();
        }
    }

    public final void i(a aVar) {
        int i2 = aVar.f6259j;
        int i3 = this.f6279t;
        if (i2 != i3) {
            aVar.f6259j = i3;
            aVar.f6257f.setSoTimeout(i3);
        }
    }

    public final void j() {
        Thread[] threadArr;
        a2.c cVar = a2.b.f6292f;
        if (cVar != null) {
            ((a2.d) cVar).f(this, "Stopped {}", (String) null);
        }
        try {
            ServerSocket serverSocket = this.f6267G;
            if (serverSocket != null) {
                serverSocket.close();
            }
            this.f6267G = null;
        } catch (IOException e2) {
            a2.b.i(e2);
        }
        d dVar = this.f6274o;
        if (dVar == this.f6273j.f6089d) {
            this.f6274o = null;
        } else if (dVar instanceof c) {
            ((c) dVar).stop();
        }
        synchronized (this) {
            threadArr = this.f6282w;
            this.f6282w = null;
        }
        if (threadArr != null) {
            for (Thread thread : threadArr) {
                if (thread != null) {
                    thread.interrupt();
                }
            }
        }
    }

    public final W1.c k(int i2) {
        char c3;
        int i3 = 0;
        if (i2 == this.f6269c) {
            c3 = 0;
        } else if (i2 == this.f6271f) {
            c3 = 2;
        } else if (i2 == this.f6270d) {
            c3 = 1;
        } else {
            c3 = 3;
        }
        W1.c[] cVarArr = ((C0517b) this.f6272i.get()).f6095a[c3];
        while (i3 < cVarArr.length) {
            W1.c cVar = cVarArr[i3];
            if (cVar == null || cVar.a() != i2) {
                i3++;
            } else {
                cVarArr[i3] = null;
                return cVar;
            }
        }
        return new h(i2);
    }

    public final int l() {
        ServerSocket serverSocket = this.f6267G;
        if (serverSocket == null || serverSocket.isClosed()) {
            return -1;
        }
        return this.f6267G.getLocalPort();
    }

    public final void m(W1.c cVar) {
        char c3;
        cVar.clear();
        if (!cVar.q() && !((W1.a) cVar).r()) {
            int a3 = cVar.a();
            if (a3 == this.f6269c) {
                c3 = 0;
            } else if (a3 == this.f6271f) {
                c3 = 2;
            } else if (a3 == this.f6270d) {
                c3 = 1;
            } else {
                c3 = 3;
            }
            W1.c[] cVarArr = ((C0517b) this.f6272i.get()).f6095a[c3];
            for (int i2 = 0; i2 < cVarArr.length; i2++) {
                if (cVarArr[i2] == null) {
                    cVarArr[i2] = cVar;
                    return;
                }
            }
        }
    }

    public final String toString() {
        int i2;
        String name = getClass().getName();
        int lastIndexOf = name.lastIndexOf(46);
        if (lastIndexOf > 0) {
            name = name.substring(lastIndexOf + 1);
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(name);
        stringBuffer.append("@");
        String str = this.f6275p;
        if (str == null) {
            str = "0.0.0.0";
        }
        stringBuffer.append(str);
        stringBuffer.append(":");
        if (l() <= 0) {
            i2 = this.f6276q;
        } else {
            i2 = l();
        }
        stringBuffer.append(i2);
        return stringBuffer.toString();
    }
}
