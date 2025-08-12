package f;

import G.j;
import G.l;
import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.location.LocationManager;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.view.menu.C0081d;
import androidx.appcompat.view.menu.k;
import androidx.appcompat.view.menu.m;
import androidx.appcompat.view.menu.o;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.B1;
import androidx.appcompat.widget.C0130u0;
import androidx.appcompat.widget.C0132v0;
import androidx.appcompat.widget.C0139z;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.E1;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.m1;
import androidx.appcompat.widget.w1;
import androidx.core.view.C0144b0;
import androidx.core.view.C0164l0;
import androidx.core.view.O;
import com.guruvashishta.brahmaved.R;
import e.C0310a;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.WeakHashMap;
import k.C0355b;
import k.C0357d;
import k.C0362i;
import p.C0384k;
import z.i;

public final class D extends s implements m, LayoutInflater.Factory2 {

    /* renamed from: p0  reason: collision with root package name */
    public static final C0384k f4691p0 = new C0384k(0);

    /* renamed from: q0  reason: collision with root package name */
    public static final int[] f4692q0 = {16842836};

    /* renamed from: r0  reason: collision with root package name */
    public static final boolean f4693r0 = (!"robolectric".equals(Build.FINGERPRINT));

    /* renamed from: A  reason: collision with root package name */
    public u f4694A;

    /* renamed from: B  reason: collision with root package name */
    public u f4695B;

    /* renamed from: C  reason: collision with root package name */
    public C0355b f4696C;

    /* renamed from: D  reason: collision with root package name */
    public ActionBarContextView f4697D;

    /* renamed from: E  reason: collision with root package name */
    public PopupWindow f4698E;
    public t F;

    /* renamed from: G  reason: collision with root package name */
    public C0164l0 f4699G = null;

    /* renamed from: H  reason: collision with root package name */
    public boolean f4700H;

    /* renamed from: I  reason: collision with root package name */
    public ViewGroup f4701I;

    /* renamed from: J  reason: collision with root package name */
    public TextView f4702J;

    /* renamed from: K  reason: collision with root package name */
    public View f4703K;

    /* renamed from: L  reason: collision with root package name */
    public boolean f4704L;

    /* renamed from: M  reason: collision with root package name */
    public boolean f4705M;

    /* renamed from: N  reason: collision with root package name */
    public boolean f4706N;

    /* renamed from: O  reason: collision with root package name */
    public boolean f4707O;

    /* renamed from: P  reason: collision with root package name */
    public boolean f4708P;

    /* renamed from: Q  reason: collision with root package name */
    public boolean f4709Q;

    /* renamed from: R  reason: collision with root package name */
    public boolean f4710R;
    public boolean S;

    /* renamed from: T  reason: collision with root package name */
    public C[] f4711T;

    /* renamed from: U  reason: collision with root package name */
    public C f4712U;

    /* renamed from: V  reason: collision with root package name */
    public boolean f4713V;

    /* renamed from: W  reason: collision with root package name */
    public boolean f4714W;

    /* renamed from: X  reason: collision with root package name */
    public boolean f4715X;

    /* renamed from: Y  reason: collision with root package name */
    public boolean f4716Y;

    /* renamed from: Z  reason: collision with root package name */
    public Configuration f4717Z;

    /* renamed from: a0  reason: collision with root package name */
    public final int f4718a0 = -100;

    /* renamed from: b0  reason: collision with root package name */
    public int f4719b0;

    /* renamed from: c0  reason: collision with root package name */
    public int f4720c0;

    /* renamed from: d0  reason: collision with root package name */
    public boolean f4721d0;

    /* renamed from: e0  reason: collision with root package name */
    public A f4722e0;

    /* renamed from: f0  reason: collision with root package name */
    public A f4723f0;

    /* renamed from: g0  reason: collision with root package name */
    public boolean f4724g0;

    /* renamed from: h0  reason: collision with root package name */
    public int f4725h0;

    /* renamed from: i0  reason: collision with root package name */
    public final t f4726i0 = new t(this, 0);

    /* renamed from: j0  reason: collision with root package name */
    public boolean f4727j0;

    /* renamed from: k0  reason: collision with root package name */
    public Rect f4728k0;

    /* renamed from: l0  reason: collision with root package name */
    public Rect f4729l0;

    /* renamed from: m0  reason: collision with root package name */
    public I f4730m0;

    /* renamed from: n0  reason: collision with root package name */
    public OnBackInvokedDispatcher f4731n0;

    /* renamed from: o0  reason: collision with root package name */
    public OnBackInvokedCallback f4732o0;

    /* renamed from: r  reason: collision with root package name */
    public final Object f4733r;

    /* renamed from: s  reason: collision with root package name */
    public final Context f4734s;

    /* renamed from: t  reason: collision with root package name */
    public Window f4735t;

    /* renamed from: u  reason: collision with root package name */
    public z f4736u;

    /* renamed from: v  reason: collision with root package name */
    public final C0326o f4737v;

    /* renamed from: w  reason: collision with root package name */
    public Q f4738w;

    /* renamed from: x  reason: collision with root package name */
    public C0362i f4739x;

    /* renamed from: y  reason: collision with root package name */
    public CharSequence f4740y;

    /* renamed from: z  reason: collision with root package name */
    public C0130u0 f4741z;

    public D(Context context, Window window, C0326o oVar, Object obj) {
        C0325n nVar = null;
        this.f4734s = context;
        this.f4737v = oVar;
        this.f4733r = obj;
        if (obj instanceof Dialog) {
            while (true) {
                if (context != null) {
                    if (!(context instanceof C0325n)) {
                        if (!(context instanceof ContextWrapper)) {
                            break;
                        }
                        context = ((ContextWrapper) context).getBaseContext();
                    } else {
                        nVar = (C0325n) context;
                        break;
                    }
                } else {
                    break;
                }
            }
            if (nVar != null) {
                this.f4718a0 = ((D) nVar.d()).f4718a0;
            }
        }
        if (this.f4718a0 == -100) {
            C0384k kVar = f4691p0;
            Integer num = (Integer) kVar.get(this.f4733r.getClass().getName());
            if (num != null) {
                this.f4718a0 = num.intValue();
                kVar.remove(this.f4733r.getClass().getName());
            }
        }
        if (window != null) {
            q(window);
        }
        C0139z.d();
    }

    public static j B(Configuration configuration) {
        if (Build.VERSION.SDK_INT >= 24) {
            return x.b(configuration);
        }
        return j.b(w.b(configuration.locale));
    }

