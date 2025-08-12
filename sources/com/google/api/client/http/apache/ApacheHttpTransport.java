package com.google.api.client.http.apache;

import B1.C0492a;
import F1.C0499a;
import F1.C0500b;
import H1.d;
import J1.g;
import S1.a;
import S1.c;
import android.support.v4.media.session.b;
import com.google.api.client.http.HttpMethods;
import com.google.api.client.http.HttpStatusCodes;
import com.google.api.client.http.HttpTransport;
import com.google.api.client.util.Beta;
import com.google.api.client.util.Preconditions;
import com.google.api.client.util.SecurityUtils;
import com.google.api.client.util.SslUtils;
import java.io.InputStream;
import java.net.ProxySelector;
import java.net.URI;
import java.security.KeyStore;
import java.util.concurrent.ConcurrentHashMap;
import javax.net.ssl.SSLContext;
import u1.e;
import v1.m;
import x1.h;
import z1.f;

@Deprecated
public final class ApacheHttpTransport extends HttpTransport {
    private final h httpClient;

    public static final class Builder {
        private c params = ApacheHttpTransport.newDefaultHttpParams();
        private ProxySelector proxySelector = ProxySelector.getDefault();
        private g socketFactory = g.getSocketFactory();

        public ApacheHttpTransport build() {
            return new ApacheHttpTransport(ApacheHttpTransport.newDefaultHttpClient(this.socketFactory, this.params, this.proxySelector));
        }

        @Beta
        public Builder doNotValidateCertificate() {
            SSLSocketFactoryExtension sSLSocketFactoryExtension = new SSLSocketFactoryExtension(SslUtils.trustAllSSLContext());
            this.socketFactory = sSLSocketFactoryExtension;
            sSLSocketFactoryExtension.setHostnameVerifier(g.ALLOW_ALL_HOSTNAME_VERIFIER);
            return this;
        }

        public c getHttpParams() {
            return this.params;
        }

        public g getSSLSocketFactory() {
            return this.socketFactory;
        }

        public Builder setProxy(v1.g gVar) {
            c cVar = this.params;
            int i2 = C0500b.f6002a;
            b.v(cVar, "Parameters");
            cVar.b(gVar, "http.route.default-proxy");
            if (gVar != null) {
                this.proxySelector = null;
            }
            return this;
        }

        public Builder setProxySelector(ProxySelector proxySelector2) {
            this.proxySelector = proxySelector2;
            if (proxySelector2 != null) {
                c cVar = this.params;
                int i2 = C0500b.f6002a;
                b.v(cVar, "Parameters");
                cVar.b((Object) null, "http.route.default-proxy");
            }
            return this;
        }

        public Builder setSocketFactory(g gVar) {
            this.socketFactory = (g) Preconditions.checkNotNull(gVar);
            return this;
        }

        public Builder trustCertificates(KeyStore keyStore) {
            SSLContext tlsSslContext = SslUtils.getTlsSslContext();
            SslUtils.initSslContext(tlsSslContext, keyStore, SslUtils.getPkixTrustManagerFactory());
            return setSocketFactory(new SSLSocketFactoryExtension(tlsSslContext));
        }

        public Builder trustCertificatesFromJavaKeyStore(InputStream inputStream, String str) {
            KeyStore javaKeyStore = SecurityUtils.getJavaKeyStore();
            SecurityUtils.loadKeyStore(javaKeyStore, inputStream, str);
            return trustCertificates(javaKeyStore);
        }

        public Builder trustCertificatesFromStream(InputStream inputStream) {
            KeyStore javaKeyStore = SecurityUtils.getJavaKeyStore();
            javaKeyStore.load((InputStream) null, (char[]) null);
            SecurityUtils.loadKeyStoreFromCertificates(javaKeyStore, SecurityUtils.getX509CertificateFactory(), inputStream);
            return trustCertificates(javaKeyStore);
        }
    }

    public ApacheHttpTransport() {
        this(newDefaultHttpClient());
    }

    public static O1.g newDefaultHttpClient() {
        return newDefaultHttpClient(g.getSocketFactory(), newDefaultHttpParams(), ProxySelector.getDefault());
    }

    public static c newDefaultHttpParams() {
        S1.b bVar = new S1.b();
        bVar.b(Boolean.FALSE, "http.connection.stalecheck");
        bVar.b(8192, "http.socket.buffer-size");
        bVar.b(Integer.valueOf(HttpStatusCodes.STATUS_CODE_OK), "http.conn-manager.max-total");
        bVar.b(new C0499a(20), "http.conn-manager.max-per-route");
        return bVar;
    }

    public h getHttpClient() {
        return this.httpClient;
    }

    public void shutdown() {
        this.httpClient.getConnectionManager().shutdown();
    }

    public boolean supportsMethod(String str) {
        return true;
    }

    public ApacheHttpTransport(h hVar) {
        this.httpClient = hVar;
        c params = hVar.getParams();
        params = params == null ? newDefaultHttpClient().getParams() : params;
        m mVar = m.g;
        b.v(params, "HTTP parameters");
        params.b(mVar, "http.protocol.version");
        ((a) params).b(Boolean.FALSE, "http.protocol.handle-redirects");
    }

    public static O1.g newDefaultHttpClient(g gVar, c cVar, ProxySelector proxySelector) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        d dVar = new d("http", (H1.g) new C0492a(3, false), 80);
        d dVar2 = (d) concurrentHashMap.put(dVar.f6014a, dVar);
        d dVar3 = new d("https", (H1.g) gVar, 443);
        d dVar4 = (d) concurrentHashMap.put(dVar3.f6014a, dVar3);
        e.c();
        throw null;
    }

    public ApacheHttpRequest buildRequest(String str, String str2) {
        z1.g gVar;
        if (str.equals(HttpMethods.DELETE)) {
            gVar = new z1.d(0);
            gVar.setURI(URI.create(str2));
        } else if (str.equals(HttpMethods.GET)) {
            gVar = new z1.d(1);
            gVar.setURI(URI.create(str2));
        } else if (str.equals(HttpMethods.HEAD)) {
            gVar = new z1.d(2);
            gVar.setURI(URI.create(str2));
        } else if (str.equals(HttpMethods.POST)) {
            gVar = new f(0);
            gVar.setURI(URI.create(str2));
        } else if (str.equals(HttpMethods.PUT)) {
            gVar = new f(1);
            gVar.setURI(URI.create(str2));
        } else if (str.equals(HttpMethods.TRACE)) {
            gVar = new z1.d(4);
            gVar.setURI(URI.create(str2));
        } else if (str.equals(HttpMethods.OPTIONS)) {
            gVar = new z1.d(3);
            gVar.setURI(URI.create(str2));
        } else {
            gVar = new HttpExtensionMethod(str, str2);
        }
        return new ApacheHttpRequest(this.httpClient, gVar);
    }
}
