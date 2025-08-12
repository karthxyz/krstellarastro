package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.A;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.view.menu.B;
import androidx.appcompat.view.menu.C;
import androidx.appcompat.view.menu.G;
import androidx.appcompat.view.menu.o;
import androidx.appcompat.view.menu.q;
import androidx.appcompat.view.menu.r;
import androidx.appcompat.view.menu.w;
import androidx.appcompat.view.menu.z;
import com.guruvashishta.brahmaved.R;
import java.util.ArrayList;

/* renamed from: androidx.appcompat.widget.n  reason: case insensitive filesystem */
public final class C0116n implements A {

    /* renamed from: A  reason: collision with root package name */
    public final SparseBooleanArray f2453A = new SparseBooleanArray();

    /* renamed from: B  reason: collision with root package name */
    public C0106i f2454B;

    /* renamed from: C  reason: collision with root package name */
    public C0106i f2455C;

    /* renamed from: D  reason: collision with root package name */
    public C0110k f2456D;

    /* renamed from: E  reason: collision with root package name */
    public C0108j f2457E;
    public final C0122q F = new C0122q(this);

    /* renamed from: G  reason: collision with root package name */
    public int f2458G;

    /* renamed from: c  reason: collision with root package name */
    public final Context f2459c;

    /* renamed from: d  reason: collision with root package name */
    public Context f2460d;

    /* renamed from: f  reason: collision with root package name */
    public o f2461f;
    public final LayoutInflater g;

    /* renamed from: i  reason: collision with root package name */
    public z f2462i;

    /* renamed from: j  reason: collision with root package name */
    public final int f2463j = R.layout.abc_action_menu_layout;

    /* renamed from: o  reason: collision with root package name */
    public final int f2464o = R.layout.abc_action_menu_item_layout;

    /* renamed from: p  reason: collision with root package name */
    public C f2465p;

    /* renamed from: q  reason: collision with root package name */
    public int f2466q;

    /* renamed from: r  reason: collision with root package name */
    public C0112l f2467r;

    /* renamed from: s  reason: collision with root package name */
    public Drawable f2468s;

    /* renamed from: t  reason: collision with root package name */
    public boolean f2469t;

    /* renamed from: u  reason: collision with root package name */
    public boolean f2470u;

    /* renamed from: v  reason: collision with root package name */
    public boolean f2471v;

    /* renamed from: w  reason: collision with root package name */
    public int f2472w;

    /* renamed from: x  reason: collision with root package name */
    public int f2473x;

    /* renamed from: y  reason: collision with root package name */
    public int f2474y;

    /* renamed from: z  reason: collision with root package name */
    public boolean f2475z;

    public C0116n(Context context) {
        this.f2459c = context;
        this.g = LayoutInflater.from(context);
    }

    public final View a(q qVar, View view, ViewGroup viewGroup) {
        B b3;
        View actionView = qVar.getActionView();
        int i2 = 0;
        if (actionView == null || qVar.e()) {
            if (view instanceof B) {
                b3 = (B) view;
            } else {
                b3 = (B) this.g.inflate(this.f2464o, viewGroup, false);
            }
            b3.initialize(qVar, 0);
            ActionMenuItemView actionMenuItemView = (ActionMenuItemView) b3;
            actionMenuItemView.setItemInvoker((ActionMenuView) this.f2465p);
            if (this.f2457E == null) {
                this.f2457E = new C0108j(this);
            }
            actionMenuItemView.setPopupCallback(this.f2457E);
            actionView = (View) b3;
        }
        if (qVar.f2126C) {
            i2 = 8;
        }
        actionView.setVisibility(i2);
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        ((ActionMenuView) viewGroup).getClass();
        if (!(layoutParams instanceof C0120p)) {
            actionView.setLayoutParams(ActionMenuView.c(layoutParams));
        }
        return actionView;
    }

