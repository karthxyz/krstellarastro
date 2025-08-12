package com.google.api.client.googleapis.apache;

import I1.C0506a;
import J1.e;
import J1.g;
import K1.C0512d;
import android.support.v4.media.session.b;
import com.google.api.client.http.apache.ApacheHttpTransport;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.KeyManager;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;

public final class GoogleApacheHttpTransport {
    private GoogleApacheHttpTransport() {
    }

    public static ApacheHttpTransport newTrustedTransport() {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        HashMap hashMap = new HashMap();
        C0506a aVar = C0506a.f6018a;
        b.t("http", "ID");
        hashMap.put("http".toLowerCase(Locale.ROOT), aVar);
        List list = e.f6022a;
        try {
            SSLContext.getInstance(g.TLS).init((KeyManager[]) null, (TrustManager[]) null, (SecureRandom) null);
            C0512d.n();
            u1.e.c();
            throw null;
        } catch (NoSuchAlgorithmException e2) {
            throw new IllegalStateException(e2.getMessage(), e2);
        } catch (KeyManagementException e3) {
            throw new IllegalStateException(e3.getMessage(), e3);
        }
    }
}
