package f;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.C0096d1;
import androidx.appcompat.widget.C0100f;
import androidx.appcompat.widget.C0132v0;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.v1;
import androidx.appcompat.widget.w1;
import androidx.core.view.C0144b0;
import androidx.core.view.C0162k0;
import androidx.core.view.C0164l0;
import androidx.core.view.M;
import androidx.core.view.O;
import com.guruvashishta.brahmaved.R;
import e.C0310a;
import java.util.ArrayList;
import java.util.WeakHashMap;
import k.C0354a;
import k.C0363j;

public final class Q extends C0312a implements C0100f {

    /* renamed from: y  reason: collision with root package name */
    public static final AccelerateInterpolator f4760y = new AccelerateInterpolator();

    /* renamed from: z  reason: collision with root package name */
    public static final DecelerateInterpolator f4761z = new DecelerateInterpolator();

    /* renamed from: a  reason: collision with root package name */
    public Context f4762a;

    /* renamed from: b  reason: collision with root package name */
    public Context f4763b;

    /* renamed from: c  reason: collision with root package name */
    public ActionBarOverlayLayout f4764c;

    /* renamed from: d  reason: collision with root package name */
    public ActionBarContainer f4765d;

    /* renamed from: e  reason: collision with root package name */
    public C0132v0 f4766e;

    /* renamed from: f  reason: collision with root package name */
    public ActionBarContextView f4767f;
    public final View g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f4768h;

    /* renamed from: i  reason: collision with root package name */
    public P f4769i;

    /* renamed from: j  reason: collision with root package name */
    public P f4770j;

    /* renamed from: k  reason: collision with root package name */
    public C0354a f4771k;

    /* renamed from: l  reason: collision with root package name */
    public boolean f4772l;

    /* renamed from: m  reason: collision with root package name */
    public final ArrayList f4773m = new ArrayList();
    public int n = 0;

    /* renamed from: o  reason: collision with root package name */
    public boolean f4774o = true;

    /* renamed from: p  reason: collision with root package name */
    public boolean f4775p;

    /* renamed from: q  reason: collision with root package name */
    public boolean f4776q;

    /* renamed from: r  reason: collision with root package name */
    public boolean f4777r = true;

    /* renamed from: s  reason: collision with root package name */
    public C0363j f4778s;

    /* renamed from: t  reason: collision with root package name */
    public boolean f4779t;

    /* renamed from: u  reason: collision with root package name */
    public boolean f4780u;

    /* renamed from: v  reason: collision with root package name */
    public final N f4781v = new N(this, 0);

    /* renamed from: w  reason: collision with root package name */
    public final N f4782w = new N(this, 1);

    /* renamed from: x  reason: collision with root package name */
    public final O f4783x = new O((Object) this);

    public Q(Activity activity, boolean z2) {
        new ArrayList();
        View decorView = activity.getWindow().getDecorView();
        c(decorView);
        if (!z2) {
            this.g = decorView.findViewById(16908290);
        }
    }

    public final void a(boolean z2) {
        C0164l0 l0Var;
        C0164l0 l0Var2;
        long j2;
        if (z2) {
            if (!this.f4776q) {
                this.f4776q = true;
                ActionBarOverlayLayout actionBarOverlayLayout = this.f4764c;
                if (actionBarOverlayLayout != null) {
                    actionBarOverlayLayout.setShowingForActionMode(true);
                }
                f(false);
            }
        } else if (this.f4776q) {
            this.f4776q = false;
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.f4764c;
            if (actionBarOverlayLayout2 != null) {
                actionBarOverlayLayout2.setShowingForActionMode(false);
            }
            f(false);
        }
        if (this.f4765d.isLaidOut()) {
            if (z2) {
                w1 w1Var = (w1) this.f4766e;
                l0Var2 = C0144b0.a(w1Var.f2529a);
                l0Var2.a(0.0f);
                l0Var2.c(100);
                l0Var2.d(new v1(w1Var, 4));
                l0Var = this.f4767f.i(0, 200);
            } else {
                w1 w1Var2 = (w1) this.f4766e;
                C0164l0 a3 = C0144b0.a(w1Var2.f2529a);
                a3.a(1.0f);
                a3.c(200);
                a3.d(new v1(w1Var2, 0));
                C0164l0 l0Var3 = a3;
                l0Var2 = this.f4767f.i(8, 100);
                l0Var = l0Var3;
            }
            C0363j jVar = new C0363j();
            ArrayList arrayList = jVar.f5171a;
            arrayList.add(l0Var2);
            View view = (View) l0Var2.f2947a.get();
            if (view != null) {
                j2 = view.animate().getDuration();
            } else {
                j2 = 0;
            }
            View view2 = (View) l0Var.f2947a.get();
            if (view2 != null) {
                view2.animate().setStartDelay(j2);
            }
            arrayList.add(l0Var);
            jVar.b();
        } else if (z2) {
            ((w1) this.f4766e).f2529a.setVisibility(4);
            this.f4767f.setVisibility(0);
        } else {
            ((w1) this.f4766e).f2529a.setVisibility(0);
            this.f4767f.setVisibility(8);
        }
    }

