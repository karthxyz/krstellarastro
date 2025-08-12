package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.widget.F0;
import androidx.appcompat.widget.S0;
import androidx.appcompat.widget.X0;
import com.guruvashishta.brahmaved.R;

public final class F extends w implements PopupWindow.OnDismissListener, View.OnKeyListener {

    /* renamed from: A  reason: collision with root package name */
    public int f2020A;

    /* renamed from: B  reason: collision with root package name */
    public int f2021B = 0;

    /* renamed from: C  reason: collision with root package name */
    public boolean f2022C;

    /* renamed from: d  reason: collision with root package name */
    public final Context f2023d;

    /* renamed from: f  reason: collision with root package name */
    public final o f2024f;
    public final l g;

    /* renamed from: i  reason: collision with root package name */
    public final boolean f2025i;

    /* renamed from: j  reason: collision with root package name */
    public final int f2026j;

    /* renamed from: o  reason: collision with root package name */
    public final int f2027o;

    /* renamed from: p  reason: collision with root package name */
    public final int f2028p;

    /* renamed from: q  reason: collision with root package name */
    public final X0 f2029q;

    /* renamed from: r  reason: collision with root package name */
    public final C0082e f2030r = new C0082e(this, 1);

    /* renamed from: s  reason: collision with root package name */
    public final C0083f f2031s = new C0083f(this, 1);

    /* renamed from: t  reason: collision with root package name */
    public PopupWindow.OnDismissListener f2032t;

    /* renamed from: u  reason: collision with root package name */
    public View f2033u;

    /* renamed from: v  reason: collision with root package name */
    public View f2034v;

    /* renamed from: w  reason: collision with root package name */
    public z f2035w;

    /* renamed from: x  reason: collision with root package name */
    public ViewTreeObserver f2036x;

    /* renamed from: y  reason: collision with root package name */
    public boolean f2037y;

    /* renamed from: z  reason: collision with root package name */
    public boolean f2038z;

    /* JADX WARNING: type inference failed for: r7v1, types: [androidx.appcompat.widget.S0, androidx.appcompat.widget.X0] */
    public F(int i2, int i3, Context context, View view, o oVar, boolean z2) {
        this.f2023d = context;
        this.f2024f = oVar;
        this.f2025i = z2;
        this.g = new l(oVar, LayoutInflater.from(context), z2, R.layout.abc_popup_menu_item_layout);
        this.f2027o = i2;
        this.f2028p = i3;
        Resources resources = context.getResources();
        this.f2026j = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f2033u = view;
        this.f2029q = new S0(context, (AttributeSet) null, i2, i3);
        oVar.addMenuPresenter(this, context);
    }

    public final boolean a() {
        if (this.f2037y || !this.f2029q.f2333H.isShowing()) {
            return false;
        }
        return true;
    }

    public final void b(o oVar) {
    }

    public final void d(View view) {
        this.f2033u = view;
    }

    public final void dismiss() {
        if (a()) {
            this.f2029q.dismiss();
        }
    }

    public final void e(boolean z2) {
        this.g.f2117c = z2;
    }

    public final F0 f() {
        return this.f2029q.f2336f;
    }

    public final boolean flagActionItems() {
        return false;
    }

    public final void g(int i2) {
        this.f2021B = i2;
    }

    public final void h(int i2) {
        this.f2029q.f2338j = i2;
    }

    public final void i(PopupWindow.OnDismissListener onDismissListener) {
        this.f2032t = onDismissListener;
    }

    public final void j(boolean z2) {
        this.f2022C = z2;
    }

    public final void k(int i2) {
        this.f2029q.h(i2);
    }

    public final void onCloseMenu(o oVar, boolean z2) {
        if (oVar == this.f2024f) {
            dismiss();
            z zVar = this.f2035w;
            if (zVar != null) {
                zVar.onCloseMenu(oVar, z2);
            }
        }
    }

