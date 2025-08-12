package f;

import android.view.ActionMode;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.SearchEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import androidx.appcompat.view.menu.o;
import com.google.common.math.a;
import java.util.ArrayList;
import java.util.List;
import k.C0364k;
import k.C0365l;
import k.C0366m;

public final class z implements Window.Callback {

    /* renamed from: c  reason: collision with root package name */
    public final Window.Callback f4893c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f4894d;

    /* renamed from: f  reason: collision with root package name */
    public boolean f4895f;
    public boolean g;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ D f4896i;

    public z(D d2, Window.Callback callback) {
        this.f4896i = d2;
        if (callback != null) {
            this.f4893c = callback;
            return;
        }
        throw new IllegalArgumentException("Window callback may not be null");
    }

    /* JADX INFO: finally extract failed */
    public final void a(Window.Callback callback) {
        try {
            this.f4894d = true;
            callback.onContentChanged();
            this.f4894d = false;
        } catch (Throwable th) {
            this.f4894d = false;
            throw th;
        }
    }

    public final boolean b(int i2, Menu menu) {
        return this.f4893c.onMenuOpened(i2, menu);
    }

    public final void c(int i2, Menu menu) {
        this.f4893c.onPanelClosed(i2, menu);
    }

    public final void d(List list, Menu menu, int i2) {
        C0365l.a(this.f4893c, list, menu, i2);
    }

    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        return this.f4893c.dispatchGenericMotionEvent(motionEvent);
    }

    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean z2 = this.f4895f;
        Window.Callback callback = this.f4893c;
        if (z2) {
            return callback.dispatchKeyEvent(keyEvent);
        }
        if (this.f4896i.w(keyEvent) || callback.dispatchKeyEvent(keyEvent)) {
            return true;
        }
        return false;
    }

    public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        P p2;
        o oVar;
        boolean z2;
        if (this.f4893c.dispatchKeyShortcutEvent(keyEvent)) {
            return true;
        }
        int keyCode = keyEvent.getKeyCode();
        D d2 = this.f4896i;
        d2.D();
        Q q2 = d2.f4738w;
        if (!(q2 == null || (p2 = q2.f4769i) == null || (oVar = p2.g) == null)) {
            if (KeyCharacterMap.load(keyEvent.getDeviceId()).getKeyboardType() != 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            oVar.setQwertyMode(z2);
            if (oVar.performShortcut(keyCode, keyEvent, 0)) {
                return true;
            }
        }
        C c3 = d2.f4712U;
        if (c3 == null || !d2.I(c3, keyEvent.getKeyCode(), keyEvent)) {
            if (d2.f4712U == null) {
                C C2 = d2.C(0);
                d2.J(C2, keyEvent);
                boolean I2 = d2.I(C2, keyEvent.getKeyCode(), keyEvent);
                C2.f4686k = false;
                if (I2) {
                    return true;
                }
            }
            return false;
        }
        C c4 = d2.f4712U;
        if (c4 == null) {
            return true;
        }
        c4.f4687l = true;
        return true;
    }

    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return this.f4893c.dispatchPopulateAccessibilityEvent(accessibilityEvent);
    }

    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return this.f4893c.dispatchTouchEvent(motionEvent);
    }

    public final boolean dispatchTrackballEvent(MotionEvent motionEvent) {
        return this.f4893c.dispatchTrackballEvent(motionEvent);
    }

    public final void onActionModeFinished(ActionMode actionMode) {
        this.f4893c.onActionModeFinished(actionMode);
    }

    public final void onActionModeStarted(ActionMode actionMode) {
        this.f4893c.onActionModeStarted(actionMode);
    }

    public final void onAttachedToWindow() {
        this.f4893c.onAttachedToWindow();
    }

    public final void onContentChanged() {
        if (this.f4894d) {
            this.f4893c.onContentChanged();
        }
    }

    public final boolean onCreatePanelMenu(int i2, Menu menu) {
        if (i2 != 0 || (menu instanceof o)) {
            return this.f4893c.onCreatePanelMenu(i2, menu);
        }
        return false;
    }

    public final View onCreatePanelView(int i2) {
        return this.f4893c.onCreatePanelView(i2);
    }

    public final void onDetachedFromWindow() {
        this.f4893c.onDetachedFromWindow();
    }

    public final boolean onMenuItemSelected(int i2, MenuItem menuItem) {
        return this.f4893c.onMenuItemSelected(i2, menuItem);
    }

    public final boolean onMenuOpened(int i2, Menu menu) {
        b(i2, menu);
        D d2 = this.f4896i;
        if (i2 == 108) {
            d2.D();
            Q q2 = d2.f4738w;
            if (!(q2 == null || true == q2.f4772l)) {
                q2.f4772l = true;
                ArrayList arrayList = q2.f4773m;
                if (arrayList.size() > 0) {
                    a.n(arrayList.get(0));
                    throw null;
                }
            }
        } else {
            d2.getClass();
        }
        return true;
    }

    public final void onPanelClosed(int i2, Menu menu) {
        if (this.g) {
            this.f4893c.onPanelClosed(i2, menu);
            return;
        }
        c(i2, menu);
        D d2 = this.f4896i;
        if (i2 == 108) {
            d2.D();
            Q q2 = d2.f4738w;
            if (q2 != null && q2.f4772l) {
                q2.f4772l = false;
                ArrayList arrayList = q2.f4773m;
                if (arrayList.size() > 0) {
                    a.n(arrayList.get(0));
                    throw null;
                }
            }
        } else if (i2 == 0) {
            C C2 = d2.C(i2);
            if (C2.f4688m) {
                d2.u(C2, false);
            }
        } else {
            d2.getClass();
        }
    }

    public final void onPointerCaptureChanged(boolean z2) {
        C0366m.a(this.f4893c, z2);
    }

    public final boolean onPreparePanel(int i2, View view, Menu menu) {
        o oVar;
        if (menu instanceof o) {
            oVar = (o) menu;
        } else {
            oVar = null;
        }
        if (i2 == 0 && oVar == null) {
            return false;
        }
        if (oVar != null) {
            oVar.setOverrideVisibleItems(true);
        }
        boolean onPreparePanel = this.f4893c.onPreparePanel(i2, view, menu);
        if (oVar != null) {
            oVar.setOverrideVisibleItems(false);
        }
        return onPreparePanel;
    }

    public final void onProvideKeyboardShortcuts(List list, Menu menu, int i2) {
        o oVar = this.f4896i.C(0).f4683h;
        if (oVar != null) {
            d(list, oVar, i2);
        } else {
            d(list, menu, i2);
        }
    }

    public final boolean onSearchRequested() {
        return this.f4893c.onSearchRequested();
    }

    public final void onWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
        this.f4893c.onWindowAttributesChanged(layoutParams);
    }

    public final void onWindowFocusChanged(boolean z2) {
        this.f4893c.onWindowFocusChanged(z2);
    }

    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
        return null;
    }

    public final boolean onSearchRequested(SearchEvent searchEvent) {
        return C0364k.a(this.f4893c, searchEvent);
    }

    /* JADX WARNING: type inference failed for: r11v1, types: [C0.i, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r2v10, types: [k.e, androidx.appcompat.view.menu.m, java.lang.Object, k.b] */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00a9  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x00ad  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.view.ActionMode onWindowStartingActionMode(android.view.ActionMode.Callback r10, int r11) {
        /*
            r9 = this;
            r0 = 1
            f.D r1 = r9.f4896i
            r1.getClass()
            if (r11 == 0) goto L_0x000f
            android.view.Window$Callback r0 = r9.f4893c
            android.view.ActionMode r10 = k.C0364k.b(r0, r10, r11)
            return r10
        L_0x000f:
            C0.i r11 = new C0.i
            android.content.Context r2 = r1.f4734s
            r11.<init>()
            r11.f138d = r2
            r11.f137c = r10
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            r11.f139f = r10
            p.k r10 = new p.k
            r10.<init>()
            r11.g = r10
            k.b r10 = r1.f4696C
            if (r10 == 0) goto L_0x002f
            r10.a()
        L_0x002f:
            C0.e r10 = new C0.e
            r10.<init>((f.D) r1, (C0.i) r11)
            r1.D()
            f.Q r2 = r1.f4738w
            r3 = 0
            r4 = 0
            f.o r5 = r1.f4737v
            if (r2 == 0) goto L_0x0089
            f.P r6 = r2.f4769i
            if (r6 == 0) goto L_0x0046
            r6.a()
        L_0x0046:
            androidx.appcompat.widget.ActionBarOverlayLayout r6 = r2.f4764c
            r6.setHideOnContentScrollEnabled(r3)
            androidx.appcompat.widget.ActionBarContextView r6 = r2.f4767f
            r6.e()
            f.P r6 = new f.P
            androidx.appcompat.widget.ActionBarContextView r7 = r2.f4767f
            android.content.Context r7 = r7.getContext()
            r6.<init>(r2, r7, r10)
            androidx.appcompat.view.menu.o r7 = r6.g
            r7.stopDispatchingItemsChanged()
            k.a r8 = r6.f4757i     // Catch:{ all -> 0x0084 }
            boolean r8 = r8.e(r6, r7)     // Catch:{ all -> 0x0084 }
            r7.startDispatchingItemsChanged()
            if (r8 == 0) goto L_0x0079
            r2.f4769i = r6
            r6.g()
            androidx.appcompat.widget.ActionBarContextView r7 = r2.f4767f
            r7.c(r6)
            r2.a(r0)
            goto L_0x007a
        L_0x0079:
            r6 = r4
        L_0x007a:
            r1.f4696C = r6
            if (r6 == 0) goto L_0x0089
            if (r5 == 0) goto L_0x0089
            r5.onSupportActionModeStarted(r6)
            goto L_0x0089
        L_0x0084:
            r10 = move-exception
            r7.startDispatchingItemsChanged()
            throw r10
        L_0x0089:
            k.b r2 = r1.f4696C
            if (r2 != 0) goto L_0x021c
            androidx.core.view.l0 r2 = r1.f4699G
            if (r2 == 0) goto L_0x0094
            r2.b()
        L_0x0094:
            k.b r2 = r1.f4696C
            if (r2 == 0) goto L_0x009b
            r2.a()
        L_0x009b:
            if (r5 == 0) goto L_0x00a6
            boolean r2 = r1.f4716Y
            if (r2 != 0) goto L_0x00a6
            k.b r2 = r5.onWindowStartingSupportActionMode(r10)     // Catch:{ AbstractMethodError -> 0x00a6 }
            goto L_0x00a7
        L_0x00a6:
            r2 = r4
        L_0x00a7:
            if (r2 == 0) goto L_0x00ad
            r1.f4696C = r2
            goto L_0x020c
        L_0x00ad:
            androidx.appcompat.widget.ActionBarContextView r2 = r1.f4697D
            if (r2 != 0) goto L_0x0161
            boolean r2 = r1.f4709Q
            android.content.Context r6 = r1.f4734s
            if (r2 == 0) goto L_0x0134
            android.util.TypedValue r2 = new android.util.TypedValue
            r2.<init>()
            android.content.res.Resources$Theme r7 = r6.getTheme()
            r8 = 2130968587(0x7f04000b, float:1.7545832E38)
            r7.resolveAttribute(r8, r2, r0)
            int r8 = r2.resourceId
            if (r8 == 0) goto L_0x00e7
            android.content.res.Resources r8 = r6.getResources()
            android.content.res.Resources$Theme r8 = r8.newTheme()
            r8.setTo(r7)
            int r7 = r2.resourceId
            r8.applyStyle(r7, r0)
            k.d r7 = new k.d
            r7.<init>(r6, r3)
            android.content.res.Resources$Theme r6 = r7.getTheme()
            r6.setTo(r8)
            r6 = r7
        L_0x00e7:
            androidx.appcompat.widget.ActionBarContextView r7 = new androidx.appcompat.widget.ActionBarContextView
            r7.<init>(r6, r4)
            r1.f4697D = r7
            android.widget.PopupWindow r7 = new android.widget.PopupWindow
            r8 = 2130968602(0x7f04001a, float:1.7545862E38)
            r7.<init>(r6, r4, r8)
            r1.f4698E = r7
            r8 = 2
            P.l.d(r7, r8)
            android.widget.PopupWindow r7 = r1.f4698E
            androidx.appcompat.widget.ActionBarContextView r8 = r1.f4697D
            r7.setContentView(r8)
            android.widget.PopupWindow r7 = r1.f4698E
            r8 = -1
            r7.setWidth(r8)
            android.content.res.Resources$Theme r7 = r6.getTheme()
            r8 = 2130968581(0x7f040005, float:1.754582E38)
            r7.resolveAttribute(r8, r2, r0)
            int r2 = r2.data
            android.content.res.Resources r6 = r6.getResources()
            android.util.DisplayMetrics r6 = r6.getDisplayMetrics()
            int r2 = android.util.TypedValue.complexToDimensionPixelSize(r2, r6)
            androidx.appcompat.widget.ActionBarContextView r6 = r1.f4697D
            r6.setContentHeight(r2)
            android.widget.PopupWindow r2 = r1.f4698E
            r6 = -2
            r2.setHeight(r6)
            f.t r2 = new f.t
            r2.<init>(r1, r0)
            r1.F = r2
            goto L_0x0161
        L_0x0134:
            android.view.ViewGroup r2 = r1.f4701I
            r7 = 2131296380(0x7f09007c, float:1.8210675E38)
            android.view.View r2 = r2.findViewById(r7)
            androidx.appcompat.widget.ViewStubCompat r2 = (androidx.appcompat.widget.ViewStubCompat) r2
            if (r2 == 0) goto L_0x0161
            r1.D()
            f.Q r7 = r1.f4738w
            if (r7 == 0) goto L_0x014d
            android.content.Context r7 = r7.b()
            goto L_0x014e
        L_0x014d:
            r7 = r4
        L_0x014e:
            if (r7 != 0) goto L_0x0151
            goto L_0x0152
        L_0x0151:
            r6 = r7
        L_0x0152:
            android.view.LayoutInflater r6 = android.view.LayoutInflater.from(r6)
            r2.setLayoutInflater(r6)
            android.view.View r2 = r2.a()
            androidx.appcompat.widget.ActionBarContextView r2 = (androidx.appcompat.widget.ActionBarContextView) r2
            r1.f4697D = r2
        L_0x0161:
            androidx.appcompat.widget.ActionBarContextView r2 = r1.f4697D
            if (r2 == 0) goto L_0x020c
            androidx.core.view.l0 r2 = r1.f4699G
            if (r2 == 0) goto L_0x016c
            r2.b()
        L_0x016c:
            androidx.appcompat.widget.ActionBarContextView r2 = r1.f4697D
            r2.e()
            k.e r2 = new k.e
            androidx.appcompat.widget.ActionBarContextView r6 = r1.f4697D
            android.content.Context r6 = r6.getContext()
            androidx.appcompat.widget.ActionBarContextView r7 = r1.f4697D
            r2.<init>()
            r2.f5126f = r6
            r2.g = r7
            r2.f5127i = r10
            androidx.appcompat.view.menu.o r6 = new androidx.appcompat.view.menu.o
            android.content.Context r7 = r7.getContext()
            r6.<init>(r7)
            androidx.appcompat.view.menu.o r6 = r6.setDefaultShowAsAction(r0)
            r2.f5130p = r6
            r6.setCallback(r2)
            java.lang.Object r10 = r10.f127d
            k.a r10 = (k.C0354a) r10
            boolean r10 = r10.e(r2, r6)
            if (r10 == 0) goto L_0x020a
            r2.g()
            androidx.appcompat.widget.ActionBarContextView r10 = r1.f4697D
            r10.c(r2)
            r1.f4696C = r2
            boolean r10 = r1.f4700H
            if (r10 == 0) goto L_0x01ba
            android.view.ViewGroup r10 = r1.f4701I
            if (r10 == 0) goto L_0x01ba
            boolean r10 = r10.isLaidOut()
            if (r10 == 0) goto L_0x01ba
            r10 = r0
            goto L_0x01bb
        L_0x01ba:
            r10 = r3
        L_0x01bb:
            r2 = 1065353216(0x3f800000, float:1.0)
            if (r10 == 0) goto L_0x01d9
            androidx.appcompat.widget.ActionBarContextView r10 = r1.f4697D
            r3 = 0
            r10.setAlpha(r3)
            androidx.appcompat.widget.ActionBarContextView r10 = r1.f4697D
            androidx.core.view.l0 r10 = androidx.core.view.C0144b0.a(r10)
            r10.a(r2)
            r1.f4699G = r10
            f.v r2 = new f.v
            r2.<init>(r1, r0)
            r10.d(r2)
            goto L_0x01fa
        L_0x01d9:
            androidx.appcompat.widget.ActionBarContextView r10 = r1.f4697D
            r10.setAlpha(r2)
            androidx.appcompat.widget.ActionBarContextView r10 = r1.f4697D
            r10.setVisibility(r3)
            androidx.appcompat.widget.ActionBarContextView r10 = r1.f4697D
            android.view.ViewParent r10 = r10.getParent()
            boolean r10 = r10 instanceof android.view.View
            if (r10 == 0) goto L_0x01fa
            androidx.appcompat.widget.ActionBarContextView r10 = r1.f4697D
            android.view.ViewParent r10 = r10.getParent()
            android.view.View r10 = (android.view.View) r10
            java.util.WeakHashMap r0 = androidx.core.view.C0144b0.f2916a
            androidx.core.view.M.c(r10)
        L_0x01fa:
            android.widget.PopupWindow r10 = r1.f4698E
            if (r10 == 0) goto L_0x020c
            android.view.Window r10 = r1.f4735t
            android.view.View r10 = r10.getDecorView()
            f.t r0 = r1.F
            r10.post(r0)
            goto L_0x020c
        L_0x020a:
            r1.f4696C = r4
        L_0x020c:
            k.b r10 = r1.f4696C
            if (r10 == 0) goto L_0x0215
            if (r5 == 0) goto L_0x0215
            r5.onSupportActionModeStarted(r10)
        L_0x0215:
            r1.L()
            k.b r10 = r1.f4696C
            r1.f4696C = r10
        L_0x021c:
            r1.L()
            k.b r10 = r1.f4696C
            if (r10 == 0) goto L_0x0227
            k.f r4 = r11.g(r10)
        L_0x0227:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: f.z.onWindowStartingActionMode(android.view.ActionMode$Callback, int):android.view.ActionMode");
    }
}
