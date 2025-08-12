package f;

import D0.o;
import G.j;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import e0.h;
import java.lang.ref.WeakReference;
import java.util.Objects;
import p.C0375b;
import p.C0380g;

public abstract class s {

    /* renamed from: c  reason: collision with root package name */
    public static final o f4879c = new o(new Object());

    /* renamed from: d  reason: collision with root package name */
    public static final int f4880d = -100;

    /* renamed from: f  reason: collision with root package name */
    public static j f4881f = null;
    public static j g = null;

    /* renamed from: i  reason: collision with root package name */
    public static Boolean f4882i = null;

    /* renamed from: j  reason: collision with root package name */
    public static boolean f4883j = false;

    /* renamed from: o  reason: collision with root package name */
    public static final C0380g f4884o = new C0380g(0);

    /* renamed from: p  reason: collision with root package name */
    public static final Object f4885p = new Object();

    /* renamed from: q  reason: collision with root package name */
    public static final Object f4886q = new Object();

    public static void a() {
        j jVar;
        C0380g gVar = f4884o;
        gVar.getClass();
        C0375b bVar = new C0375b(gVar);
        while (bVar.hasNext()) {
            s sVar = (s) ((WeakReference) bVar.next()).get();
            if (sVar != null) {
                D d2 = (D) sVar;
                Context context = d2.f4734s;
                if (e(context) && (jVar = f4881f) != null && !jVar.equals(g)) {
                    f4879c.execute(new h(context, 3));
                }
                d2.p(true, true);
            }
        }
    }

    public static Object b() {
        Context context;
        C0380g gVar = f4884o;
        gVar.getClass();
        C0375b bVar = new C0375b(gVar);
        while (bVar.hasNext()) {
            s sVar = (s) ((WeakReference) bVar.next()).get();
            if (sVar != null && (context = ((D) sVar).f4734s) != null) {
                return context.getSystemService("locale");
            }
        }
        return null;
    }

    public static boolean e(Context context) {
        int i2;
        if (f4882i == null) {
            try {
                int i3 = K.f4746c;
                if (Build.VERSION.SDK_INT >= 24) {
                    i2 = J.a() | UserVerificationMethods.USER_VERIFY_PATTERN;
                } else {
                    i2 = 640;
                }
                Bundle bundle = context.getPackageManager().getServiceInfo(new ComponentName(context, K.class), i2).metaData;
                if (bundle != null) {
                    f4882i = Boolean.valueOf(bundle.getBoolean("autoStoreLocales"));
                }
            } catch (PackageManager.NameNotFoundException unused) {
                Log.d("AppCompatDelegate", "Checking for metadata for AppLocalesMetadataHolderService : Service not found");
                f4882i = Boolean.FALSE;
            }
        }
        return f4882i.booleanValue();
    }

    public static void h(s sVar) {
        synchronized (f4885p) {
            try {
                C0380g gVar = f4884o;
                gVar.getClass();
                C0375b bVar = new C0375b(gVar);
                while (bVar.hasNext()) {
                    s sVar2 = (s) ((WeakReference) bVar.next()).get();
                    if (sVar2 == sVar || sVar2 == null) {
                        bVar.remove();
                    }
                }
            } finally {
            }
        }
    }

    public static void j(j jVar) {
        Objects.requireNonNull(jVar);
        if (Build.VERSION.SDK_INT >= 33) {
            Object b3 = b();
            if (b3 != null) {
                C0328q.b(b3, C0327p.a(jVar.f284a.a()));
            }
        } else if (!jVar.equals(f4881f)) {
            synchronized (f4885p) {
                f4881f = jVar;
                a();
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:29:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void o(android.content.Context r3) {
        /*
            boolean r0 = e(r3)
            if (r0 != 0) goto L_0x0007
            return
        L_0x0007:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 33
            if (r0 < r1) goto L_0x001d
            boolean r0 = f4883j
            if (r0 != 0) goto L_0x005c
            D0.o r0 = f4879c
            e0.h r1 = new e0.h
            r2 = 2
            r1.<init>(r3, r2)
            r0.execute(r1)
            goto L_0x005c
        L_0x001d:
            java.lang.Object r0 = f4886q
            monitor-enter(r0)
            G.j r1 = f4881f     // Catch:{ all -> 0x0033 }
            if (r1 != 0) goto L_0x0046
            G.j r1 = g     // Catch:{ all -> 0x0033 }
            if (r1 != 0) goto L_0x0035
            java.lang.String r3 = z.i.e(r3)     // Catch:{ all -> 0x0033 }
            G.j r3 = G.j.b(r3)     // Catch:{ all -> 0x0033 }
            g = r3     // Catch:{ all -> 0x0033 }
            goto L_0x0035
        L_0x0033:
            r3 = move-exception
            goto L_0x005d
        L_0x0035:
            G.j r3 = g     // Catch:{ all -> 0x0033 }
            G.l r3 = r3.f284a     // Catch:{ all -> 0x0033 }
            boolean r3 = r3.isEmpty()     // Catch:{ all -> 0x0033 }
            if (r3 == 0) goto L_0x0041
            monitor-exit(r0)     // Catch:{ all -> 0x0033 }
            return
        L_0x0041:
            G.j r3 = g     // Catch:{ all -> 0x0033 }
            f4881f = r3     // Catch:{ all -> 0x0033 }
            goto L_0x005b
        L_0x0046:
            G.j r2 = g     // Catch:{ all -> 0x0033 }
            boolean r1 = r1.equals(r2)     // Catch:{ all -> 0x0033 }
            if (r1 != 0) goto L_0x005b
            G.j r1 = f4881f     // Catch:{ all -> 0x0033 }
            g = r1     // Catch:{ all -> 0x0033 }
            G.l r1 = r1.f284a     // Catch:{ all -> 0x0033 }
            java.lang.String r1 = r1.a()     // Catch:{ all -> 0x0033 }
            z.i.d(r3, r1)     // Catch:{ all -> 0x0033 }
        L_0x005b:
            monitor-exit(r0)     // Catch:{ all -> 0x0033 }
        L_0x005c:
            return
        L_0x005d:
            monitor-exit(r0)     // Catch:{ all -> 0x0033 }
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: f.s.o(android.content.Context):void");
    }

    public abstract void c();

    public abstract void d();

    public abstract void f();

    public abstract void g();

    public abstract boolean i(int i2);

    public abstract void k(int i2);

    public abstract void l(View view);

    public abstract void m(View view, ViewGroup.LayoutParams layoutParams);

    public abstract void n(CharSequence charSequence);
}