    public final void onDismiss() {
        this.f2037y = true;
        this.f2024f.close();
        ViewTreeObserver viewTreeObserver = this.f2036x;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.f2036x = this.f2034v.getViewTreeObserver();
            }
            this.f2036x.removeGlobalOnLayoutListener(this.f2030r);
            this.f2036x = null;
        }
        this.f2034v.removeOnAttachStateChangeListener(this.f2031s);
        PopupWindow.OnDismissListener onDismissListener = this.f2032t;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    public final boolean onKey(View view, int i2, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i2 != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    public final void onRestoreInstanceState(Parcelable parcelable) {
    }

    public final Parcelable onSaveInstanceState() {
        return null;
    }

    public final boolean onSubMenuSelected(G g2) {
        boolean z2;
        if (g2.hasVisibleItems()) {
            y yVar = new y(this.f2027o, this.f2028p, this.f2023d, this.f2034v, g2, this.f2025i);
            z zVar = this.f2035w;
            yVar.f2171i = zVar;
            w wVar = yVar.f2172j;
            if (wVar != null) {
                wVar.setCallback(zVar);
            }
            int size = g2.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    z2 = false;
                    break;
                }
                MenuItem item = g2.getItem(i2);
                if (item.isVisible() && item.getIcon() != null) {
                    z2 = true;
                    break;
                }
                i2++;
            }
            yVar.f2170h = z2;
            w wVar2 = yVar.f2172j;
            if (wVar2 != null) {
                wVar2.e(z2);
            }
            yVar.f2173k = this.f2032t;
            this.f2032t = null;
            this.f2024f.close(false);
            X0 x02 = this.f2029q;
            int i3 = x02.f2338j;
            int l2 = x02.l();
            if ((Gravity.getAbsoluteGravity(this.f2021B, this.f2033u.getLayoutDirection()) & 7) == 5) {
                i3 += this.f2033u.getWidth();
            }
            if (!yVar.b()) {
                if (yVar.f2169f != null) {
                    yVar.d(i3, l2, true, true);
                }
            }
            z zVar2 = this.f2035w;
            if (zVar2 != null) {
                zVar2.c(g2);
            }
            return true;
        }
        return false;
    }

    public final void setCallback(z zVar) {
        this.f2035w = zVar;
    }

    public final void show() {
        View view;
        boolean z2;
        Rect rect;
        if (!a()) {
            if (this.f2037y || (view = this.f2033u) == null) {
                throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
            }
            this.f2034v = view;
            X0 x02 = this.f2029q;
            x02.f2333H.setOnDismissListener(this);
            x02.f2348x = this;
            x02.f2332G = true;
            x02.f2333H.setFocusable(true);
            View view2 = this.f2034v;
            if (this.f2036x == null) {
                z2 = true;
            } else {
                z2 = false;
            }
            ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
            this.f2036x = viewTreeObserver;
            if (z2) {
                viewTreeObserver.addOnGlobalLayoutListener(this.f2030r);
            }
            view2.addOnAttachStateChangeListener(this.f2031s);
            x02.f2347w = view2;
            x02.f2344t = this.f2021B;
            boolean z3 = this.f2038z;
            Context context = this.f2023d;
            l lVar = this.g;
            if (!z3) {
                this.f2020A = w.c(lVar, context, this.f2026j);
                this.f2038z = true;
            }
            x02.p(this.f2020A);
            x02.f2333H.setInputMethodMode(2);
            Rect rect2 = this.f2162c;
            if (rect2 != null) {
                rect = new Rect(rect2);
            } else {
                rect = null;
            }
            x02.F = rect;
            x02.show();
            F0 f02 = x02.f2336f;
            f02.setOnKeyListener(this);
            if (this.f2022C) {
                o oVar = this.f2024f;
                if (oVar.getHeaderTitle() != null) {
                    FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(R.layout.abc_popup_menu_header_item_layout, f02, false);
                    TextView textView = (TextView) frameLayout.findViewById(16908310);
                    if (textView != null) {
                        textView.setText(oVar.getHeaderTitle());
                    }
                    frameLayout.setEnabled(false);
                    f02.addHeaderView(frameLayout, (Object) null, false);
                }
            }
            x02.n(lVar);
            x02.show();
        }
    }

    public final void updateMenuView(boolean z2) {
        this.f2038z = false;
        l lVar = this.g;
        if (lVar != null) {
            lVar.notifyDataSetChanged();
        }
    }
}
