package C;

import android.content.res.Resources;
import android.os.Build;
import android.support.v4.media.session.b;
import android.util.Log;
import java.lang.reflect.Method;
import p.C0383j;

public abstract class k {

    /* renamed from: a  reason: collision with root package name */
    public static final b f102a;

    /* renamed from: b  reason: collision with root package name */
    public static final C0383j f103b = new C0383j(16);

    static {
        b bVar;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 29) {
            bVar = new b();
        } else if (i2 >= 28) {
            bVar = new n();
        } else if (i2 >= 26) {
            bVar = new n();
        } else {
            if (i2 >= 24) {
                Method method = m.f110l;
                if (method == null) {
                    Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
                }
                if (method != null) {
                    bVar = new b();
                }
            }
            bVar = new b();
        }
        f102a = bVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:9:0x002e, code lost:
        if (r4.equals(r5) == false) goto L_0x0032;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static android.graphics.Typeface a(android.content.Context r16, B.f r17, android.content.res.Resources r18, int r19, java.lang.String r20, int r21, int r22, B.o r23, boolean r24) {
        /*
            r0 = r16
            r1 = r17
            r7 = r22
            r2 = r23
            r3 = 2
            r8 = 1
            r9 = 0
            boolean r4 = r1 instanceof B.i
            r10 = 0
            r11 = -3
            if (r4 == 0) goto L_0x0175
            B.i r1 = (B.i) r1
            java.lang.String r4 = r1.f55d
            if (r4 == 0) goto L_0x0031
            boolean r5 = r4.isEmpty()
            if (r5 == 0) goto L_0x001e
            goto L_0x0031
        L_0x001e:
            android.graphics.Typeface r4 = android.graphics.Typeface.create(r4, r9)
            android.graphics.Typeface r5 = android.graphics.Typeface.DEFAULT
            android.graphics.Typeface r5 = android.graphics.Typeface.create(r5, r9)
            if (r4 == 0) goto L_0x0031
            boolean r5 = r4.equals(r5)
            if (r5 != 0) goto L_0x0031
            goto L_0x0032
        L_0x0031:
            r4 = r10
        L_0x0032:
            if (r4 == 0) goto L_0x003a
            if (r2 == 0) goto L_0x0039
            r2.callbackSuccessAsync(r4, r10)
        L_0x0039:
            return r4
        L_0x003a:
            if (r24 == 0) goto L_0x0044
            int r4 = r1.f54c
            if (r4 != 0) goto L_0x0042
        L_0x0040:
            r4 = r8
            goto L_0x0047
        L_0x0042:
            r4 = r9
            goto L_0x0047
        L_0x0044:
            if (r2 != 0) goto L_0x0042
            goto L_0x0040
        L_0x0047:
            r5 = -1
            if (r24 == 0) goto L_0x004e
            int r6 = r1.f53b
            r12 = r6
            goto L_0x004f
        L_0x004e:
            r12 = r5
        L_0x004f:
            android.os.Handler r6 = B.o.getHandler(r10)
            C.j r13 = new C.j
            r13.<init>((int) r9, (boolean) r9)
            r13.f101d = r2
            A0.o r14 = r1.f52a
            C0.e r15 = new C0.e
            r15.<init>(r8, r13, r6)
            if (r4 == 0) goto L_0x00e6
            p.j r1 = H.h.f313a
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.Object r2 = r14.f28f
            java.lang.String r2 = (java.lang.String) r2
            r1.append(r2)
            java.lang.String r2 = "-"
            r1.append(r2)
            r1.append(r7)
            java.lang.String r2 = r1.toString()
            p.j r1 = H.h.f313a
            java.lang.Object r1 = r1.get(r2)
            android.graphics.Typeface r1 = (android.graphics.Typeface) r1
            if (r1 == 0) goto L_0x0092
            B0.b r0 = new B0.b
            r0.<init>(r13, r3, r1, r9)
            r6.post(r0)
        L_0x008f:
            r10 = r1
            goto L_0x0170
        L_0x0092:
            if (r12 != r5) goto L_0x009f
            H.g r0 = H.h.a(r2, r0, r14, r7)
            r15.i(r0)
            android.graphics.Typeface r10 = r0.f311a
            goto L_0x0170
        L_0x009f:
            H.e r8 = new H.e
            r6 = 0
            r1 = r8
            r3 = r16
            r4 = r14
            r5 = r22
            r1.<init>(r2, r3, r4, r5, r6)
            java.util.concurrent.ThreadPoolExecutor r0 = H.h.f314b     // Catch:{ InterruptedException -> 0x00d4 }
            java.util.concurrent.Future r0 = r0.submit(r8)     // Catch:{ InterruptedException -> 0x00d4 }
            long r1 = (long) r12
            java.util.concurrent.TimeUnit r3 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch:{ ExecutionException -> 0x00c3, InterruptedException -> 0x00c1, TimeoutException -> 0x00c5 }
            java.lang.Object r0 = r0.get(r1, r3)     // Catch:{ ExecutionException -> 0x00c3, InterruptedException -> 0x00c1, TimeoutException -> 0x00c5 }
            H.g r0 = (H.g) r0     // Catch:{ InterruptedException -> 0x00d4 }
            r15.i(r0)     // Catch:{ InterruptedException -> 0x00d4 }
            android.graphics.Typeface r10 = r0.f311a     // Catch:{ InterruptedException -> 0x00d4 }
            goto L_0x0170
        L_0x00c1:
            r0 = move-exception
            goto L_0x00cd
        L_0x00c3:
            r0 = move-exception
            goto L_0x00ce
        L_0x00c5:
            java.lang.InterruptedException r0 = new java.lang.InterruptedException     // Catch:{ InterruptedException -> 0x00d4 }
            java.lang.String r1 = "timeout"
            r0.<init>(r1)     // Catch:{ InterruptedException -> 0x00d4 }
            throw r0     // Catch:{ InterruptedException -> 0x00d4 }
        L_0x00cd:
            throw r0     // Catch:{ InterruptedException -> 0x00d4 }
        L_0x00ce:
            java.lang.RuntimeException r1 = new java.lang.RuntimeException     // Catch:{ InterruptedException -> 0x00d4 }
            r1.<init>(r0)     // Catch:{ InterruptedException -> 0x00d4 }
            throw r1     // Catch:{ InterruptedException -> 0x00d4 }
        L_0x00d4:
            H.a r0 = new H.a
            java.lang.Object r1 = r15.f127d
            C.j r1 = (C.j) r1
            r0.<init>((int) r11, (int) r9, (java.lang.Object) r1)
            java.lang.Object r1 = r15.f128f
            android.os.Handler r1 = (android.os.Handler) r1
            r1.post(r0)
            goto L_0x0170
        L_0x00e6:
            p.j r1 = H.h.f313a
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.Object r2 = r14.f28f
            java.lang.String r2 = (java.lang.String) r2
            r1.append(r2)
            java.lang.String r2 = "-"
            r1.append(r2)
            r1.append(r7)
            java.lang.String r11 = r1.toString()
            p.j r1 = H.h.f313a
            java.lang.Object r1 = r1.get(r11)
            android.graphics.Typeface r1 = (android.graphics.Typeface) r1
            if (r1 == 0) goto L_0x0114
            B0.b r0 = new B0.b
            r0.<init>(r13, r3, r1, r9)
            r6.post(r0)
            goto L_0x008f
        L_0x0114:
            H.f r1 = new H.f
            r1.<init>(r15, r9)
            java.lang.Object r3 = H.h.f315c
            monitor-enter(r3)
            p.k r2 = H.h.f316d     // Catch:{ all -> 0x012b }
            java.lang.Object r4 = r2.get(r11)     // Catch:{ all -> 0x012b }
            java.util.ArrayList r4 = (java.util.ArrayList) r4     // Catch:{ all -> 0x012b }
            if (r4 == 0) goto L_0x012d
            r4.add(r1)     // Catch:{ all -> 0x012b }
            monitor-exit(r3)     // Catch:{ all -> 0x012b }
            goto L_0x0170
        L_0x012b:
            r0 = move-exception
            goto L_0x0173
        L_0x012d:
            java.util.ArrayList r4 = new java.util.ArrayList     // Catch:{ all -> 0x012b }
            r4.<init>()     // Catch:{ all -> 0x012b }
            r4.add(r1)     // Catch:{ all -> 0x012b }
            r2.put(r11, r4)     // Catch:{ all -> 0x012b }
            monitor-exit(r3)     // Catch:{ all -> 0x012b }
            H.e r9 = new H.e
            r6 = 1
            r1 = r9
            r2 = r11
            r3 = r16
            r4 = r14
            r5 = r22
            r1.<init>(r2, r3, r4, r5, r6)
            java.util.concurrent.ThreadPoolExecutor r0 = H.h.f314b
            H.f r1 = new H.f
            r1.<init>(r11, r8)
            android.os.Looper r2 = android.os.Looper.myLooper()
            if (r2 != 0) goto L_0x015d
            android.os.Handler r2 = new android.os.Handler
            android.os.Looper r3 = android.os.Looper.getMainLooper()
            r2.<init>(r3)
            goto L_0x0162
        L_0x015d:
            android.os.Handler r2 = new android.os.Handler
            r2.<init>()
        L_0x0162:
            H.m r3 = new H.m
            r3.<init>()
            r3.f328d = r9
            r3.f329f = r1
            r3.g = r2
            r0.execute(r3)
        L_0x0170:
            r4 = r18
            goto L_0x018b
        L_0x0173:
            monitor-exit(r3)     // Catch:{ all -> 0x012b }
            throw r0
        L_0x0175:
            android.support.v4.media.session.b r3 = f102a
            B.g r1 = (B.g) r1
            r4 = r18
            android.graphics.Typeface r0 = r3.e(r0, r1, r4, r7)
            if (r2 == 0) goto L_0x018a
            if (r0 == 0) goto L_0x0187
            r2.callbackSuccessAsync(r0, r10)
            goto L_0x018a
        L_0x0187:
            r2.callbackFailAsync(r11, r10)
        L_0x018a:
            r10 = r0
        L_0x018b:
            if (r10 == 0) goto L_0x0196
            p.j r0 = f103b
            java.lang.String r1 = b(r18, r19, r20, r21, r22)
            r0.put(r1, r10)
        L_0x0196:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: C.k.a(android.content.Context, B.f, android.content.res.Resources, int, java.lang.String, int, int, B.o, boolean):android.graphics.Typeface");
    }

    public static String b(Resources resources, int i2, String str, int i3, int i4) {
        return resources.getResourcePackageName(i2) + '-' + str + '-' + i3 + '-' + i2 + '-' + i4;
    }
}
