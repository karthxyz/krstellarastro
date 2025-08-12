package androidx.emoji2.text;

import C0.i;
import U.a;
import java.nio.ByteBuffer;

public final class u {

    /* renamed from: d  reason: collision with root package name */
    public static final ThreadLocal f3132d = new ThreadLocal();

    /* renamed from: a  reason: collision with root package name */
    public final int f3133a;

    /* renamed from: b  reason: collision with root package name */
    public final i f3134b;

    /* renamed from: c  reason: collision with root package name */
    public volatile int f3135c = 0;

    public u(i iVar, int i2) {
        this.f3134b = iVar;
        this.f3133a = i2;
    }

    public final int a(int i2) {
        a c3 = c();
        int a3 = c3.a(16);
        if (a3 == 0) {
            return 0;
        }
        ByteBuffer byteBuffer = (ByteBuffer) c3.f1780d;
        int i3 = a3 + c3.f1777a;
        return byteBuffer.getInt((i2 * 4) + byteBuffer.getInt(i3) + i3 + 4);
    }

    public final int b() {
        a c3 = c();
        int a3 = c3.a(16);
        if (a3 == 0) {
            return 0;
        }
        int i2 = a3 + c3.f1777a;
        return ((ByteBuffer) c3.f1780d).getInt(((ByteBuffer) c3.f1780d).getInt(i2) + i2);
    }

    /* JADX WARNING: type inference failed for: r1v3, types: [java.lang.Object, U.c] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final U.a c() {
        /*
            r4 = this;
            java.lang.ThreadLocal r0 = f3132d
            java.lang.Object r1 = r0.get()
            U.a r1 = (U.a) r1
            if (r1 != 0) goto L_0x0012
            U.a r1 = new U.a
            r1.<init>()
            r0.set(r1)
        L_0x0012:
            C0.i r0 = r4.f3134b
            java.lang.Object r0 = r0.f137c
            U.b r0 = (U.b) r0
            r2 = 6
            int r2 = r0.a(r2)
            if (r2 == 0) goto L_0x005d
            int r3 = r0.f1777a
            int r2 = r2 + r3
            java.lang.Object r3 = r0.f1780d
            java.nio.ByteBuffer r3 = (java.nio.ByteBuffer) r3
            int r3 = r3.getInt(r2)
            int r3 = r3 + r2
            int r3 = r3 + 4
            int r2 = r4.f3133a
            int r2 = r2 * 4
            int r2 = r2 + r3
            java.lang.Object r3 = r0.f1780d
            java.nio.ByteBuffer r3 = (java.nio.ByteBuffer) r3
            int r3 = r3.getInt(r2)
            int r3 = r3 + r2
            java.lang.Object r0 = r0.f1780d
            java.nio.ByteBuffer r0 = (java.nio.ByteBuffer) r0
            r1.f1780d = r0
            if (r0 == 0) goto L_0x0057
            r1.f1777a = r3
            int r0 = r0.getInt(r3)
            int r3 = r3 - r0
            r1.f1778b = r3
            java.lang.Object r0 = r1.f1780d
            java.nio.ByteBuffer r0 = (java.nio.ByteBuffer) r0
            short r0 = r0.getShort(r3)
        L_0x0054:
            r1.f1779c = r0
            goto L_0x005d
        L_0x0057:
            r0 = 0
            r1.f1777a = r0
            r1.f1778b = r0
            goto L_0x0054
        L_0x005d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.u.c():U.a");
    }

    public final String toString() {
        int i2;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        a c3 = c();
        int a3 = c3.a(4);
        if (a3 != 0) {
            i2 = ((ByteBuffer) c3.f1780d).getInt(a3 + c3.f1777a);
        } else {
            i2 = 0;
        }
        sb.append(Integer.toHexString(i2));
        sb.append(", codepoints:");
        int b3 = b();
        for (int i3 = 0; i3 < b3; i3++) {
            sb.append(Integer.toHexString(a(i3)));
            sb.append(" ");
        }
        return sb.toString();
    }
}
