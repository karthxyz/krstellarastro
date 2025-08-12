package androidx.activity;

import e1.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Executor;

public final class o {

    /* renamed from: a  reason: collision with root package name */
    public final Executor f1958a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f1959b = new Object();

    /* renamed from: c  reason: collision with root package name */
    public boolean f1960c;

    /* renamed from: d  reason: collision with root package name */
    public final ArrayList f1961d = new ArrayList();

    public o(m mVar, e eVar) {
    }

    public final void a() {
        synchronized (this.f1959b) {
            try {
                this.f1960c = true;
                Iterator it = this.f1961d.iterator();
                while (it.hasNext()) {
                    ((a) it.next()).a();
                }
                this.f1961d.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