    public final Context b() {
        if (this.f4763b == null) {
            TypedValue typedValue = new TypedValue();
            this.f4762a.getTheme().resolveAttribute(R.attr.actionBarWidgetTheme, typedValue, true);
            int i2 = typedValue.resourceId;
            if (i2 != 0) {
                this.f4763b = new ContextThemeWrapper(this.f4762a, i2);
            } else {
                this.f4763b = this.f4762a;
            }
        }
        return this.f4763b;
    }

    public final void c(View view) {
        C0132v0 v0Var;
        boolean z2;
        String str;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(R.id.decor_content_parent);
        this.f4764c = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        View findViewById = view.findViewById(R.id.action_bar);
        if (findViewById instanceof C0132v0) {
            v0Var = (C0132v0) findViewById;
        } else if (findViewById instanceof Toolbar) {
            v0Var = ((Toolbar) findViewById).getWrapper();
        } else {
            if (findViewById != null) {
                str = findViewById.getClass().getSimpleName();
            } else {
                str = "null";
            }
            throw new IllegalStateException("Can't make a decor toolbar out of ".concat(str));
        }
        this.f4766e = v0Var;
        this.f4767f = (ActionBarContextView) view.findViewById(R.id.action_context_bar);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(R.id.action_bar_container);
        this.f4765d = actionBarContainer;
        C0132v0 v0Var2 = this.f4766e;
        if (v0Var2 == null || this.f4767f == null || actionBarContainer == null) {
            throw new IllegalStateException(Q.class.getSimpleName().concat(" can only be used with a compatible window decor layout"));
        }
        Context context = ((w1) v0Var2).f2529a.getContext();
        this.f4762a = context;
        if ((((w1) this.f4766e).f2530b & 4) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            this.f4768h = true;
        }
        int i2 = context.getApplicationInfo().targetSdkVersion;
        this.f4766e.getClass();
        e(context.getResources().getBoolean(R.bool.abc_action_bar_embed_tabs));
        TypedArray obtainStyledAttributes = this.f4762a.obtainStyledAttributes((AttributeSet) null, C0310a.f4607a, R.attr.actionBarStyle, 0);
        if (obtainStyledAttributes.getBoolean(14, false)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.f4764c;
            if (actionBarOverlayLayout2.f2230o) {
                this.f4780u = true;
                actionBarOverlayLayout2.setHideOnContentScrollEnabled(true);
            } else {
                throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
            }
        }
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(12, 0);
        if (dimensionPixelSize != 0) {
            ActionBarContainer actionBarContainer2 = this.f4765d;
            WeakHashMap weakHashMap = C0144b0.f2916a;
            O.s(actionBarContainer2, (float) dimensionPixelSize);
        }
        obtainStyledAttributes.recycle();
    }

    public final void d(boolean z2) {
        int i2;
        if (!this.f4768h) {
            if (z2) {
                i2 = 4;
            } else {
                i2 = 0;
            }
            w1 w1Var = (w1) this.f4766e;
            int i3 = w1Var.f2530b;
            this.f4768h = true;
            w1Var.a((i2 & 4) | (i3 & -5));
        }
    }

    public final void e(boolean z2) {
        if (!z2) {
            ((w1) this.f4766e).getClass();
            this.f4765d.setTabContainer((C0096d1) null);
        } else {
            this.f4765d.setTabContainer((C0096d1) null);
            ((w1) this.f4766e).getClass();
        }
        this.f4766e.getClass();
        ((w1) this.f4766e).f2529a.setCollapsible(false);
        this.f4764c.setHasNonEmbeddedTabs(false);
    }

