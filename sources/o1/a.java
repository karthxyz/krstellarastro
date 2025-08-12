package O1;

import B1.C0492a;
import E1.C0493a;
import E1.C0496d;
import F1.C0499a;
import G1.C0502b;
import H1.d;
import K1.C0512d;
import L1.C0515c;
import com.google.android.gms.auth.api.proxy.AuthApiStatusCodes;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.ConcurrentHashMap;
import v1.C0574a;
import v1.j;
import v1.l;
import w1.C0575a;
import x1.b;
import x1.c;
import x1.e;
import x1.f;
import x1.g;
import x1.i;
import x1.k;
import x1.n;
import y1.C0576a;

public abstract class a extends e {
    private c backoffManager;
    private C0493a connManager;
    private e connectionBackoffStrategy;
    private f cookieStore;
    private g credsProvider;
    private S1.c defaultParams;
    private C0496d keepAliveStrategy;
    private final u1.a log;
    private T1.a mutableProcessor;
    private T1.f protocolProcessor;
    private b proxyAuthStrategy;
    private k redirectStrategy;
    private T1.e requestExec;
    private i retryHandler;
    private C0574a reuseStrategy;
    private C0502b routePlanner;
    private C0575a supportedAuthSchemes;
    private C0515c supportedCookieSpecs;
    private b targetAuthStrategy;
    private n userTokenHandler;

    public synchronized void addRequestInterceptor(j jVar) {
        getHttpProcessor().b(jVar);
    }

    public synchronized void addResponseInterceptor(l lVar) {
        getHttpProcessor().h(lVar);
    }

    public final synchronized T1.f b() {
        getHttpProcessor();
        throw null;
    }

    public synchronized void clearRequestInterceptors() {
        getHttpProcessor();
        throw null;
    }

    public synchronized void clearResponseInterceptors() {
        getHttpProcessor();
        throw null;
    }

    public void close() {
        getConnectionManager().shutdown();
    }

    public C0575a createAuthSchemeRegistry() {
        C0575a aVar = new C0575a();
        aVar.a("Basic", new C0492a(5, false));
        aVar.a("Digest", new C0492a(6, false));
        aVar.a("NTLM", new C0492a(8, false));
        aVar.a("Negotiate", new C0492a(9, false));
        aVar.a("Kerberos", new C0492a(7, false));
        return aVar;
    }

    public C0493a createClientConnectionManager() {
        Class<?> cls;
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        d dVar = new d("http", 80, (H1.f) new C0492a(3, false));
        d dVar2 = (d) concurrentHashMap.put(dVar.f6014a, dVar);
        d dVar3 = new d("https", 443, (H1.f) J1.g.getSocketFactory());
        d dVar4 = (d) concurrentHashMap.put(dVar3.f6014a, dVar3);
        String str = (String) getParams().h("http.connection-manager.factory-class-name");
        ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
        if (str != null) {
            if (contextClassLoader != null) {
                try {
                    cls = Class.forName(str, true, contextClassLoader);
                } catch (ClassNotFoundException unused) {
                    throw new IllegalStateException("Invalid class name: ".concat(str));
                } catch (IllegalAccessException e2) {
                    throw new IllegalAccessError(e2.getMessage());
                } catch (InstantiationException e3) {
                    throw new InstantiationError(e3.getMessage());
                }
            } else {
                cls = Class.forName(str);
            }
            com.google.common.math.a.n(cls.newInstance());
        }
        u1.e.c();
        throw null;
    }

    @Deprecated
    public x1.l createClientRequestDirector(T1.e eVar, C0493a aVar, C0574a aVar2, C0496d dVar, C0502b bVar, T1.d dVar2, i iVar, k kVar, x1.a aVar3, x1.a aVar4, n nVar, S1.c cVar) {
        u1.e.c();
        throw null;
    }

    public C0496d createConnectionKeepAliveStrategy() {
        return new C0492a(10, false);
    }

    public C0574a createConnectionReuseStrategy() {
        return new C0492a(4, false);
    }

