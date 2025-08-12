package androidx.appcompat.widget;

import P.l;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import androidx.appcompat.view.menu.E;
import com.google.android.gms.common.api.Api;
import com.google.common.primitives.Ints;
import e.C0310a;
import java.lang.reflect.Method;
import t0.C0402G;

public class S0 implements E {

    /* renamed from: I  reason: collision with root package name */
    public static final Method f2324I;

    /* renamed from: J  reason: collision with root package name */
    public static final Method f2325J;

    /* renamed from: K  reason: collision with root package name */
    public static final Method f2326K;

    /* renamed from: A  reason: collision with root package name */
    public final R0 f2327A = new R0(this);

    /* renamed from: B  reason: collision with root package name */
    public final Q0 f2328B = new Q0(this);

    /* renamed from: C  reason: collision with root package name */
    public final O0 f2329C = new O0(this, 0);

    /* renamed from: D  reason: collision with root package name */
    public final Handler f2330D;

    /* renamed from: E  reason: collision with root package name */
    public final Rect f2331E = new Rect();
    public Rect F;

    /* renamed from: G  reason: collision with root package name */
    public boolean f2332G;

    /* renamed from: H  reason: collision with root package name */
    public final I f2333H;

    /* renamed from: c  reason: collision with root package name */
    public final Context f2334c;

    /* renamed from: d  reason: collision with root package name */
    public ListAdapter f2335d;

    /* renamed from: f  reason: collision with root package name */
    public F0 f2336f;
    public final int g = -2;

    /* renamed from: i  reason: collision with root package name */
    public int f2337i = -2;

    /* renamed from: j  reason: collision with root package name */
    public int f2338j;

    /* renamed from: o  reason: collision with root package name */
    public int f2339o;

    /* renamed from: p  reason: collision with root package name */
    public final int f2340p = 1002;

    /* renamed from: q  reason: collision with root package name */
    public boolean f2341q;

    /* renamed from: r  reason: collision with root package name */
    public boolean f2342r;

    /* renamed from: s  reason: collision with root package name */
    public boolean f2343s;

    /* renamed from: t  reason: collision with root package name */
    public int f2344t = 0;

    /* renamed from: u  reason: collision with root package name */
    public final int f2345u = Api.BaseClientBuilder.API_PRIORITY_OTHER;

    /* renamed from: v  reason: collision with root package name */
    public P0 f2346v;

    /* renamed from: w  reason: collision with root package name */
    public View f2347w;

    /* renamed from: x  reason: collision with root package name */
    public AdapterView.OnItemClickListener f2348x;

    /* renamed from: y  reason: collision with root package name */
    public AdapterView.OnItemSelectedListener f2349y;

    /* renamed from: z  reason: collision with root package name */
    public final O0 f2350z = new O0(this, 1);