    public final void f(boolean z2) {
        boolean z3;
        boolean z4 = this.f4775p;
        if (!this.f4776q && z4) {
            z3 = false;
        } else {
            z3 = true;
        }
        View view = this.g;
        C0162k0 k0Var = null;
        O o2 = this.f4783x;
        if (z3) {
            if (!this.f4777r) {
                this.f4777r = true;
                C0363j jVar = this.f4778s;
                if (jVar != null) {
                    jVar.a();
                }
                this.f4765d.setVisibility(0);
                int i2 = this.n;
                N n2 = this.f4782w;
                if (i2 != 0 || (!this.f4779t && !z2)) {
                    this.f4765d.setAlpha(1.0f);
                    this.f4765d.setTranslationY(0.0f);
                    if (this.f4774o && view != null) {
                        view.setTranslationY(0.0f);
                    }
                    n2.onAnimationEnd();
                } else {
                    this.f4765d.setTranslationY(0.0f);
                    float f2 = (float) (-this.f4765d.getHeight());
                    if (z2) {
                        int[] iArr = {0, 0};
                        this.f4765d.getLocationInWindow(iArr);
                        f2 -= (float) iArr[1];
                    }
                    this.f4765d.setTranslationY(f2);
                    C0363j jVar2 = new C0363j();
                    C0164l0 a3 = C0144b0.a(this.f4765d);
                    a3.e(0.0f);
                    View view2 = (View) a3.f2947a.get();
                    if (view2 != null) {
                        if (o2 != null) {
                            k0Var = new C0162k0(o2, view2);
                        }
                        view2.animate().setUpdateListener(k0Var);
                    }
                    boolean z5 = jVar2.f5175e;
                    ArrayList arrayList = jVar2.f5171a;
                    if (!z5) {
                        arrayList.add(a3);
                    }
                    if (this.f4774o && view != null) {
                        view.setTranslationY(f2);
                        C0164l0 a4 = C0144b0.a(view);
                        a4.e(0.0f);
                        if (!jVar2.f5175e) {
                            arrayList.add(a4);
                        }
                    }
                    DecelerateInterpolator decelerateInterpolator = f4761z;
                    boolean z6 = jVar2.f5175e;
                    if (!z6) {
                        jVar2.f5173c = decelerateInterpolator;
                    }
                    if (!z6) {
                        jVar2.f5172b = 250;
                    }
                    if (!z6) {
                        jVar2.f5174d = n2;
                    }
                    this.f4778s = jVar2;
                    jVar2.b();
                }
                ActionBarOverlayLayout actionBarOverlayLayout = this.f4764c;
                if (actionBarOverlayLayout != null) {
                    WeakHashMap weakHashMap = C0144b0.f2916a;
                    M.c(actionBarOverlayLayout);
                }
            }
        } else if (this.f4777r) {
            this.f4777r = false;
            C0363j jVar3 = this.f4778s;
            if (jVar3 != null) {
                jVar3.a();
            }
            int i3 = this.n;
            N n3 = this.f4781v;
            if (i3 != 0 || (!this.f4779t && !z2)) {
                n3.onAnimationEnd();
                return;
            }
            this.f4765d.setAlpha(1.0f);
            this.f4765d.setTransitioning(true);
            C0363j jVar4 = new C0363j();
            float f3 = (float) (-this.f4765d.getHeight());
            if (z2) {
                int[] iArr2 = {0, 0};
                this.f4765d.getLocationInWindow(iArr2);
                f3 -= (float) iArr2[1];
            }
            C0164l0 a5 = C0144b0.a(this.f4765d);
            a5.e(f3);
            View view3 = (View) a5.f2947a.get();
            if (view3 != null) {
                if (o2 != null) {
                    k0Var = new C0162k0(o2, view3);
                }
                view3.animate().setUpdateListener(k0Var);
            }
            boolean z7 = jVar4.f5175e;
            ArrayList arrayList2 = jVar4.f5171a;
            if (!z7) {
                arrayList2.add(a5);
            }
            if (this.f4774o && view != null) {
                C0164l0 a6 = C0144b0.a(view);
                a6.e(f3);
                if (!jVar4.f5175e) {
                    arrayList2.add(a6);
                }
            }
            AccelerateInterpolator accelerateInterpolator = f4760y;
            boolean z8 = jVar4.f5175e;
            if (!z8) {
                jVar4.f5173c = accelerateInterpolator;
            }
            if (!z8) {
                jVar4.f5172b = 250;
            }
            if (!z8) {
                jVar4.f5174d = n3;
            }
            this.f4778s = jVar4;
            jVar4.b();
        }
    }

    public Q(Dialog dialog) {
        new ArrayList();
        c(dialog.getWindow().getDecorView());
    }
}
