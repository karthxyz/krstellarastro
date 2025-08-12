package c2;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

public class c {

    /* renamed from: a  reason: collision with root package name */
    public String f6320a;

    /* renamed from: b  reason: collision with root package name */
    public String f6321b;

    /* renamed from: c  reason: collision with root package name */
    public SimpleDateFormat f6322c;

    /* renamed from: d  reason: collision with root package name */
    public String f6323d;

    /* renamed from: e  reason: collision with root package name */
    public SimpleDateFormat f6324e;

    /* renamed from: f  reason: collision with root package name */
    public String f6325f;
    public String g;

    /* renamed from: h  reason: collision with root package name */
    public String f6326h;

    /* renamed from: i  reason: collision with root package name */
    public long f6327i;

    /* renamed from: j  reason: collision with root package name */
    public long f6328j;

    /* renamed from: k  reason: collision with root package name */
    public int f6329k;

    /* renamed from: l  reason: collision with root package name */
    public String f6330l;

    /* renamed from: m  reason: collision with root package name */
    public Locale f6331m;

    public final synchronized String a(long j2) {
        String stringBuffer;
        long j3 = j2 / 1000;
        long j4 = this.f6328j;
        if (j3 >= j4) {
            if (j4 <= 0 || j3 <= 3600 + j4) {
                if (j4 == j3) {
                    return this.f6330l;
                }
                Date date = new Date(j2);
                long j5 = j3 / 60;
                if (this.f6327i != j5) {
                    this.f6327i = j5;
                    String format = this.f6324e.format(date);
                    this.f6325f = format;
                    int indexOf = format.indexOf("ss");
                    this.g = this.f6325f.substring(0, indexOf);
                    this.f6326h = this.f6325f.substring(indexOf + 2);
                }
                this.f6328j = j3;
                StringBuffer stringBuffer2 = new StringBuffer(this.f6325f.length());
                synchronized (stringBuffer2) {
                    try {
                        stringBuffer2.append(this.g);
                        int i2 = (int) (j3 % 60);
                        if (i2 < 10) {
                            stringBuffer2.append('0');
                        }
                        stringBuffer2.append(i2);
                        stringBuffer2.append(this.f6326h);
                        stringBuffer = stringBuffer2.toString();
                        this.f6330l = stringBuffer;
                    } catch (Throwable th) {
                        while (true) {
                            throw th;
                        }
                    }
                }
                return stringBuffer;
            }
        }
        return this.f6322c.format(new Date(j2));
    }

    public final String b() {
        long currentTimeMillis = System.currentTimeMillis();
        this.f6329k = (int) (currentTimeMillis % 1000);
        return a(currentTimeMillis);
    }

    public final void c(TimeZone timeZone) {
        char c3;
        String str = this.f6320a;
        int indexOf = str.indexOf("ZZZ");
        if (indexOf >= 0) {
            String substring = str.substring(0, indexOf);
            String substring2 = str.substring(indexOf + 3);
            int rawOffset = timeZone.getRawOffset();
            StringBuffer stringBuffer = new StringBuffer(str.length() + 10);
            stringBuffer.append(substring);
            stringBuffer.append("'");
            if (rawOffset >= 0) {
                c3 = '+';
            } else {
                rawOffset = -rawOffset;
                c3 = '-';
            }
            stringBuffer.append(c3);
            int i2 = rawOffset / 60000;
            int i3 = i2 / 60;
            int i4 = i2 % 60;
            if (i3 < 10) {
                stringBuffer.append('0');
            }
            stringBuffer.append(i3);
            if (i4 < 10) {
                stringBuffer.append('0');
            }
            stringBuffer.append(i4);
            stringBuffer.append('\'');
            stringBuffer.append(substring2);
            str = stringBuffer.toString();
        }
        this.f6321b = str;
        if (this.f6321b.indexOf("ss.SSS") < 0) {
            int indexOf2 = this.f6321b.indexOf("ss");
            String substring3 = this.f6321b.substring(0, indexOf2);
            String substring4 = this.f6321b.substring(indexOf2 + 2);
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append(substring3);
            stringBuffer2.append("'ss'");
            stringBuffer2.append(substring4);
            this.f6323d = stringBuffer2.toString();
            Locale locale = this.f6331m;
            if (locale != null) {
                this.f6322c = new SimpleDateFormat(this.f6321b, locale);
                this.f6324e = new SimpleDateFormat(this.f6323d, locale);
            } else {
                this.f6322c = new SimpleDateFormat(this.f6321b);
                this.f6324e = new SimpleDateFormat(this.f6323d);
            }
            this.f6322c.setTimeZone(timeZone);
            this.f6324e.setTimeZone(timeZone);
            this.f6328j = -1;
            this.f6327i = -1;
            return;
        }
        throw new IllegalStateException("ms not supported");
    }
}
