package O1;

import java.io.InterruptedIOException;
import java.net.ConnectException;
import java.net.UnknownHostException;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import javax.net.ssl.SSLException;
import x1.i;

public final class h implements i {

    /* renamed from: a  reason: collision with root package name */
    public final HashSet f6046a = new HashSet();

    static {
        new h(0);
    }

    public h(int i2) {
        List<Class> asList = Arrays.asList(new Class[]{InterruptedIOException.class, UnknownHostException.class, ConnectException.class, SSLException.class});
        for (Class add : asList) {
            this.f6046a.add(add);
        }
    }
}
