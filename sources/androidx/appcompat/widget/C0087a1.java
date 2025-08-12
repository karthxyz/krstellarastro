package androidx.appcompat.widget;

import H0.H;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.util.TypedValue;
import com.guruvashishta.brahmaved.R;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import p.C0381h;
import p.C0383j;
import p.C0384k;
import p.C0385l;

/* renamed from: androidx.appcompat.widget.a1  reason: case insensitive filesystem */
public final class C0087a1 {

    /* renamed from: h  reason: collision with root package name */
    public static final PorterDuff.Mode f2389h = PorterDuff.Mode.SRC_IN;

    /* renamed from: i  reason: collision with root package name */
    public static C0087a1 f2390i;

    /* renamed from: j  reason: collision with root package name */
    public static final Y0 f2391j = new C0383j(6);

    /* renamed from: a  reason: collision with root package name */
    public WeakHashMap f2392a;

    /* renamed from: b  reason: collision with root package name */
    public C0384k f2393b;

    /* renamed from: c  reason: collision with root package name */
    public C0385l f2394c;

    /* renamed from: d  reason: collision with root package name */
    public final WeakHashMap f2395d = new WeakHashMap(0);

    /* renamed from: e  reason: collision with root package name */
    public TypedValue f2396e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f2397f;
    public H g;

    public static synchronized C0087a1 d() {
        C0087a1 a1Var;
        synchronized (C0087a1.class) {
            try {
                if (f2390i == null) {
                    C0087a1 a1Var2 = new C0087a1();
                    f2390i = a1Var2;
                    j(a1Var2);
                }
                a1Var = f2390i;
            } catch (Throwable th) {
                throw th;
            }
        }
        return a1Var;
    }

    public static synchronized PorterDuffColorFilter h(int i2, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilter;
        synchronized (C0087a1.class) {
            Y0 y02 = f2391j;
            y02.getClass();
            int i3 = (31 + i2) * 31;
            porterDuffColorFilter = (PorterDuffColorFilter) y02.get(Integer.valueOf(mode.hashCode() + i3));
            if (porterDuffColorFilter == null) {
                porterDuffColorFilter = new PorterDuffColorFilter(i2, mode);
                PorterDuffColorFilter porterDuffColorFilter2 = (PorterDuffColorFilter) y02.put(Integer.valueOf(mode.hashCode() + i3), porterDuffColorFilter);
            }
        }
        return porterDuffColorFilter;
    }

    public static void j(C0087a1 a1Var) {
        if (Build.VERSION.SDK_INT < 24) {
            a1Var.a("vector", new Z0(3));
            a1Var.a("animated-vector", new Z0(2));
            a1Var.a("animated-selector", new Z0(1));
            a1Var.a("drawable", new Z0(0));
        }
    }

    public final void a(String str, Z0 z02) {
        if (this.f2393b == null) {
            this.f2393b = new C0384k(0);
        }
        this.f2393b.put(str, z02);
    }

