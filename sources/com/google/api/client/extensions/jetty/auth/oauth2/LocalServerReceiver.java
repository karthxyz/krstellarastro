package com.google.api.client.extensions.jetty.auth.oauth2;

import S0.b;
import T1.g;
import W1.d;
import Y1.B;
import Y1.C0518c;
import Y1.D;
import Y1.f;
import Y1.h;
import Y1.i;
import Y1.j;
import Y1.n;
import Y1.q;
import Y1.z;
import c2.k;
import c2.o;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.api.client.extensions.java6.auth.oauth2.VerificationCodeReceiver;
import com.google.api.client.http.HttpStatusCodes;
import com.google.api.client.util.Throwables;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.Semaphore;
import org.mortbay.jetty.handler.a;
import org.mortbay.jetty.handler.c;

public final class LocalServerReceiver implements VerificationCodeReceiver {
    private static final String CALLBACK_PATH = "/Callback";
    private static final String LOCALHOST = "localhost";
    /* access modifiers changed from: private */
    public final String callbackPath;
    String code;
    String error;
    /* access modifiers changed from: private */
    public String failureLandingPageUrl;
    private final String host;
    private int port;
    private D server;
    /* access modifiers changed from: private */
    public String successLandingPageUrl;
    final Semaphore waitUnlessSignaled;

    public static final class Builder {
        private String callbackPath = LocalServerReceiver.CALLBACK_PATH;
        private String failureLandingPageUrl;
        private String host = LocalServerReceiver.LOCALHOST;
        private int port = -1;
        private String successLandingPageUrl;

        public LocalServerReceiver build() {
            return new LocalServerReceiver(this.host, this.port, this.callbackPath, this.successLandingPageUrl, this.failureLandingPageUrl);
        }

        public String getCallbackPath() {
            return this.callbackPath;
        }

        public String getHost() {
            return this.host;
        }

        public int getPort() {
            return this.port;
        }

        public Builder setCallbackPath(String str) {
            this.callbackPath = str;
            return this;
        }

        public Builder setHost(String str) {
            this.host = str;
            return this;
        }

        public Builder setLandingPages(String str, String str2) {
            this.successLandingPageUrl = str;
            this.failureLandingPageUrl = str2;
            return this;
        }

        public Builder setPort(int i2) {
            this.port = i2;
            return this;
        }
    }

    public class CallbackHandler extends a {
        public CallbackHandler() {
        }

