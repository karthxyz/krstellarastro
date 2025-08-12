package E1;

import java.net.InetAddress;
import java.net.InetSocketAddress;
import v1.g;

/* renamed from: E1.f  reason: case insensitive filesystem */
public final class C0498f extends InetSocketAddress {

    /* renamed from: c  reason: collision with root package name */
    public final g f5999c;

    public C0498f(g gVar, InetAddress inetAddress, int i2) {
        super(inetAddress, i2);
        this.f5999c = gVar;
    }

    public final String toString() {
        return this.f5999c.f6731c + ":" + getPort();
    }
}
