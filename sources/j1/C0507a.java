package J1;

import A.a;
import K1.C0510b;
import android.support.v4.media.session.b;
import com.google.common.net.HttpHeaders;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import u1.e;

/* renamed from: J1.a  reason: case insensitive filesystem */
public abstract class C0507a implements j {

    /* renamed from: a  reason: collision with root package name */
    public static final String[] f6019a;

    static {
        String[] strArr = {"ac", "co", "com", "ed", "edu", "go", "gouv", "gov", "info", "lg", "ne", "net", "or", "org"};
        f6019a = strArr;
        Arrays.sort(strArr);
    }

    public C0507a() {
        e.c();
        throw null;
    }

    public static boolean b(String str, String str2, boolean z2) {
        if (str == null) {
            return false;
        }
        Locale locale = Locale.ROOT;
        String lowerCase = str.toLowerCase(locale);
        String lowerCase2 = str2.toLowerCase(locale);
        String[] split = lowerCase2.split("\\.");
        if (split.length < 3 || !split[0].endsWith("*") || (z2 && split.length == 3 && split[2].length() == 2 && Arrays.binarySearch(f6019a, split[1]) >= 0)) {
            return lowerCase.equals(lowerCase2);
        }
        String str3 = split[0];
        if (str3.length() > 1) {
            String substring = str3.substring(0, str3.length() - 1);
            String substring2 = lowerCase2.substring(str3.length());
            String substring3 = lowerCase.substring(substring.length());
            if (!lowerCase.startsWith(substring) || !substring3.endsWith(substring2)) {
                return false;
            }
        } else if (!lowerCase.endsWith(lowerCase2.substring(1))) {
            return false;
        }
        if (z2) {
            int i2 = 0;
            for (int i3 = 0; i3 < lowerCase.length(); i3++) {
                if (lowerCase.charAt(i3) == '.') {
                    i2++;
                }
            }
            int i4 = 0;
            for (int i5 = 0; i5 < lowerCase2.length(); i5++) {
                if (lowerCase2.charAt(i5) == '.') {
                    i4++;
                }
            }
            if (i2 != i4) {
                return false;
            }
        }
        return true;
    }

    public static void e(String str, String[] strArr, String[] strArr2, boolean z2) {
        String str2;
        String str3;
        String str4;
        List<String> list = null;
        if (strArr == null || strArr.length <= 0) {
            str2 = null;
        } else {
            str2 = strArr[0];
        }
        if (strArr2 != null && strArr2.length > 0) {
            list = Arrays.asList(strArr2);
        }
        if (C0510b.a(str)) {
            str3 = d.d(str.toLowerCase(Locale.ROOT));
        } else {
            str3 = str;
        }
        if (list != null) {
            for (String str5 : list) {
                if (C0510b.a(str5)) {
                    str5 = d.d(str5);
                }
                if (b(str3, str5, z2)) {
                    return;
                }
            }
            throw new SSLException("Certificate for <" + str + "> doesn't match any of the subject alternative names: " + list);
        } else if (str2 != null) {
            if (C0510b.a(str2)) {
                str4 = d.d(str2);
            } else {
                str4 = str2;
            }
            if (!b(str3, str4, z2)) {
                throw new SSLException("Certificate for <" + str + "> doesn't match common name of the certificate subject: " + str2);
            }
        } else {
            throw new SSLException(a.s("Certificate subject for <", str, "> doesn't contain a common name and does not have alternative names"));
        }
    }

    /* JADX WARNING: type inference failed for: r7v7, types: [java.lang.Object[]] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void c(java.lang.String r6, java.security.cert.X509Certificate r7) {
        /*
            r5 = this;
            java.util.List r0 = J1.d.c(r7)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.regex.Pattern r2 = K1.C0510b.f6029a
            java.util.regex.Matcher r2 = r2.matcher(r6)
            boolean r2 = r2.matches()
            if (r2 != 0) goto L_0x0037
            boolean r2 = K1.C0510b.a(r6)
            if (r2 == 0) goto L_0x001c
            goto L_0x0037
        L_0x001c:
            java.util.Iterator r0 = r0.iterator()
        L_0x0020:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x0052
            java.lang.Object r2 = r0.next()
            J1.i r2 = (J1.i) r2
            int r3 = r2.f6025b
            r4 = 2
            if (r3 != r4) goto L_0x0020
            java.lang.String r2 = r2.f6024a
            r1.add(r2)
            goto L_0x0020
        L_0x0037:
            java.util.Iterator r0 = r0.iterator()
        L_0x003b:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x0052
            java.lang.Object r2 = r0.next()
            J1.i r2 = (J1.i) r2
            int r3 = r2.f6025b
            r4 = 7
            if (r3 != r4) goto L_0x003b
            java.lang.String r2 = r2.f6024a
            r1.add(r2)
            goto L_0x003b
        L_0x0052:
            javax.security.auth.x500.X500Principal r7 = r7.getSubjectX500Principal()
            java.lang.String r0 = "RFC2253"
            java.lang.String r7 = r7.getName(r0)
            java.lang.String r7 = J1.d.b(r7)
            r0 = 0
            if (r7 == 0) goto L_0x006a
            r2 = 1
            java.lang.String[] r2 = new java.lang.String[r2]
            r3 = 0
            r2[r3] = r7
            goto L_0x006b
        L_0x006a:
            r2 = r0
        L_0x006b:
            boolean r7 = r1.isEmpty()
            if (r7 != 0) goto L_0x007e
            int r7 = r1.size()
            java.lang.String[] r7 = new java.lang.String[r7]
            java.lang.Object[] r7 = r1.toArray(r7)
            r0 = r7
            java.lang.String[] r0 = (java.lang.String[]) r0
        L_0x007e:
            r5.a(r6, r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: J1.C0507a.c(java.lang.String, java.security.cert.X509Certificate):void");
    }

    public final void d(String str, SSLSocket sSLSocket) {
        b.v(str, HttpHeaders.HOST);
        SSLSession session = sSLSocket.getSession();
        if (session == null) {
            sSLSocket.getInputStream().available();
            session = sSLSocket.getSession();
            if (session == null) {
                sSLSocket.startHandshake();
                session = sSLSocket.getSession();
            }
        }
        c(str, (X509Certificate) session.getPeerCertificates()[0]);
    }

    public final boolean verify(String str, SSLSession sSLSession) {
        try {
            c(str, (X509Certificate) sSLSession.getPeerCertificates()[0]);
            return true;
        } catch (SSLException unused) {
            throw null;
        }
    }
}
