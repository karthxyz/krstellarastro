package org.mortbay.jetty.handler;

import Y1.D;
import a2.b;

public abstract class a extends org.mortbay.component.a {
    private D _server;
    protected String _string;

    public void destroy() {
        if (isStopped()) {
            D d2 = this._server;
            if (d2 != null) {
                d2.g.getClass();
                return;
            }
            return;
        }
        throw new IllegalStateException("!STOPPED");
    }

    public void doStart() {
        b.a(this, "starting {}");
    }

    public void doStop() {
        b.a(this, "stopping {}");
    }

    public D getServer() {
        return this._server;
    }

    public abstract void handle(String str, S0.a aVar, S0.b bVar, int i2);

    public void setServer(D d2) {
        D d3 = this._server;
        if (!(d3 == null || d3 == d2)) {
            d3.g.getClass();
        }
        this._server = d2;
        if (d2 != null && d2 != d3) {
            d2.g.getClass();
        }
    }

    public String toString() {
        if (this._string == null) {
            String obj = super.toString();
            this._string = obj;
            this._string = obj.substring(obj.lastIndexOf(46) + 1);
        }
        return this._string;
    }
}