    public static j r(Context context) {
        j jVar;
        j jVar2;
        Locale locale;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 33 || (jVar = s.f4881f) == null) {
            return null;
        }
        j B2 = B(context.getApplicationContext().getResources().getConfiguration());
        int i3 = 0;
        l lVar = jVar.f284a;
        if (i2 >= 24) {
            if (lVar.isEmpty()) {
                jVar2 = j.f283b;
            } else {
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                while (true) {
                    if (i3 >= B2.f284a.size() + lVar.size()) {
                        break;
                    }
                    if (i3 < lVar.size()) {
                        locale = lVar.get(i3);
                    } else {
                        locale = B2.f284a.get(i3 - lVar.size());
                    }
                    if (locale != null) {
                        linkedHashSet.add(locale);
                    }
                    i3++;
                }
                jVar2 = j.a((Locale[]) linkedHashSet.toArray(new Locale[linkedHashSet.size()]));
            }
        } else if (lVar.isEmpty()) {
            jVar2 = j.f283b;
        } else {
            jVar2 = j.b(w.b(lVar.get(0)));
        }
        if (jVar2.f284a.isEmpty()) {
            return B2;
        }
        return jVar2;
    }

    public static Configuration v(Context context, int i2, j jVar, Configuration configuration, boolean z2) {
        int i3;
        if (i2 == 1) {
            i3 = 16;
        } else if (i2 == 2) {
            i3 = 32;
        } else if (z2) {
            i3 = 0;
        } else {
            i3 = context.getApplicationContext().getResources().getConfiguration().uiMode & 48;
        }
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i3 | (configuration2.uiMode & -49);
        if (jVar != null) {
            if (Build.VERSION.SDK_INT >= 24) {
                x.d(configuration2, jVar);
            } else {
                l lVar = jVar.f284a;
                configuration2.setLocale(lVar.get(0));
                configuration2.setLayoutDirection(lVar.get(0));
            }
        }
        return configuration2;
    }

    public final C0081d A(Context context) {
        if (this.f4722e0 == null) {
            if (C0.m.f143e == null) {
                Context applicationContext = context.getApplicationContext();
                C0.m.f143e = new C0.m(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
            }
            this.f4722e0 = new A(this, C0.m.f143e);
        }
        return this.f4722e0;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v0, resolved type: f.C[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v1, resolved type: java.lang.Object[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v0, resolved type: f.C} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v2, resolved type: f.C[]} */
    /* JADX WARNING: type inference failed for: r2v1, types: [java.lang.Object, f.C] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final f.C C(int r5) {
        /*
            r4 = this;
            f.C[] r0 = r4.f4711T
            r1 = 0
            if (r0 == 0) goto L_0x0008
            int r2 = r0.length
            if (r2 > r5) goto L_0x0015
        L_0x0008:
            int r2 = r5 + 1
            f.C[] r2 = new f.C[r2]
            if (r0 == 0) goto L_0x0012
            int r3 = r0.length
            java.lang.System.arraycopy(r0, r1, r2, r1, r3)
        L_0x0012:
            r4.f4711T = r2
            r0 = r2
        L_0x0015:
            r2 = r0[r5]
            if (r2 != 0) goto L_0x0024
            f.C r2 = new f.C
            r2.<init>()
            r2.f4677a = r5
            r2.n = r1
            r0[r5] = r2
        L_0x0024:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: f.D.C(int):f.C");
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x002e  */
    /* JADX WARNING: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void D() {
        /*
            r3 = this;
            r3.y()
            boolean r0 = r3.f4706N
            if (r0 == 0) goto L_0x0033
            f.Q r0 = r3.f4738w
            if (r0 == 0) goto L_0x000c
            goto L_0x0033
        L_0x000c:
            java.lang.Object r0 = r3.f4733r
            boolean r1 = r0 instanceof android.app.Activity
            if (r1 == 0) goto L_0x001e
            f.Q r1 = new f.Q
            android.app.Activity r0 = (android.app.Activity) r0
            boolean r2 = r3.f4707O
            r1.<init>(r0, r2)
        L_0x001b:
            r3.f4738w = r1
            goto L_0x002a
        L_0x001e:
            boolean r1 = r0 instanceof android.app.Dialog
            if (r1 == 0) goto L_0x002a
            f.Q r1 = new f.Q
            android.app.Dialog r0 = (android.app.Dialog) r0
            r1.<init>(r0)
            goto L_0x001b
        L_0x002a:
            f.Q r0 = r3.f4738w
            if (r0 == 0) goto L_0x0033
            boolean r1 = r3.f4727j0
            r0.d(r1)
        L_0x0033:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: f.D.D():void");
    }

    public final void E(int i2) {
        this.f4725h0 = (1 << i2) | this.f4725h0;
        if (!this.f4724g0) {
            View decorView = this.f4735t.getDecorView();
            WeakHashMap weakHashMap = C0144b0.f2916a;
            decorView.postOnAnimation(this.f4726i0);
            this.f4724g0 = true;
        }
    }

    public final int F(Context context, int i2) {
        if (i2 == -100) {
            return -1;
        }
        if (i2 != -1) {
            if (i2 != 0) {
                if (!(i2 == 1 || i2 == 2)) {
                    if (i2 == 3) {
                        if (this.f4723f0 == null) {
                            this.f4723f0 = new A(this, context);
                        }
                        return this.f4723f0.e();
                    }
                    throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                }
            } else if (((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() == 0) {
                return -1;
            } else {
                return A(context).e();
            }
        }
        return i2;
    }

    public final boolean G() {
        C0132v0 v0Var;
        boolean z2 = this.f4713V;
        this.f4713V = false;
        C C2 = C(0);
        if (C2.f4688m) {
            if (!z2) {
                u(C2, true);
            }
            return true;
        }
        C0355b bVar = this.f4696C;
        if (bVar != null) {
            bVar.a();
            return true;
        }
        D();
        Q q2 = this.f4738w;
        if (q2 == null || (v0Var = q2.f4766e) == null || !((w1) v0Var).f2529a.hasExpandedActionView()) {
            return false;
        }
        ((w1) q2.f4766e).f2529a.collapseActionView();
        return true;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:70:0x014f, code lost:
        if (r3 != null) goto L_0x0151;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:0x016f, code lost:
        if (r3.f2114j.getCount() > 0) goto L_0x0171;
     */
    /* JADX WARNING: Removed duplicated region for block: B:92:0x01cd  */
    /* JADX WARNING: Removed duplicated region for block: B:95:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void H(f.C r18, android.view.KeyEvent r19) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            boolean r2 = r1.f4688m
            if (r2 != 0) goto L_0x01d3
            boolean r2 = r0.f4716Y
            if (r2 == 0) goto L_0x000e
            goto L_0x01d3
        L_0x000e:
            int r2 = r1.f4677a
            android.content.Context r3 = r0.f4734s
            if (r2 != 0) goto L_0x0024
            android.content.res.Resources r4 = r3.getResources()
            android.content.res.Configuration r4 = r4.getConfiguration()
            int r4 = r4.screenLayout
            r4 = r4 & 15
            r5 = 4
            if (r4 != r5) goto L_0x0024
            return
        L_0x0024:
            android.view.Window r4 = r0.f4735t
            android.view.Window$Callback r4 = r4.getCallback()
            r5 = 1
            if (r4 == 0) goto L_0x0039
            androidx.appcompat.view.menu.o r6 = r1.f4683h
            boolean r4 = r4.onMenuOpened(r2, r6)
            if (r4 != 0) goto L_0x0039
            r0.u(r1, r5)
            return
        L_0x0039:
            java.lang.String r4 = "window"
            java.lang.Object r4 = r3.getSystemService(r4)
            android.view.WindowManager r4 = (android.view.WindowManager) r4
            if (r4 != 0) goto L_0x0044
            return
        L_0x0044:
            boolean r6 = r17.J(r18, r19)
            if (r6 != 0) goto L_0x004b
            return
        L_0x004b:
            f.B r6 = r1.f4681e
            r7 = 0
            r8 = -2
            if (r6 == 0) goto L_0x0068
            boolean r9 = r1.n
            if (r9 == 0) goto L_0x0056
            goto L_0x0068
        L_0x0056:
            android.view.View r3 = r1.g
            if (r3 == 0) goto L_0x01aa
            android.view.ViewGroup$LayoutParams r3 = r3.getLayoutParams()
            if (r3 == 0) goto L_0x01aa
            int r3 = r3.width
            r6 = -1
            if (r3 != r6) goto L_0x01aa
            r10 = r6
            goto L_0x01ab
        L_0x0068:
            if (r6 != 0) goto L_0x00e1
            r17.D()
            f.Q r6 = r0.f4738w
            if (r6 == 0) goto L_0x0076
            android.content.Context r6 = r6.b()
            goto L_0x0077
        L_0x0076:
            r6 = 0
        L_0x0077:
            if (r6 != 0) goto L_0x007a
            goto L_0x007b
        L_0x007a:
            r3 = r6
        L_0x007b:
            android.util.TypedValue r6 = new android.util.TypedValue
            r6.<init>()
            android.content.res.Resources r9 = r3.getResources()
            android.content.res.Resources$Theme r9 = r9.newTheme()
            android.content.res.Resources$Theme r10 = r3.getTheme()
            r9.setTo(r10)
            r10 = 2130968580(0x7f040004, float:1.7545818E38)
            r9.resolveAttribute(r10, r6, r5)
            int r10 = r6.resourceId
            if (r10 == 0) goto L_0x009c
            r9.applyStyle(r10, r5)
        L_0x009c:
            r10 = 2130969465(0x7f040379, float:1.7547613E38)
            r9.resolveAttribute(r10, r6, r5)
            int r6 = r6.resourceId
            if (r6 == 0) goto L_0x00aa
        L_0x00a6:
            r9.applyStyle(r6, r5)
            goto L_0x00ae
        L_0x00aa:
            r6 = 2131952147(0x7f130213, float:1.9540729E38)
            goto L_0x00a6
        L_0x00ae:
            k.d r6 = new k.d
            r6.<init>(r3, r7)
            android.content.res.Resources$Theme r3 = r6.getTheme()
            r3.setTo(r9)
            r1.f4685j = r6
            int[] r3 = e.C0310a.f4615j
            android.content.res.TypedArray r3 = r6.obtainStyledAttributes(r3)
            r6 = 86
            int r6 = r3.getResourceId(r6, r7)
            r1.f4678b = r6
            int r6 = r3.getResourceId(r5, r7)
            r1.f4680d = r6
            r3.recycle()
            f.B r3 = new f.B
            k.d r6 = r1.f4685j
            r3.<init>(r0, r6)
            r1.f4681e = r3
            r3 = 81
            r1.f4679c = r3
            goto L_0x00f0
        L_0x00e1:
            boolean r3 = r1.n
            if (r3 == 0) goto L_0x00f0
            int r3 = r6.getChildCount()
            if (r3 <= 0) goto L_0x00f0
            f.B r3 = r1.f4681e
            r3.removeAllViews()
        L_0x00f0:
            android.view.View r3 = r1.g
            if (r3 == 0) goto L_0x00f7
            r1.f4682f = r3
            goto L_0x0151
        L_0x00f7:
            androidx.appcompat.view.menu.o r3 = r1.f4683h
            if (r3 != 0) goto L_0x00fd
            goto L_0x01d1
        L_0x00fd:
            f.u r3 = r0.f4695B
            if (r3 != 0) goto L_0x0109
            f.u r3 = new f.u
            r6 = 3
            r3.<init>(r0, r6)
            r0.f4695B = r3
        L_0x0109:
            f.u r3 = r0.f4695B
            androidx.appcompat.view.menu.k r6 = r1.f4684i
            if (r6 != 0) goto L_0x011f
            androidx.appcompat.view.menu.k r6 = new androidx.appcompat.view.menu.k
            k.d r9 = r1.f4685j
            r6.<init>(r9)
            r1.f4684i = r6
            r6.f2113i = r3
            androidx.appcompat.view.menu.o r3 = r1.f4683h
            r3.addMenuPresenter(r6)
        L_0x011f:
            androidx.appcompat.view.menu.k r3 = r1.f4684i
            f.B r6 = r1.f4681e
            androidx.appcompat.view.menu.ExpandedMenuView r9 = r3.g
            if (r9 != 0) goto L_0x014b
            android.view.LayoutInflater r9 = r3.f2111d
            r10 = 2131492877(0x7f0c000d, float:1.8609218E38)
            android.view.View r6 = r9.inflate(r10, r6, r7)
            androidx.appcompat.view.menu.ExpandedMenuView r6 = (androidx.appcompat.view.menu.ExpandedMenuView) r6
            r3.g = r6
            androidx.appcompat.view.menu.j r6 = r3.f2114j
            if (r6 != 0) goto L_0x013f
            androidx.appcompat.view.menu.j r6 = new androidx.appcompat.view.menu.j
            r6.<init>(r3)
            r3.f2114j = r6
        L_0x013f:
            androidx.appcompat.view.menu.ExpandedMenuView r6 = r3.g
            androidx.appcompat.view.menu.j r9 = r3.f2114j
            r6.setAdapter(r9)
            androidx.appcompat.view.menu.ExpandedMenuView r6 = r3.g
            r6.setOnItemClickListener(r3)
        L_0x014b:
            androidx.appcompat.view.menu.ExpandedMenuView r3 = r3.g
            r1.f4682f = r3
            if (r3 == 0) goto L_0x01d1
        L_0x0151:
            android.view.View r3 = r1.f4682f
            if (r3 != 0) goto L_0x0157
            goto L_0x01d1
        L_0x0157:
            android.view.View r3 = r1.g
            if (r3 == 0) goto L_0x015c
            goto L_0x0171
        L_0x015c:
            androidx.appcompat.view.menu.k r3 = r1.f4684i
            androidx.appcompat.view.menu.j r6 = r3.f2114j
            if (r6 != 0) goto L_0x0169
            androidx.appcompat.view.menu.j r6 = new androidx.appcompat.view.menu.j
            r6.<init>(r3)
            r3.f2114j = r6
        L_0x0169:
            androidx.appcompat.view.menu.j r3 = r3.f2114j
            int r3 = r3.getCount()
            if (r3 <= 0) goto L_0x01d1
        L_0x0171:
            android.view.View r3 = r1.f4682f
            android.view.ViewGroup$LayoutParams r3 = r3.getLayoutParams()
            if (r3 != 0) goto L_0x017e
            android.view.ViewGroup$LayoutParams r3 = new android.view.ViewGroup$LayoutParams
            r3.<init>(r8, r8)
        L_0x017e:
            int r6 = r1.f4678b
            f.B r9 = r1.f4681e
            r9.setBackgroundResource(r6)
            android.view.View r6 = r1.f4682f
            android.view.ViewParent r6 = r6.getParent()
            boolean r9 = r6 instanceof android.view.ViewGroup
            if (r9 == 0) goto L_0x0196
            android.view.ViewGroup r6 = (android.view.ViewGroup) r6
            android.view.View r9 = r1.f4682f
            r6.removeView(r9)
        L_0x0196:
            f.B r6 = r1.f4681e
            android.view.View r9 = r1.f4682f
            r6.addView(r9, r3)
            android.view.View r3 = r1.f4682f
            boolean r3 = r3.hasFocus()
            if (r3 != 0) goto L_0x01aa
            android.view.View r3 = r1.f4682f
            r3.requestFocus()
        L_0x01aa:
            r10 = r8
        L_0x01ab:
            r1.f4687l = r7
            android.view.WindowManager$LayoutParams r3 = new android.view.WindowManager$LayoutParams
            r13 = 0
            r14 = 1002(0x3ea, float:1.404E-42)
            r11 = -2
            r12 = 0
            r15 = 8519680(0x820000, float:1.1938615E-38)
            r16 = -3
            r9 = r3
            r9.<init>(r10, r11, r12, r13, r14, r15, r16)
            int r6 = r1.f4679c
            r3.gravity = r6
            int r6 = r1.f4680d
            r3.windowAnimations = r6
            f.B r6 = r1.f4681e
            r4.addView(r6, r3)
            r1.f4688m = r5
            if (r2 != 0) goto L_0x01d0
            r17.L()
        L_0x01d0:
            return
        L_0x01d1:
            r1.n = r5
        L_0x01d3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: f.D.H(f.C, android.view.KeyEvent):void");
    }

    public final boolean I(C c3, int i2, KeyEvent keyEvent) {
        o oVar;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((c3.f4686k || J(c3, keyEvent)) && (oVar = c3.f4683h) != null) {
            return oVar.performShortcut(i2, keyEvent, 1);
        }
        return false;
    }

    public final boolean J(C c3, KeyEvent keyEvent) {
        boolean z2;
        int i2;
        boolean z3;
        C0130u0 u0Var;
        C0130u0 u0Var2;
        C0130u0 u0Var3;
        Resources.Theme theme;
        C0130u0 u0Var4;
        if (this.f4716Y) {
            return false;
        }
        if (c3.f4686k) {
            return true;
        }
        C c4 = this.f4712U;
        if (!(c4 == null || c4 == c3)) {
            u(c4, false);
        }
        Window.Callback callback = this.f4735t.getCallback();
        int i3 = c3.f4677a;
        if (callback != null) {
            c3.g = callback.onCreatePanelView(i3);
        }
        if (i3 == 0 || i3 == 108) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 && (u0Var4 = this.f4741z) != null) {
            ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) u0Var4;
            actionBarOverlayLayout.e();
            ((w1) actionBarOverlayLayout.f2228i).f2539l = true;
        }
        if (c3.g == null) {
            o oVar = c3.f4683h;
            if (oVar == null || c3.f4689o) {
                if (oVar == null) {
                    Context context = this.f4734s;
                    if ((i3 == 0 || i3 == 108) && this.f4741z != null) {
                        TypedValue typedValue = new TypedValue();
                        Resources.Theme theme2 = context.getTheme();
                        theme2.resolveAttribute(R.attr.actionBarTheme, typedValue, true);
                        if (typedValue.resourceId != 0) {
                            theme = context.getResources().newTheme();
                            theme.setTo(theme2);
                            theme.applyStyle(typedValue.resourceId, true);
                            theme.resolveAttribute(R.attr.actionBarWidgetTheme, typedValue, true);
                        } else {
                            theme2.resolveAttribute(R.attr.actionBarWidgetTheme, typedValue, true);
                            theme = null;
                        }
                        if (typedValue.resourceId != 0) {
                            if (theme == null) {
                                theme = context.getResources().newTheme();
                                theme.setTo(theme2);
                            }
                            theme.applyStyle(typedValue.resourceId, true);
                        }
                        if (theme != null) {
                            C0357d dVar = new C0357d(context, 0);
                            dVar.getTheme().setTo(theme);
                            context = dVar;
                        }
                    }
                    o oVar2 = new o(context);
                    oVar2.setCallback(this);
                    o oVar3 = c3.f4683h;
                    if (oVar2 != oVar3) {
                        if (oVar3 != null) {
                            oVar3.removeMenuPresenter(c3.f4684i);
                        }
                        c3.f4683h = oVar2;
                        k kVar = c3.f4684i;
                        if (kVar != null) {
                            oVar2.addMenuPresenter(kVar);
                        }
                    }
                    if (c3.f4683h == null) {
                        return false;
                    }
                }
                if (z2 && (u0Var3 = this.f4741z) != null) {
                    if (this.f4694A == null) {
                        this.f4694A = new u(this, 2);
                    }
                    ((ActionBarOverlayLayout) u0Var3).f(c3.f4683h, this.f4694A);
                }
                c3.f4683h.stopDispatchingItemsChanged();
                if (!callback.onCreatePanelMenu(i3, c3.f4683h)) {
                    o oVar4 = c3.f4683h;
                    if (oVar4 != null) {
                        if (oVar4 != null) {
                            oVar4.removeMenuPresenter(c3.f4684i);
                        }
                        c3.f4683h = null;
                    }
                    if (z2 && (u0Var2 = this.f4741z) != null) {
                        ((ActionBarOverlayLayout) u0Var2).f((o) null, this.f4694A);
                    }
                    return false;
                }
                c3.f4689o = false;
            }
            c3.f4683h.stopDispatchingItemsChanged();
            Bundle bundle = c3.f4690p;
            if (bundle != null) {
                c3.f4683h.restoreActionViewStates(bundle);
                c3.f4690p = null;
            }
            if (!callback.onPreparePanel(0, c3.g, c3.f4683h)) {
                if (z2 && (u0Var = this.f4741z) != null) {
                    ((ActionBarOverlayLayout) u0Var).f((o) null, this.f4694A);
                }
                c3.f4683h.startDispatchingItemsChanged();
                return false;
            }
            if (keyEvent != null) {
                i2 = keyEvent.getDeviceId();
            } else {
                i2 = -1;
            }
            if (KeyCharacterMap.load(i2).getKeyboardType() != 1) {
                z3 = true;
            } else {
                z3 = false;
            }
            c3.f4683h.setQwertyMode(z3);
            c3.f4683h.startDispatchingItemsChanged();
        }
        c3.f4686k = true;
        c3.f4687l = false;
        this.f4712U = c3;
        return true;
    }

    public final void K() {
        if (this.f4700H) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    public final void L() {
        OnBackInvokedCallback onBackInvokedCallback;
        OnBackInvokedCallback onBackInvokedCallback2;
        if (Build.VERSION.SDK_INT >= 33) {
            boolean z2 = false;
            if (this.f4731n0 != null && (C(0).f4688m || this.f4696C != null)) {
                z2 = true;
            }
            if (z2 && this.f4732o0 == null) {
                onBackInvokedCallback2 = y.b(this.f4731n0, this);
            } else if (!z2 && (onBackInvokedCallback = this.f4732o0) != null) {
                y.c(this.f4731n0, onBackInvokedCallback);
                onBackInvokedCallback2 = null;
            } else {
                return;
            }
            this.f4732o0 = onBackInvokedCallback2;
        }
    }

    public final void c() {
        LayoutInflater from = LayoutInflater.from(this.f4734s);
        if (from.getFactory() == null) {
            from.setFactory2(this);
        } else if (!(from.getFactory2() instanceof D)) {
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
    }

    public final void d() {
        if (this.f4738w != null) {
            D();
            this.f4738w.getClass();
            E(0);
        }
    }

    public final void f() {
        String str;
        this.f4714W = true;
        p(false, true);
        z();
        Object obj = this.f4733r;
        if (obj instanceof Activity) {
            try {
                Activity activity = (Activity) obj;
                str = i.c(activity, activity.getComponentName());
            } catch (PackageManager.NameNotFoundException e2) {
                throw new IllegalArgumentException(e2);
            } catch (IllegalArgumentException unused) {
                str = null;
            }
            if (str != null) {
                Q q2 = this.f4738w;
                if (q2 == null) {
                    this.f4727j0 = true;
                } else {
                    q2.d(true);
                }
            }
            synchronized (s.f4885p) {
                s.h(this);
                s.f4884o.add(new WeakReference(this));
            }
        }
        this.f4717Z = new Configuration(this.f4734s.getResources().getConfiguration());
        this.f4715X = true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:24:0x0060  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0067  */
    /* JADX WARNING: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void g() {
        /*
            r3 = this;
            java.lang.Object r0 = r3.f4733r
            boolean r0 = r0 instanceof android.app.Activity
            if (r0 == 0) goto L_0x0011
            java.lang.Object r0 = f.s.f4885p
            monitor-enter(r0)
            f.s.h(r3)     // Catch:{ all -> 0x000e }
            monitor-exit(r0)     // Catch:{ all -> 0x000e }
            goto L_0x0011
        L_0x000e:
            r1 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x000e }
            throw r1
        L_0x0011:
            boolean r0 = r3.f4724g0
            if (r0 == 0) goto L_0x0020
            android.view.Window r0 = r3.f4735t
            android.view.View r0 = r0.getDecorView()
            f.t r1 = r3.f4726i0
            r0.removeCallbacks(r1)
        L_0x0020:
            r0 = 1
            r3.f4716Y = r0
            int r0 = r3.f4718a0
            r1 = -100
            if (r0 == r1) goto L_0x004d
            java.lang.Object r0 = r3.f4733r
            boolean r1 = r0 instanceof android.app.Activity
            if (r1 == 0) goto L_0x004d
            android.app.Activity r0 = (android.app.Activity) r0
            boolean r0 = r0.isChangingConfigurations()
            if (r0 == 0) goto L_0x004d
            p.k r0 = f4691p0
            java.lang.Object r1 = r3.f4733r
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getName()
            int r2 = r3.f4718a0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0.put(r1, r2)
            goto L_0x005c
        L_0x004d:
            p.k r0 = f4691p0
            java.lang.Object r1 = r3.f4733r
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getName()
            r0.remove(r1)
        L_0x005c:
            f.A r0 = r3.f4722e0
            if (r0 == 0) goto L_0x0063
            r0.c()
        L_0x0063:
            f.A r0 = r3.f4723f0
            if (r0 == 0) goto L_0x006a
            r0.c()
        L_0x006a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: f.D.g():void");
    }

    public final boolean i(int i2) {
        if (i2 == 8) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            i2 = 108;
        } else if (i2 == 9) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
            i2 = 109;
        }
        if (this.f4710R && i2 == 108) {
            return false;
        }
        if (this.f4706N && i2 == 1) {
            this.f4706N = false;
        }
        if (i2 == 1) {
            K();
            this.f4710R = true;
            return true;
        } else if (i2 == 2) {
            K();
            this.f4704L = true;
            return true;
        } else if (i2 == 5) {
            K();
            this.f4705M = true;
            return true;
        } else if (i2 == 10) {
            K();
            this.f4708P = true;
            return true;
        } else if (i2 == 108) {
            K();
            this.f4706N = true;
            return true;
        } else if (i2 != 109) {
            return this.f4735t.requestFeature(i2);
        } else {
            K();
            this.f4707O = true;
            return true;
        }
    }

    public final void k(int i2) {
        y();
        ViewGroup viewGroup = (ViewGroup) this.f4701I.findViewById(16908290);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.f4734s).inflate(i2, viewGroup);
        this.f4736u.a(this.f4735t.getCallback());
    }

    public final void l(View view) {
        y();
        ViewGroup viewGroup = (ViewGroup) this.f4701I.findViewById(16908290);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.f4736u.a(this.f4735t.getCallback());
    }

    public final void m(View view, ViewGroup.LayoutParams layoutParams) {
        y();
        ViewGroup viewGroup = (ViewGroup) this.f4701I.findViewById(16908290);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.f4736u.a(this.f4735t.getCallback());
    }

    public final void n(CharSequence charSequence) {
        this.f4740y = charSequence;
        C0130u0 u0Var = this.f4741z;
        if (u0Var != null) {
            u0Var.setWindowTitle(charSequence);
            return;
        }
        Q q2 = this.f4738w;
        if (q2 != null) {
            w1 w1Var = (w1) q2.f4766e;
            if (!w1Var.g) {
                w1Var.f2535h = charSequence;
                if ((w1Var.f2530b & 8) != 0) {
                    Toolbar toolbar = w1Var.f2529a;
                    toolbar.setTitle(charSequence);
                    if (w1Var.g) {
                        C0144b0.p(toolbar.getRootView(), charSequence);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        TextView textView = this.f4702J;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        I i2;
        if (this.f4730m0 == null) {
            int[] iArr = C0310a.f4615j;
            Context context2 = this.f4734s;
            TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(iArr);
            String string = obtainStyledAttributes.getString(116);
            obtainStyledAttributes.recycle();
            if (string == null) {
                i2 = new I();
            } else {
                try {
                    this.f4730m0 = (I) context2.getClassLoader().loadClass(string).getDeclaredConstructor((Class[]) null).newInstance((Object[]) null);
                } catch (Throwable th) {
                    Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + string + ". Falling back to default.", th);
                    i2 = new I();
                }
            }
            this.f4730m0 = i2;
        }
        I i3 = this.f4730m0;
        int i4 = B1.f2254a;
        return i3.createView(view, str, context, attributeSet, false, false, true, false);
    }

    public final boolean onMenuItemSelected(o oVar, MenuItem menuItem) {
        int i2;
        C c3;
        Window.Callback callback = this.f4735t.getCallback();
        if (callback != null && !this.f4716Y) {
            o rootMenu = oVar.getRootMenu();
            C[] cArr = this.f4711T;
            if (cArr != null) {
                i2 = cArr.length;
            } else {
                i2 = 0;
            }
            int i3 = 0;
            while (true) {
                if (i3 < i2) {
                    c3 = cArr[i3];
                    if (c3 != null && c3.f4683h == rootMenu) {
                        break;
                    }
                    i3++;
                } else {
                    c3 = null;
                    break;
                }
            }
            if (c3 != null) {
                return callback.onMenuItemSelected(c3.f4677a, menuItem);
            }
        }
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0034, code lost:
        if (((androidx.appcompat.widget.w1) r6.f2228i).f2529a.isOverflowMenuShowPending() != false) goto L_0x0036;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onMenuModeChange(androidx.appcompat.view.menu.o r6) {
        /*
            r5 = this;
            androidx.appcompat.widget.u0 r6 = r5.f4741z
            r0 = 1
            r1 = 0
            if (r6 == 0) goto L_0x00b6
            androidx.appcompat.widget.ActionBarOverlayLayout r6 = (androidx.appcompat.widget.ActionBarOverlayLayout) r6
            r6.e()
            androidx.appcompat.widget.v0 r6 = r6.f2228i
            androidx.appcompat.widget.w1 r6 = (androidx.appcompat.widget.w1) r6
            androidx.appcompat.widget.Toolbar r6 = r6.f2529a
            boolean r6 = r6.canShowOverflowMenu()
            if (r6 == 0) goto L_0x00b6
            android.content.Context r6 = r5.f4734s
            android.view.ViewConfiguration r6 = android.view.ViewConfiguration.get(r6)
            boolean r6 = r6.hasPermanentMenuKey()
            if (r6 == 0) goto L_0x0036
            androidx.appcompat.widget.u0 r6 = r5.f4741z
            androidx.appcompat.widget.ActionBarOverlayLayout r6 = (androidx.appcompat.widget.ActionBarOverlayLayout) r6
            r6.e()
            androidx.appcompat.widget.v0 r6 = r6.f2228i
            androidx.appcompat.widget.w1 r6 = (androidx.appcompat.widget.w1) r6
            androidx.appcompat.widget.Toolbar r6 = r6.f2529a
            boolean r6 = r6.isOverflowMenuShowPending()
            if (r6 == 0) goto L_0x00b6
        L_0x0036:
            android.view.Window r6 = r5.f4735t
            android.view.Window$Callback r6 = r6.getCallback()
            androidx.appcompat.widget.u0 r2 = r5.f4741z
            androidx.appcompat.widget.ActionBarOverlayLayout r2 = (androidx.appcompat.widget.ActionBarOverlayLayout) r2
            r2.e()
            androidx.appcompat.widget.v0 r2 = r2.f2228i
            androidx.appcompat.widget.w1 r2 = (androidx.appcompat.widget.w1) r2
            androidx.appcompat.widget.Toolbar r2 = r2.f2529a
            boolean r2 = r2.isOverflowMenuShowing()
            r3 = 108(0x6c, float:1.51E-43)
            if (r2 == 0) goto L_0x006f
            androidx.appcompat.widget.u0 r0 = r5.f4741z
            androidx.appcompat.widget.ActionBarOverlayLayout r0 = (androidx.appcompat.widget.ActionBarOverlayLayout) r0
            r0.e()
            androidx.appcompat.widget.v0 r0 = r0.f2228i
            androidx.appcompat.widget.w1 r0 = (androidx.appcompat.widget.w1) r0
            androidx.appcompat.widget.Toolbar r0 = r0.f2529a
            r0.hideOverflowMenu()
            boolean r0 = r5.f4716Y
            if (r0 != 0) goto L_0x00c3
            f.C r0 = r5.C(r1)
            androidx.appcompat.view.menu.o r0 = r0.f4683h
            r6.onPanelClosed(r3, r0)
            goto L_0x00c3
        L_0x006f:
            if (r6 == 0) goto L_0x00c3
            boolean r2 = r5.f4716Y
            if (r2 != 0) goto L_0x00c3
            boolean r2 = r5.f4724g0
            if (r2 == 0) goto L_0x008c
            int r2 = r5.f4725h0
            r0 = r0 & r2
            if (r0 == 0) goto L_0x008c
            android.view.Window r0 = r5.f4735t
            android.view.View r0 = r0.getDecorView()
            f.t r2 = r5.f4726i0
            r0.removeCallbacks(r2)
            r2.run()
        L_0x008c:
            f.C r0 = r5.C(r1)
            androidx.appcompat.view.menu.o r2 = r0.f4683h
            if (r2 == 0) goto L_0x00c3
            boolean r4 = r0.f4689o
            if (r4 != 0) goto L_0x00c3
            android.view.View r4 = r0.g
            boolean r1 = r6.onPreparePanel(r1, r4, r2)
            if (r1 == 0) goto L_0x00c3
            androidx.appcompat.view.menu.o r0 = r0.f4683h
            r6.onMenuOpened(r3, r0)
            androidx.appcompat.widget.u0 r6 = r5.f4741z
            androidx.appcompat.widget.ActionBarOverlayLayout r6 = (androidx.appcompat.widget.ActionBarOverlayLayout) r6
            r6.e()
            androidx.appcompat.widget.v0 r6 = r6.f2228i
            androidx.appcompat.widget.w1 r6 = (androidx.appcompat.widget.w1) r6
            androidx.appcompat.widget.Toolbar r6 = r6.f2529a
            r6.showOverflowMenu()
            goto L_0x00c3
        L_0x00b6:
            f.C r6 = r5.C(r1)
            r6.n = r0
            r5.u(r6, r1)
            r0 = 0
            r5.H(r6, r0)
        L_0x00c3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: f.D.onMenuModeChange(androidx.appcompat.view.menu.o):void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:160:0x0236  */
    /* JADX WARNING: Removed duplicated region for block: B:163:0x0240  */
    /* JADX WARNING: Removed duplicated region for block: B:165:0x0247  */
    /* JADX WARNING: Removed duplicated region for block: B:170:0x0266  */
    /* JADX WARNING: Removed duplicated region for block: B:171:0x026e  */
    /* JADX WARNING: Removed duplicated region for block: B:176:0x0278  */
    /* JADX WARNING: Removed duplicated region for block: B:180:0x0289  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x0082  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x0098  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x009a  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00a0  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x00a3  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x00cf  */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x0106 A[ADDED_TO_REGION] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean p(boolean r17, boolean r18) {
        /*
            r16 = this;
            r1 = r16
            boolean r0 = r1.f4716Y
            r2 = 0
            if (r0 == 0) goto L_0x0008
            return r2
        L_0x0008:
            int r0 = r1.f4718a0
            r3 = -100
            if (r0 == r3) goto L_0x0010
        L_0x000e:
            r3 = r0
            goto L_0x0013
        L_0x0010:
            int r0 = f.s.f4880d
            goto L_0x000e
        L_0x0013:
            android.content.Context r4 = r1.f4734s
            int r0 = r1.F(r4, r3)
            int r5 = android.os.Build.VERSION.SDK_INT
            r6 = 33
            r7 = 0
            if (r5 >= r6) goto L_0x0025
            G.j r6 = r(r4)
            goto L_0x0026
        L_0x0025:
            r6 = r7
        L_0x0026:
            if (r18 != 0) goto L_0x0036
            if (r6 == 0) goto L_0x0036
            android.content.res.Resources r6 = r4.getResources()
            android.content.res.Configuration r6 = r6.getConfiguration()
            G.j r6 = B(r6)
        L_0x0036:
            android.content.res.Configuration r8 = v(r4, r0, r6, r7, r2)
            boolean r0 = r1.f4721d0
            r9 = 24
            r10 = 1
            java.lang.Object r11 = r1.f4733r
            if (r0 != 0) goto L_0x007a
            boolean r0 = r11 instanceof android.app.Activity
            if (r0 == 0) goto L_0x007a
            android.content.pm.PackageManager r0 = r4.getPackageManager()
            if (r0 != 0) goto L_0x004f
            r0 = r2
            goto L_0x007e
        L_0x004f:
            r12 = 29
            if (r5 < r12) goto L_0x0056
            r5 = 269221888(0x100c0000, float:2.7610132E-29)
            goto L_0x005c
        L_0x0056:
            if (r5 < r9) goto L_0x005b
            r5 = 786432(0xc0000, float:1.102026E-39)
            goto L_0x005c
        L_0x005b:
            r5 = r2
        L_0x005c:
            android.content.ComponentName r12 = new android.content.ComponentName     // Catch:{ NameNotFoundException -> 0x0070 }
            java.lang.Class r13 = r11.getClass()     // Catch:{ NameNotFoundException -> 0x0070 }
            r12.<init>(r4, r13)     // Catch:{ NameNotFoundException -> 0x0070 }
            android.content.pm.ActivityInfo r0 = r0.getActivityInfo(r12, r5)     // Catch:{ NameNotFoundException -> 0x0070 }
            if (r0 == 0) goto L_0x007a
            int r0 = r0.configChanges     // Catch:{ NameNotFoundException -> 0x0070 }
            r1.f4720c0 = r0     // Catch:{ NameNotFoundException -> 0x0070 }
            goto L_0x007a
        L_0x0070:
            r0 = move-exception
            java.lang.String r5 = "AppCompatDelegate"
            java.lang.String r12 = "Exception while getting ActivityInfo"
            android.util.Log.d(r5, r12, r0)
            r1.f4720c0 = r2
        L_0x007a:
            r1.f4721d0 = r10
            int r0 = r1.f4720c0
        L_0x007e:
            android.content.res.Configuration r5 = r1.f4717Z
            if (r5 != 0) goto L_0x008a
            android.content.res.Resources r5 = r4.getResources()
            android.content.res.Configuration r5 = r5.getConfiguration()
        L_0x008a:
            int r12 = r5.uiMode
            r12 = r12 & 48
            int r13 = r8.uiMode
            r13 = r13 & 48
            G.j r5 = B(r5)
            if (r6 != 0) goto L_0x009a
            r6 = r7
            goto L_0x009e
        L_0x009a:
            G.j r6 = B(r8)
        L_0x009e:
            if (r12 == r13) goto L_0x00a3
            r12 = 512(0x200, float:7.175E-43)
            goto L_0x00a4
        L_0x00a3:
            r12 = r2
        L_0x00a4:
            if (r6 == 0) goto L_0x00ae
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L_0x00ae
            r12 = r12 | 8196(0x2004, float:1.1485E-41)
        L_0x00ae:
            int r5 = ~r0
            r5 = r5 & r12
            r14 = 28
            if (r5 == 0) goto L_0x0103
            if (r17 == 0) goto L_0x0103
            boolean r5 = r1.f4714W
            if (r5 == 0) goto L_0x0103
            boolean r5 = f4693r0
            if (r5 != 0) goto L_0x00c2
            boolean r5 = r1.f4715X
            if (r5 == 0) goto L_0x0103
        L_0x00c2:
            boolean r5 = r11 instanceof android.app.Activity
            if (r5 == 0) goto L_0x0103
            r5 = r11
            android.app.Activity r5 = (android.app.Activity) r5
            boolean r15 = r5.isChild()
            if (r15 != 0) goto L_0x0103
            int r15 = android.os.Build.VERSION.SDK_INT
            r10 = 31
            if (r15 < r10) goto L_0x00e8
            r10 = r12 & 8192(0x2000, float:1.14794E-41)
            if (r10 == 0) goto L_0x00e8
            android.view.Window r10 = r5.getWindow()
            android.view.View r10 = r10.getDecorView()
            int r8 = r8.getLayoutDirection()
            r10.setLayoutDirection(r8)
        L_0x00e8:
            if (r15 < r14) goto L_0x00ee
            r5.recreate()
            goto L_0x0101
        L_0x00ee:
            android.os.Handler r8 = new android.os.Handler
            android.os.Looper r10 = r5.getMainLooper()
            r8.<init>(r10)
            androidx.activity.d r10 = new androidx.activity.d
            r15 = 9
            r10.<init>(r5, r15)
            r8.post(r10)
        L_0x0101:
            r5 = 1
            goto L_0x0104
        L_0x0103:
            r5 = r2
        L_0x0104:
            if (r5 != 0) goto L_0x022b
            if (r12 == 0) goto L_0x022b
            r0 = r0 & r12
            if (r0 != r12) goto L_0x010d
            r5 = 1
            goto L_0x010e
        L_0x010d:
            r5 = r2
        L_0x010e:
            android.content.res.Resources r8 = r4.getResources()
            android.content.res.Configuration r10 = new android.content.res.Configuration
            android.content.res.Configuration r0 = r8.getConfiguration()
            r10.<init>(r0)
            android.content.res.Configuration r0 = r8.getConfiguration()
            int r0 = r0.uiMode
            r0 = r0 & -49
            r0 = r0 | r13
            r10.uiMode = r0
            if (r6 == 0) goto L_0x0140
            int r0 = android.os.Build.VERSION.SDK_INT
            if (r0 < r9) goto L_0x0130
            f.x.d(r10, r6)
            goto L_0x0140
        L_0x0130:
            G.l r0 = r6.f284a
            java.util.Locale r13 = r0.get(r2)
            r10.setLocale(r13)
            java.util.Locale r0 = r0.get(r2)
            r10.setLayoutDirection(r0)
        L_0x0140:
            r8.updateConfiguration(r10, r7)
            int r0 = android.os.Build.VERSION.SDK_INT
            r13 = 26
            if (r0 >= r13) goto L_0x01e9
            if (r0 < r14) goto L_0x014d
            goto L_0x01e9
        L_0x014d:
            java.lang.String r13 = "mDrawableCache"
            java.lang.Class<android.content.res.Resources> r14 = android.content.res.Resources.class
            java.lang.String r15 = "ResourcesFlusher"
            if (r0 < r9) goto L_0x01ba
            boolean r0 = android.support.v4.media.session.b.f1925i
            if (r0 != 0) goto L_0x0170
            java.lang.String r0 = "mResourcesImpl"
            java.lang.reflect.Field r0 = r14.getDeclaredField(r0)     // Catch:{ NoSuchFieldException -> 0x0167 }
            android.support.v4.media.session.b.f1924h = r0     // Catch:{ NoSuchFieldException -> 0x0167 }
            r14 = 1
            r0.setAccessible(r14)     // Catch:{ NoSuchFieldException -> 0x0167 }
        L_0x0165:
            r14 = 1
            goto L_0x016e
        L_0x0167:
            r0 = move-exception
            java.lang.String r14 = "Could not retrieve Resources#mResourcesImpl field"
            android.util.Log.e(r15, r14, r0)
            goto L_0x0165
        L_0x016e:
            android.support.v4.media.session.b.f1925i = r14
        L_0x0170:
            java.lang.reflect.Field r0 = android.support.v4.media.session.b.f1924h
            if (r0 != 0) goto L_0x0176
            goto L_0x01e9
        L_0x0176:
            java.lang.Object r0 = r0.get(r8)     // Catch:{ IllegalAccessException -> 0x017c }
            r8 = r0
            goto L_0x0184
        L_0x017c:
            r0 = move-exception
            r8 = r0
            java.lang.String r0 = "Could not retrieve value from Resources#mResourcesImpl"
            android.util.Log.e(r15, r0, r8)
            r8 = r7
        L_0x0184:
            if (r8 != 0) goto L_0x0187
            goto L_0x01e9
        L_0x0187:
            boolean r0 = android.support.v4.media.session.b.f1920c
            if (r0 != 0) goto L_0x01a4
            java.lang.Class r0 = r8.getClass()     // Catch:{ NoSuchFieldException -> 0x019b }
            java.lang.reflect.Field r0 = r0.getDeclaredField(r13)     // Catch:{ NoSuchFieldException -> 0x019b }
            android.support.v4.media.session.b.f1919b = r0     // Catch:{ NoSuchFieldException -> 0x019b }
            r13 = 1
            r0.setAccessible(r13)     // Catch:{ NoSuchFieldException -> 0x019b }
        L_0x0199:
            r13 = 1
            goto L_0x01a2
        L_0x019b:
            r0 = move-exception
            java.lang.String r13 = "Could not retrieve ResourcesImpl#mDrawableCache field"
            android.util.Log.e(r15, r13, r0)
            goto L_0x0199
        L_0x01a2:
            android.support.v4.media.session.b.f1920c = r13
        L_0x01a4:
            java.lang.reflect.Field r0 = android.support.v4.media.session.b.f1919b
            if (r0 == 0) goto L_0x01b4
            java.lang.Object r7 = r0.get(r8)     // Catch:{ IllegalAccessException -> 0x01ad }
            goto L_0x01b4
        L_0x01ad:
            r0 = move-exception
            r8 = r0
            java.lang.String r0 = "Could not retrieve value from ResourcesImpl#mDrawableCache"
            android.util.Log.e(r15, r0, r8)
        L_0x01b4:
            if (r7 == 0) goto L_0x01e9
            android.support.v4.media.session.b.o(r7)
            goto L_0x01e9
        L_0x01ba:
            boolean r0 = android.support.v4.media.session.b.f1920c
            if (r0 != 0) goto L_0x01d3
            java.lang.reflect.Field r0 = r14.getDeclaredField(r13)     // Catch:{ NoSuchFieldException -> 0x01ca }
            android.support.v4.media.session.b.f1919b = r0     // Catch:{ NoSuchFieldException -> 0x01ca }
            r13 = 1
            r0.setAccessible(r13)     // Catch:{ NoSuchFieldException -> 0x01ca }
        L_0x01c8:
            r13 = 1
            goto L_0x01d1
        L_0x01ca:
            r0 = move-exception
            java.lang.String r13 = "Could not retrieve Resources#mDrawableCache field"
            android.util.Log.e(r15, r13, r0)
            goto L_0x01c8
        L_0x01d1:
            android.support.v4.media.session.b.f1920c = r13
        L_0x01d3:
            java.lang.reflect.Field r0 = android.support.v4.media.session.b.f1919b
            if (r0 == 0) goto L_0x01e3
            java.lang.Object r7 = r0.get(r8)     // Catch:{ IllegalAccessException -> 0x01dc }
            goto L_0x01e3
        L_0x01dc:
            r0 = move-exception
            r8 = r0
            java.lang.String r0 = "Could not retrieve value from Resources#mDrawableCache"
            android.util.Log.e(r15, r0, r8)
        L_0x01e3:
            if (r7 != 0) goto L_0x01e6
            goto L_0x01e9
        L_0x01e6:
            android.support.v4.media.session.b.o(r7)
        L_0x01e9:
            int r0 = r1.f4719b0
            if (r0 == 0) goto L_0x01fb
            r4.setTheme(r0)
            android.content.res.Resources$Theme r0 = r4.getTheme()
            int r7 = r1.f4719b0
            r8 = 1
            r0.applyStyle(r7, r8)
            goto L_0x01fc
        L_0x01fb:
            r8 = 1
        L_0x01fc:
            if (r5 == 0) goto L_0x0229
            boolean r0 = r11 instanceof android.app.Activity
            if (r0 == 0) goto L_0x0229
            r0 = r11
            android.app.Activity r0 = (android.app.Activity) r0
            boolean r5 = r0 instanceof androidx.lifecycle.C0225t
            if (r5 == 0) goto L_0x0220
            r5 = r0
            androidx.lifecycle.t r5 = (androidx.lifecycle.C0225t) r5
            androidx.lifecycle.o r5 = r5.getLifecycle()
            androidx.lifecycle.v r5 = (androidx.lifecycle.C0227v) r5
            androidx.lifecycle.n r5 = r5.f3475c
            androidx.lifecycle.n r7 = androidx.lifecycle.C0220n.f3467f
            int r5 = r5.compareTo(r7)
            if (r5 < 0) goto L_0x0229
        L_0x021c:
            r0.onConfigurationChanged(r10)
            goto L_0x0229
        L_0x0220:
            boolean r5 = r1.f4715X
            if (r5 == 0) goto L_0x0229
            boolean r5 = r1.f4716Y
            if (r5 != 0) goto L_0x0229
            goto L_0x021c
        L_0x0229:
            r10 = r8
            goto L_0x022c
        L_0x022b:
            r10 = r5
        L_0x022c:
            if (r10 == 0) goto L_0x0245
            boolean r0 = r11 instanceof f.C0325n
            if (r0 == 0) goto L_0x0245
            r0 = r12 & 512(0x200, float:7.175E-43)
            if (r0 == 0) goto L_0x023c
            r0 = r11
            f.n r0 = (f.C0325n) r0
            r0.getClass()
        L_0x023c:
            r0 = r12 & 4
            if (r0 == 0) goto L_0x0245
            f.n r11 = (f.C0325n) r11
            r11.getClass()
        L_0x0245:
            if (r6 == 0) goto L_0x0264
            android.content.res.Resources r0 = r4.getResources()
            android.content.res.Configuration r0 = r0.getConfiguration()
            G.j r0 = B(r0)
            int r5 = android.os.Build.VERSION.SDK_INT
            if (r5 < r9) goto L_0x025b
            f.x.c(r0)
            goto L_0x0264
        L_0x025b:
            G.l r0 = r0.f284a
            java.util.Locale r0 = r0.get(r2)
            java.util.Locale.setDefault(r0)
        L_0x0264:
            if (r3 != 0) goto L_0x026e
            androidx.appcompat.view.menu.d r0 = r1.A(r4)
            r0.h()
            goto L_0x0275
        L_0x026e:
            f.A r0 = r1.f4722e0
            if (r0 == 0) goto L_0x0275
            r0.c()
        L_0x0275:
            r0 = 3
            if (r3 != r0) goto L_0x0289
            f.A r0 = r1.f4723f0
            if (r0 != 0) goto L_0x0283
            f.A r0 = new f.A
            r0.<init>((f.D) r1, (android.content.Context) r4)
            r1.f4723f0 = r0
        L_0x0283:
            f.A r0 = r1.f4723f0
            r0.h()
            goto L_0x0290
        L_0x0289:
            f.A r0 = r1.f4723f0
            if (r0 == 0) goto L_0x0290
            r0.c()
        L_0x0290:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: f.D.p(boolean, boolean):boolean");
    }

    public final void q(Window window) {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        OnBackInvokedCallback onBackInvokedCallback;
        if (this.f4735t == null) {
            Window.Callback callback = window.getCallback();
            if (!(callback instanceof z)) {
                z zVar = new z(this, callback);
                this.f4736u = zVar;
                window.setCallback(zVar);
                m1 e2 = m1.e(this.f4734s, (AttributeSet) null, f4692q0);
                Drawable c3 = e2.c(0);
                if (c3 != null) {
                    window.setBackgroundDrawable(c3);
                }
                e2.g();
                this.f4735t = window;
                if (Build.VERSION.SDK_INT >= 33 && (onBackInvokedDispatcher = this.f4731n0) == null) {
                    if (!(onBackInvokedDispatcher == null || (onBackInvokedCallback = this.f4732o0) == null)) {
                        y.c(onBackInvokedDispatcher, onBackInvokedCallback);
                        this.f4732o0 = null;
                    }
                    Object obj = this.f4733r;
                    if (obj instanceof Activity) {
                        Activity activity = (Activity) obj;
                        if (activity.getWindow() != null) {
                            this.f4731n0 = y.a(activity);
                            L();
                            return;
                        }
                    }
                    this.f4731n0 = null;
                    L();
                    return;
                }
                return;
            }
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        throw new IllegalStateException("AppCompat has already installed itself into the Window");
    }

    /* JADX INFO: finally extract failed */
    public final void s(int i2, C c3, o oVar) {
        if (oVar == null) {
            if (c3 == null && i2 >= 0) {
                C[] cArr = this.f4711T;
                if (i2 < cArr.length) {
                    c3 = cArr[i2];
                }
            }
            if (c3 != null) {
                oVar = c3.f4683h;
            }
        }
        if ((c3 == null || c3.f4688m) && !this.f4716Y) {
            z zVar = this.f4736u;
            Window.Callback callback = this.f4735t.getCallback();
            zVar.getClass();
            try {
                zVar.g = true;
                callback.onPanelClosed(i2, oVar);
                zVar.g = false;
            } catch (Throwable th) {
                zVar.g = false;
                throw th;
            }
        }
    }

    public final void t(o oVar) {
        if (!this.S) {
            this.S = true;
            ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) this.f4741z;
            actionBarOverlayLayout.e();
            ((w1) actionBarOverlayLayout.f2228i).f2529a.dismissPopupMenus();
            Window.Callback callback = this.f4735t.getCallback();
            if (callback != null && !this.f4716Y) {
                callback.onPanelClosed(108, oVar);
            }
            this.S = false;
        }
    }

    public final void u(C c3, boolean z2) {
        B b3;
        C0130u0 u0Var;
        if (z2 && c3.f4677a == 0 && (u0Var = this.f4741z) != null) {
            ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) u0Var;
            actionBarOverlayLayout.e();
            if (((w1) actionBarOverlayLayout.f2228i).f2529a.isOverflowMenuShowing()) {
                t(c3.f4683h);
                return;
            }
        }
        WindowManager windowManager = (WindowManager) this.f4734s.getSystemService("window");
        if (!(windowManager == null || !c3.f4688m || (b3 = c3.f4681e) == null)) {
            windowManager.removeView(b3);
            if (z2) {
                s(c3.f4677a, c3, (o) null);
            }
        }
        c3.f4686k = false;
        c3.f4687l = false;
        c3.f4688m = false;
        c3.f4682f = null;
        c3.n = true;
        if (this.f4712U == c3) {
            this.f4712U = null;
        }
        if (c3.f4677a == 0) {
            L();
        }
    }

    /* JADX INFO: finally extract failed */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x0111  */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x0115  */
    /* JADX WARNING: Removed duplicated region for block: B:79:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean w(android.view.KeyEvent r7) {
        /*
            r6 = this;
            java.lang.Object r0 = r6.f4733r
            boolean r1 = r0 instanceof androidx.core.view.C0161k
            r2 = 1
            if (r1 != 0) goto L_0x000b
            boolean r0 = r0 instanceof f.F
            if (r0 == 0) goto L_0x001a
        L_0x000b:
            android.view.Window r0 = r6.f4735t
            android.view.View r0 = r0.getDecorView()
            if (r0 == 0) goto L_0x001a
            boolean r0 = t0.C0402G.j(r0, r7)
            if (r0 == 0) goto L_0x001a
            return r2
        L_0x001a:
            int r0 = r7.getKeyCode()
            r1 = 0
            r3 = 82
            if (r0 != r3) goto L_0x003d
            f.z r0 = r6.f4736u
            android.view.Window r4 = r6.f4735t
            android.view.Window$Callback r4 = r4.getCallback()
            r0.getClass()
            r0.f4895f = r2     // Catch:{ all -> 0x0039 }
            boolean r4 = r4.dispatchKeyEvent(r7)     // Catch:{ all -> 0x0039 }
            r0.f4895f = r1
            if (r4 == 0) goto L_0x003d
            return r2
        L_0x0039:
            r7 = move-exception
            r0.f4895f = r1
            throw r7
        L_0x003d:
            int r0 = r7.getKeyCode()
            int r4 = r7.getAction()
            r5 = 4
            if (r4 != 0) goto L_0x006f
            if (r0 == r5) goto L_0x0060
            if (r0 == r3) goto L_0x004d
            goto L_0x006c
        L_0x004d:
            int r0 = r7.getRepeatCount()
            if (r0 != 0) goto L_0x0123
            f.C r0 = r6.C(r1)
            boolean r1 = r0.f4688m
            if (r1 != 0) goto L_0x0123
            r6.J(r0, r7)
            goto L_0x0123
        L_0x0060:
            int r7 = r7.getFlags()
            r7 = r7 & 128(0x80, float:1.794E-43)
            if (r7 == 0) goto L_0x0069
            goto L_0x006a
        L_0x0069:
            r2 = r1
        L_0x006a:
            r6.f4713V = r2
        L_0x006c:
            r2 = r1
            goto L_0x0123
        L_0x006f:
            if (r0 == r5) goto L_0x011d
            if (r0 == r3) goto L_0x0074
            goto L_0x006c
        L_0x0074:
            k.b r0 = r6.f4696C
            if (r0 == 0) goto L_0x007a
            goto L_0x0123
        L_0x007a:
            f.C r0 = r6.C(r1)
            androidx.appcompat.widget.u0 r3 = r6.f4741z
            android.content.Context r4 = r6.f4734s
            if (r3 == 0) goto L_0x00e0
            androidx.appcompat.widget.ActionBarOverlayLayout r3 = (androidx.appcompat.widget.ActionBarOverlayLayout) r3
            r3.e()
            androidx.appcompat.widget.v0 r3 = r3.f2228i
            androidx.appcompat.widget.w1 r3 = (androidx.appcompat.widget.w1) r3
            androidx.appcompat.widget.Toolbar r3 = r3.f2529a
            boolean r3 = r3.canShowOverflowMenu()
            if (r3 == 0) goto L_0x00e0
            android.view.ViewConfiguration r3 = android.view.ViewConfiguration.get(r4)
            boolean r3 = r3.hasPermanentMenuKey()
            if (r3 != 0) goto L_0x00e0
            androidx.appcompat.widget.u0 r3 = r6.f4741z
            androidx.appcompat.widget.ActionBarOverlayLayout r3 = (androidx.appcompat.widget.ActionBarOverlayLayout) r3
            r3.e()
            androidx.appcompat.widget.v0 r3 = r3.f2228i
            androidx.appcompat.widget.w1 r3 = (androidx.appcompat.widget.w1) r3
            androidx.appcompat.widget.Toolbar r3 = r3.f2529a
            boolean r3 = r3.isOverflowMenuShowing()
            if (r3 != 0) goto L_0x00ce
            boolean r3 = r6.f4716Y
            if (r3 != 0) goto L_0x0123
            boolean r7 = r6.J(r0, r7)
            if (r7 == 0) goto L_0x0123
            androidx.appcompat.widget.u0 r7 = r6.f4741z
            androidx.appcompat.widget.ActionBarOverlayLayout r7 = (androidx.appcompat.widget.ActionBarOverlayLayout) r7
            r7.e()
            androidx.appcompat.widget.v0 r7 = r7.f2228i
            androidx.appcompat.widget.w1 r7 = (androidx.appcompat.widget.w1) r7
            androidx.appcompat.widget.Toolbar r7 = r7.f2529a
            boolean r7 = r7.showOverflowMenu()
            goto L_0x0101
        L_0x00ce:
            androidx.appcompat.widget.u0 r7 = r6.f4741z
            androidx.appcompat.widget.ActionBarOverlayLayout r7 = (androidx.appcompat.widget.ActionBarOverlayLayout) r7
            r7.e()
            androidx.appcompat.widget.v0 r7 = r7.f2228i
            androidx.appcompat.widget.w1 r7 = (androidx.appcompat.widget.w1) r7
            androidx.appcompat.widget.Toolbar r7 = r7.f2529a
            boolean r7 = r7.hideOverflowMenu()
            goto L_0x0101
        L_0x00e0:
            boolean r3 = r0.f4688m
            if (r3 != 0) goto L_0x00fd
            boolean r5 = r0.f4687l
            if (r5 == 0) goto L_0x00e9
            goto L_0x00fd
        L_0x00e9:
            boolean r3 = r0.f4686k
            if (r3 == 0) goto L_0x0123
            boolean r3 = r0.f4689o
            if (r3 == 0) goto L_0x00f9
            r0.f4686k = r1
            boolean r3 = r6.J(r0, r7)
            if (r3 == 0) goto L_0x0123
        L_0x00f9:
            r6.H(r0, r7)
            goto L_0x0103
        L_0x00fd:
            r6.u(r0, r2)
            r7 = r3
        L_0x0101:
            if (r7 == 0) goto L_0x0123
        L_0x0103:
            android.content.Context r7 = r4.getApplicationContext()
            java.lang.String r0 = "audio"
            java.lang.Object r7 = r7.getSystemService(r0)
            android.media.AudioManager r7 = (android.media.AudioManager) r7
            if (r7 == 0) goto L_0x0115
            r7.playSoundEffect(r1)
            goto L_0x0123
        L_0x0115:
            java.lang.String r7 = "AppCompatDelegate"
            java.lang.String r0 = "Couldn't get audio manager"
            android.util.Log.w(r7, r0)
            goto L_0x0123
        L_0x011d:
            boolean r7 = r6.G()
            if (r7 == 0) goto L_0x006c
        L_0x0123:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: f.D.w(android.view.KeyEvent):boolean");
    }

    public final void x(int i2) {
        C C2 = C(i2);
        if (C2.f4683h != null) {
            Bundle bundle = new Bundle();
            C2.f4683h.saveActionViewStates(bundle);
            if (bundle.size() > 0) {
                C2.f4690p = bundle;
            }
            C2.f4683h.stopDispatchingItemsChanged();
            C2.f4683h.clear();
        }
        C2.f4689o = true;
        C2.n = true;
        if ((i2 == 108 || i2 == 0) && this.f4741z != null) {
            C C3 = C(0);
            C3.f4686k = false;
            J(C3, (KeyEvent) null);
        }
    }

    public final void y() {
        ViewGroup viewGroup;
        CharSequence charSequence;
        int i2;
        Context context;
        if (!this.f4700H) {
            int[] iArr = C0310a.f4615j;
            Context context2 = this.f4734s;
            TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(iArr);
            if (obtainStyledAttributes.hasValue(117)) {
                if (obtainStyledAttributes.getBoolean(com.google.android.material.R.styleable.AppCompatTheme_windowNoTitle, false)) {
                    i(1);
                } else if (obtainStyledAttributes.getBoolean(117, false)) {
                    i(108);
                }
                if (obtainStyledAttributes.getBoolean(118, false)) {
                    i(109);
                }
                if (obtainStyledAttributes.getBoolean(119, false)) {
                    i(10);
                }
                this.f4709Q = obtainStyledAttributes.getBoolean(0, false);
                obtainStyledAttributes.recycle();
                z();
                this.f4735t.getDecorView();
                LayoutInflater from = LayoutInflater.from(context2);
                if (this.f4710R) {
                    if (this.f4708P) {
                        i2 = R.layout.abc_screen_simple_overlay_action_mode;
                    } else {
                        i2 = R.layout.abc_screen_simple;
                    }
                    viewGroup = (ViewGroup) from.inflate(i2, (ViewGroup) null);
                } else if (this.f4709Q) {
                    viewGroup = (ViewGroup) from.inflate(R.layout.abc_dialog_title_material, (ViewGroup) null);
                    this.f4707O = false;
                    this.f4706N = false;
                } else if (this.f4706N) {
                    TypedValue typedValue = new TypedValue();
                    context2.getTheme().resolveAttribute(R.attr.actionBarTheme, typedValue, true);
                    if (typedValue.resourceId != 0) {
                        context = new C0357d(context2, typedValue.resourceId);
                    } else {
                        context = context2;
                    }
                    viewGroup = (ViewGroup) LayoutInflater.from(context).inflate(R.layout.abc_screen_toolbar, (ViewGroup) null);
                    C0130u0 u0Var = (C0130u0) viewGroup.findViewById(R.id.decor_content_parent);
                    this.f4741z = u0Var;
                    u0Var.setWindowCallback(this.f4735t.getCallback());
                    if (this.f4707O) {
                        ((ActionBarOverlayLayout) this.f4741z).d(109);
                    }
                    if (this.f4704L) {
                        ((ActionBarOverlayLayout) this.f4741z).d(2);
                    }
                    if (this.f4705M) {
                        ((ActionBarOverlayLayout) this.f4741z).d(5);
                    }
                } else {
                    viewGroup = null;
                }
                if (viewGroup != null) {
                    u uVar = new u(this, 0);
                    WeakHashMap weakHashMap = C0144b0.f2916a;
                    O.u(viewGroup, uVar);
                    if (this.f4741z == null) {
                        this.f4702J = (TextView) viewGroup.findViewById(R.id.title);
                    }
                    boolean z2 = E1.f2273a;
                    try {
                        Method method = viewGroup.getClass().getMethod("makeOptionalFitsSystemWindows", (Class[]) null);
                        if (!method.isAccessible()) {
                            method.setAccessible(true);
                        }
                        method.invoke(viewGroup, (Object[]) null);
                    } catch (NoSuchMethodException unused) {
                        Log.d("ViewUtils", "Could not find method makeOptionalFitsSystemWindows. Oh well...");
                    } catch (InvocationTargetException e2) {
                        e = e2;
                        Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e);
                    } catch (IllegalAccessException e3) {
                        e = e3;
                        Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e);
                    }
                    ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(R.id.action_bar_activity_content);
                    ViewGroup viewGroup2 = (ViewGroup) this.f4735t.findViewById(16908290);
                    if (viewGroup2 != null) {
                        while (viewGroup2.getChildCount() > 0) {
                            View childAt = viewGroup2.getChildAt(0);
                            viewGroup2.removeViewAt(0);
                            contentFrameLayout.addView(childAt);
                        }
                        viewGroup2.setId(-1);
                        contentFrameLayout.setId(16908290);
                        if (viewGroup2 instanceof FrameLayout) {
                            ((FrameLayout) viewGroup2).setForeground((Drawable) null);
                        }
                    }
                    this.f4735t.setContentView(viewGroup);
                    contentFrameLayout.setAttachListener(new u(this, 1));
                    this.f4701I = viewGroup;
                    Object obj = this.f4733r;
                    if (obj instanceof Activity) {
                        charSequence = ((Activity) obj).getTitle();
                    } else {
                        charSequence = this.f4740y;
                    }
                    if (!TextUtils.isEmpty(charSequence)) {
                        C0130u0 u0Var2 = this.f4741z;
                        if (u0Var2 != null) {
                            u0Var2.setWindowTitle(charSequence);
                        } else {
                            Q q2 = this.f4738w;
                            if (q2 != null) {
                                w1 w1Var = (w1) q2.f4766e;
                                if (!w1Var.g) {
                                    w1Var.f2535h = charSequence;
                                    if ((w1Var.f2530b & 8) != 0) {
                                        Toolbar toolbar = w1Var.f2529a;
                                        toolbar.setTitle(charSequence);
                                        if (w1Var.g) {
                                            C0144b0.p(toolbar.getRootView(), charSequence);
                                        }
                                    }
                                }
                            } else {
                                TextView textView = this.f4702J;
                                if (textView != null) {
                                    textView.setText(charSequence);
                                }
                            }
                        }
                    }
                    ContentFrameLayout contentFrameLayout2 = (ContentFrameLayout) this.f4701I.findViewById(16908290);
                    View decorView = this.f4735t.getDecorView();
                    contentFrameLayout2.f2266o.set(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
                    if (contentFrameLayout2.isLaidOut()) {
                        contentFrameLayout2.requestLayout();
                    }
                    TypedArray obtainStyledAttributes2 = context2.obtainStyledAttributes(iArr);
                    obtainStyledAttributes2.getValue(124, contentFrameLayout2.getMinWidthMajor());
                    obtainStyledAttributes2.getValue(com.google.android.material.R.styleable.AppCompatTheme_windowMinWidthMinor, contentFrameLayout2.getMinWidthMinor());
                    if (obtainStyledAttributes2.hasValue(122)) {
                        obtainStyledAttributes2.getValue(122, contentFrameLayout2.getFixedWidthMajor());
                    }
                    if (obtainStyledAttributes2.hasValue(123)) {
                        obtainStyledAttributes2.getValue(123, contentFrameLayout2.getFixedWidthMinor());
                    }
                    if (obtainStyledAttributes2.hasValue(120)) {
                        obtainStyledAttributes2.getValue(120, contentFrameLayout2.getFixedHeightMajor());
                    }
                    if (obtainStyledAttributes2.hasValue(121)) {
                        obtainStyledAttributes2.getValue(121, contentFrameLayout2.getFixedHeightMinor());
                    }
                    obtainStyledAttributes2.recycle();
                    contentFrameLayout2.requestLayout();
                    this.f4700H = true;
                    C C2 = C(0);
                    if (!this.f4716Y && C2.f4683h == null) {
                        E(108);
                        return;
                    }
                    return;
                }
                throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.f4706N + ", windowActionBarOverlay: " + this.f4707O + ", android:windowIsFloating: " + this.f4709Q + ", windowActionModeOverlay: " + this.f4708P + ", windowNoTitle: " + this.f4710R + " }");
            }
            obtainStyledAttributes.recycle();
            throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
        }
    }

    public final void z() {
        if (this.f4735t == null) {
            Object obj = this.f4733r;
            if (obj instanceof Activity) {
                q(((Activity) obj).getWindow());
            }
        }
        if (this.f4735t == null) {
            throw new IllegalStateException("We have not been given a Window");
        }
    }

    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView((View) null, str, context, attributeSet);
    }
}
