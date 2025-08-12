package v1;

import K1.C0512d;
import android.support.v4.media.session.b;
import java.io.Serializable;
import java.net.InetAddress;
import java.util.Locale;

public final class g implements Cloneable, Serializable {

    /* renamed from: c  reason: collision with root package name */
    public final String f6731c;

    /* renamed from: d  reason: collision with root package name */
    public final String f6732d;

    /* renamed from: f  reason: collision with root package name */
    public final int f6733f;
    public final String g;

    /* renamed from: i  reason: collision with root package name */
    public final InetAddress f6734i;

    public g(String str, int i2, String str2) {
        if (str == null) {
            throw new IllegalArgumentException("Host name may not be null");
        } else if (str.length() != 0) {
            int i3 = 0;
            while (i3 < str.length()) {
                if (!Character.isWhitespace(str.charAt(i3))) {
                    i3++;
                } else {
                    throw new IllegalArgumentException("Host name may not contain blanks");
                }
            }
            this.f6731c = str;
            Locale locale = Locale.ROOT;
            this.f6732d = str.toLowerCase(locale);
            this.g = str2 != null ? str2.toLowerCase(locale) : "http";
            this.f6733f = i2;
            this.f6734i = null;
        } else {
            throw new IllegalArgumentException("Host name may not be empty");
        }
    }

    public final String b() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.g);
        sb.append("://");
        sb.append(this.f6731c);
        int i2 = this.f6733f;
        if (i2 != -1) {
            sb.append(':');
            sb.append(Integer.toString(i2));
        }
        return sb.toString();
    }

    public final Object clone() {
        return super.clone();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        if (this.f6732d.equals(gVar.f6732d) && this.f6733f == gVar.f6733f && this.g.equals(gVar.g)) {
            InetAddress inetAddress = gVar.f6734i;
            InetAddress inetAddress2 = this.f6734i;
            if (inetAddress2 == null) {
                if (inetAddress == null) {
                    return true;
                }
            } else if (inetAddress2.equals(inetAddress)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int t2 = C0512d.t(C0512d.s(C0512d.t(17, this.f6732d), this.f6733f), this.g);
        InetAddress inetAddress = this.f6734i;
        if (inetAddress != null) {
            return C0512d.t(t2, inetAddress);
        }
        return t2;
    }

    public final String toString() {
        return b();
    }

    public g(InetAddress inetAddress, int i2, String str) {
        String hostName = inetAddress.getHostName();
        this.f6734i = inetAddress;
        b.v(hostName, "Hostname");
        this.f6731c = hostName;
        Locale locale = Locale.ROOT;
        this.f6732d = hostName.toLowerCase(locale);
        this.g = str != null ? str.toLowerCase(locale) : "http";
        this.f6733f = i2;
    }
}
