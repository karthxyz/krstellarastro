package Y1;

import C0.m;
import W1.d;
import a2.b;
import c2.o;
import com.google.api.client.http.UrlEncodedParser;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.MissingResourceException;
import java.util.ResourceBundle;

public abstract class y {

    /* renamed from: a  reason: collision with root package name */
    public static int f6225a = 15;

    /* renamed from: b  reason: collision with root package name */
    public static final m f6226b;

    /* renamed from: c  reason: collision with root package name */
    public static final d f6227c;

    /* renamed from: d  reason: collision with root package name */
    public static final d f6228d;

    /* renamed from: e  reason: collision with root package name */
    public static final d f6229e;

    /* renamed from: f  reason: collision with root package name */
    public static final d f6230f;
    public static final d g = new d("text/html; charset=iso-8859-1", 7);

    /* renamed from: h  reason: collision with root package name */
    public static final d f6231h = new d("text/plain; charset=iso-8859-1", 8);

    /* renamed from: i  reason: collision with root package name */
    public static final d f6232i = new d("text/xml; charset=iso-8859-1", 9);

    /* renamed from: j  reason: collision with root package name */
    public static final d f6233j = new d("text/html; charset=utf-8", 10);

    /* renamed from: k  reason: collision with root package name */
    public static final d f6234k = new d("text/plain; charset=utf-8", 11);

    /* renamed from: l  reason: collision with root package name */
    public static final d f6235l = new d("text/xml; charset=utf-8", 12);

    /* renamed from: m  reason: collision with root package name */
    public static final d f6236m;
    public static final d n;

    /* renamed from: o  reason: collision with root package name */
    public static final HashMap f6237o = new HashMap();

    /* renamed from: p  reason: collision with root package name */
    public static final HashMap f6238p = new HashMap();

    static {
        int i2;
        char[] cArr;
        char[] cArr2;
        char c3;
        m mVar = new m();
        f6226b = mVar;
        mVar.q(1, UrlEncodedParser.CONTENT_TYPE);
        mVar.q(2, "message/http");
        f6227c = mVar.q(3, "multipart/byteranges");
        f6228d = mVar.q(4, "text/html");
        f6229e = mVar.q(5, "text/plain");
        f6230f = mVar.q(6, "text/xml");
        f6236m = mVar.q(13, "text/json");
        n = mVar.q(14, "text/json;charset=UTF-8");
        try {
            ResourceBundle bundle = ResourceBundle.getBundle("org/mortbay/jetty/mime");
            Enumeration<String> keys = bundle.getKeys();
            while (keys.hasMoreElements()) {
                String nextElement = keys.nextElement();
                String string = bundle.getString(nextElement);
                HashMap hashMap = f6237o;
                String str = o.f6355a;
                int length = nextElement.length();
                while (true) {
                    i2 = length - 1;
                    cArr = o.f6356b;
                    if (length <= 0) {
                        cArr2 = null;
                        break;
                    }
                    char charAt = nextElement.charAt(i2);
                    if (charAt <= 127 && charAt != (c3 = cArr[charAt])) {
                        cArr2 = nextElement.toCharArray();
                        cArr2[i2] = c3;
                        break;
                    }
                    length = i2;
                }
                while (true) {
                    int i3 = i2 - 1;
                    if (i2 <= 0) {
                        break;
                    }
                    char c4 = cArr2[i3];
                    if (c4 <= 127) {
                        cArr2[i3] = cArr[c4];
                    }
                    i2 = i3;
                }
                if (cArr2 != null) {
                    nextElement = new String(cArr2);
                }
                hashMap.put(nextElement, a(string));
            }
        } catch (MissingResourceException e2) {
            b.g(e2.toString());
            b.c(e2);
        }
        try {
            ResourceBundle bundle2 = ResourceBundle.getBundle("org/mortbay/jetty/encoding");
            Enumeration<String> keys2 = bundle2.getKeys();
            while (keys2.hasMoreElements()) {
                d a3 = a(keys2.nextElement());
                f6238p.put(a3, bundle2.getString(a3.toString()));
            }
        } catch (MissingResourceException e3) {
            b.g(e3.toString());
            b.c(e3);
        }
        d dVar = f6228d;
        d dVar2 = g;
        dVar.D(dVar2, "ISO-8859-1");
        dVar.D(dVar2, "ISO_8859_1");
        dVar.D(dVar2, "iso-8859-1");
        d dVar3 = f6229e;
        d dVar4 = f6231h;
        dVar3.D(dVar4, "ISO-8859-1");
        dVar3.D(dVar4, "ISO_8859_1");
        dVar3.D(dVar4, "iso-8859-1");
        d dVar5 = f6230f;
        d dVar6 = f6232i;
        dVar5.D(dVar6, "ISO-8859-1");
        dVar5.D(dVar6, "ISO_8859_1");
        dVar5.D(dVar6, "iso-8859-1");
        d dVar7 = f6233j;
        dVar.D(dVar7, "UTF-8");
        dVar.D(dVar7, "UTF8");
        dVar.D(dVar7, "utf8");
        dVar.D(dVar7, "utf-8");
        d dVar8 = f6234k;
        dVar3.D(dVar8, "UTF-8");
        dVar3.D(dVar8, "UTF8");
        dVar3.D(dVar8, "utf-8");
        d dVar9 = f6235l;
        dVar5.D(dVar9, "UTF-8");
        dVar5.D(dVar9, "utf8");
        dVar5.D(dVar9, "UTF8");
        dVar5.D(dVar9, "utf-8");
        d dVar10 = f6236m;
        d dVar11 = n;
        dVar10.D(dVar11, "UTF-8");
        dVar10.D(dVar11, "utf8");
        dVar10.D(dVar11, "UTF8");
        dVar10.D(dVar11, "utf-8");
    }

    public static synchronized d a(String str) {
        d J2;
        synchronized (y.class) {
            m mVar = f6226b;
            J2 = mVar.J(str);
            if (J2 == null) {
                int i2 = f6225a;
                f6225a = i2 + 1;
                J2 = mVar.q(i2, str);
            }
        }
        return J2;
    }
}
