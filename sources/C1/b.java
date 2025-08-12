package C1;

import a.C0073a;
import java.net.URI;
import java.util.EnumSet;
import v1.g;

public abstract class b {
    static {
        EnumSet.noneOf(a.class);
        a aVar = a.f5996c;
        EnumSet.of(aVar);
        a aVar2 = a.f5997d;
        EnumSet.of(aVar2);
        EnumSet.of(aVar, aVar2);
    }

    public static g a(URI uri) {
        int indexOf;
        if (uri == null || !uri.isAbsolute()) {
            return null;
        }
        int port = uri.getPort();
        String host = uri.getHost();
        if (host == null && (host = uri.getAuthority()) != null) {
            int indexOf2 = host.indexOf(64);
            if (indexOf2 >= 0) {
                int i2 = indexOf2 + 1;
                if (host.length() > i2) {
                    host = host.substring(i2);
                } else {
                    host = null;
                }
            }
            if (host != null && (indexOf = host.indexOf(58)) >= 0) {
                int i3 = indexOf + 1;
                int i4 = i3;
                int i5 = 0;
                while (i4 < host.length() && Character.isDigit(host.charAt(i4))) {
                    i5++;
                    i4++;
                }
                if (i5 > 0) {
                    try {
                        port = Integer.parseInt(host.substring(i3, i5 + i3));
                    } catch (NumberFormatException unused) {
                    }
                }
                host = host.substring(0, indexOf);
            }
        }
        String scheme = uri.getScheme();
        if (C0073a.p(host)) {
            return null;
        }
        try {
            return new g(host, port, scheme);
        } catch (IllegalArgumentException unused2) {
            return null;
        }
    }
}