    public final boolean b() {
        C c3;
        C0110k kVar = this.f2456D;
        if (kVar == null || (c3 = this.f2465p) == null) {
            C0106i iVar = this.f2454B;
            if (iVar == null) {
                return false;
            }
            if (iVar.b()) {
                iVar.f2172j.dismiss();
            }
            return true;
        }
        ((View) c3).removeCallbacks(kVar);
        this.f2456D = null;
        return true;
    }

    public final boolean c() {
        C0106i iVar = this.f2454B;
        return iVar != null && iVar.b();
    }

    public final boolean collapseItemActionView(o oVar, q qVar) {
        return false;
    }

    public final boolean d() {
        o oVar;
        if (!this.f2470u || c() || (oVar = this.f2461f) == null || this.f2465p == null || this.f2456D != null || oVar.getNonActionItems().isEmpty()) {
            return false;
        }
        C0110k kVar = new C0110k(this, new C0106i(this, this.f2460d, this.f2461f, this.f2467r));
        this.f2456D = kVar;
        ((View) this.f2465p).post(kVar);
        return true;
    }

    public final boolean expandItemActionView(o oVar, q qVar) {
        return false;
    }

    public final boolean flagActionItems() {
        int i2;
        ArrayList<q> arrayList;
        int i3;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        o oVar = this.f2461f;
        if (oVar != null) {
            arrayList = oVar.getVisibleItems();
            i2 = arrayList.size();
        } else {
            i2 = 0;
            arrayList = null;
        }
        int i4 = this.f2474y;
        int i5 = this.f2473x;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) this.f2465p;
        int i6 = 0;
        boolean z6 = false;
        int i7 = 0;
        int i8 = 0;
        while (true) {
            i3 = 2;
            z2 = true;
            if (i6 >= i2) {
                break;
            }
            q qVar = arrayList.get(i6);
            int i9 = qVar.f2150y;
            if ((i9 & 2) == 2) {
                i7++;
            } else if ((i9 & 1) == 1) {
                i8++;
            } else {
                z6 = true;
            }
            if (this.f2475z && qVar.f2126C) {
                i4 = 0;
            }
            i6++;
        }
        if (this.f2470u && (z6 || i8 + i7 > i4)) {
            i4--;
        }
        int i10 = i4 - i7;
        SparseBooleanArray sparseBooleanArray = this.f2453A;
        sparseBooleanArray.clear();
        int i11 = 0;
        int i12 = 0;
        while (i11 < i2) {
            q qVar2 = arrayList.get(i11);
            int i13 = qVar2.f2150y;
            if ((i13 & 2) == i3) {
                z3 = z2;
            } else {
                z3 = false;
            }
            int i14 = qVar2.f2129b;
            if (z3) {
                View a3 = a(qVar2, (View) null, viewGroup);
                a3.measure(makeMeasureSpec, makeMeasureSpec);
                int measuredWidth = a3.getMeasuredWidth();
                i5 -= measuredWidth;
                if (i12 == 0) {
                    i12 = measuredWidth;
                }
                if (i14 != 0) {
                    sparseBooleanArray.put(i14, z2);
                }
                qVar2.h(z2);
            } else if ((i13 & true) == z2) {
                boolean z7 = sparseBooleanArray.get(i14);
                if ((i10 > 0 || z7) && i5 > 0) {
                    z4 = z2;
                } else {
                    z4 = false;
                }
                if (z4) {
                    View a4 = a(qVar2, (View) null, viewGroup);
                    a4.measure(makeMeasureSpec, makeMeasureSpec);
                    int measuredWidth2 = a4.getMeasuredWidth();
                    i5 -= measuredWidth2;
                    if (i12 == 0) {
                        i12 = measuredWidth2;
                    }
                    if (i5 + i12 > 0) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    z4 &= z5;
                }
                if (z4 && i14 != 0) {
                    sparseBooleanArray.put(i14, true);
                } else if (z7) {
                    sparseBooleanArray.put(i14, false);
                    for (int i15 = 0; i15 < i11; i15++) {
                        q qVar3 = arrayList.get(i15);
                        if (qVar3.f2129b == i14) {
                            if (qVar3.f()) {
                                i10++;
                            }
                            qVar3.h(false);
                        }
                    }
                }
                if (z4) {
                    i10--;
                }
                qVar2.h(z4);
            } else {
                qVar2.h(false);
                i11++;
                i3 = 2;
                z2 = true;
            }
            i11++;
            i3 = 2;
            z2 = true;
        }
        return z2;
    }

    public final int getId() {
        return this.f2466q;
    }

    public final void initForMenu(Context context, o oVar) {
        this.f2460d = context;
        LayoutInflater.from(context);
        this.f2461f = oVar;
        Resources resources = context.getResources();
        if (!this.f2471v) {
            this.f2470u = true;
        }
        int i2 = 2;
        this.f2472w = context.getResources().getDisplayMetrics().widthPixels / 2;
        Configuration configuration = context.getResources().getConfiguration();
        int i3 = configuration.screenWidthDp;
        int i4 = configuration.screenHeightDp;
        if (configuration.smallestScreenWidthDp > 600 || i3 > 600 || ((i3 > 960 && i4 > 720) || (i3 > 720 && i4 > 960))) {
            i2 = 5;
        } else if (i3 >= 500 || ((i3 > 640 && i4 > 480) || (i3 > 480 && i4 > 640))) {
            i2 = 4;
        } else if (i3 >= 360) {
            i2 = 3;
        }
        this.f2474y = i2;
        int i5 = this.f2472w;
        if (this.f2470u) {
            if (this.f2467r == null) {
                C0112l lVar = new C0112l(this, this.f2459c);
                this.f2467r = lVar;
                if (this.f2469t) {
                    lVar.setImageDrawable(this.f2468s);
                    this.f2468s = null;
                    this.f2469t = false;
                }
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.f2467r.measure(makeMeasureSpec, makeMeasureSpec);
            }
            i5 -= this.f2467r.getMeasuredWidth();
        } else {
            this.f2467r = null;
        }
        this.f2473x = i5;
        float f2 = resources.getDisplayMetrics().density;
    }

    public final void onCloseMenu(o oVar, boolean z2) {
        b();
        C0106i iVar = this.f2455C;
        if (iVar != null && iVar.b()) {
            iVar.f2172j.dismiss();
        }
        z zVar = this.f2462i;
        if (zVar != null) {
            zVar.onCloseMenu(oVar, z2);
        }
    }

    public final void onRestoreInstanceState(Parcelable parcelable) {
        int i2;
        MenuItem findItem;
        if ((parcelable instanceof C0114m) && (i2 = ((C0114m) parcelable).f2449c) > 0 && (findItem = this.f2461f.findItem(i2)) != null) {
            onSubMenuSelected((G) findItem.getSubMenu());
        }
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [androidx.appcompat.widget.m, android.os.Parcelable, java.lang.Object] */
    public final Parcelable onSaveInstanceState() {
        ? obj = new Object();
        obj.f2449c = this.f2458G;
        return obj;
    }

    public final boolean onSubMenuSelected(G g2) {
        boolean z2;
        if (!g2.hasVisibleItems()) {
            return false;
        }
        G g3 = g2;
        while (g3.getParentMenu() != this.f2461f) {
            g3 = (G) g3.getParentMenu();
        }
        MenuItem item = g3.getItem();
        ViewGroup viewGroup = (ViewGroup) this.f2465p;
        View view = null;
        if (viewGroup != null) {
            int childCount = viewGroup.getChildCount();
            int i2 = 0;
            while (true) {
                if (i2 >= childCount) {
                    break;
                }
                View childAt = viewGroup.getChildAt(i2);
                if ((childAt instanceof B) && ((B) childAt).getItemData() == item) {
                    view = childAt;
                    break;
                }
                i2++;
            }
        }
        if (view == null) {
            return false;
        }
        this.f2458G = g2.getItem().getItemId();
        int size = g2.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                z2 = false;
                break;
            }
            MenuItem item2 = g2.getItem(i3);
            if (item2.isVisible() && item2.getIcon() != null) {
                z2 = true;
                break;
            }
            i3++;
        }
        C0106i iVar = new C0106i(this, this.f2460d, g2, view);
        this.f2455C = iVar;
        iVar.f2170h = z2;
        w wVar = iVar.f2172j;
        if (wVar != null) {
            wVar.e(z2);
        }
        C0106i iVar2 = this.f2455C;
        if (!iVar2.b()) {
            if (iVar2.f2169f != null) {
                iVar2.d(0, 0, false, false);
            } else {
                throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
            }
        }
        z zVar = this.f2462i;
        if (zVar != null) {
            zVar.c(g2);
        }
        return true;
    }

    public final void setCallback(z zVar) {
        this.f2462i = zVar;
    }

    public final void updateMenuView(boolean z2) {
        C c3;
        int size;
        int i2;
        q qVar;
        ViewGroup viewGroup = (ViewGroup) this.f2465p;
        ArrayList<q> arrayList = null;
        if (viewGroup != null) {
            o oVar = this.f2461f;
            if (oVar != null) {
                oVar.flagActionItems();
                ArrayList<q> visibleItems = this.f2461f.getVisibleItems();
                int size2 = visibleItems.size();
                i2 = 0;
                for (int i3 = 0; i3 < size2; i3++) {
                    q qVar2 = visibleItems.get(i3);
                    if (qVar2.f()) {
                        View childAt = viewGroup.getChildAt(i2);
                        if (childAt instanceof B) {
                            qVar = ((B) childAt).getItemData();
                        } else {
                            qVar = null;
                        }
                        View a3 = a(qVar2, childAt, viewGroup);
                        if (qVar2 != qVar) {
                            a3.setPressed(false);
                            a3.jumpDrawablesToCurrentState();
                        }
                        if (a3 != childAt) {
                            ViewGroup viewGroup2 = (ViewGroup) a3.getParent();
                            if (viewGroup2 != null) {
                                viewGroup2.removeView(a3);
                            }
                            ((ViewGroup) this.f2465p).addView(a3, i2);
                        }
                        i2++;
                    }
                }
            } else {
                i2 = 0;
            }
            while (i2 < viewGroup.getChildCount()) {
                if (viewGroup.getChildAt(i2) == this.f2467r) {
                    i2++;
                } else {
                    viewGroup.removeViewAt(i2);
                }
            }
        }
        ((View) this.f2465p).requestLayout();
        o oVar2 = this.f2461f;
        if (oVar2 != null) {
            ArrayList<q> actionItems = oVar2.getActionItems();
            int size3 = actionItems.size();
            for (int i4 = 0; i4 < size3; i4++) {
                r rVar = actionItems.get(i4).f2124A;
            }
        }
        o oVar3 = this.f2461f;
        if (oVar3 != null) {
            arrayList = oVar3.getNonActionItems();
        }
        if (!this.f2470u || arrayList == null || ((size = arrayList.size()) != 1 ? size <= 0 : !(!arrayList.get(0).f2126C))) {
            C0112l lVar = this.f2467r;
            if (lVar != null && lVar.getParent() == (c3 = this.f2465p)) {
                ((ViewGroup) c3).removeView(this.f2467r);
            }
        } else {
            if (this.f2467r == null) {
                this.f2467r = new C0112l(this, this.f2459c);
            }
            ViewGroup viewGroup3 = (ViewGroup) this.f2467r.getParent();
            if (viewGroup3 != this.f2465p) {
                if (viewGroup3 != null) {
                    viewGroup3.removeView(this.f2467r);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.f2465p;
                C0112l lVar2 = this.f2467r;
                actionMenuView.getClass();
                C0120p b3 = ActionMenuView.b();
                b3.f2479a = true;
                actionMenuView.addView(lVar2, b3);
            }
        }
        ((ActionMenuView) this.f2465p).setOverflowReserved(this.f2470u);
    }
}
