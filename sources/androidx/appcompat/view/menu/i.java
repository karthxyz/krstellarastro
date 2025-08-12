package androidx.appcompat.view.menu;

import C.j;
import android.content.Context;
import android.content.res.Resources;
import android.os.Handler;
import android.os.Parcelable;
import android.transition.Transition;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import androidx.appcompat.widget.F0;
import androidx.appcompat.widget.U0;
import androidx.appcompat.widget.X0;
import com.guruvashishta.brahmaved.R;
import java.util.ArrayList;
import java.util.Iterator;

public final class i extends w implements View.OnKeyListener, PopupWindow.OnDismissListener {

    /* renamed from: A  reason: collision with root package name */
    public boolean f2084A;

    /* renamed from: B  reason: collision with root package name */
    public int f2085B;

    /* renamed from: C  reason: collision with root package name */
    public int f2086C;

    /* renamed from: D  reason: collision with root package name */
    public boolean f2087D;

    /* renamed from: E  reason: collision with root package name */
    public boolean f2088E;
    public z F;

    /* renamed from: G  reason: collision with root package name */
    public ViewTreeObserver f2089G;

    /* renamed from: H  reason: collision with root package name */
    public PopupWindow.OnDismissListener f2090H;

    /* renamed from: I  reason: collision with root package name */
    public boolean f2091I;

    /* renamed from: d  reason: collision with root package name */
    public final Context f2092d;

    /* renamed from: f  reason: collision with root package name */
    public final int f2093f;
    public final int g;

    /* renamed from: i  reason: collision with root package name */
    public final int f2094i;

    /* renamed from: j  reason: collision with root package name */
    public final boolean f2095j;

    /* renamed from: o  reason: collision with root package name */
    public final Handler f2096o;

    /* renamed from: p  reason: collision with root package name */
    public final ArrayList f2097p = new ArrayList();

    /* renamed from: q  reason: collision with root package name */
    public final ArrayList f2098q = new ArrayList();

    /* renamed from: r  reason: collision with root package name */
    public final C0082e f2099r = new C0082e(this, 0);

    /* renamed from: s  reason: collision with root package name */
    public final C0083f f2100s = new C0083f(this, 0);

    /* renamed from: t  reason: collision with root package name */
    public final j f2101t = new j((Object) this, 17);

    /* renamed from: u  reason: collision with root package name */
    public int f2102u;

    /* renamed from: v  reason: collision with root package name */
    public int f2103v;

    /* renamed from: w  reason: collision with root package name */
    public View f2104w;

    /* renamed from: x  reason: collision with root package name */
    public View f2105x;

    /* renamed from: y  reason: collision with root package name */
    public int f2106y;

    /* renamed from: z  reason: collision with root package name */
    public boolean f2107z;

    public i(Context context, View view, int i2, int i3, boolean z2) {
        int i4 = 0;
        this.f2102u = 0;
        this.f2103v = 0;
        this.f2092d = context;
        this.f2104w = view;
        this.g = i2;
        this.f2094i = i3;
        this.f2095j = z2;
        this.f2087D = false;
        this.f2106y = view.getLayoutDirection() != 1 ? 1 : i4;
        Resources resources = context.getResources();
        this.f2093f = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f2096o = new Handler();
    }

    public final boolean a() {
        ArrayList arrayList = this.f2098q;
        if (arrayList.size() <= 0 || !((h) arrayList.get(0)).f2081a.f2333H.isShowing()) {
            return false;
        }
        return true;
    }

    public final void b(o oVar) {
        oVar.addMenuPresenter(this, this.f2092d);
        if (a()) {
            l(oVar);
        } else {
            this.f2097p.add(oVar);
        }
    }

    public final void d(View view) {
        if (this.f2104w != view) {
            this.f2104w = view;
            this.f2103v = Gravity.getAbsoluteGravity(this.f2102u, view.getLayoutDirection());
        }
    }

    public final void dismiss() {
        ArrayList arrayList = this.f2098q;
        int size = arrayList.size();
        if (size > 0) {
            h[] hVarArr = (h[]) arrayList.toArray(new h[size]);
            for (int i2 = size - 1; i2 >= 0; i2--) {
                h hVar = hVarArr[i2];
                if (hVar.f2081a.f2333H.isShowing()) {
                    hVar.f2081a.dismiss();
                }
            }
        }
    }

