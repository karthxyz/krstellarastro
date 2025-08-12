package C;

import H.j;
import android.content.Context;
import android.graphics.Typeface;
import android.net.Uri;
import android.support.v4.media.session.b;
import android.util.Log;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.List;
import p.C0384k;
import t0.C0402G;

public final class m extends b {

    /* renamed from: j  reason: collision with root package name */
    public static final Class f108j;

    /* renamed from: k  reason: collision with root package name */
    public static final Constructor f109k;

    /* renamed from: l  reason: collision with root package name */
    public static final Method f110l;

    /* renamed from: m  reason: collision with root package name */
    public static final Method f111m;

    static {
        Method method;
        Class<?> cls;
        Method method2;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor((Class[]) null);
            Class cls2 = Integer.TYPE;
            method = cls.getMethod("addFontWeightStyle", new Class[]{ByteBuffer.class, cls2, List.class, cls2, Boolean.TYPE});
            method2 = Typeface.class.getMethod("createFromFamiliesWithDefault", new Class[]{Array.newInstance(cls, 1).getClass()});
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException e2) {
            Log.e("TypefaceCompatApi24Impl", e2.getClass().getName(), e2);
            method2 = null;
            cls = null;
            method = null;
        }
        f109k = constructor;
        f108j = cls;
        f110l = method;
        f111m = method2;
    }

    public static boolean H(Object obj, ByteBuffer byteBuffer, int i2, int i3, boolean z2) {
        try {
            return ((Boolean) f110l.invoke(obj, new Object[]{byteBuffer, Integer.valueOf(i2), null, Integer.valueOf(i3), Boolean.valueOf(z2)})).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public static Typeface I(Object obj) {
        try {
            Object newInstance = Array.newInstance(f108j, 1);
            Array.set(newInstance, 0, obj);
            return (Typeface) f111m.invoke((Object) null, new Object[]{newInstance});
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:39:0x005c  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x005b A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.graphics.Typeface e(android.content.Context r17, B.g r18, android.content.res.Resources r19, int r20) {
        /*
            r16 = this;
            r1 = 0
            java.lang.reflect.Constructor r0 = f109k     // Catch:{ IllegalAccessException | InstantiationException | InvocationTargetException -> 0x0009 }
            java.lang.Object r0 = r0.newInstance(r1)     // Catch:{ IllegalAccessException | InstantiationException | InvocationTargetException -> 0x0009 }
            r2 = r0
            goto L_0x000a
        L_0x0009:
            r2 = r1
        L_0x000a:
            if (r2 != 0) goto L_0x000d
            return r1
        L_0x000d:
            r0 = r18
            B.h[] r3 = r0.f45a
            int r4 = r3.length
            r0 = 0
            r5 = r0
        L_0x0014:
            if (r5 >= r4) goto L_0x0071
            r6 = r3[r5]
            int r0 = r6.f51f
            java.io.File r7 = t0.C0402G.p(r17)
            if (r7 != 0) goto L_0x0024
            r8 = r19
        L_0x0022:
            r0 = r1
            goto L_0x0059
        L_0x0024:
            r8 = r19
            boolean r0 = t0.C0402G.h(r7, r8, r0)     // Catch:{ all -> 0x006c }
            if (r0 != 0) goto L_0x0030
            r7.delete()
            goto L_0x0022
        L_0x0030:
            java.io.FileInputStream r9 = new java.io.FileInputStream     // Catch:{ IOException -> 0x0055 }
            r9.<init>(r7)     // Catch:{ IOException -> 0x0055 }
            java.nio.channels.FileChannel r10 = r9.getChannel()     // Catch:{ all -> 0x0049 }
            long r14 = r10.size()     // Catch:{ all -> 0x0049 }
            java.nio.channels.FileChannel$MapMode r11 = java.nio.channels.FileChannel.MapMode.READ_ONLY     // Catch:{ all -> 0x0049 }
            r12 = 0
            java.nio.MappedByteBuffer r0 = r10.map(r11, r12, r14)     // Catch:{ all -> 0x0049 }
            r9.close()     // Catch:{ IOException -> 0x0055 }
            goto L_0x0056
        L_0x0049:
            r0 = move-exception
            r10 = r0
            r9.close()     // Catch:{ all -> 0x004f }
            goto L_0x0054
        L_0x004f:
            r0 = move-exception
            r9 = r0
            r10.addSuppressed(r9)     // Catch:{ IOException -> 0x0055 }
        L_0x0054:
            throw r10     // Catch:{ IOException -> 0x0055 }
        L_0x0055:
            r0 = r1
        L_0x0056:
            r7.delete()
        L_0x0059:
            if (r0 != 0) goto L_0x005c
            return r1
        L_0x005c:
            int r7 = r6.f47b
            boolean r9 = r6.f48c
            int r6 = r6.f50e
            boolean r0 = H(r2, r0, r6, r7, r9)
            if (r0 != 0) goto L_0x0069
            return r1
        L_0x0069:
            int r5 = r5 + 1
            goto L_0x0014
        L_0x006c:
            r0 = move-exception
            r7.delete()
            throw r0
        L_0x0071:
            android.graphics.Typeface r0 = I(r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: C.m.e(android.content.Context, B.g, android.content.res.Resources, int):android.graphics.Typeface");
    }

    public final Typeface f(Context context, j[] jVarArr, int i2) {
        Object obj;
        try {
            obj = f109k.newInstance((Object[]) null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            obj = null;
        }
        if (obj == null) {
            return null;
        }
        C0384k kVar = new C0384k(0);
        for (j jVar : jVarArr) {
            Uri uri = jVar.f319a;
            ByteBuffer byteBuffer = (ByteBuffer) kVar.get(uri);
            if (byteBuffer == null) {
                byteBuffer = C0402G.v(context, uri);
                kVar.put(uri, byteBuffer);
            }
            if (byteBuffer == null) {
                return null;
            }
            if (!H(obj, byteBuffer, jVar.f320b, jVar.f321c, jVar.f322d)) {
                return null;
            }
        }
        Typeface I2 = I(obj);
        if (I2 == null) {
            return null;
        }
        return Typeface.create(I2, i2);
    }
}