    public C0515c createCookieSpecRegistry() {
        C0515c cVar = new C0515c();
        cVar.a("default", new C0492a(18));
        cVar.a("best-match", new C0492a(18));
        cVar.a("compatibility", new C0492a(19));
        cVar.a("netscape", new C0492a(21));
        cVar.a("rfc2109", new C0492a(23));
        cVar.a("rfc2965", new C0492a(28));
        cVar.a("ignoreCookies", new C0492a(20, false));
        return cVar;
    }

    public f createCookieStore() {
        return new c();
    }

    public g createCredentialsProvider() {
        return new C0499a((byte) 0, 1);
    }

    public T1.c createHttpContext() {
        C0499a aVar = new C0499a((byte) 0, 2);
        aVar.d(getConnectionManager().a(), "http.scheme-registry");
        aVar.d(getAuthSchemes(), "http.authscheme-registry");
        aVar.d(getCookieSpecs(), "http.cookiespec-registry");
        aVar.d(getCookieStore(), "http.cookie-store");
        aVar.d(getCredentialsProvider(), "http.auth.credentials-provider");
        return aVar;
    }

    public abstract S1.c createHttpParams();

    public abstract T1.a createHttpProcessor();

    public i createHttpRequestRetryHandler() {
        return new h(0);
    }

    public C0502b createHttpRoutePlanner() {
        return new C0492a(getConnectionManager().a());
    }

    @Deprecated
    public x1.a createProxyAuthenticationHandler() {
        new i();
        throw null;
    }

    public b createProxyAuthenticationStrategy() {
        new k();
        throw null;
    }

