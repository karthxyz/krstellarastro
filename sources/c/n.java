package C;

import B.g;
import B.h;
import H.j;
import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import t0.C0402G;

public class n extends l {

    /* renamed from: o  reason: collision with root package name */
    public final Class f112o;

    /* renamed from: p  reason: collision with root package name */
    public final Constructor f113p;

    /* renamed from: q  reason: collision with root package name */
    public final Method f114q;

    /* renamed from: r  reason: collision with root package name */
    public final Method f115r;

    /* renamed from: s  reason: collision with root package name */
    public final Method f116s;

    /* renamed from: t  reason: collision with root package name */
    public final Method f117t;

    /* renamed from: u  reason: collision with root package name */
    public final Method f118u;

    public n() {
        Method method;
        Method method2;
        Method method3;
        Method method4;
        Constructor<?> constructor;
        Method method5;
        Class<?> cls = null;
        try {
            Class<?> cls2 = Class.forName("android.graphics.FontFamily");
            constructor = cls2.getConstructor((Class[]) null);
            method4 = P(cls2);
            Class cls3 = Integer.TYPE;
            method3 = cls2.getMethod("addFontFromBuffer", new Class[]{ByteBuffer.class, cls3, FontVariationAxis[].class, cls3, cls3});
            method2 = cls2.getMethod("freeze", (Class[]) null);
            method = cls2.getMethod("abortCreation", (Class[]) null);
            Class<?> cls4 = cls2;
            method5 = Q(cls2);
            cls = cls4;
        } catch (ClassNotFoundException | NoSuchMethodException e2) {
            Log.e("TypefaceCompatApi26Impl", "Unable to collect necessary methods for class ".concat(e2.getClass().getName()), e2);
            method5 = null;
            constructor = null;
            method4 = null;
            method3 = null;
            method2 = null;
            method = null;
        }
        this.f112o = cls;
        this.f113p = constructor;
        this.f114q = method4;
        this.f115r = method3;
        this.f116s = method2;
        this.f117t = method;
        this.f118u = method5;
    }

    public static Method P(Class cls) {
        Class cls2 = Integer.TYPE;
        return cls.getMethod("addFontFromAssetManager", new Class[]{AssetManager.class, String.class, cls2, Boolean.TYPE, cls2, cls2, cls2, FontVariationAxis[].class});
    }

    public final void J(Object obj) {
        try {
            this.f117t.invoke(obj, (Object[]) null);
        } catch (IllegalAccessException | InvocationTargetException unused) {
        }
    }

    public final boolean K(Context context, Object obj, String str, int i2, int i3, int i4, FontVariationAxis[] fontVariationAxisArr) {
        try {
            return ((Boolean) this.f114q.invoke(obj, new Object[]{context.getAssets(), str, 0, Boolean.FALSE, Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), fontVariationAxisArr})).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public Typeface L(Object obj) {
        try {
            Object newInstance = Array.newInstance(this.f112o, 1);
            Array.set(newInstance, 0, obj);
            return (Typeface) this.f118u.invoke((Object) null, new Object[]{newInstance, -1, -1});
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    public final boolean M(Object obj) {
        try {
            return ((Boolean) this.f116s.invoke(obj, (Object[]) null)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public final boolean N() {
        Method method = this.f114q;
        if (method == null) {
            Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
        }
        if (method != null) {
            return true;
        }
        return false;
    }

    public final Object O() {
        try {
            return this.f113p.newInstance((Object[]) null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    public Method Q(Class cls) {
        Class cls2 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", new Class[]{Array.newInstance(cls, 1).getClass(), cls2, cls2});
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }

    public final Typeface e(Context context, g gVar, Resources resources, int i2) {
        if (!N()) {
            return super.e(context, gVar, resources, i2);
        }
        Object O2 = O();
        if (O2 == null) {
            return null;
        }
        for (h hVar : gVar.f45a) {
            if (!K(context, O2, hVar.f46a, hVar.f50e, hVar.f47b, hVar.f48c ? 1 : 0, FontVariationAxis.fromFontVariationSettings(hVar.f49d))) {
                J(O2);
                return null;
            }
        }
        if (!M(O2)) {
            return null;
        }
        return L(O2);
    }

    public final Typeface f(Context context, j[] jVarArr, int i2) {
        Typeface L2;
        ParcelFileDescriptor openFileDescriptor;
        if (jVarArr.length < 1) {
            return null;
        }
        if (!N()) {
            j m2 = m(i2, jVarArr);
            try {
                openFileDescriptor = context.getContentResolver().openFileDescriptor(m2.f319a, "r", (CancellationSignal) null);
                if (openFileDescriptor == null) {
                    if (openFileDescriptor != null) {
                        openFileDescriptor.close();
                    }
                    return null;
                }
                Typeface build = new Typeface.Builder(openFileDescriptor.getFileDescriptor()).setWeight(m2.f321c).setItalic(m2.f322d).build();
                openFileDescriptor.close();
                return build;
            } catch (IOException unused) {
                return null;
            } catch (Throwable th) {
                th.addSuppressed(th);
            }
        } else {
            HashMap hashMap = new HashMap();
            for (j jVar : jVarArr) {
                if (jVar.f323e == 0) {
                    Uri uri = jVar.f319a;
                    if (!hashMap.containsKey(uri)) {
                        hashMap.put(uri, C0402G.v(context, uri));
                    }
                }
            }
            Map unmodifiableMap = Collections.unmodifiableMap(hashMap);
            Object O2 = O();
            if (O2 == null) {
                return null;
            }
            boolean z2 = false;
            for (j jVar2 : jVarArr) {
                ByteBuffer byteBuffer = (ByteBuffer) unmodifiableMap.get(jVar2.f319a);
                if (byteBuffer != null) {
                    try {
                        if (!((Boolean) this.f115r.invoke(O2, new Object[]{byteBuffer, Integer.valueOf(jVar2.f320b), null, Integer.valueOf(jVar2.f321c), Integer.valueOf(jVar2.f322d ? 1 : 0)})).booleanValue()) {
                            J(O2);
                            return null;
                        }
                        z2 = true;
                    } catch (IllegalAccessException | InvocationTargetException unused2) {
                    }
                }
            }
            if (!z2) {
                J(O2);
                return null;
            } else if (M(O2) && (L2 = L(O2)) != null) {
                return Typeface.create(L2, i2);
            } else {
                return null;
            }
        }
        throw th;
    }

    public final Typeface h(Context context, Resources resources, int i2, String str, int i3) {
        if (!N()) {
            return super.h(context, resources, i2, str, i3);
        }
        Object O2 = O();
        if (O2 == null) {
            return null;
        }
        if (!K(context, O2, str, 0, -1, -1, (FontVariationAxis[]) null)) {
            J(O2);
            return null;
        } else if (!M(O2)) {
            return null;
        } else {
            return L(O2);
        }
    }
}
