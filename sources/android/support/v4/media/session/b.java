package android.support.v4.media.session;

import B1.C0492a;
import C0.f;
import D.a;
import D.g;
import D.h;
import K1.C0512d;
import M0.m;
import T0.i;
import W0.d;
import W0.j;
import android.app.job.JobInfo;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.net.NetworkRequest;
import android.os.BadParcelableException;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.util.LongSparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.x1;
import androidx.appcompat.widget.z1;
import androidx.core.view.C0158i0;
import androidx.transition.L;
import com.google.android.gms.common.api.Api;
import com.google.api.client.http.HttpStatusCodes;
import com.guruvashishta.brahmaved.R;
import e1.l;
import e1.p;
import java.io.File;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ServiceConfigurationError;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import l0.c;
import l1.k;
import m1.C0521a;
import r1.C0560a;
import t0.C0402G;

public abstract class b {

    /* renamed from: a  reason: collision with root package name */
    public static boolean f1918a = true;

    /* renamed from: b  reason: collision with root package name */
    public static Field f1919b;

    /* renamed from: c  reason: collision with root package name */
    public static boolean f1920c;

    /* renamed from: d  reason: collision with root package name */
    public static Class f1921d;

    /* renamed from: e  reason: collision with root package name */
    public static boolean f1922e;

    /* renamed from: f  reason: collision with root package name */
    public static Field f1923f;
    public static boolean g;

    /* renamed from: h  reason: collision with root package name */
    public static Field f1924h;

    /* renamed from: i  reason: collision with root package name */
    public static boolean f1925i;

    public b() {
        new ConcurrentHashMap();
    }

    public static void A(Drawable drawable, ColorStateList colorStateList) {
        a.h(drawable, colorStateList);
    }

    public static void B(Drawable drawable, PorterDuff.Mode mode) {
        a.i(drawable, mode);
    }

