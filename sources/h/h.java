package H;

import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p.C0383j;
import p.C0384k;

public abstract class h {

    /* renamed from: a  reason: collision with root package name */
    public static final C0383j f313a = new C0383j(16);

    /* renamed from: b  reason: collision with root package name */
    public static final ThreadPoolExecutor f314b;

    /* renamed from: c  reason: collision with root package name */
    public static final Object f315c = new Object();

    /* renamed from: d  reason: collision with root package name */
    public static final C0384k f316d = new C0384k(0);

    /* JADX WARNING: type inference failed for: r9v0, types: [H.l, java.lang.Object, java.util.concurrent.ThreadFactory] */
    static {
        ? obj = new Object();
        obj.f325a = "fonts-androidx";
        obj.f326b = 10;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, (long) 10000, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), obj);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        f314b = threadPoolExecutor;
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x003f  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0045  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static H.g a(java.lang.String r6, android.content.Context r7, A0.o r8, int r9) {
        /*
            p.j r0 = f313a
            java.lang.Object r1 = r0.get(r6)
            android.graphics.Typeface r1 = (android.graphics.Typeface) r1
            if (r1 == 0) goto L_0x0010
            H.g r6 = new H.g
            r6.<init>((android.graphics.Typeface) r1)
            return r6
        L_0x0010:
            H.i r8 = H.d.a(r7, r8)     // Catch:{ NameNotFoundException -> 0x005c }
            r1 = 1
            r2 = -3
            java.lang.Object[] r3 = r8.f318b
            H.j[] r3 = (H.j[]) r3
            int r8 = r8.f317a
            if (r8 == 0) goto L_0x0024
            if (r8 == r1) goto L_0x0022
        L_0x0020:
            r1 = r2
            goto L_0x003d
        L_0x0022:
            r1 = -2
            goto L_0x003d
        L_0x0024:
            if (r3 == 0) goto L_0x003d
            int r8 = r3.length
            if (r8 != 0) goto L_0x002a
            goto L_0x003d
        L_0x002a:
            int r8 = r3.length
            r1 = 0
            r4 = r1
        L_0x002d:
            if (r4 >= r8) goto L_0x003d
            r5 = r3[r4]
            int r5 = r5.f323e
            if (r5 == 0) goto L_0x003a
            if (r5 >= 0) goto L_0x0038
            goto L_0x0020
        L_0x0038:
            r1 = r5
            goto L_0x003d
        L_0x003a:
            int r4 = r4 + 1
            goto L_0x002d
        L_0x003d:
            if (r1 == 0) goto L_0x0045
            H.g r6 = new H.g
            r6.<init>((int) r1)
            return r6
        L_0x0045:
            android.support.v4.media.session.b r8 = C.k.f102a
            android.graphics.Typeface r7 = r8.f(r7, r3, r9)
            if (r7 == 0) goto L_0x0056
            r0.put(r6, r7)
            H.g r6 = new H.g
            r6.<init>((android.graphics.Typeface) r7)
            return r6
        L_0x0056:
            H.g r6 = new H.g
            r6.<init>((int) r2)
            return r6
        L_0x005c:
            H.g r6 = new H.g
            r7 = -1
            r6.<init>((int) r7)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: H.h.a(java.lang.String, android.content.Context, A0.o, int):H.g");
    }
}