    public final void e(boolean z2) {
        this.f2087D = z2;
    }

    public final F0 f() {
        ArrayList arrayList = this.f2098q;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((h) arrayList.get(arrayList.size() - 1)).f2081a.f2336f;
    }

    public final boolean flagActionItems() {
        return false;
    }

    public final void g(int i2) {
        if (this.f2102u != i2) {
            this.f2102u = i2;
            this.f2103v = Gravity.getAbsoluteGravity(i2, this.f2104w.getLayoutDirection());
        }
    }

    public final void h(int i2) {
        this.f2107z = true;
        this.f2085B = i2;
    }

    public final void i(PopupWindow.OnDismissListener onDismissListener) {
        this.f2090H = onDismissListener;
    }

    public final void j(boolean z2) {
        this.f2088E = z2;
    }

    public final void k(int i2) {
        this.f2084A = true;
        this.f2086C = i2;
    }

    /* JADX WARNING: type inference failed for: r8v0, types: [androidx.appcompat.widget.S0, androidx.appcompat.widget.X0] */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x0161  */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x0163  */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x016d  */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x0172  */
    /* JADX WARNING: Removed duplicated region for block: B:81:0x01ac  */
    /* JADX WARNING: Removed duplicated region for block: B:85:0x01b6  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void l(androidx.appcompat.view.menu.o r19) {
        /*
            r18 = this;
            r0 = r18
            r1 = r19
            android.content.Context r2 = r0.f2092d
            android.view.LayoutInflater r3 = android.view.LayoutInflater.from(r2)
            androidx.appcompat.view.menu.l r4 = new androidx.appcompat.view.menu.l
            boolean r5 = r0.f2095j
            r6 = 2131492875(0x7f0c000b, float:1.8609214E38)
            r4.<init>(r1, r3, r5, r6)
            boolean r5 = r18.a()
            r7 = 1
            if (r5 != 0) goto L_0x0022
            boolean r5 = r0.f2087D
            if (r5 == 0) goto L_0x0022
            r4.f2117c = r7
            goto L_0x0046
        L_0x0022:
            boolean r5 = r18.a()
            if (r5 == 0) goto L_0x0046
            int r5 = r19.size()
            r8 = 0
        L_0x002d:
            if (r8 >= r5) goto L_0x0043
            android.view.MenuItem r9 = r1.getItem(r8)
            boolean r10 = r9.isVisible()
            if (r10 == 0) goto L_0x0041
            android.graphics.drawable.Drawable r9 = r9.getIcon()
            if (r9 == 0) goto L_0x0041
            r5 = r7
            goto L_0x0044
        L_0x0041:
            int r8 = r8 + r7
            goto L_0x002d
        L_0x0043:
            r5 = 0
        L_0x0044:
            r4.f2117c = r5
        L_0x0046:
            int r5 = r0.f2093f
            int r5 = androidx.appcompat.view.menu.w.c(r4, r2, r5)
            androidx.appcompat.widget.X0 r8 = new androidx.appcompat.widget.X0
            int r9 = r0.g
            int r10 = r0.f2094i
            r11 = 0
            r8.<init>(r2, r11, r9, r10)
            androidx.appcompat.widget.I r2 = r8.f2333H
            C.j r9 = r0.f2101t
            r8.f2375L = r9
            r8.f2348x = r0
            r2.setOnDismissListener(r0)
            android.view.View r9 = r0.f2104w
            r8.f2347w = r9
            int r9 = r0.f2103v
            r8.f2344t = r9
            r8.f2332G = r7
            r2.setFocusable(r7)
            r9 = 2
            r2.setInputMethodMode(r9)
            r8.n(r4)
            r8.p(r5)
            int r4 = r0.f2103v
            r8.f2344t = r4
            java.util.ArrayList r4 = r0.f2098q
            int r10 = r4.size()
            if (r10 <= 0) goto L_0x00f8
            int r10 = r4.size()
            int r10 = r10 - r7
            java.lang.Object r10 = r4.get(r10)
            androidx.appcompat.view.menu.h r10 = (androidx.appcompat.view.menu.h) r10
            androidx.appcompat.view.menu.o r12 = r10.f2082b
            int r13 = r12.size()
            r14 = 0
        L_0x0096:
            if (r14 >= r13) goto L_0x00ac
            android.view.MenuItem r15 = r12.getItem(r14)
            boolean r16 = r15.hasSubMenu()
            if (r16 == 0) goto L_0x00a9
            android.view.SubMenu r9 = r15.getSubMenu()
            if (r1 != r9) goto L_0x00a9
            goto L_0x00ad
        L_0x00a9:
            int r14 = r14 + r7
            r9 = 2
            goto L_0x0096
        L_0x00ac:
            r15 = r11
        L_0x00ad:
            if (r15 != 0) goto L_0x00b1
            r6 = r11
            goto L_0x00fa
        L_0x00b1:
            androidx.appcompat.widget.X0 r9 = r10.f2081a
            androidx.appcompat.widget.F0 r9 = r9.f2336f
            android.widget.ListAdapter r12 = r9.getAdapter()
            boolean r13 = r12 instanceof android.widget.HeaderViewListAdapter
            if (r13 == 0) goto L_0x00ca
            android.widget.HeaderViewListAdapter r12 = (android.widget.HeaderViewListAdapter) r12
            int r13 = r12.getHeadersCount()
            android.widget.ListAdapter r12 = r12.getWrappedAdapter()
            androidx.appcompat.view.menu.l r12 = (androidx.appcompat.view.menu.l) r12
            goto L_0x00cd
        L_0x00ca:
            androidx.appcompat.view.menu.l r12 = (androidx.appcompat.view.menu.l) r12
            r13 = 0
        L_0x00cd:
            int r14 = r12.getCount()
            r11 = 0
        L_0x00d2:
            if (r11 >= r14) goto L_0x00de
            androidx.appcompat.view.menu.q r6 = r12.getItem(r11)
            if (r15 != r6) goto L_0x00dc
            r6 = -1
            goto L_0x00e0
        L_0x00dc:
            int r11 = r11 + r7
            goto L_0x00d2
        L_0x00de:
            r6 = -1
            r11 = -1
        L_0x00e0:
            if (r11 != r6) goto L_0x00e4
        L_0x00e2:
            r6 = 0
            goto L_0x00fa
        L_0x00e4:
            int r11 = r11 + r13
            int r6 = r9.getFirstVisiblePosition()
            int r11 = r11 - r6
            if (r11 < 0) goto L_0x00e2
            int r6 = r9.getChildCount()
            if (r11 < r6) goto L_0x00f3
            goto L_0x00e2
        L_0x00f3:
            android.view.View r6 = r9.getChildAt(r11)
            goto L_0x00fa
        L_0x00f8:
            r6 = 0
            r10 = 0
        L_0x00fa:
            if (r6 == 0) goto L_0x01c7
            int r9 = android.os.Build.VERSION.SDK_INT
            r11 = 28
            if (r9 > r11) goto L_0x011a
            java.lang.reflect.Method r9 = androidx.appcompat.widget.X0.f2374M
            if (r9 == 0) goto L_0x0110
            java.lang.Object[] r11 = new java.lang.Object[r7]     // Catch:{ Exception -> 0x0112 }
            java.lang.Boolean r12 = java.lang.Boolean.FALSE     // Catch:{ Exception -> 0x0112 }
            r13 = 0
            r11[r13] = r12     // Catch:{ Exception -> 0x0112 }
            r9.invoke(r2, r11)     // Catch:{ Exception -> 0x0112 }
        L_0x0110:
            r9 = 0
            goto L_0x011f
        L_0x0112:
            java.lang.String r9 = "MenuPopupWindow"
            java.lang.String r11 = "Could not invoke setTouchModal() on PopupWindow. Oh well."
            android.util.Log.i(r9, r11)
            goto L_0x0110
        L_0x011a:
            r9 = 0
            androidx.appcompat.widget.V0.a(r2, r9)
            goto L_0x0110
        L_0x011f:
            androidx.appcompat.widget.U0.a(r2, r9)
            int r2 = r4.size()
            int r2 = r2 - r7
            java.lang.Object r2 = r4.get(r2)
            androidx.appcompat.view.menu.h r2 = (androidx.appcompat.view.menu.h) r2
            androidx.appcompat.widget.X0 r2 = r2.f2081a
            androidx.appcompat.widget.F0 r2 = r2.f2336f
            r9 = 2
            int[] r11 = new int[r9]
            r2.getLocationOnScreen(r11)
            android.graphics.Rect r9 = new android.graphics.Rect
            r9.<init>()
            android.view.View r12 = r0.f2105x
            r12.getWindowVisibleDisplayFrame(r9)
            int r12 = r0.f2106y
            r17 = 0
            if (r12 != r7) goto L_0x0158
            r11 = r11[r17]
            int r2 = r2.getWidth()
            int r2 = r2 + r11
            int r2 = r2 + r5
            int r9 = r9.right
            if (r2 <= r9) goto L_0x0156
            r2 = r17
            goto L_0x015f
        L_0x0156:
            r2 = r7
            goto L_0x015f
        L_0x0158:
            r2 = r11[r17]
            int r2 = r2 - r5
            if (r2 >= 0) goto L_0x015e
            goto L_0x0156
        L_0x015e:
            r2 = 0
        L_0x015f:
            if (r2 != r7) goto L_0x0163
            r13 = r7
            goto L_0x0164
        L_0x0163:
            r13 = 0
        L_0x0164:
            r0.f2106y = r2
            int r2 = android.os.Build.VERSION.SDK_INT
            r9 = 26
            r11 = 5
            if (r2 < r9) goto L_0x0172
            r8.f2347w = r6
            r2 = 0
            r12 = 0
            goto L_0x01a7
        L_0x0172:
            r2 = 2
            int[] r9 = new int[r2]
            android.view.View r12 = r0.f2104w
            r12.getLocationOnScreen(r9)
            int[] r2 = new int[r2]
            r6.getLocationOnScreen(r2)
            int r12 = r0.f2103v
            r12 = r12 & 7
            if (r12 != r11) goto L_0x019b
            r12 = 0
            r14 = r9[r12]
            android.view.View r15 = r0.f2104w
            int r15 = r15.getWidth()
            int r15 = r15 + r14
            r9[r12] = r15
            r14 = r2[r12]
            int r15 = r6.getWidth()
            int r15 = r15 + r14
            r2[r12] = r15
            goto L_0x019c
        L_0x019b:
            r12 = 0
        L_0x019c:
            r14 = r2[r12]
            r15 = r9[r12]
            int r12 = r14 - r15
            r2 = r2[r7]
            r9 = r9[r7]
            int r2 = r2 - r9
        L_0x01a7:
            int r9 = r0.f2103v
            r9 = r9 & r11
            if (r9 != r11) goto L_0x01b6
            if (r13 == 0) goto L_0x01b0
            int r12 = r12 + r5
            goto L_0x01bd
        L_0x01b0:
            int r5 = r6.getWidth()
        L_0x01b4:
            int r12 = r12 - r5
            goto L_0x01bd
        L_0x01b6:
            if (r13 == 0) goto L_0x01b4
            int r5 = r6.getWidth()
            int r12 = r12 + r5
        L_0x01bd:
            r8.f2338j = r12
            r8.f2343s = r7
            r8.f2342r = r7
            r8.h(r2)
            goto L_0x01e5
        L_0x01c7:
            boolean r2 = r0.f2107z
            if (r2 == 0) goto L_0x01cf
            int r2 = r0.f2085B
            r8.f2338j = r2
        L_0x01cf:
            boolean r2 = r0.f2084A
            if (r2 == 0) goto L_0x01d8
            int r2 = r0.f2086C
            r8.h(r2)
        L_0x01d8:
            android.graphics.Rect r2 = r0.f2162c
            if (r2 == 0) goto L_0x01e2
            android.graphics.Rect r9 = new android.graphics.Rect
            r9.<init>(r2)
            goto L_0x01e3
        L_0x01e2:
            r9 = 0
        L_0x01e3:
            r8.F = r9
        L_0x01e5:
            androidx.appcompat.view.menu.h r2 = new androidx.appcompat.view.menu.h
            int r5 = r0.f2106y
            r2.<init>(r8, r1, r5)
            r4.add(r2)
            r8.show()
            androidx.appcompat.widget.F0 r2 = r8.f2336f
            r2.setOnKeyListener(r0)
            if (r10 != 0) goto L_0x0227
            boolean r4 = r0.f2088E
            if (r4 == 0) goto L_0x0227
            java.lang.CharSequence r4 = r19.getHeaderTitle()
            if (r4 == 0) goto L_0x0227
            r4 = 2131492882(0x7f0c0012, float:1.8609228E38)
            r5 = 0
            android.view.View r3 = r3.inflate(r4, r2, r5)
            android.widget.FrameLayout r3 = (android.widget.FrameLayout) r3
            r4 = 16908310(0x1020016, float:2.387729E-38)
            android.view.View r4 = r3.findViewById(r4)
            android.widget.TextView r4 = (android.widget.TextView) r4
            r3.setEnabled(r5)
            java.lang.CharSequence r1 = r19.getHeaderTitle()
            r4.setText(r1)
            r1 = 0
            r2.addHeaderView(r3, r1, r5)
            r8.show()
        L_0x0227:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.view.menu.i.l(androidx.appcompat.view.menu.o):void");
    }

    public final void onCloseMenu(o oVar, boolean z2) {
        int i2;
        ArrayList arrayList = this.f2098q;
        int size = arrayList.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                i3 = -1;
                break;
            } else if (oVar == ((h) arrayList.get(i3)).f2082b) {
                break;
            } else {
                i3++;
            }
        }
        if (i3 >= 0) {
            int i4 = i3 + 1;
            if (i4 < arrayList.size()) {
                ((h) arrayList.get(i4)).f2082b.close(false);
            }
            h hVar = (h) arrayList.remove(i3);
            hVar.f2082b.removeMenuPresenter(this);
            boolean z3 = this.f2091I;
            X0 x02 = hVar.f2081a;
            if (z3) {
                U0.b(x02.f2333H, (Transition) null);
                x02.f2333H.setAnimationStyle(0);
            }
            x02.dismiss();
            int size2 = arrayList.size();
            if (size2 > 0) {
                i2 = ((h) arrayList.get(size2 - 1)).f2083c;
            } else if (this.f2104w.getLayoutDirection() == 1) {
                i2 = 0;
            } else {
                i2 = 1;
            }
            this.f2106y = i2;
            if (size2 == 0) {
                dismiss();
                z zVar = this.F;
                if (zVar != null) {
                    zVar.onCloseMenu(oVar, true);
                }
                ViewTreeObserver viewTreeObserver = this.f2089G;
                if (viewTreeObserver != null) {
                    if (viewTreeObserver.isAlive()) {
                        this.f2089G.removeGlobalOnLayoutListener(this.f2099r);
                    }
                    this.f2089G = null;
                }
                this.f2105x.removeOnAttachStateChangeListener(this.f2100s);
                this.f2090H.onDismiss();
            } else if (z2) {
                ((h) arrayList.get(0)).f2082b.close(false);
            }
        }
    }

    public final void onDismiss() {
        h hVar;
        ArrayList arrayList = this.f2098q;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                hVar = null;
                break;
            }
            hVar = (h) arrayList.get(i2);
            if (!hVar.f2081a.f2333H.isShowing()) {
                break;
            }
            i2++;
        }
        if (hVar != null) {
            hVar.f2082b.close(false);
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
        Iterator it = this.f2098q.iterator();
        while (it.hasNext()) {
            h hVar = (h) it.next();
            if (g2 == hVar.f2082b) {
                hVar.f2081a.f2336f.requestFocus();
                return true;
            }
        }
        if (!g2.hasVisibleItems()) {
            return false;
        }
        b(g2);
        z zVar = this.F;
        if (zVar != null) {
            zVar.c(g2);
        }
        return true;
    }

    public final void setCallback(z zVar) {
        this.F = zVar;
    }

    public final void show() {
        if (!a()) {
            ArrayList arrayList = this.f2097p;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                l((o) it.next());
            }
            arrayList.clear();
            View view = this.f2104w;
            this.f2105x = view;
            if (view != null) {
                boolean z2 = this.f2089G == null;
                ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                this.f2089G = viewTreeObserver;
                if (z2) {
                    viewTreeObserver.addOnGlobalLayoutListener(this.f2099r);
                }
                this.f2105x.addOnAttachStateChangeListener(this.f2100s);
            }
        }
    }

    public final void updateMenuView(boolean z2) {
        Iterator it = this.f2098q.iterator();
        while (it.hasNext()) {
            ListAdapter adapter = ((h) it.next()).f2081a.f2336f.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((l) adapter).notifyDataSetChanged();
        }
    }
}