    public static void C(View view, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            x1.a(view, charSequence);
            return;
        }
        z1 z1Var = z1.f2562s;
        if (z1Var != null && z1Var.f2564c == view) {
            z1.b((z1) null);
        }
        if (TextUtils.isEmpty(charSequence)) {
            z1 z1Var2 = z1.f2563t;
            if (z1Var2 != null && z1Var2.f2564c == view) {
                z1Var2.a();
            }
            view.setOnLongClickListener((View.OnLongClickListener) null);
            view.setLongClickable(false);
            view.setOnHoverListener((View.OnHoverListener) null);
            return;
        }
        new z1(view, charSequence);
    }

    public static void D(p pVar, C0521a aVar, C0521a aVar2) {
        try {
            C0560a.i(f.r(f.n(aVar2, pVar, aVar)), i.f1776a, (l) null);
        } catch (Throwable th) {
            aVar2.i(C0512d.h(th));
            throw th;
        }
    }

    public static void E(ViewGroup viewGroup, boolean z2) {
        if (Build.VERSION.SDK_INT >= 29) {
            L.b(viewGroup, z2);
        } else if (f1918a) {
            try {
                L.b(viewGroup, z2);
            } catch (NoSuchMethodError unused) {
                f1918a = false;
            }
        }
    }

    public static Bundle F(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        bundle.setClassLoader(b.class.getClassLoader());
        try {
            bundle.isEmpty();
            return bundle;
        } catch (BadParcelableException unused) {
            Log.e("MediaSessionCompat", "Could not unparcel the data.");
            return null;
        }
    }

    public static Drawable G(Drawable drawable) {
        if (!(drawable instanceof g)) {
            return drawable;
        }
        ((h) ((g) drawable)).getClass();
        return null;
    }

    public static V0.b a(V0.b bVar) {
        if (bVar.f1818i == null) {
            bVar.e();
            bVar.g = true;
            return bVar;
        }
        throw new IllegalStateException();
    }

    /* JADX WARNING: type inference failed for: r4v1, types: [W0.d, java.lang.Object, k1.c] */
    public static final void b(View view) {
        f1.g.e(view, "<this>");
        C0158i0 i0Var = new C0158i0(view, (d) null);
        ? obj = new Object();
        obj.g = f.n(obj, i0Var, obj);
        while (obj.hasNext()) {
            View view2 = (View) obj.next();
            Q.a aVar = (Q.a) view2.getTag(R.id.pooling_container_listener_holder_tag);
            if (aVar == null) {
                aVar = new Q.a();
                view2.setTag(R.id.pooling_container_listener_holder_tag, aVar);
            }
            ArrayList arrayList = aVar.f1767a;
            int H2 = U0.g.H(arrayList);
            if (-1 < H2) {
                com.google.common.math.a.n(arrayList.get(H2));
                throw null;
            }
        }
    }

    /* JADX WARNING: type inference failed for: r7v4, types: [f1.k, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r0v2, types: [Y0.c] */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x007e, code lost:
        if (f1.g.a(r6.B(), r1) == false) goto L_0x0082;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0034  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.io.Serializable c(p1.g r5, p1.h r6, W0.d r7) {
        /*
            boolean r0 = r7 instanceof p1.m
            if (r0 == 0) goto L_0x0013
            r0 = r7
            p1.m r0 = (p1.m) r0
            int r1 = r0.f6557j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f6557j = r1
            goto L_0x0018
        L_0x0013:
            p1.m r0 = new p1.m
            r0.<init>(r7)
        L_0x0018:
            java.lang.Object r7 = r0.f6556i
            X0.a r1 = X0.a.f1858c
            int r2 = r0.f6557j
            r3 = 1
            if (r2 == 0) goto L_0x0034
            if (r2 != r3) goto L_0x002c
            f1.k r5 = r0.g
            K1.C0512d.G(r7)     // Catch:{ all -> 0x0029 }
            goto L_0x004d
        L_0x0029:
            r6 = move-exception
            r1 = r6
            goto L_0x0052
        L_0x002c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L_0x0034:
            K1.C0512d.G(r7)
            f1.k r7 = new f1.k
            r7.<init>()
            p1.o r2 = new p1.o     // Catch:{ all -> 0x004f }
            r4 = 0
            r2.<init>(r4, r6, r7)     // Catch:{ all -> 0x004f }
            r0.g = r7     // Catch:{ all -> 0x004f }
            r0.f6557j = r3     // Catch:{ all -> 0x004f }
            java.lang.Object r5 = r5.a(r2, r0)     // Catch:{ all -> 0x004f }
            if (r5 != r1) goto L_0x004d
            goto L_0x0084
        L_0x004d:
            r1 = 0
            goto L_0x0084
        L_0x004f:
            r5 = move-exception
            r1 = r5
            r5 = r7
        L_0x0052:
            java.lang.Object r5 = r5.f4914c
            java.lang.Throwable r5 = (java.lang.Throwable) r5
            if (r5 == 0) goto L_0x005e
            boolean r6 = f1.g.a(r5, r1)
            if (r6 != 0) goto L_0x0081
        L_0x005e:
            W0.i r6 = r0.f1871d
            f1.g.b(r6)
            m1.s r7 = m1.C0538s.f6442d
            W0.g r6 = r6.e(r7)
            m1.S r6 = (m1.S) r6
            if (r6 == 0) goto L_0x0082
            m1.a0 r6 = (m1.a0) r6
            boolean r7 = r6.J()
            if (r7 != 0) goto L_0x0076
            goto L_0x0082
        L_0x0076:
            java.util.concurrent.CancellationException r6 = r6.B()
            boolean r6 = f1.g.a(r6, r1)
            if (r6 != 0) goto L_0x0081
            goto L_0x0082
        L_0x0081:
            throw r1
        L_0x0082:
            if (r5 != 0) goto L_0x0085
        L_0x0084:
            return r1
        L_0x0085:
            boolean r6 = r1 instanceof java.util.concurrent.CancellationException
            if (r6 == 0) goto L_0x008d
            C0.f.b(r5, r1)
            throw r5
        L_0x008d:
            C0.f.b(r1, r5)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.v4.media.session.b.c(p1.g, p1.h, W0.d):java.io.Serializable");
    }

    public static void d(String str, boolean z2) {
        if (!z2) {
            throw new IllegalArgumentException(str);
        }
    }

    public static Object i(Class cls) {
        try {
            return cls.asSubclass(m.class).getConstructor((Class[]) null).newInstance((Object[]) null);
        } catch (Exception e2) {
            throw new ServiceConfigurationError("Provider " + cls.getName() + " could not be instantiated.", e2);
        }
    }

    public static boolean j(String str, String str2) {
        f1.g.e(str, "current");
        if (f1.g.a(str, str2)) {
            return true;
        }
        if (str.length() != 0) {
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            while (true) {
                if (i2 < str.length()) {
                    char charAt = str.charAt(i2);
                    int i5 = i4 + 1;
                    if (i4 == 0 && charAt != '(') {
                        break;
                    }
                    if (charAt != '(') {
                        if (charAt == ')' && i3 - 1 == 0 && i4 != str.length() - 1) {
                            break;
                        }
                    } else {
                        i3++;
                    }
                    i2++;
                    i4 = i5;
                } else if (i3 == 0) {
                    String substring = str.substring(1, str.length() - 1);
                    f1.g.d(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                    return f1.g.a(k.T(substring).toString(), str2);
                }
            }
        }
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0011, code lost:
        if (r2.f6546c == r1) goto L_0x001a;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final p1.f k(p1.g r4) {
        /*
            p1.l r0 = p1.l.f6555d
            p1.k r1 = p1.k.f6554d
            boolean r2 = r4 instanceof p1.f
            if (r2 == 0) goto L_0x0014
            r2 = r4
            p1.f r2 = (p1.f) r2
            e1.l r3 = r2.f6545b
            if (r3 != r0) goto L_0x0014
            e1.p r0 = r2.f6546c
            if (r0 != r1) goto L_0x0014
            goto L_0x001a
        L_0x0014:
            p1.f r0 = new p1.f
            r0.<init>(r4)
            r4 = r0
        L_0x001a:
            p1.f r4 = (p1.f) r4
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.v4.media.session.b.k(p1.g):p1.f");
    }

    public static Object l(Object[] objArr, int i2, C0492a aVar) {
        int i3;
        boolean z2;
        int i4;
        if ((i2 & 1) == 0) {
            i3 = HttpStatusCodes.STATUS_CODE_BAD_REQUEST;
        } else {
            i3 = 700;
        }
        if ((i2 & 2) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        Object obj = null;
        int i5 = Api.BaseClientBuilder.API_PRIORITY_OTHER;
        for (Object obj2 : objArr) {
            int abs = Math.abs(aVar.d(obj2) - i3) * 2;
            if (aVar.e(obj2) == z2) {
                i4 = 0;
            } else {
                i4 = 1;
            }
            int i6 = abs + i4;
            if (obj == null || i5 > i6) {
                obj = obj2;
                i5 = i6;
            }
        }
        return obj;
    }

    /* JADX WARNING: type inference failed for: r7v4, types: [f1.k, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r0v7, types: [Y0.c] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0037  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0063  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object n(F0.j r6, W0.d r7) {
        /*
            boolean r0 = r7 instanceof p1.r
            if (r0 == 0) goto L_0x0013
            r0 = r7
            p1.r r0 = (p1.r) r0
            int r1 = r0.f6575o
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f6575o = r1
            goto L_0x0018
        L_0x0013:
            p1.r r0 = new p1.r
            r0.<init>(r7)
        L_0x0018:
            java.lang.Object r7 = r0.f6574j
            X0.a r1 = X0.a.f1858c
            int r2 = r0.f6575o
            J0.a r3 = q1.o.f6618a
            r4 = 1
            if (r2 == 0) goto L_0x0037
            if (r2 != r4) goto L_0x002f
            F0.i r6 = r0.f6573i
            f1.k r0 = r0.g
            K1.C0512d.G(r7)     // Catch:{ a -> 0x002d }
            goto L_0x005e
        L_0x002d:
            r7 = move-exception
            goto L_0x005a
        L_0x002f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x0037:
            K1.C0512d.G(r7)
            f1.k r7 = new f1.k
            r7.<init>()
            r7.f4914c = r3
            F0.i r2 = new F0.i
            r5 = 1
            r2.<init>(r7, r5)
            r0.g = r7     // Catch:{ a -> 0x0056 }
            r0.f6573i = r2     // Catch:{ a -> 0x0056 }
            r0.f6575o = r4     // Catch:{ a -> 0x0056 }
            java.lang.Object r6 = r6.a(r2, r0)     // Catch:{ a -> 0x0056 }
            if (r6 != r1) goto L_0x0054
            goto L_0x0062
        L_0x0054:
            r0 = r7
            goto L_0x005e
        L_0x0056:
            r6 = move-exception
            r0 = r7
            r7 = r6
            r6 = r2
        L_0x005a:
            p1.h r1 = r7.f6580c
            if (r1 != r6) goto L_0x006b
        L_0x005e:
            java.lang.Object r1 = r0.f4914c
            if (r1 == r3) goto L_0x0063
        L_0x0062:
            return r1
        L_0x0063:
            java.util.NoSuchElementException r6 = new java.util.NoSuchElementException
            java.lang.String r7 = "Expected at least one element"
            r6.<init>(r7)
            throw r6
        L_0x006b:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.v4.media.session.b.n(F0.j, W0.d):java.lang.Object");
    }

    public static void o(Object obj) {
        LongSparseArray longSparseArray;
        if (!f1922e) {
            try {
                f1921d = Class.forName("android.content.res.ThemedResourceCache");
            } catch (ClassNotFoundException e2) {
                Log.e("ResourcesFlusher", "Could not find ThemedResourceCache class", e2);
            }
            f1922e = true;
        }
        Class cls = f1921d;
        if (cls != null) {
            if (!g) {
                try {
                    Field declaredField = cls.getDeclaredField("mUnthemedEntries");
                    f1923f = declaredField;
                    declaredField.setAccessible(true);
                } catch (NoSuchFieldException e3) {
                    Log.e("ResourcesFlusher", "Could not retrieve ThemedResourceCache#mUnthemedEntries field", e3);
                }
                g = true;
            }
            Field field = f1923f;
            if (field != null) {
                try {
                    longSparseArray = (LongSparseArray) field.get(obj);
                } catch (IllegalAccessException e4) {
                    Log.e("ResourcesFlusher", "Could not retrieve value from ThemedResourceCache#mUnthemedEntries", e4);
                    longSparseArray = null;
                }
                if (longSparseArray != null) {
                    longSparseArray.clear();
                }
            }
        }
    }

    public static Set p() {
        try {
            Object invoke = Class.forName("android.text.EmojiConsistency").getMethod("getEmojiConsistencySet", (Class[]) null).invoke((Object) null, (Object[]) null);
            if (invoke == null) {
                return Collections.emptySet();
            }
            Set<Object> set = (Set) invoke;
            for (Object obj : set) {
                if (!(obj instanceof int[])) {
                    return Collections.emptySet();
                }
            }
            return set;
        } catch (Throwable unused) {
            return Collections.emptySet();
        }
    }

    public static c q(l0.d dVar, SQLiteDatabase sQLiteDatabase) {
        f1.g.e(dVar, "refHolder");
        f1.g.e(sQLiteDatabase, "sqLiteDatabase");
        c cVar = dVar.f5203a;
        if (cVar != null && f1.g.a(cVar.f5202c, sQLiteDatabase)) {
            return cVar;
        }
        c cVar2 = new c(sQLiteDatabase);
        dVar.f5203a = cVar2;
        return cVar2;
    }

    public static int r(int i2) {
        if (i2 == 1) {
            return 0;
        }
        if (i2 == 2) {
            return 1;
        }
        if (i2 == 4) {
            return 2;
        }
        if (i2 == 8) {
            return 3;
        }
        if (i2 == 16) {
            return 4;
        }
        if (i2 == 32) {
            return 5;
        }
        if (i2 == 64) {
            return 6;
        }
        if (i2 == 128) {
            return 7;
        }
        if (i2 == 256) {
            return 8;
        }
        throw new IllegalArgumentException(A.a.n(i2, "type needs to be >= FIRST and <= LAST, type="));
    }

    public static List s(Object obj) {
        List singletonList = Collections.singletonList(obj);
        f1.g.d(singletonList, "singletonList(element)");
        return singletonList;
    }

    public static void t(CharSequence charSequence, String str) {
        if (charSequence == null) {
            throw new IllegalArgumentException(str.concat(" may not be null"));
        } else if (charSequence.length() == 0) {
            throw new IllegalArgumentException(str.concat(" may not be empty"));
        }
    }

    public static void u(int i2, String str) {
        if (i2 < 0) {
            throw new IllegalArgumentException(str.concat(" may not be negative"));
        }
    }

    public static void v(Object obj, String str) {
        if (obj == null) {
            throw new IllegalArgumentException(str.concat(" may not be null"));
        }
    }

    public static W0.i w(W0.i iVar, W0.i iVar2) {
        f1.g.e(iVar2, "context");
        if (iVar2 == j.f1848c) {
            return iVar;
        }
        return (W0.i) iVar2.f(iVar, W0.b.g);
    }

    public static void x(int i2, String str) {
        if (i2 <= 0) {
            throw new IllegalArgumentException(str.concat(" may not be negative or zero"));
        }
    }

    public static final void y(JobInfo.Builder builder, NetworkRequest networkRequest) {
        f1.g.e(builder, "builder");
        builder.setRequiredNetwork(networkRequest);
    }

    public static void z(Drawable drawable, int i2) {
        a.g(drawable, i2);
    }

    public abstract Typeface e(Context context, B.g gVar, Resources resources, int i2);

    public abstract Typeface f(Context context, H.j[] jVarArr, int i2);

    public Typeface g(Context context, InputStream inputStream) {
        File p2 = C0402G.p(context);
        if (p2 == null) {
            return null;
        }
        try {
            if (!C0402G.i(p2, inputStream)) {
                return null;
            }
            Typeface createFromFile = Typeface.createFromFile(p2.getPath());
            p2.delete();
            return createFromFile;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            p2.delete();
        }
    }

    public Typeface h(Context context, Resources resources, int i2, String str, int i3) {
        File p2 = C0402G.p(context);
        if (p2 == null) {
            return null;
        }
        try {
            if (!C0402G.h(p2, resources, i2)) {
                return null;
            }
            Typeface createFromFile = Typeface.createFromFile(p2.getPath());
            p2.delete();
            return createFromFile;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            p2.delete();
        }
    }

    public H.j m(int i2, H.j[] jVarArr) {
        return (H.j) l(jVarArr, i2, new C0492a(1, false));
    }
}
