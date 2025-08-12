package org.mortbay.jetty.handler;

import S0.a;
import S0.b;
import Y1.D;

public abstract class d extends b {

    /* renamed from: c  reason: collision with root package name */
    public a f6530c;

    public void doStart() {
        a aVar = this.f6530c;
        if (aVar != null) {
            aVar.start();
        }
        super.doStart();
    }

    public void doStop() {
        super.doStop();
        a aVar = this.f6530c;
        if (aVar != null) {
            aVar.stop();
        }
    }

    public final void f(a aVar) {
        try {
            a aVar2 = this.f6530c;
            if (getServer() != null) {
                getServer().g.m(this, aVar2, aVar);
            }
            aVar.setServer(getServer());
            this.f6530c = aVar;
            if (aVar2 != null && aVar2.isStarted()) {
                aVar2.stop();
            }
        } catch (Exception e2) {
            IllegalStateException illegalStateException = new IllegalStateException();
            illegalStateException.initCause(e2);
            throw illegalStateException;
        }
    }

    public final void handle(String str, a aVar, b bVar, int i2) {
        if (this.f6530c != null && isStarted()) {
            this.f6530c.handle(str, aVar, bVar, 1);
        }
    }

    public final void setServer(D d2) {
        D server = getServer();
        super.setServer(d2);
        a aVar = this.f6530c;
        if (aVar != null) {
            aVar.setServer(d2);
        }
        if (d2 != null && d2 != server) {
            d2.g.m(this, (a) null, this.f6530c);
        }
    }
}
