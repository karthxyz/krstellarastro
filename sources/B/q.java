package B;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.util.SparseArray;
import android.util.TypedValue;
import java.util.WeakHashMap;

public abstract class q {

    /* renamed from: a  reason: collision with root package name */
    public static final ThreadLocal f64a = new ThreadLocal();

    /* renamed from: b  reason: collision with root package name */
    public static final WeakHashMap f65b = new WeakHashMap(0);

    /* renamed from: c  reason: collision with root package name */
    public static final Object f66c = new Object();

    public static void a(m mVar, int i2, ColorStateList colorStateList, Resources.Theme theme) {
        synchronized (f66c) {
            try {
                WeakHashMap weakHashMap = f65b;
                SparseArray sparseArray = (SparseArray) weakHashMap.get(mVar);
                if (sparseArray == null) {
                    sparseArray = new SparseArray();
                    weakHashMap.put(mVar, sparseArray);
                }
                sparseArray.append(i2, new l(colorStateList, mVar.f59a.getConfiguration(), theme));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static Typeface b(Context context, int i2) {
        if (context.isRestricted()) {
            return null;
        }
        return c(context, i2, new TypedValue(), 0, (o) null, false, false);
    }

    /* JADX WARNING: Removed duplicated region for block: B:36:0x00b3  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00b8 A[ADDED_TO_REGION] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static android.graphics.Typeface c(android.content.Context r16, int r17, android.util.TypedValue r18, int r19, B.o r20, boolean r21, boolean r22) {
        /*
            r10 = r17
            r0 = r18
            r7 = r19
            r11 = r20
            android.content.res.Resources r8 = r16.getResources()
            r1 = 1
            r8.getValue(r10, r0, r1)
            java.lang.String r12 = "ResourcesCompat"
            java.lang.CharSequence r1 = r0.string
            if (r1 == 0) goto L_0x00db
            java.lang.String r13 = r1.toString()
            java.lang.String r1 = "res/"
            boolean r1 = r13.startsWith(r1)
            r14 = 0
            r15 = -3
            if (r1 != 0) goto L_0x002b
            if (r11 == 0) goto L_0x00b6
            r11.callbackFailAsync(r15, r14)
            goto L_0x00b6
        L_0x002b:
            int r1 = r0.assetCookie
            p.j r9 = C.k.f103b
            java.lang.String r1 = C.k.b(r8, r10, r13, r1, r7)
            java.lang.Object r1 = r9.get(r1)
            android.graphics.Typeface r1 = (android.graphics.Typeface) r1
            if (r1 == 0) goto L_0x0043
            if (r11 == 0) goto L_0x0040
            r11.callbackSuccessAsync(r1, r14)
        L_0x0040:
            r14 = r1
            goto L_0x00b6
        L_0x0043:
            if (r22 == 0) goto L_0x0047
            goto L_0x00b6
        L_0x0047:
            java.lang.String r1 = r13.toLowerCase()     // Catch:{ XmlPullParserException -> 0x006a, IOException -> 0x0068 }
            java.lang.String r2 = ".xml"
            boolean r1 = r1.endsWith(r2)     // Catch:{ XmlPullParserException -> 0x006a, IOException -> 0x0068 }
            if (r1 == 0) goto L_0x007f
            android.content.res.XmlResourceParser r1 = r8.getXml(r10)     // Catch:{ XmlPullParserException -> 0x006a, IOException -> 0x0068 }
            B.f r2 = B.b.g(r1, r8)     // Catch:{ XmlPullParserException -> 0x006a, IOException -> 0x0068 }
            if (r2 != 0) goto L_0x006c
            java.lang.String r0 = "Failed to find font-family tag"
            android.util.Log.e(r12, r0)     // Catch:{ XmlPullParserException -> 0x006a, IOException -> 0x0068 }
            if (r11 == 0) goto L_0x00b6
            r11.callbackFailAsync(r15, r14)     // Catch:{ XmlPullParserException -> 0x006a, IOException -> 0x0068 }
            goto L_0x00b6
        L_0x0068:
            r0 = move-exception
            goto L_0x00a4
        L_0x006a:
            r0 = move-exception
            goto L_0x00ae
        L_0x006c:
            int r6 = r0.assetCookie     // Catch:{ XmlPullParserException -> 0x006a, IOException -> 0x0068 }
            r1 = r16
            r3 = r8
            r4 = r17
            r5 = r13
            r7 = r19
            r8 = r20
            r9 = r21
            android.graphics.Typeface r14 = C.k.a(r1, r2, r3, r4, r5, r6, r7, r8, r9)     // Catch:{ XmlPullParserException -> 0x006a, IOException -> 0x0068 }
            goto L_0x00b6
        L_0x007f:
            int r0 = r0.assetCookie     // Catch:{ XmlPullParserException -> 0x006a, IOException -> 0x0068 }
            android.support.v4.media.session.b r1 = C.k.f102a     // Catch:{ XmlPullParserException -> 0x006a, IOException -> 0x0068 }
            r2 = r16
            r3 = r8
            r4 = r17
            r5 = r13
            r6 = r19
            android.graphics.Typeface r1 = r1.h(r2, r3, r4, r5, r6)     // Catch:{ XmlPullParserException -> 0x006a, IOException -> 0x0068 }
            if (r1 == 0) goto L_0x0098
            java.lang.String r0 = C.k.b(r8, r10, r13, r0, r7)     // Catch:{ XmlPullParserException -> 0x006a, IOException -> 0x0068 }
            r9.put(r0, r1)     // Catch:{ XmlPullParserException -> 0x006a, IOException -> 0x0068 }
        L_0x0098:
            if (r11 == 0) goto L_0x0040
            if (r1 == 0) goto L_0x00a0
            r11.callbackSuccessAsync(r1, r14)     // Catch:{ XmlPullParserException -> 0x006a, IOException -> 0x0068 }
            goto L_0x0040
        L_0x00a0:
            r11.callbackFailAsync(r15, r14)     // Catch:{ XmlPullParserException -> 0x006a, IOException -> 0x0068 }
            goto L_0x0040
        L_0x00a4:
            java.lang.String r1 = "Failed to read xml resource "
        L_0x00a6:
            java.lang.String r1 = r1.concat(r13)
            android.util.Log.e(r12, r1, r0)
            goto L_0x00b1
        L_0x00ae:
            java.lang.String r1 = "Failed to parse xml resource "
            goto L_0x00a6
        L_0x00b1:
            if (r11 == 0) goto L_0x00b6
            r11.callbackFailAsync(r15, r14)
        L_0x00b6:
            if (r14 != 0) goto L_0x00da
            if (r11 != 0) goto L_0x00da
            if (r22 == 0) goto L_0x00bd
            goto L_0x00da
        L_0x00bd:
            android.content.res.Resources$NotFoundException r0 = new android.content.res.Resources$NotFoundException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Font resource ID #0x"
            r1.<init>(r2)
            java.lang.String r2 = java.lang.Integer.toHexString(r17)
            r1.append(r2)
            java.lang.String r2 = " could not be retrieved."
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x00da:
            return r14
        L_0x00db:
            android.content.res.Resources$NotFoundException r1 = new android.content.res.Resources$NotFoundException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Resource \""
            r2.<init>(r3)
            java.lang.String r3 = r8.getResourceName(r10)
            r2.append(r3)
            java.lang.String r3 = "\" ("
            r2.append(r3)
            java.lang.String r3 = java.lang.Integer.toHexString(r17)
            r2.append(r3)
            java.lang.String r3 = ") is not a Font: "
            r2.append(r3)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: B.q.c(android.content.Context, int, android.util.TypedValue, int, B.o, boolean, boolean):android.graphics.Typeface");
    }
}
