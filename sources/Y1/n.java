package Y1;

import W1.c;
import W1.d;
import W1.f;
import W1.h;
import c2.o;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.TimeZone;

public final class n {

    /* renamed from: d  reason: collision with root package name */
    public static final String[] f6157d = {"Sat", "Sun", "Mon", "Tue", "Wed", "Thu", "Fri", "Sat"};

    /* renamed from: e  reason: collision with root package name */
    public static final String[] f6158e = {"Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec", "Jan"};

    /* renamed from: f  reason: collision with root package name */
    public static final TimeZone f6159f;
    public static final String[] g = {"EEE, dd MMM yyyy HH:mm:ss zzz", "EEE, dd-MMM-yy HH:mm:ss", "EEE MMM dd HH:mm:ss yyyy", "EEE, dd MMM yyyy HH:mm:ss", "EEE dd MMM yyyy HH:mm:ss zzz", "EEE dd MMM yyyy HH:mm:ss", "EEE MMM dd yyyy HH:mm:ss zzz", "EEE MMM dd yyyy HH:mm:ss", "EEE MMM-dd-yyyy HH:mm:ss zzz", "EEE MMM-dd-yyyy HH:mm:ss", "dd MMM yyyy HH:mm:ss zzz", "dd MMM yyyy HH:mm:ss", "dd-MMM-yy HH:mm:ss zzz", "dd-MMM-yy HH:mm:ss", "MMM dd HH:mm:ss yyyy zzz", "MMM dd HH:mm:ss yyyy", "EEE MMM dd HH:mm:ss yyyy zzz", "EEE, MMM dd HH:mm:ss yyyy zzz", "EEE, MMM dd HH:mm:ss yyyy", "EEE, dd-MMM-yy HH:mm:ss zzz", "EEE dd-MMM-yy HH:mm:ss zzz", "EEE dd-MMM-yy HH:mm:ss"};

    /* renamed from: h  reason: collision with root package name */
    public static final int f6160h = 3;

    /* renamed from: i  reason: collision with root package name */
    public static final SimpleDateFormat[] f6161i = new SimpleDateFormat[22];

    /* renamed from: a  reason: collision with root package name */
    public ArrayList f6162a = new ArrayList(20);

    /* renamed from: b  reason: collision with root package name */
    public int f6163b;

    /* renamed from: c  reason: collision with root package name */
    public final HashMap f6164c = new HashMap(32);

    /* JADX WARNING: type inference failed for: r2v2, types: [c2.c, java.lang.Object] */
    static {
        TimeZone timeZone = TimeZone.getTimeZone("GMT");
        f6159f = timeZone;
        Locale locale = Locale.US;
        ? obj = new Object();
        obj.f6327i = -1;
        obj.f6328j = -1;
        obj.f6329k = -1;
        obj.f6330l = null;
        obj.f6320a = "EEE, dd MMM yyyy HH:mm:ss 'GMT'";
        obj.f6331m = locale;
        obj.c(TimeZone.getDefault());
        timeZone.setID("GMT");
        obj.c(timeZone);
        for (int i2 = 0; i2 < f6160h; i2++) {
            SimpleDateFormat[] simpleDateFormatArr = f6161i;
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(g[i2], Locale.US);
            simpleDateFormatArr[i2] = simpleDateFormat;
            simpleDateFormat.setTimeZone(f6159f);
        }
        StringBuffer stringBuffer = new StringBuffer(32);
        GregorianCalendar gregorianCalendar = new GregorianCalendar(f6159f);
        gregorianCalendar.setTimeInMillis(0);
        int i3 = gregorianCalendar.get(7);
        int i4 = gregorianCalendar.get(5);
        int i5 = gregorianCalendar.get(2);
        int i6 = gregorianCalendar.get(1);
        int timeInMillis = (int) ((gregorianCalendar.getTimeInMillis() / 1000) % 86400);
        int i7 = timeInMillis % 60;
        int i8 = timeInMillis / 60;
        stringBuffer.append(f6157d[i3]);
        stringBuffer.append(", ");
        o.a(stringBuffer, i4);
        String[] strArr = f6158e;
        stringBuffer.append('-');
        stringBuffer.append(strArr[i5]);
        stringBuffer.append('-');
        o.a(stringBuffer, i6 / 100);
        o.a(stringBuffer, i6 % 100);
        stringBuffer.append(' ');
        o.a(stringBuffer, i8 / 60);
        stringBuffer.append(':');
        o.a(stringBuffer, i8 % 60);
        stringBuffer.append(':');
        o.a(stringBuffer, i7);
        stringBuffer.append(" GMT");
        new h(stringBuffer.toString().trim());
        Float f2 = new Float("1.0");
        Float f3 = new Float("0.0");
        c2.n nVar = new c2.n();
        nVar.c((String) null, f2);
        nVar.c("1.0", f2);
        nVar.c("1", f2);
        nVar.c("0.9", new Float("0.9"));
        nVar.c("0.8", new Float("0.8"));
        nVar.c("0.7", new Float("0.7"));
        nVar.c("0.66", new Float("0.66"));
        nVar.c("0.6", new Float("0.6"));
        nVar.c("0.5", new Float("0.5"));
        nVar.c("0.4", new Float("0.4"));
        nVar.c("0.33", new Float("0.33"));
        nVar.c("0.3", new Float("0.3"));
        nVar.c("0.2", new Float("0.2"));
        nVar.c("0.1", new Float("0.1"));
        nVar.c("0", f3);
        nVar.c("0.0", f3);
    }