        /* JADX WARNING: type inference failed for: r0v11, types: [java.io.ByteArrayOutputStream, c2.b] */
        /* JADX WARNING: type inference failed for: r5v4, types: [java.io.PrintWriter, Y1.g] */
        private void writeLandingHtml(b bVar) {
            PrintWriter printWriter;
            String stringBuffer;
            d dVar;
            String str;
            d dVar2;
            B b3 = (B) bVar;
            b3.f6078a.getClass();
            b3.f6079b = HttpStatusCodes.STATUS_CODE_OK;
            b3.f6080c = null;
            b3.i("text/html");
            int i2 = b3.f6084h;
            if (i2 == -1) {
                printWriter = B.f6076j;
            } else if (i2 == 0 || i2 == 2) {
                if (b3.f6085i == null) {
                    String str2 = b3.f6083f;
                    j jVar = b3.f6078a;
                    if (str2 == null) {
                        if (b3.f6081d != null) {
                            str2 = null;
                        }
                        if (str2 == null) {
                            str2 = o.f6355a;
                        }
                        jVar.getClass();
                        if (b3.f6084h == 0 && !b3.c()) {
                            n nVar = jVar.n;
                            if (str2 != null) {
                                b3.f6083f = str2;
                                String str3 = b3.g;
                                if (str3 != null) {
                                    int indexOf = str3.indexOf(59);
                                    if (indexOf < 0) {
                                        b3.g = null;
                                        d dVar3 = b3.f6082e;
                                        if (dVar3 != null) {
                                            String str4 = b3.f6083f;
                                            HashMap hashMap = dVar3.f6070v;
                                            if (hashMap == null) {
                                                dVar2 = null;
                                            } else {
                                                dVar2 = (d) hashMap.get(str4);
                                            }
                                            if (dVar2 != null) {
                                                b3.g = dVar2.toString();
                                                nVar.d(q.f6183j, dVar2);
                                            }
                                        }
                                        if (b3.g == null) {
                                            StringBuffer stringBuffer2 = new StringBuffer();
                                            stringBuffer2.append(b3.f6081d);
                                            stringBuffer2.append("; charset=");
                                            stringBuffer2.append(k.a(b3.f6083f));
                                            String stringBuffer3 = stringBuffer2.toString();
                                            b3.g = stringBuffer3;
                                            nVar.f(q.f6183j, stringBuffer3);
                                        }
                                    } else {
                                        int indexOf2 = b3.g.indexOf("charset=", indexOf);
                                        if (indexOf2 < 0) {
                                            StringBuffer stringBuffer4 = new StringBuffer();
                                            stringBuffer4.append(b3.g);
                                            stringBuffer4.append("; charset=");
                                            stringBuffer4.append(k.a(b3.f6083f));
                                            stringBuffer = stringBuffer4.toString();
                                        } else {
                                            int i3 = indexOf2 + 8;
                                            int indexOf3 = b3.g.indexOf(" ", i3);
                                            if (indexOf3 < 0) {
                                                StringBuffer stringBuffer5 = new StringBuffer();
                                                stringBuffer5.append(b3.g.substring(0, i3));
                                                stringBuffer5.append(k.a(b3.f6083f));
                                                stringBuffer = stringBuffer5.toString();
                                            } else {
                                                StringBuffer stringBuffer6 = new StringBuffer();
                                                stringBuffer6.append(b3.g.substring(0, i3));
                                                stringBuffer6.append(k.a(b3.f6083f));
                                                stringBuffer6.append(b3.g.substring(indexOf3));
                                                stringBuffer = stringBuffer6.toString();
                                            }
                                        }
                                        b3.g = stringBuffer;
                                        dVar = q.f6183j;
                                        str = b3.g;
                                    }
                                }
                            } else if (b3.f6083f != null) {
                                b3.f6083f = null;
                                d dVar4 = b3.f6082e;
                                if (dVar4 != null) {
                                    nVar.d(q.f6183j, dVar4);
                                } else {
                                    dVar = q.f6183j;
                                    str = b3.f6081d;
                                }
                            }
                            nVar.f(dVar, str);
                        }
                    }
                    if (jVar.f6138p == null) {
                        jVar.f6138p = new h(jVar);
                    }
                    if (jVar.f6139q == null) {
                        jVar.f6139q = new i(jVar);
                        jVar.f6140r = new PrintWriter(jVar.f6139q);
                    }
                    i iVar = jVar.f6139q;
                    h hVar = iVar.f6122c;
                    if (str2 == null || o.f6355a.equalsIgnoreCase(str2)) {
                        iVar.f6123d = 1;
                    } else if ("UTF-8".equalsIgnoreCase(str2)) {
                        iVar.f6123d = 2;
                    } else {
                        iVar.f6123d = 0;
                        String str5 = hVar.g;
                        if (str5 == null || !str5.equalsIgnoreCase(str2)) {
                            hVar.f6118i = null;
                        }
                    }
                    hVar.g = str2;
                    if (hVar.f6120o == null) {
                        byte[] bArr = C0518c.f6096s;
                        hVar.f6120o = new ByteArrayOutputStream(UserVerificationMethods.USER_VERIFY_NONE);
                    }
                    b3.f6085i = jVar.f6140r;
                }
                b3.f6084h = 2;
                printWriter = b3.f6085i;
            } else {
                throw new IllegalStateException("STREAM");
            }
            printWriter.println("<html>");
            printWriter.println("<head><title>OAuth 2.0 Authentication Token Received</title></head>");
            printWriter.println("<body>");
            printWriter.println("Received verification code. You may now close this window.");
            printWriter.println("</body>");
            printWriter.println("</html>");
            printWriter.flush();
        }

