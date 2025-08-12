package b2;

import T1.g;
import a2.b;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.mortbay.component.a;

public final class c extends a implements Serializable, d {

    /* renamed from: c  reason: collision with root package name */
    public final String f6300c;

    /* renamed from: d  reason: collision with root package name */
    public HashSet f6301d;

    /* renamed from: f  reason: collision with root package name */
    public ArrayList f6302f;
    public Runnable[] g;

    /* renamed from: i  reason: collision with root package name */
    public int f6303i;

    /* renamed from: j  reason: collision with root package name */
    public int f6304j;

    /* renamed from: o  reason: collision with root package name */
    public int f6305o;

    /* renamed from: p  reason: collision with root package name */
    public int f6306p;

    /* renamed from: q  reason: collision with root package name */
    public int f6307q;

    /* renamed from: r  reason: collision with root package name */
    public final g f6308r = new g(16);

    /* renamed from: s  reason: collision with root package name */
    public final g f6309s = new g(16);

    /* renamed from: t  reason: collision with root package name */
    public final g f6310t = new g(16);

    /* renamed from: u  reason: collision with root package name */
    public long f6311u;

    /* renamed from: v  reason: collision with root package name */
    public final int f6312v = 60000;

    /* renamed from: w  reason: collision with root package name */
    public final int f6313w = 250;

    /* renamed from: x  reason: collision with root package name */
    public final int f6314x = 2;

    /* renamed from: y  reason: collision with root package name */
    public boolean f6315y = false;

    /* renamed from: z  reason: collision with root package name */
    public final int f6316z = 5;

    public c() {
        StringBuffer stringBuffer = new StringBuffer("qtp-");
        stringBuffer.append(hashCode());
        this.f6300c = stringBuffer.toString();
    }

    public final void doStart() {
        int i2 = this.f6313w;
        int i3 = this.f6314x;
        if (i2 < i3 || i3 <= 0) {
            throw new IllegalArgumentException("!0<minThreads<maxThreads");
        }
        this.f6301d = new HashSet();
        this.f6302f = new ArrayList();
        this.g = new Runnable[i2];
        for (int i4 = 0; i4 < i3; i4++) {
            g();
        }
    }

    public final void doStop() {
        System.currentTimeMillis();
        for (int i2 = 0; i2 < 100; i2++) {
            synchronized (this.f6309s) {
                try {
                    Iterator it = this.f6301d.iterator();
                    while (it.hasNext()) {
                        ((Thread) it.next()).interrupt();
                    }
                } catch (Throwable th) {
                    while (true) {
                        throw th;
                    }
                }
            }
            Thread.yield();
            if (this.f6301d.size() == 0) {
                break;
            }
            try {
                Thread.sleep((long) (i2 * 100));
            } catch (InterruptedException unused) {
            }
        }
        if (this.f6301d.size() > 0) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(this.f6301d.size());
            stringBuffer.append(" threads could not be stopped");
            b.g(stringBuffer.toString());
        }
        synchronized (this.f6310t) {
            this.f6310t.notifyAll();
        }
    }

    public final boolean f(Runnable runnable) {
        b bVar;
        boolean z2 = false;
        if (!isRunning()) {
            return false;
        }
        synchronized (this.f6308r) {
            try {
                int size = this.f6302f.size();
                if (size > 0) {
                    bVar = (b) this.f6302f.remove(size - 1);
                } else {
                    int i2 = this.f6305o + 1;
                    this.f6305o = i2;
                    if (i2 > this.f6306p) {
                        this.f6306p = i2;
                    }
                    Runnable[] runnableArr = this.g;
                    int i3 = this.f6304j;
                    int i4 = i3 + 1;
                    this.f6304j = i4;
                    runnableArr[i3] = runnable;
                    if (i4 == runnableArr.length) {
                        this.f6304j = 0;
                    }
                    int i5 = this.f6304j;
                    int i6 = this.f6303i;
                    if (i5 == i6) {
                        Runnable[] runnableArr2 = new Runnable[(runnableArr.length + this.f6313w)];
                        int length = runnableArr.length - i6;
                        if (length > 0) {
                            System.arraycopy(runnableArr, i6, runnableArr2, 0, length);
                        }
                        if (this.f6303i != 0) {
                            System.arraycopy(this.g, 0, runnableArr2, length, this.f6304j);
                        }
                        this.g = runnableArr2;
                        this.f6303i = 0;
                        this.f6304j = this.f6305o;
                    }
                    if (this.f6305o > 0) {
                        z2 = true;
                    }
                    bVar = null;
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        if (bVar != null) {
            bVar.a(runnable);
        } else if (z2) {
            g();
        }
        return true;
    }

    public final void g() {
        synchronized (this.f6309s) {
            try {
                if (this.f6301d.size() < this.f6313w) {
                    b bVar = new b(this);
                    this.f6301d.add(bVar);
                    StringBuffer stringBuffer = new StringBuffer();
                    stringBuffer.append(bVar.hashCode());
                    stringBuffer.append("@");
                    stringBuffer.append(this.f6300c);
                    stringBuffer.append("-");
                    int i2 = this.f6307q;
                    this.f6307q = i2 + 1;
                    stringBuffer.append(i2);
                    bVar.setName(stringBuffer.toString());
                    bVar.start();
                } else if (!this.f6315y) {
                    this.f6315y = true;
                    b.a(this, "Max threads for {}");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