    public n() {
        SimpleDateFormat[] simpleDateFormatArr = new SimpleDateFormat[f6161i.length];
    }

    public final void a(c cVar, c cVar2) {
        if (cVar2 != null) {
            if (!(cVar instanceof d)) {
                cVar = q.f6180f.D0(cVar);
            }
            c cVar3 = cVar;
            HashMap hashMap = this.f6164c;
            m mVar = (m) hashMap.get(cVar3);
            m mVar2 = null;
            if (mVar != null) {
                while (mVar != null && mVar.g == this.f6163b) {
                    mVar2 = mVar;
                    mVar = mVar.f6155e;
                }
            }
            m mVar3 = mVar2;
            if (mVar != null) {
                m.a(mVar, cVar2, -1, this.f6163b);
                return;
            }
            m mVar4 = new m(cVar3, cVar2, -1, this.f6163b);
            if (mVar3 != null) {
                mVar4.f6156f = mVar3;
                mVar3.f6155e = mVar4;
            } else {
                hashMap.put(mVar4.f6151a, mVar4);
            }
            this.f6162a.add(mVar4);
            return;
        }
        throw new IllegalArgumentException("null value");
    }

    public final void b() {
        int i2 = this.f6163b + 1;
        this.f6163b = i2;
        if (i2 > 1000000) {
            this.f6163b = 0;
            int size = this.f6162a.size();
            while (true) {
                int i3 = size - 1;
                if (size > 0) {
                    m mVar = (m) this.f6162a.get(i3);
                    if (mVar != null) {
                        mVar.g = -1;
                    }
                    size = i3;
                } else {
                    return;
                }
            }
        }
    }

    public final void c() {
        ArrayList arrayList = this.f6162a;
        if (arrayList != null) {
            int size = arrayList.size();
            while (true) {
                int i2 = size - 1;
                if (size <= 0) {
                    break;
                }
                m mVar = (m) this.f6162a.get(i2);
                if (mVar != null) {
                    this.f6164c.remove(mVar.f6151a);
                    mVar.f6151a = null;
                    mVar.f6152b = null;
                    mVar.f6155e = null;
                    mVar.f6156f = null;
                    mVar.f6153c = null;
                }
                size = i2;
            }
        }
        this.f6162a = null;
    }

    public final void d(d dVar, d dVar2) {
        e(dVar, dVar2, -1);
    }

    public final void e(d dVar, h hVar, long j2) {
        if (hVar == null) {
            g(dVar);
            return;
        }
        boolean z2 = dVar instanceof d;
        c cVar = dVar;
        if (!z2) {
            cVar = q.f6180f.D0(dVar);
        }
        c cVar2 = cVar;
        HashMap hashMap = this.f6164c;
        m mVar = (m) hashMap.get(cVar2);
        if (mVar != null) {
            m.a(mVar, hVar, j2, this.f6163b);
            for (m mVar2 = mVar.f6155e; mVar2 != null; mVar2 = mVar2.f6155e) {
                mVar2.g = -1;
            }
            return;
        }
        m mVar3 = new m(cVar2, hVar, j2, this.f6163b);
        this.f6162a.add(mVar3);
        hashMap.put(mVar3.f6151a, mVar3);
    }

    public final void f(d dVar, String str) {
        e(dVar, p.f6177f.E0(str), -1);
    }

    public final void g(d dVar) {
        m mVar = (m) this.f6164c.get(dVar);
        if (mVar != null) {
            while (mVar != null) {
                mVar.g = -1;
                mVar = mVar.f6155e;
            }
        }
    }

    public final String toString() {
        try {
            StringBuffer stringBuffer = new StringBuffer();
            for (int i2 = 0; i2 < this.f6162a.size(); i2++) {
                m mVar = (m) this.f6162a.get(i2);
                if (mVar != null && mVar.g == this.f6163b) {
                    String c3 = f.c(mVar.f6151a);
                    if (c3 != null) {
                        stringBuffer.append(c3);
                    }
                    stringBuffer.append(": ");
                    String b3 = mVar.b();
                    if (b3 != null) {
                        stringBuffer.append(b3);
                    }
                    stringBuffer.append("\r\n");
                }
            }
            stringBuffer.append("\r\n");
            return stringBuffer.toString();
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }
}
