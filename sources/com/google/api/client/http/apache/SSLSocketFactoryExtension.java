package com.google.api.client.http.apache;

import J1.C0507a;
import J1.g;
import java.net.Socket;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

final class SSLSocketFactoryExtension extends g {
    private final SSLSocketFactory socketFactory;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public SSLSocketFactoryExtension(javax.net.ssl.SSLContext r8) {
        /*
            r7 = this;
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
            java.util.LinkedHashSet r1 = new java.util.LinkedHashSet
            r1.<init>()
            java.lang.String r2 = javax.net.ssl.TrustManagerFactory.getDefaultAlgorithm()
            javax.net.ssl.TrustManagerFactory r2 = javax.net.ssl.TrustManagerFactory.getInstance(r2)
            r3 = 0
            r2.init(r3)
            javax.net.ssl.TrustManager[] r2 = r2.getTrustManagers()
            if (r2 == 0) goto L_0x0028
            int r4 = r2.length
            r5 = 0
        L_0x001e:
            if (r5 >= r4) goto L_0x0028
            r6 = r2[r5]
            r1.add(r6)
            int r5 = r5 + 1
            goto L_0x001e
        L_0x0028:
            java.lang.String r2 = "TLS"
            javax.net.ssl.SSLContext r2 = javax.net.ssl.SSLContext.getInstance(r2)
            boolean r4 = r0.isEmpty()
            if (r4 != 0) goto L_0x0041
            int r4 = r0.size()
            javax.net.ssl.KeyManager[] r4 = new javax.net.ssl.KeyManager[r4]
            java.lang.Object[] r0 = r0.toArray(r4)
            javax.net.ssl.KeyManager[] r0 = (javax.net.ssl.KeyManager[]) r0
            goto L_0x0042
        L_0x0041:
            r0 = r3
        L_0x0042:
            boolean r4 = r1.isEmpty()
            if (r4 != 0) goto L_0x0055
            int r4 = r1.size()
            javax.net.ssl.TrustManager[] r4 = new javax.net.ssl.TrustManager[r4]
            java.lang.Object[] r1 = r1.toArray(r4)
            javax.net.ssl.TrustManager[] r1 = (javax.net.ssl.TrustManager[]) r1
            goto L_0x0056
        L_0x0055:
            r1 = r3
        L_0x0056:
            r2.init(r0, r1, r3)
            J1.j r0 = J1.g.BROWSER_COMPATIBLE_HOSTNAME_VERIFIER
            r7.<init>(r2, r0)
            javax.net.ssl.SSLSocketFactory r8 = r8.getSocketFactory()
            r7.socketFactory = r8
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.api.client.http.apache.SSLSocketFactoryExtension.<init>(javax.net.ssl.SSLContext):void");
    }

    public Socket createSocket() {
        return this.socketFactory.createSocket();
    }

    public Socket createSocket(Socket socket, String str, int i2, boolean z2) {
        SSLSocket sSLSocket = (SSLSocket) this.socketFactory.createSocket(socket, str, i2, z2);
        ((C0507a) getHostnameVerifier()).d(str, sSLSocket);
        return sSLSocket;
    }
}