    @Deprecated
    public x1.j createRedirectHandler() {
        u1.e.c();
        throw null;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [T1.e, java.lang.Object] */
    public T1.e createRequestExecutor() {
        ? obj = new Object();
        android.support.v4.media.session.b.x(AuthApiStatusCodes.AUTH_API_INVALID_CREDENTIALS, "Wait for continue time");
        return obj;
    }

    @Deprecated
    public x1.a createTargetAuthenticationHandler() {
        new i();
        throw null;
    }

    public b createTargetAuthenticationStrategy() {
        new l();
        throw null;
    }

    public n createUserTokenHandler() {
        return new C0492a(12, false);
    }

    public S1.c determineParams(v1.i iVar) {
        return new d(getParams(), iVar.getParams());
    }

    public final z1.c doExecute(v1.g gVar, v1.i iVar, T1.c cVar) {
        C0.e eVar;
        x1.l createClientRequestDirector;
        v1.i iVar2 = iVar;
        T1.c cVar2 = cVar;
        android.support.v4.media.session.b.v(iVar2, "HTTP request");
        synchronized (this) {
            T1.c createHttpContext = createHttpContext();
            if (cVar2 == null) {
                eVar = createHttpContext;
            } else {
                eVar = new C0.e(cVar2, createHttpContext);
            }
            S1.c determineParams = determineParams(iVar2);
            eVar.d(C0512d.r(determineParams, C0576a.f6739z), "http.request-config");
            createClientRequestDirector = createClientRequestDirector(getRequestExecutor(), getConnectionManager(), getConnectionReuseStrategy(), getConnectionKeepAliveStrategy(), getRoutePlanner(), (T1.d) b(), getHttpRequestRetryHandler(), getRedirectStrategy(), getTargetAuthenticationStrategy(), getProxyAuthenticationStrategy(), getUserTokenHandler(), determineParams);
            getRoutePlanner();
            getConnectionBackoffStrategy();
            getBackoffManager();
        }
        v1.k execute = createClientRequestDirector.execute(gVar, iVar2, eVar);
        try {
            com.google.common.math.a.n(f.f6044b.newInstance(new Object[]{new f(execute)}));
            return null;
        } catch (InstantiationException e2) {
            throw new IllegalStateException(e2);
        } catch (InvocationTargetException e3) {
            throw new IllegalStateException(e3);
        } catch (IllegalAccessException e4) {
            throw new IllegalStateException(e4);
        }
    }

    public final synchronized C0575a getAuthSchemes() {
        try {
            if (this.supportedAuthSchemes == null) {
                this.supportedAuthSchemes = createAuthSchemeRegistry();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.supportedAuthSchemes;
    }

    public final synchronized c getBackoffManager() {
        return null;
    }

    public final synchronized e getConnectionBackoffStrategy() {
        return null;
    }

    public final synchronized C0496d getConnectionKeepAliveStrategy() {
        try {
            if (this.keepAliveStrategy == null) {
                this.keepAliveStrategy = createConnectionKeepAliveStrategy();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.keepAliveStrategy;
    }

    public final synchronized C0493a getConnectionManager() {
        try {
            if (this.connManager == null) {
                this.connManager = createClientConnectionManager();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.connManager;
    }

    public final synchronized C0574a getConnectionReuseStrategy() {
        try {
            if (this.reuseStrategy == null) {
                this.reuseStrategy = createConnectionReuseStrategy();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.reuseStrategy;
    }

    public final synchronized C0515c getCookieSpecs() {
        try {
            if (this.supportedCookieSpecs == null) {
                this.supportedCookieSpecs = createCookieSpecRegistry();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.supportedCookieSpecs;
    }

    public final synchronized f getCookieStore() {
        try {
            if (this.cookieStore == null) {
                this.cookieStore = createCookieStore();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.cookieStore;
    }

    public final synchronized g getCredentialsProvider() {
        try {
            if (this.credsProvider == null) {
                this.credsProvider = createCredentialsProvider();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.credsProvider;
    }

    public final synchronized T1.a getHttpProcessor() {
        createHttpProcessor();
        return this.mutableProcessor;
    }

    public final synchronized i getHttpRequestRetryHandler() {
        try {
            if (this.retryHandler == null) {
                this.retryHandler = createHttpRequestRetryHandler();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.retryHandler;
    }

    public final synchronized S1.c getParams() {
        try {
            if (this.defaultParams == null) {
                this.defaultParams = createHttpParams();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.defaultParams;
    }

    @Deprecated
    public final synchronized x1.a getProxyAuthenticationHandler() {
        return createProxyAuthenticationHandler();
    }

    public final synchronized b getProxyAuthenticationStrategy() {
        try {
            if (this.proxyAuthStrategy == null) {
                this.proxyAuthStrategy = createProxyAuthenticationStrategy();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.proxyAuthStrategy;
    }

    @Deprecated
    public final synchronized x1.j getRedirectHandler() {
        return createRedirectHandler();
    }

    public final synchronized k getRedirectStrategy() {
        k kVar;
        kVar = this.redirectStrategy;
        if (kVar == null) {
            new j();
            throw null;
        }
        return kVar;
    }

    public final synchronized T1.e getRequestExecutor() {
        try {
            if (this.requestExec == null) {
                this.requestExec = createRequestExecutor();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.requestExec;
    }

    public synchronized j getRequestInterceptor(int i2) {
        return getHttpProcessor().r(i2);
    }

    public synchronized int getRequestInterceptorCount() {
        return getHttpProcessor().s();
    }

    public synchronized l getResponseInterceptor(int i2) {
        return getHttpProcessor().t(i2);
    }

    public synchronized int getResponseInterceptorCount() {
        return getHttpProcessor().u();
    }

    public final synchronized C0502b getRoutePlanner() {
        try {
            if (this.routePlanner == null) {
                this.routePlanner = createHttpRoutePlanner();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.routePlanner;
    }

    @Deprecated
    public final synchronized x1.a getTargetAuthenticationHandler() {
        return createTargetAuthenticationHandler();
    }

    public final synchronized b getTargetAuthenticationStrategy() {
        try {
            if (this.targetAuthStrategy == null) {
                this.targetAuthStrategy = createTargetAuthenticationStrategy();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.targetAuthStrategy;
    }

    public final synchronized n getUserTokenHandler() {
        try {
            if (this.userTokenHandler == null) {
                this.userTokenHandler = createUserTokenHandler();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.userTokenHandler;
    }

    public synchronized void removeRequestInterceptorByClass(Class<? extends j> cls) {
        getHttpProcessor();
        throw null;
    }

    public synchronized void removeResponseInterceptorByClass(Class<? extends l> cls) {
        getHttpProcessor();
        throw null;
    }

    public synchronized void setAuthSchemes(C0575a aVar) {
        this.supportedAuthSchemes = aVar;
    }

    public synchronized void setBackoffManager(c cVar) {
    }

    public synchronized void setConnectionBackoffStrategy(e eVar) {
    }

    public synchronized void setCookieSpecs(C0515c cVar) {
        this.supportedCookieSpecs = cVar;
    }

    public synchronized void setCookieStore(f fVar) {
        this.cookieStore = fVar;
    }

    public synchronized void setCredentialsProvider(g gVar) {
        this.credsProvider = gVar;
    }

    public synchronized void setHttpRequestRetryHandler(i iVar) {
        this.retryHandler = iVar;
    }

    public synchronized void setKeepAliveStrategy(C0496d dVar) {
        this.keepAliveStrategy = dVar;
    }

    public synchronized void setParams(S1.c cVar) {
        this.defaultParams = cVar;
    }

    @Deprecated
    public synchronized void setProxyAuthenticationHandler(x1.a aVar) {
        u1.e.c();
        throw null;
    }

    public synchronized void setProxyAuthenticationStrategy(b bVar) {
        this.proxyAuthStrategy = bVar;
    }

    @Deprecated
    public synchronized void setRedirectHandler(x1.j jVar) {
        this.redirectStrategy = new C0492a(11, false);
    }

    public synchronized void setRedirectStrategy(k kVar) {
        this.redirectStrategy = kVar;
    }

    public synchronized void setReuseStrategy(C0574a aVar) {
        this.reuseStrategy = aVar;
    }

    public synchronized void setRoutePlanner(C0502b bVar) {
        this.routePlanner = bVar;
    }

    @Deprecated
    public synchronized void setTargetAuthenticationHandler(x1.a aVar) {
        u1.e.c();
        throw null;
    }

    public synchronized void setTargetAuthenticationStrategy(b bVar) {
        this.targetAuthStrategy = bVar;
    }

    public synchronized void setUserTokenHandler(n nVar) {
        this.userTokenHandler = nVar;
    }

    public synchronized void addRequestInterceptor(j jVar, int i2) {
        getHttpProcessor();
        jVar.getClass();
        throw null;
    }

    public synchronized void addResponseInterceptor(l lVar, int i2) {
        getHttpProcessor();
        lVar.getClass();
        throw null;
    }

    public x1.l createClientRequestDirector(T1.e eVar, C0493a aVar, C0574a aVar2, C0496d dVar, C0502b bVar, T1.d dVar2, i iVar, k kVar, b bVar2, b bVar3, n nVar, S1.c cVar) {
        android.support.v4.media.session.b.v((Object) null, "Log");
        android.support.v4.media.session.b.v(eVar, "Request executor");
        android.support.v4.media.session.b.v(aVar, "Client connection manager");
        android.support.v4.media.session.b.v(aVar2, "Connection reuse strategy");
        android.support.v4.media.session.b.v(dVar, "Connection keep alive strategy");
        android.support.v4.media.session.b.v(bVar, "Route planner");
        android.support.v4.media.session.b.v(dVar2, "HTTP protocol processor");
        android.support.v4.media.session.b.v(iVar, "HTTP request retry handler");
        android.support.v4.media.session.b.v(kVar, "Redirect strategy");
        android.support.v4.media.session.b.v(bVar2, "Target authentication strategy");
        android.support.v4.media.session.b.v(bVar3, "Proxy authentication strategy");
        android.support.v4.media.session.b.v(nVar, "User token handler");
        android.support.v4.media.session.b.v(cVar, "HTTP parameters");
        u1.e.c();
        throw null;
    }
}