    public final synchronized void b(Context context, long j2, Drawable drawable) {
        try {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState != null) {
                C0381h hVar = (C0381h) this.f2395d.get(context);
                if (hVar == null) {
                    hVar = new C0381h();
                    this.f2395d.put(context, hVar);
                }
                hVar.v(j2, new WeakReference(constantState));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final Drawable c(Context context, int i2) {
        int i3;
        if (this.f2396e == null) {
            this.f2396e = new TypedValue();
        }
        TypedValue typedValue = this.f2396e;
        context.getResources().getValue(i2, typedValue, true);
        long j2 = (((long) typedValue.assetCookie) << 32) | ((long) typedValue.data);
        Drawable e2 = e(context, j2);
        if (e2 != null) {
            return e2;
        }
        LayerDrawable layerDrawable = null;
        if (this.g != null) {
            if (i2 == R.drawable.abc_cab_background_top_material) {
                layerDrawable = new LayerDrawable(new Drawable[]{f(context, R.drawable.abc_cab_background_internal_bg), f(context, com.google.android.material.R.drawable.abc_cab_background_top_mtrl_alpha)});
            } else {
                if (i2 == R.drawable.abc_ratingbar_material) {
                    i3 = R.dimen.abc_star_big;
                } else if (i2 == R.drawable.abc_ratingbar_indicator_material) {
                    i3 = R.dimen.abc_star_medium;
                } else if (i2 == R.drawable.abc_ratingbar_small_material) {
                    i3 = R.dimen.abc_star_small;
                }
                layerDrawable = H.P(this, context, i3);
            }
        }
        if (layerDrawable != null) {
            layerDrawable.setChangingConfigurations(typedValue.changingConfigurations);
            b(context, j2, layerDrawable);
        }
        return layerDrawable;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x002e, code lost:
        return null;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized android.graphics.drawable.Drawable e(android.content.Context r4, long r5) {
        /*
            r3 = this;
            monitor-enter(r3)
            java.util.WeakHashMap r0 = r3.f2395d     // Catch:{ all -> 0x0028 }
            java.lang.Object r0 = r0.get(r4)     // Catch:{ all -> 0x0028 }
            p.h r0 = (p.C0381h) r0     // Catch:{ all -> 0x0028 }
            r1 = 0
            if (r0 != 0) goto L_0x000e
            monitor-exit(r3)
            return r1
        L_0x000e:
            java.lang.Object r2 = r0.r(r5)     // Catch:{ all -> 0x0028 }
            java.lang.ref.WeakReference r2 = (java.lang.ref.WeakReference) r2     // Catch:{ all -> 0x0028 }
            if (r2 == 0) goto L_0x002d
            java.lang.Object r2 = r2.get()     // Catch:{ all -> 0x0028 }
            android.graphics.drawable.Drawable$ConstantState r2 = (android.graphics.drawable.Drawable.ConstantState) r2     // Catch:{ all -> 0x0028 }
            if (r2 == 0) goto L_0x002a
            android.content.res.Resources r4 = r4.getResources()     // Catch:{ all -> 0x0028 }
            android.graphics.drawable.Drawable r4 = r2.newDrawable(r4)     // Catch:{ all -> 0x0028 }
            monitor-exit(r3)
            return r4
        L_0x0028:
            r4 = move-exception
            goto L_0x002f
        L_0x002a:
            r0.w(r5)     // Catch:{ all -> 0x0028 }
        L_0x002d:
            monitor-exit(r3)
            return r1
        L_0x002f:
            monitor-exit(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.C0087a1.e(android.content.Context, long):android.graphics.drawable.Drawable");
    }

    public final synchronized Drawable f(Context context, int i2) {
        return g(context, i2, false);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v0, resolved type: android.graphics.PorterDuff$Mode} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v0, resolved type: android.graphics.drawable.LayerDrawable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v1, resolved type: android.graphics.drawable.LayerDrawable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v2, resolved type: android.graphics.drawable.LayerDrawable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v1, resolved type: android.graphics.PorterDuff$Mode} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v2, resolved type: android.graphics.PorterDuff$Mode} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v6, resolved type: android.graphics.drawable.Drawable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v6, resolved type: android.graphics.PorterDuff$Mode} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v7, resolved type: android.graphics.PorterDuff$Mode} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v8, resolved type: android.graphics.PorterDuff$Mode} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v7, resolved type: android.graphics.drawable.LayerDrawable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v12, resolved type: android.graphics.drawable.Drawable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v13, resolved type: android.graphics.drawable.Drawable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v15, resolved type: android.graphics.drawable.Drawable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v16, resolved type: android.graphics.drawable.Drawable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v17, resolved type: android.graphics.drawable.Drawable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v18, resolved type: android.graphics.drawable.Drawable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v19, resolved type: android.graphics.drawable.Drawable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v20, resolved type: android.graphics.drawable.Drawable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v21, resolved type: android.graphics.drawable.Drawable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v22, resolved type: android.graphics.drawable.Drawable} */
    /* JADX WARNING: type inference failed for: r7v3, types: [android.graphics.drawable.Drawable] */
    /* JADX WARNING: type inference failed for: r7v4 */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x004b, code lost:
        if (r11.f2393b.get(r0) != null) goto L_0x0057;
     */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00a0 A[Catch:{ Exception -> 0x00bc, all -> 0x00e6 }] */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x00c9 A[Catch:{ Exception -> 0x00bc, all -> 0x00e6 }] */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x00e1 A[Catch:{ Exception -> 0x00bc, all -> 0x00e6 }] */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x00eb A[Catch:{ Exception -> 0x00bc, all -> 0x00e6 }] */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x00f1 A[Catch:{ Exception -> 0x00bc, all -> 0x00e6 }] */
    /* JADX WARNING: Removed duplicated region for block: B:93:0x0190 A[Catch:{ Exception -> 0x00bc, all -> 0x00e6 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized android.graphics.drawable.Drawable g(android.content.Context r12, int r13, boolean r14) {
        /*
            r11 = this;
            monitor-enter(r11)
            boolean r0 = r11.f2397f     // Catch:{ all -> 0x00e6 }
            r1 = 1
            if (r0 == 0) goto L_0x0007
            goto L_0x0026
        L_0x0007:
            r11.f2397f = r1     // Catch:{ all -> 0x00e6 }
            r0 = 2131230838(0x7f080076, float:1.807774E38)
            android.graphics.drawable.Drawable r0 = r11.f(r12, r0)     // Catch:{ all -> 0x00e6 }
            if (r0 == 0) goto L_0x0195
            boolean r2 = r0 instanceof androidx.vectordrawable.graphics.drawable.t     // Catch:{ all -> 0x00e6 }
            if (r2 != 0) goto L_0x0026
            java.lang.Class r0 = r0.getClass()     // Catch:{ all -> 0x00e6 }
            java.lang.String r0 = r0.getName()     // Catch:{ all -> 0x00e6 }
            java.lang.String r2 = "android.graphics.drawable.VectorDrawable"
            boolean r0 = r2.equals(r0)     // Catch:{ all -> 0x00e6 }
            if (r0 == 0) goto L_0x0195
        L_0x0026:
            p.k r0 = r11.f2393b     // Catch:{ all -> 0x00e6 }
            r2 = 0
            if (r0 == 0) goto L_0x004d
            boolean r0 = r0.isEmpty()     // Catch:{ all -> 0x00e6 }
            if (r0 != 0) goto L_0x004d
            p.l r0 = r11.f2394c     // Catch:{ all -> 0x00e6 }
            java.lang.String r3 = "appcompat_skip_skip"
            if (r0 == 0) goto L_0x0050
            java.lang.Object r0 = r0.r(r13)     // Catch:{ all -> 0x00e6 }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ all -> 0x00e6 }
            boolean r4 = r3.equals(r0)     // Catch:{ all -> 0x00e6 }
            if (r4 != 0) goto L_0x004d
            if (r0 == 0) goto L_0x0057
            p.k r4 = r11.f2393b     // Catch:{ all -> 0x00e6 }
            java.lang.Object r0 = r4.get(r0)     // Catch:{ all -> 0x00e6 }
            if (r0 != 0) goto L_0x0057
        L_0x004d:
            r7 = r2
            goto L_0x00df
        L_0x0050:
            p.l r0 = new p.l     // Catch:{ all -> 0x00e6 }
            r0.<init>()     // Catch:{ all -> 0x00e6 }
            r11.f2394c = r0     // Catch:{ all -> 0x00e6 }
        L_0x0057:
            android.util.TypedValue r0 = r11.f2396e     // Catch:{ all -> 0x00e6 }
            if (r0 != 0) goto L_0x0062
            android.util.TypedValue r0 = new android.util.TypedValue     // Catch:{ all -> 0x00e6 }
            r0.<init>()     // Catch:{ all -> 0x00e6 }
            r11.f2396e = r0     // Catch:{ all -> 0x00e6 }
        L_0x0062:
            android.util.TypedValue r0 = r11.f2396e     // Catch:{ all -> 0x00e6 }
            android.content.res.Resources r4 = r12.getResources()     // Catch:{ all -> 0x00e6 }
            r4.getValue(r13, r0, r1)     // Catch:{ all -> 0x00e6 }
            int r5 = r0.assetCookie     // Catch:{ all -> 0x00e6 }
            long r5 = (long) r5     // Catch:{ all -> 0x00e6 }
            r7 = 32
            long r5 = r5 << r7
            int r7 = r0.data     // Catch:{ all -> 0x00e6 }
            long r7 = (long) r7     // Catch:{ all -> 0x00e6 }
            long r5 = r5 | r7
            android.graphics.drawable.Drawable r7 = r11.e(r12, r5)     // Catch:{ all -> 0x00e6 }
            if (r7 == 0) goto L_0x007c
            goto L_0x00df
        L_0x007c:
            java.lang.CharSequence r8 = r0.string     // Catch:{ all -> 0x00e6 }
            if (r8 == 0) goto L_0x00d8
            java.lang.String r8 = r8.toString()     // Catch:{ all -> 0x00e6 }
            java.lang.String r9 = ".xml"
            boolean r8 = r8.endsWith(r9)     // Catch:{ all -> 0x00e6 }
            if (r8 == 0) goto L_0x00d8
            android.content.res.XmlResourceParser r4 = r4.getXml(r13)     // Catch:{ Exception -> 0x00bc }
            android.util.AttributeSet r8 = android.util.Xml.asAttributeSet(r4)     // Catch:{ Exception -> 0x00bc }
        L_0x0094:
            int r9 = r4.next()     // Catch:{ Exception -> 0x00bc }
            r10 = 2
            if (r9 == r10) goto L_0x009e
            if (r9 == r1) goto L_0x009e
            goto L_0x0094
        L_0x009e:
            if (r9 != r10) goto L_0x00c9
            java.lang.String r1 = r4.getName()     // Catch:{ Exception -> 0x00bc }
            p.l r9 = r11.f2394c     // Catch:{ Exception -> 0x00bc }
            r9.b(r13, r1)     // Catch:{ Exception -> 0x00bc }
            p.k r9 = r11.f2393b     // Catch:{ Exception -> 0x00bc }
            java.lang.Object r1 = r9.get(r1)     // Catch:{ Exception -> 0x00bc }
            androidx.appcompat.widget.Z0 r1 = (androidx.appcompat.widget.Z0) r1     // Catch:{ Exception -> 0x00bc }
            if (r1 == 0) goto L_0x00be
            android.content.res.Resources$Theme r9 = r12.getTheme()     // Catch:{ Exception -> 0x00bc }
            android.graphics.drawable.Drawable r7 = r1.a(r12, r4, r8, r9)     // Catch:{ Exception -> 0x00bc }
            goto L_0x00be
        L_0x00bc:
            r0 = move-exception
            goto L_0x00d1
        L_0x00be:
            if (r7 == 0) goto L_0x00d8
            int r0 = r0.changingConfigurations     // Catch:{ Exception -> 0x00bc }
            r7.setChangingConfigurations(r0)     // Catch:{ Exception -> 0x00bc }
            r11.b(r12, r5, r7)     // Catch:{ Exception -> 0x00bc }
            goto L_0x00d8
        L_0x00c9:
            org.xmlpull.v1.XmlPullParserException r0 = new org.xmlpull.v1.XmlPullParserException     // Catch:{ Exception -> 0x00bc }
            java.lang.String r1 = "No start tag found"
            r0.<init>(r1)     // Catch:{ Exception -> 0x00bc }
            throw r0     // Catch:{ Exception -> 0x00bc }
        L_0x00d1:
            java.lang.String r1 = "ResourceManagerInternal"
            java.lang.String r4 = "Exception while inflating drawable"
            android.util.Log.e(r1, r4, r0)     // Catch:{ all -> 0x00e6 }
        L_0x00d8:
            if (r7 != 0) goto L_0x00df
            p.l r0 = r11.f2394c     // Catch:{ all -> 0x00e6 }
            r0.b(r13, r3)     // Catch:{ all -> 0x00e6 }
        L_0x00df:
            if (r7 != 0) goto L_0x00e9
            android.graphics.drawable.Drawable r7 = r11.c(r12, r13)     // Catch:{ all -> 0x00e6 }
            goto L_0x00e9
        L_0x00e6:
            r12 = move-exception
            goto L_0x01a0
        L_0x00e9:
            if (r7 != 0) goto L_0x00ef
            android.graphics.drawable.Drawable r7 = A.i.getDrawable(r12, r13)     // Catch:{ all -> 0x00e6 }
        L_0x00ef:
            if (r7 == 0) goto L_0x018e
            android.content.res.ColorStateList r0 = r11.i(r12, r13)     // Catch:{ all -> 0x00e6 }
            if (r0 == 0) goto L_0x0112
            android.graphics.drawable.Drawable r12 = r7.mutate()     // Catch:{ all -> 0x00e6 }
            D.a.h(r12, r0)     // Catch:{ all -> 0x00e6 }
            H0.H r14 = r11.g     // Catch:{ all -> 0x00e6 }
            if (r14 != 0) goto L_0x0103
            goto L_0x010a
        L_0x0103:
            r14 = 2131230825(0x7f080069, float:1.8077714E38)
            if (r13 != r14) goto L_0x010a
            android.graphics.PorterDuff$Mode r2 = android.graphics.PorterDuff.Mode.MULTIPLY     // Catch:{ all -> 0x00e6 }
        L_0x010a:
            if (r2 == 0) goto L_0x010f
            D.a.i(r12, r2)     // Catch:{ all -> 0x00e6 }
        L_0x010f:
            r2 = r12
            goto L_0x018d
        L_0x0112:
            H0.H r0 = r11.g     // Catch:{ all -> 0x00e6 }
            if (r0 == 0) goto L_0x0183
            r0 = 2131230820(0x7f080064, float:1.8077704E38)
            r1 = 16908301(0x102000d, float:2.3877265E-38)
            r3 = 16908303(0x102000f, float:2.387727E-38)
            r4 = 16908288(0x1020000, float:2.387723E-38)
            r5 = 2130968825(0x7f0400f9, float:1.7546315E38)
            r6 = 2130968827(0x7f0400fb, float:1.7546319E38)
            if (r13 != r0) goto L_0x0150
            r13 = r7
            android.graphics.drawable.LayerDrawable r13 = (android.graphics.drawable.LayerDrawable) r13     // Catch:{ all -> 0x00e6 }
            android.graphics.drawable.Drawable r14 = r13.findDrawableByLayerId(r4)     // Catch:{ all -> 0x00e6 }
            int r0 = androidx.appcompat.widget.i1.c(r12, r6)     // Catch:{ all -> 0x00e6 }
            android.graphics.PorterDuff$Mode r2 = androidx.appcompat.widget.C0139z.f2559b     // Catch:{ all -> 0x00e6 }
            H0.H.A0(r14, r0, r2)     // Catch:{ all -> 0x00e6 }
            android.graphics.drawable.Drawable r14 = r13.findDrawableByLayerId(r3)     // Catch:{ all -> 0x00e6 }
            int r0 = androidx.appcompat.widget.i1.c(r12, r6)     // Catch:{ all -> 0x00e6 }
            H0.H.A0(r14, r0, r2)     // Catch:{ all -> 0x00e6 }
            android.graphics.drawable.Drawable r13 = r13.findDrawableByLayerId(r1)     // Catch:{ all -> 0x00e6 }
            int r12 = androidx.appcompat.widget.i1.c(r12, r5)     // Catch:{ all -> 0x00e6 }
        L_0x014c:
            H0.H.A0(r13, r12, r2)     // Catch:{ all -> 0x00e6 }
            goto L_0x018c
        L_0x0150:
            r0 = 2131230811(0x7f08005b, float:1.8077685E38)
            if (r13 == r0) goto L_0x015f
            r0 = 2131230810(0x7f08005a, float:1.8077683E38)
            if (r13 == r0) goto L_0x015f
            r0 = 2131230812(0x7f08005c, float:1.8077687E38)
            if (r13 != r0) goto L_0x0183
        L_0x015f:
            r13 = r7
            android.graphics.drawable.LayerDrawable r13 = (android.graphics.drawable.LayerDrawable) r13     // Catch:{ all -> 0x00e6 }
            android.graphics.drawable.Drawable r14 = r13.findDrawableByLayerId(r4)     // Catch:{ all -> 0x00e6 }
            int r0 = androidx.appcompat.widget.i1.b(r12, r6)     // Catch:{ all -> 0x00e6 }
            android.graphics.PorterDuff$Mode r2 = androidx.appcompat.widget.C0139z.f2559b     // Catch:{ all -> 0x00e6 }
            H0.H.A0(r14, r0, r2)     // Catch:{ all -> 0x00e6 }
            android.graphics.drawable.Drawable r14 = r13.findDrawableByLayerId(r3)     // Catch:{ all -> 0x00e6 }
            int r0 = androidx.appcompat.widget.i1.c(r12, r5)     // Catch:{ all -> 0x00e6 }
            H0.H.A0(r14, r0, r2)     // Catch:{ all -> 0x00e6 }
            android.graphics.drawable.Drawable r13 = r13.findDrawableByLayerId(r1)     // Catch:{ all -> 0x00e6 }
            int r12 = androidx.appcompat.widget.i1.c(r12, r5)     // Catch:{ all -> 0x00e6 }
            goto L_0x014c
        L_0x0183:
            boolean r12 = r11.m(r12, r13, r7)     // Catch:{ all -> 0x00e6 }
            if (r12 != 0) goto L_0x018c
            if (r14 == 0) goto L_0x018c
            goto L_0x018d
        L_0x018c:
            r2 = r7
        L_0x018d:
            r7 = r2
        L_0x018e:
            if (r7 == 0) goto L_0x0193
            androidx.appcompat.widget.C0138y0.a(r7)     // Catch:{ all -> 0x00e6 }
        L_0x0193:
            monitor-exit(r11)
            return r7
        L_0x0195:
            r12 = 0
            r11.f2397f = r12     // Catch:{ all -> 0x00e6 }
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException     // Catch:{ all -> 0x00e6 }
            java.lang.String r13 = "This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat."
            r12.<init>(r13)     // Catch:{ all -> 0x00e6 }
            throw r12     // Catch:{ all -> 0x00e6 }
        L_0x01a0:
            monitor-exit(r11)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.C0087a1.g(android.content.Context, int, boolean):android.graphics.drawable.Drawable");
    }

    public final synchronized ColorStateList i(Context context, int i2) {
        ColorStateList colorStateList;
        C0385l lVar;
        WeakHashMap weakHashMap = this.f2392a;
        ColorStateList colorStateList2 = null;
        if (weakHashMap == null || (lVar = (C0385l) weakHashMap.get(context)) == null) {
            colorStateList = null;
        } else {
            colorStateList = (ColorStateList) lVar.r(i2);
        }
        if (colorStateList == null) {
            H h2 = this.g;
            if (h2 != null) {
                colorStateList2 = h2.b0(context, i2);
            }
            if (colorStateList2 != null) {
                if (this.f2392a == null) {
                    this.f2392a = new WeakHashMap();
                }
                C0385l lVar2 = (C0385l) this.f2392a.get(context);
                if (lVar2 == null) {
                    lVar2 = new C0385l();
                    this.f2392a.put(context, lVar2);
                }
                lVar2.b(i2, colorStateList2);
            }
            colorStateList = colorStateList2;
        }
        return colorStateList;
    }

    public final synchronized void k(Context context) {
        C0381h hVar = (C0381h) this.f2395d.get(context);
        if (hVar != null) {
            hVar.clear();
        }
    }

    public final synchronized void l(H h2) {
        this.g = h2;
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x0057  */
    /* JADX WARNING: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean m(android.content.Context r8, int r9, android.graphics.drawable.Drawable r10) {
        /*
            r7 = this;
            H0.H r0 = r7.g
            r1 = 0
            if (r0 == 0) goto L_0x006c
            android.graphics.PorterDuff$Mode r2 = androidx.appcompat.widget.C0139z.f2559b
            java.lang.Object r3 = r0.f437a
            int[] r3 = (int[]) r3
            boolean r3 = H0.H.b(r9, r3)
            r4 = 1
            r5 = -1
            if (r3 == 0) goto L_0x0019
            r9 = 2130968827(0x7f0400fb, float:1.7546319E38)
        L_0x0016:
            r3 = r4
        L_0x0017:
            r0 = r5
            goto L_0x0055
        L_0x0019:
            java.lang.Object r3 = r0.f440d
            int[] r3 = (int[]) r3
            boolean r3 = H0.H.b(r9, r3)
            if (r3 == 0) goto L_0x0027
            r9 = 2130968825(0x7f0400f9, float:1.7546315E38)
            goto L_0x0016
        L_0x0027:
            java.lang.Object r0 = r0.f438b
            int[] r0 = (int[]) r0
            boolean r0 = H0.H.b(r9, r0)
            r3 = 16842801(0x1010031, float:2.3693695E-38)
            if (r0 == 0) goto L_0x0038
            android.graphics.PorterDuff$Mode r2 = android.graphics.PorterDuff.Mode.MULTIPLY
        L_0x0036:
            r9 = r3
            goto L_0x0016
        L_0x0038:
            r0 = 2131230797(0x7f08004d, float:1.8077657E38)
            if (r9 != r0) goto L_0x004c
            r9 = 1109603123(0x42233333, float:40.8)
            int r9 = java.lang.Math.round(r9)
            r0 = 16842800(0x1010030, float:2.3693693E-38)
            r3 = r4
            r6 = r0
            r0 = r9
            r9 = r6
            goto L_0x0055
        L_0x004c:
            r0 = 2131230779(0x7f08003b, float:1.807762E38)
            if (r9 != r0) goto L_0x0052
            goto L_0x0036
        L_0x0052:
            r9 = r1
            r3 = r9
            goto L_0x0017
        L_0x0055:
            if (r3 == 0) goto L_0x006c
            android.graphics.drawable.Drawable r10 = r10.mutate()
            int r8 = androidx.appcompat.widget.i1.c(r8, r9)
            android.graphics.PorterDuffColorFilter r8 = androidx.appcompat.widget.C0139z.c(r8, r2)
            r10.setColorFilter(r8)
            if (r0 == r5) goto L_0x006b
            r10.setAlpha(r0)
        L_0x006b:
            r1 = r4
        L_0x006c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.C0087a1.m(android.content.Context, int, android.graphics.drawable.Drawable):boolean");
    }
}
