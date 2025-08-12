package a2;

import c2.c;
import java.util.TimeZone;

public final class d implements c {

    /* renamed from: c  reason: collision with root package name */
    public static final c f6294c;

    /* renamed from: d  reason: collision with root package name */
    public static final boolean f6295d;

    /* renamed from: a  reason: collision with root package name */
    public String f6296a;

    /* renamed from: b  reason: collision with root package name */
    public StringBuffer f6297b;

    /* JADX WARNING: type inference failed for: r0v4, types: [c2.c, java.lang.Object] */
    static {
        boolean z2;
        if (System.getProperty("DEBUG", (String) null) != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        f6295d = z2;
        try {
            ? obj = new Object();
            obj.f6327i = -1;
            obj.f6328j = -1;
            obj.f6329k = -1;
            obj.f6330l = null;
            obj.f6331m = null;
            obj.f6320a = "yyyy-MM-dd HH:mm:ss";
            obj.c(TimeZone.getDefault());
            f6294c = obj;
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void a(Object obj, String str) {
        if (f6295d) {
            c cVar = f6294c;
            String b3 = cVar.b();
            int i2 = cVar.f6329k;
            synchronized (this.f6297b) {
                g(b3, i2, ":DBUG:");
                c(obj, str, (String) null);
                System.err.println(this.f6297b.toString());
            }
        }
    }

    public final void b(String str, Throwable th) {
        if (f6295d) {
            c cVar = f6294c;
            String b3 = cVar.b();
            int i2 = cVar.f6329k;
            synchronized (this.f6297b) {
                g(b3, i2, ":DBUG:");
                d(str);
                e(th);
                System.err.println(this.f6297b.toString());
            }
        }
    }

    public final void c(Object obj, String str, String str2) {
        int i2;
        int i3 = -1;
        if (str == null) {
            i2 = -1;
        } else {
            i2 = str.indexOf("{}");
        }
        if (i2 >= 0) {
            i3 = str.indexOf("{}", i2 + 2);
        }
        StringBuffer stringBuffer = this.f6297b;
        if (i2 >= 0) {
            d(str.substring(0, i2));
            if (obj == null) {
                obj = "null";
            }
            d(String.valueOf(obj));
            int i4 = i2 + 2;
            if (i3 >= 0) {
                d(str.substring(i4, i3));
                if (str2 == null) {
                    str2 = "null";
                }
                d(str2);
                d(str.substring(i3 + 2));
                return;
            }
            d(str.substring(i4));
            if (str2 == null) {
                return;
            }
        } else {
            d(str);
            if (obj != null) {
                stringBuffer.append(' ');
                d(String.valueOf(obj));
            }
            if (str2 == null) {
                return;
            }
        }
        stringBuffer.append(' ');
        d(str2);
    }

    public final void d(String str) {
        StringBuffer stringBuffer = this.f6297b;
        if (str == null) {
            stringBuffer.append("null");
            return;
        }
        for (int i2 = 0; i2 < str.length(); i2++) {
            char charAt = str.charAt(i2);
            if (Character.isISOControl(charAt)) {
                if (charAt == 10) {
                    charAt = '|';
                } else if (charAt == 13) {
                    charAt = '<';
                } else {
                    charAt = '?';
                }
            }
            stringBuffer.append(charAt);
        }
    }

    public final void e(Throwable th) {
        StringBuffer stringBuffer = this.f6297b;
        stringBuffer.append(10);
        d(th.toString());
        StackTraceElement[] stackTrace = th.getStackTrace();
        int i2 = 0;
        while (stackTrace != null && i2 < stackTrace.length) {
            stringBuffer.append("\n\tat ");
            d(stackTrace[i2].toString());
            i2++;
        }
    }

    public final void f(Object obj, String str, String str2) {
        c cVar = f6294c;
        String b3 = cVar.b();
        int i2 = cVar.f6329k;
        synchronized (this.f6297b) {
            g(b3, i2, ":INFO:");
            c(obj, str, str2);
            System.err.println(this.f6297b.toString());
        }
    }

    public final void g(String str, int i2, String str2) {
        String str3;
        StringBuffer stringBuffer = this.f6297b;
        stringBuffer.setLength(0);
        stringBuffer.append(str);
        if (i2 > 99) {
            stringBuffer.append('.');
        } else {
            if (i2 > 9) {
                str3 = ".0";
            } else {
                str3 = ".00";
            }
            stringBuffer.append(str3);
        }
        stringBuffer.append(i2);
        stringBuffer.append(str2);
        stringBuffer.append(this.f6296a);
        stringBuffer.append(':');
    }

    public final void h(Object obj, String str) {
        c cVar = f6294c;
        String b3 = cVar.b();
        int i2 = cVar.f6329k;
        synchronized (this.f6297b) {
            g(b3, i2, ":WARN:");
            c(obj, str, (String) null);
            System.err.println(this.f6297b.toString());
        }
    }

    public final void i(String str, Throwable th) {
        c cVar = f6294c;
        String b3 = cVar.b();
        int i2 = cVar.f6329k;
        synchronized (this.f6297b) {
            g(b3, i2, ":WARN:");
            d(str);
            e(th);
            System.err.println(this.f6297b.toString());
        }
    }

    public final String toString() {
        StringBuffer stringBuffer = new StringBuffer("STDERR");
        stringBuffer.append(this.f6296a);
        return stringBuffer.toString();
    }
}