    static {
        Class<PopupWindow> cls = PopupWindow.class;
        if (Build.VERSION.SDK_INT <= 28) {
            try {
                f2324I = cls.getDeclaredMethod("setClipToScreenEnabled", new Class[]{Boolean.TYPE});
            } catch (NoSuchMethodException unused) {
                Log.i("ListPopupWindow", "Could not find method setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
            try {
                f2326K = cls.getDeclaredMethod("setEpicenterBounds", new Class[]{Rect.class});
            } catch (NoSuchMethodException unused2) {
                Log.i("ListPopupWindow", "Could not find method setEpicenterBounds(Rect) on PopupWindow. Oh well.");
            }
        }
        if (Build.VERSION.SDK_INT <= 23) {
            try {
                f2325J = cls.getDeclaredMethod("getMaxAvailableHeight", new Class[]{View.class, Integer.TYPE, Boolean.TYPE});
            } catch (NoSuchMethodException unused3) {
                Log.i("ListPopupWindow", "Could not find method getMaxAvailableHeight(View, int, boolean) on PopupWindow. Oh well.");
            }
        }
    }

    /* JADX WARNING: type inference failed for: r1v9, types: [android.widget.PopupWindow, androidx.appcompat.widget.I] */
    public S0(Context context, AttributeSet attributeSet, int i2, int i3) {
        Drawable drawable;
        int resourceId;
        this.f2334c = context;
        this.f2330D = new Handler(context.getMainLooper());
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0310a.f4620p, i2, i3);
        this.f2338j = obtainStyledAttributes.getDimensionPixelOffset(0, 0);
        int dimensionPixelOffset = obtainStyledAttributes.getDimensionPixelOffset(1, 0);
        this.f2339o = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.f2341q = true;
        }
        obtainStyledAttributes.recycle();
        ? popupWindow = new PopupWindow(context, attributeSet, i2, i3);
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, C0310a.f4624t, i2, i3);
        if (obtainStyledAttributes2.hasValue(2)) {
            l.c(popupWindow, obtainStyledAttributes2.getBoolean(2, false));
        }
        if (!obtainStyledAttributes2.hasValue(0) || (resourceId = obtainStyledAttributes2.getResourceId(0, 0)) == 0) {
            drawable = obtainStyledAttributes2.getDrawable(0);
        } else {
            drawable = C0402G.o(context, resourceId);
        }
        popupWindow.setBackgroundDrawable(drawable);
        obtainStyledAttributes2.recycle();
        this.f2333H = popupWindow;
        popupWindow.setInputMethodMode(1);
    }

    public final boolean a() {
        return this.f2333H.isShowing();
    }

    public final int b() {
        return this.f2338j;
    }

    public final void dismiss() {
        I i2 = this.f2333H;
        i2.dismiss();
        i2.setContentView((View) null);
        this.f2336f = null;
        this.f2330D.removeCallbacks(this.f2350z);
    }

    public final Drawable e() {
        return this.f2333H.getBackground();
    }

    public final F0 f() {
        return this.f2336f;
    }

    public final void h(int i2) {
        this.f2339o = i2;
        this.f2341q = true;
    }

    public final void j(int i2) {
        this.f2338j = i2;
    }

    public final int l() {
        if (!this.f2341q) {
            return 0;
        }
        return this.f2339o;
    }

    public void n(ListAdapter listAdapter) {
        P0 p02 = this.f2346v;
        if (p02 == null) {
            this.f2346v = new P0(this, 0);
        } else {
            ListAdapter listAdapter2 = this.f2335d;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(p02);
            }
        }
        this.f2335d = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.f2346v);
        }
        F0 f02 = this.f2336f;
        if (f02 != null) {
            f02.setAdapter(this.f2335d);
        }
    }

    public F0 o(Context context, boolean z2) {
        return new F0(context, z2);
    }

    public final void p(int i2) {
        Drawable background = this.f2333H.getBackground();
        if (background != null) {
            Rect rect = this.f2331E;
            background.getPadding(rect);
            this.f2337i = rect.left + rect.right + i2;
            return;
        }
        this.f2337i = i2;
    }

    public final void setBackgroundDrawable(Drawable drawable) {
        this.f2333H.setBackgroundDrawable(drawable);
    }

    public final void show() {
        int i2;
        boolean z2;
        int i3;
        int i4;
        boolean z3;
        F0 f02;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10 = 0;
        F0 f03 = this.f2336f;
        I i11 = this.f2333H;
        Context context = this.f2334c;
        if (f03 == null) {
            F0 o2 = o(context, !this.f2332G);
            this.f2336f = o2;
            o2.setAdapter(this.f2335d);
            this.f2336f.setOnItemClickListener(this.f2348x);
            this.f2336f.setFocusable(true);
            this.f2336f.setFocusableInTouchMode(true);
            this.f2336f.setOnItemSelectedListener(new L0(this));
            this.f2336f.setOnScrollListener(this.f2328B);
            AdapterView.OnItemSelectedListener onItemSelectedListener = this.f2349y;
            if (onItemSelectedListener != null) {
                this.f2336f.setOnItemSelectedListener(onItemSelectedListener);
            }
            i11.setContentView(this.f2336f);
        } else {
            ViewGroup viewGroup = (ViewGroup) i11.getContentView();
        }
        Drawable background = i11.getBackground();
        Rect rect = this.f2331E;
        if (background != null) {
            background.getPadding(rect);
            int i12 = rect.top;
            i2 = rect.bottom + i12;
            if (!this.f2341q) {
                this.f2339o = -i12;
            }
        } else {
            rect.setEmpty();
            i2 = 0;
        }
        if (i11.getInputMethodMode() == 2) {
            z2 = true;
        } else {
            z2 = false;
        }
        View view = this.f2347w;
        int i13 = this.f2339o;
        if (Build.VERSION.SDK_INT <= 23) {
            Method method = f2325J;
            if (method != null) {
                try {
                    i3 = ((Integer) method.invoke(i11, new Object[]{view, Integer.valueOf(i13), Boolean.valueOf(z2)})).intValue();
                } catch (Exception unused) {
                    Log.i("ListPopupWindow", "Could not call getMaxAvailableHeightMethod(View, int, boolean) on PopupWindow. Using the public version.");
                }
            }
            i3 = i11.getMaxAvailableHeight(view, i13);
        } else {
            i3 = M0.a(i11, view, i13, z2);
        }
        int i14 = this.g;
        if (i14 == -1) {
            i4 = i3 + i2;
        } else {
            int i15 = this.f2337i;
            if (i15 == -2) {
                i8 = View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), Integer.MIN_VALUE);
            } else if (i15 != -1) {
                i8 = View.MeasureSpec.makeMeasureSpec(i15, Ints.MAX_POWER_OF_TWO);
            } else {
                i8 = View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), Ints.MAX_POWER_OF_TWO);
            }
            int a3 = this.f2336f.a(i8, i3);
            if (a3 > 0) {
                i9 = this.f2336f.getPaddingBottom() + this.f2336f.getPaddingTop() + i2;
            } else {
                i9 = 0;
            }
            i4 = a3 + i9;
        }
        if (this.f2333H.getInputMethodMode() == 2) {
            z3 = true;
        } else {
            z3 = false;
        }
        l.d(i11, this.f2340p);
        if (!i11.isShowing()) {
            int i16 = this.f2337i;
            if (i16 == -1) {
                i16 = -1;
            } else if (i16 == -2) {
                i16 = this.f2347w.getWidth();
            }
            if (i14 == -1) {
                i14 = -1;
            } else if (i14 == -2) {
                i14 = i4;
            }
            i11.setWidth(i16);
            i11.setHeight(i14);
            if (Build.VERSION.SDK_INT <= 28) {
                Method method2 = f2324I;
                if (method2 != null) {
                    try {
                        method2.invoke(i11, new Object[]{Boolean.TRUE});
                    } catch (Exception unused2) {
                        Log.i("ListPopupWindow", "Could not call setClipToScreenEnabled() on PopupWindow. Oh well.");
                    }
                }
            } else {
                N0.b(i11, true);
            }
            i11.setOutsideTouchable(true);
            i11.setTouchInterceptor(this.f2327A);
            if (this.f2343s) {
                l.c(i11, this.f2342r);
            }
            if (Build.VERSION.SDK_INT <= 28) {
                Method method3 = f2326K;
                if (method3 != null) {
                    try {
                        method3.invoke(i11, new Object[]{this.F});
                    } catch (Exception e2) {
                        Log.e("ListPopupWindow", "Could not invoke setEpicenterBounds on PopupWindow", e2);
                    }
                }
            } else {
                N0.a(i11, this.F);
            }
            i11.showAsDropDown(this.f2347w, this.f2338j, this.f2339o, this.f2344t);
            this.f2336f.setSelection(-1);
            if ((!this.f2332G || this.f2336f.isInTouchMode()) && (f02 = this.f2336f) != null) {
                f02.setListSelectionHidden(true);
                f02.requestLayout();
            }
            if (!this.f2332G) {
                this.f2330D.post(this.f2329C);
            }
        } else if (this.f2347w.isAttachedToWindow()) {
            int i17 = this.f2337i;
            if (i17 == -1) {
                i17 = -1;
            } else if (i17 == -2) {
                i17 = this.f2347w.getWidth();
            }
            if (i14 == -1) {
                if (z3) {
                    i14 = i4;
                } else {
                    i14 = -1;
                }
                if (z3) {
                    if (this.f2337i == -1) {
                        i7 = -1;
                    } else {
                        i7 = 0;
                    }
                    i11.setWidth(i7);
                    i11.setHeight(0);
                } else {
                    if (this.f2337i == -1) {
                        i10 = -1;
                    }
                    i11.setWidth(i10);
                    i11.setHeight(-1);
                }
            } else if (i14 == -2) {
                i14 = i4;
            }
            i11.setOutsideTouchable(true);
            View view2 = this.f2347w;
            int i18 = this.f2338j;
            int i19 = this.f2339o;
            if (i17 < 0) {
                i5 = -1;
            } else {
                i5 = i17;
            }
            if (i14 < 0) {
                i6 = -1;
            } else {
                i6 = i14;
            }
            i11.update(view2, i18, i19, i5, i6);
        }
    }
}
