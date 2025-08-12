package J1;

import E1.C0498f;
import H1.C0505a;
import H1.b;
import H1.c;
import H1.e;
import S1.a;
import a.C0073a;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import javax.net.SocketFactory;
import javax.net.ssl.KeyManager;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import t0.C0402G;

public class g implements e, b, c {
    public static final j ALLOW_ALL_HOSTNAME_VERIFIER = null;
    public static final j BROWSER_COMPATIBLE_HOSTNAME_VERIFIER = null;
    public static final String SSL = "SSL";
    public static final String SSLV2 = "SSLv2";
    public static final j STRICT_HOSTNAME_VERIFIER = null;
    public static final String TLS = "TLS";
    private volatile j hostnameVerifier;
    private final C0505a nameResolver;
    private final SSLSocketFactory socketfactory;
    private final String[] supportedCipherSuites;
    private final String[] supportedProtocols;

    static {
        new C0507a();
        throw null;
    }

    public g(SSLContext sSLContext, j jVar) {
        this(sSLContext.getSocketFactory(), (String[]) null, (String[]) null, jVar);
    }

    public static g getSocketFactory() {
        try {
            SSLContext instance = SSLContext.getInstance(TLS);
            instance.init((KeyManager[]) null, (TrustManager[]) null, (SecureRandom) null);
            return new g(instance, BROWSER_COMPATIBLE_HOSTNAME_VERIFIER);
        } catch (NoSuchAlgorithmException e2) {
            throw new IllegalStateException(e2.getMessage(), e2);
        } catch (KeyManagementException e3) {
            throw new IllegalStateException(e3.getMessage(), e3);
        }
    }

    public static g getSystemSocketFactory() {
        String[] strArr;
        SSLSocketFactory sSLSocketFactory = (SSLSocketFactory) SSLSocketFactory.getDefault();
        String property = System.getProperty("https.protocols");
        String[] strArr2 = null;
        if (C0073a.p(property)) {
            strArr = null;
        } else {
            strArr = property.split(" *, *");
        }
        String property2 = System.getProperty("https.cipherSuites");
        if (!C0073a.p(property2)) {
            strArr2 = property2.split(" *, *");
        }
        return new g(sSLSocketFactory, strArr, strArr2, BROWSER_COMPATIBLE_HOSTNAME_VERIFIER);
    }

    public Socket connectSocket(int i2, Socket socket, v1.g gVar, InetSocketAddress inetSocketAddress, InetSocketAddress inetSocketAddress2, T1.c cVar) {
        android.support.v4.media.session.b.v(gVar, "HTTP host");
        android.support.v4.media.session.b.v(inetSocketAddress, "Remote address");
        if (socket == null) {
            socket = createSocket(cVar);
        }
        if (inetSocketAddress2 != null) {
            socket.bind(inetSocketAddress2);
        }
        try {
            socket.connect(inetSocketAddress, i2);
            boolean z2 = socket instanceof SSLSocket;
            String str = gVar.f6731c;
            if (!z2) {
                return createLayeredSocket(socket, str, inetSocketAddress.getPort(), cVar);
            }
            SSLSocket sSLSocket = (SSLSocket) socket;
            sSLSocket.startHandshake();
            try {
                ((C0507a) this.hostnameVerifier).d(str, sSLSocket);
                return socket;
            } catch (IOException e2) {
                try {
                    sSLSocket.close();
                } catch (Exception unused) {
                }
                throw e2;
            }
        } catch (SocketTimeoutException unused2) {
            throw new InterruptedIOException("Connect to " + inetSocketAddress + " timed out");
        }
    }

    public Socket createLayeredSocket(Socket socket, String str, int i2, S1.c cVar) {
        return createLayeredSocket(socket, str, i2, (T1.c) null);
    }

    public Socket createSocket(S1.c cVar) {
        return createSocket((T1.c) null);
    }

    public j getHostnameVerifier() {
        return this.hostnameVerifier;
    }

    public boolean isSecure(Socket socket) {
        android.support.v4.media.session.b.v(socket, "Socket");
        C0402G.b("Socket not created by this factory", socket instanceof SSLSocket);
        C0402G.b("Socket is closed", !socket.isClosed());
        return true;
    }

    public void setHostnameVerifier(j jVar) {
        android.support.v4.media.session.b.v(jVar, "Hostname verifier");
        this.hostnameVerifier = jVar;
    }

    public g(SSLSocketFactory sSLSocketFactory, String[] strArr, String[] strArr2, j jVar) {
        android.support.v4.media.session.b.v(sSLSocketFactory, "SSL socket factory");
        this.socketfactory = sSLSocketFactory;
        this.supportedProtocols = strArr;
        this.supportedCipherSuites = strArr2;
        this.hostnameVerifier = jVar == null ? BROWSER_COMPATIBLE_HOSTNAME_VERIFIER : jVar;
    }

    public Socket createLayeredSocket(Socket socket, String str, int i2, T1.c cVar) {
        SSLSocket sSLSocket = (SSLSocket) this.socketfactory.createSocket(socket, str, i2, true);
        String[] strArr = this.supportedProtocols;
        if (strArr != null) {
            sSLSocket.setEnabledProtocols(strArr);
        }
        String[] strArr2 = this.supportedCipherSuites;
        if (strArr2 != null) {
            sSLSocket.setEnabledCipherSuites(strArr2);
        }
        prepareSocket(sSLSocket);
        sSLSocket.startHandshake();
        try {
            ((C0507a) this.hostnameVerifier).d(str, sSLSocket);
            return sSLSocket;
        } catch (IOException e2) {
            try {
                sSLSocket.close();
            } catch (Exception unused) {
            }
            throw e2;
        }
    }

    public Socket createSocket(T1.c cVar) {
        return SocketFactory.getDefault().createSocket();
    }

    public Socket connectSocket(Socket socket, String str, int i2, InetAddress inetAddress, int i3, S1.c cVar) {
        InetSocketAddress inetSocketAddress;
        InetAddress byName = InetAddress.getByName(str);
        if (inetAddress != null || i3 > 0) {
            if (i3 <= 0) {
                i3 = 0;
            }
            inetSocketAddress = new InetSocketAddress(inetAddress, i3);
        } else {
            inetSocketAddress = null;
        }
        return connectSocket(socket, new C0498f(new v1.g(str, i2, (String) null), byName, i2), inetSocketAddress, cVar);
    }

    public Socket createLayeredSocket(Socket socket, String str, int i2, boolean z2) {
        return createLayeredSocket(socket, str, i2, (T1.c) null);
    }

    public Socket connectSocket(Socket socket, InetSocketAddress inetSocketAddress, InetSocketAddress inetSocketAddress2, S1.c cVar) {
        android.support.v4.media.session.b.v(inetSocketAddress, "Remote address");
        android.support.v4.media.session.b.v(cVar, "HTTP parameters");
        v1.g gVar = inetSocketAddress instanceof C0498f ? ((C0498f) inetSocketAddress).f5999c : new v1.g(inetSocketAddress.getHostName(), inetSocketAddress.getPort(), "https");
        a aVar = (a) cVar;
        int s2 = aVar.s(0, "http.socket.timeout");
        int s3 = aVar.s(0, "http.connection.timeout");
        socket.setSoTimeout(s2);
        return connectSocket(s3, socket, gVar, inetSocketAddress, inetSocketAddress2, (T1.c) null);
    }

    public void prepareSocket(SSLSocket sSLSocket) {
    }
}