        public void handle(String str, S0.a aVar, b bVar, int i2) {
            String access$200;
            B b3;
            if (LocalServerReceiver.this.callbackPath.equals(str)) {
                try {
                    ((z) aVar).f6239a = true;
                    z zVar = (z) aVar;
                    LocalServerReceiver.this.error = zVar.b("error");
                    LocalServerReceiver.this.code = zVar.b("code");
                    LocalServerReceiver localServerReceiver = LocalServerReceiver.this;
                    if (localServerReceiver.error != null || localServerReceiver.successLandingPageUrl == null) {
                        LocalServerReceiver localServerReceiver2 = LocalServerReceiver.this;
                        if (localServerReceiver2.error == null || localServerReceiver2.failureLandingPageUrl == null) {
                            writeLandingHtml(bVar);
                            ((B) bVar).f6078a.c();
                            LocalServerReceiver.this.waitUnlessSignaled.release();
                        }
                        access$200 = LocalServerReceiver.this.failureLandingPageUrl;
                        b3 = (B) bVar;
                    } else {
                        access$200 = LocalServerReceiver.this.successLandingPageUrl;
                        b3 = (B) bVar;
                    }
                    b3.h(access$200);
                    ((B) bVar).f6078a.c();
                    LocalServerReceiver.this.waitUnlessSignaled.release();
                } catch (Throwable th) {
                    LocalServerReceiver.this.waitUnlessSignaled.release();
                    throw th;
                }
            }
        }
    }

    public LocalServerReceiver() {
        this(LOCALHOST, -1, CALLBACK_PATH, (String) null, (String) null);
    }

    public String getCallbackPath() {
        return this.callbackPath;
    }

    public String getHost() {
        return this.host;
    }

    public int getPort() {
        return this.port;
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [Y1.D, org.mortbay.jetty.handler.d, java.lang.Object, org.mortbay.component.a] */
    /* JADX WARNING: type inference failed for: r5v7, types: [org.mortbay.component.a, org.mortbay.jetty.handler.c, org.mortbay.jetty.handler.a] */
    public String getRedirectUri() {
        int i2 = this.port;
        if (i2 == -1) {
            i2 = 0;
        }
        ? aVar = new org.mortbay.component.a();
        g gVar = new g(23);
        aVar.g = gVar;
        aVar.f6091i = true;
        aVar.f6092j = new C.j(28);
        aVar.f6093o = new ArrayList();
        aVar.setServer(aVar);
        Z1.b bVar = new Z1.b();
        bVar.f6276q = i2;
        Z1.b[] bVarArr = {bVar};
        bVarArr[0].f6273j = aVar;
        Z1.b[] bVarArr2 = aVar.f6090f;
        synchronized (gVar) {
            gVar.o(aVar, bVarArr2, bVarArr, "connector");
        }
        aVar.f6090f = bVarArr;
        this.server = aVar;
        Z1.b bVar2 = bVarArr[0];
        bVar2.f6275p = this.host;
        a callbackHandler = new CallbackHandler();
        a aVar2 = aVar.f6530c;
        if (aVar2 == null) {
            aVar.f(callbackHandler);
        } else if (aVar2 instanceof c) {
            c cVar = (c) aVar2;
            a[] aVarArr = cVar.f6529c;
            Class<f> cls = c.f6528d;
            if (cls == null) {
                c.f();
                cls = f.class;
                c.f6528d = cls;
            }
            cVar.g((a[]) c2.h.h(aVarArr, callbackHandler, cls));
        } else {
            ? aVar3 = new org.mortbay.component.a();
            aVar3.g(new a[]{aVar.f6530c, callbackHandler});
            aVar.f(aVar3);
        }
        try {
            this.server.start();
            this.port = bVar2.l();
            return "http://" + bVar2.f6275p + ":" + this.port + this.callbackPath;
        } catch (Exception e2) {
            Throwables.propagateIfPossible(e2);
            throw new IOException(e2);
        }
    }

    public void stop() {
        this.waitUnlessSignaled.release();
        D d2 = this.server;
        if (d2 != null) {
            try {
                d2.stop();
                this.server = null;
            } catch (Exception e2) {
                Throwables.propagateIfPossible(e2);
                throw new IOException(e2);
            }
        }
    }

    public String waitForCode() {
        this.waitUnlessSignaled.acquireUninterruptibly();
        if (this.error == null) {
            return this.code;
        }
        throw new IOException(com.google.common.math.a.j(new StringBuilder("User authorization failed ("), this.error, ")"));
    }

    public LocalServerReceiver(String str, int i2, String str2, String str3) {
        this(str, i2, CALLBACK_PATH, str2, str3);
    }

    public LocalServerReceiver(String str, int i2, String str2, String str3, String str4) {
        this.waitUnlessSignaled = new Semaphore(0);
        this.host = str;
        this.port = i2;
        this.callbackPath = str2;
        this.successLandingPageUrl = str3;
        this.failureLandingPageUrl = str4;
    }
}
