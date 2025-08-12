package z1;

import S1.c;
import android.support.v4.media.session.b;
import java.net.URI;
import v1.m;
import v1.n;
import v1.p;
import y1.C0576a;

public abstract class g extends C0578b implements h {
    private C0576a config;
    private URI uri;
    private n version;

    public C0576a getConfig() {
        return this.config;
    }

    public abstract String getMethod();

    public n getProtocolVersion() {
        n nVar = this.version;
        if (nVar != null) {
            return nVar;
        }
        c params = getParams();
        b.v(params, "HTTP parameters");
        Object h2 = params.h("http.protocol.version");
        if (h2 == null) {
            return m.g;
        }
        return (n) h2;
    }

    public p getRequestLine() {
        String str;
        String method = getMethod();
        n protocolVersion = getProtocolVersion();
        URI uri2 = getURI();
        if (uri2 != null) {
            str = uri2.toASCIIString();
        } else {
            str = null;
        }
        if (str == null || str.isEmpty()) {
            str = "/";
        }
        return new org.apache.http.message.g(method, str, protocolVersion);
    }

    public URI getURI() {
        return this.uri;
    }

    public void releaseConnection() {
        reset();
    }

    public void setConfig(C0576a aVar) {
        this.config = aVar;
    }

    public void setProtocolVersion(n nVar) {
        this.version = nVar;
    }

    public void setURI(URI uri2) {
        this.uri = uri2;
    }

    public String toString() {
        return getMethod() + " " + getURI() + " " + getProtocolVersion();
    }

    public void started() {
    }
}
