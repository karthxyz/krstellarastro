package androidx.customview.widget;

import K.l;
import K.o;
import T1.g;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.core.view.C0143b;
import androidx.core.view.C0144b0;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.drive.ExecutionOptions;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;

public abstract class b extends C0143b {
    private static final String DEFAULT_CLASS_NAME = "android.view.View";
    public static final int HOST_ID = -1;
    public static final int INVALID_ID = Integer.MIN_VALUE;
    private static final Rect INVALID_PARENT_BOUNDS = new Rect(Api.BaseClientBuilder.API_PRIORITY_OTHER, Api.BaseClientBuilder.API_PRIORITY_OTHER, Integer.MIN_VALUE, Integer.MIN_VALUE);
    private static final c NODE_ADAPTER = new g(7);
    private static final d SPARSE_VALUES_ADAPTER = new g(8);
    int mAccessibilityFocusedVirtualViewId = Integer.MIN_VALUE;
    private final View mHost;
    private int mHoveredVirtualViewId = Integer.MIN_VALUE;
    int mKeyboardFocusedVirtualViewId = Integer.MIN_VALUE;
    private final AccessibilityManager mManager;
    private a mNodeProvider;
    private final int[] mTempGlobalRect = new int[2];
    private final Rect mTempParentRect = new Rect();
    private final Rect mTempScreenRect = new Rect();
    private final Rect mTempVisibleRect = new Rect();

    public b(View view) {
        if (view != null) {
            this.mHost = view;
            this.mManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
            view.setFocusable(true);
            WeakHashMap weakHashMap = C0144b0.f2916a;
            if (view.getImportantForAccessibility() == 0) {
                view.setImportantForAccessibility(1);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("View may not be null");
    }

    public final AccessibilityEvent a(int i2, int i3) {
        if (i2 != -1) {
            AccessibilityEvent obtain = AccessibilityEvent.obtain(i3);
            l obtainAccessibilityNodeInfo = obtainAccessibilityNodeInfo(i2);
            obtain.getText().add(obtainAccessibilityNodeInfo.g());
            AccessibilityNodeInfo accessibilityNodeInfo = obtainAccessibilityNodeInfo.f1686a;
            obtain.setContentDescription(accessibilityNodeInfo.getContentDescription());
            obtain.setScrollable(accessibilityNodeInfo.isScrollable());
            obtain.setPassword(accessibilityNodeInfo.isPassword());
            obtain.setEnabled(accessibilityNodeInfo.isEnabled());
            obtain.setChecked(accessibilityNodeInfo.isChecked());
            onPopulateEventForVirtualView(i2, obtain);
            if (!obtain.getText().isEmpty() || obtain.getContentDescription() != null) {
                obtain.setClassName(accessibilityNodeInfo.getClassName());
                obtain.setSource(this.mHost, i2);
                obtain.setPackageName(this.mHost.getContext().getPackageName());
                return obtain;
            }
            throw new RuntimeException("Callbacks must add text or a content description in populateEventForVirtualViewId()");
        }
        AccessibilityEvent obtain2 = AccessibilityEvent.obtain(i3);
        this.mHost.onInitializeAccessibilityEvent(obtain2);
        return obtain2;
    }

    public final l b(int i2) {
        boolean z2;
        AccessibilityNodeInfo obtain = AccessibilityNodeInfo.obtain();
        l lVar = new l(obtain);
        obtain.setEnabled(true);
        obtain.setFocusable(true);
        lVar.i(DEFAULT_CLASS_NAME);
        Rect rect = INVALID_PARENT_BOUNDS;
        obtain.setBoundsInParent(rect);
        obtain.setBoundsInScreen(rect);
        View view = this.mHost;
        lVar.f1687b = -1;
        obtain.setParent(view);
        onPopulateNodeForVirtualView(i2, lVar);
        if (lVar.g() == null && obtain.getContentDescription() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateNodeForVirtualViewId()");
        }
        lVar.f(this.mTempParentRect);
        if (!this.mTempParentRect.equals(rect)) {
            int actions = obtain.getActions();
            if ((actions & 64) != 0) {
                throw new RuntimeException("Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
            } else if ((actions & UserVerificationMethods.USER_VERIFY_PATTERN) == 0) {
                obtain.setPackageName(this.mHost.getContext().getPackageName());
                View view2 = this.mHost;
                lVar.f1688c = i2;
                obtain.setSource(view2, i2);
                if (this.mAccessibilityFocusedVirtualViewId == i2) {
                    obtain.setAccessibilityFocused(true);
                    lVar.a(UserVerificationMethods.USER_VERIFY_PATTERN);
                } else {
                    obtain.setAccessibilityFocused(false);
                    lVar.a(64);
                }
                if (this.mKeyboardFocusedVirtualViewId == i2) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    lVar.a(2);
                } else if (obtain.isFocusable()) {
                    lVar.a(1);
                }
                obtain.setFocused(z2);
                this.mHost.getLocationOnScreen(this.mTempGlobalRect);
                obtain.getBoundsInScreen(this.mTempScreenRect);
                if (this.mTempScreenRect.equals(rect)) {
                    lVar.f(this.mTempScreenRect);
                    if (lVar.f1687b != -1) {
                        l lVar2 = new l(AccessibilityNodeInfo.obtain());
                        for (int i3 = lVar.f1687b; i3 != -1; i3 = lVar2.f1687b) {
                            View view3 = this.mHost;
                            lVar2.f1687b = -1;
                            AccessibilityNodeInfo accessibilityNodeInfo = lVar2.f1686a;
                            accessibilityNodeInfo.setParent(view3, -1);
                            accessibilityNodeInfo.setBoundsInParent(INVALID_PARENT_BOUNDS);
                            onPopulateNodeForVirtualView(i3, lVar2);
                            lVar2.f(this.mTempParentRect);
                            Rect rect2 = this.mTempScreenRect;
                            Rect rect3 = this.mTempParentRect;
                            rect2.offset(rect3.left, rect3.top);
                        }
                    }
                    this.mTempScreenRect.offset(this.mTempGlobalRect[0] - this.mHost.getScrollX(), this.mTempGlobalRect[1] - this.mHost.getScrollY());
                }
                if (this.mHost.getLocalVisibleRect(this.mTempVisibleRect)) {
                    this.mTempVisibleRect.offset(this.mTempGlobalRect[0] - this.mHost.getScrollX(), this.mTempGlobalRect[1] - this.mHost.getScrollY());
                    if (this.mTempScreenRect.intersect(this.mTempVisibleRect)) {
                        lVar.f1686a.setBoundsInScreen(this.mTempScreenRect);
                        Rect rect4 = this.mTempScreenRect;
                        if (rect4 != null && !rect4.isEmpty() && this.mHost.getWindowVisibility() == 0) {
                            View view4 = this.mHost;
                            while (true) {
                                ViewParent parent = view4.getParent();
                                if (parent instanceof View) {
                                    view4 = (View) parent;
                                    if (view4.getAlpha() > 0.0f) {
                                        if (view4.getVisibility() != 0) {
                                            break;
                                        }
                                    } else {
                                        break;
                                    }
                                } else if (parent != null) {
                                    obtain.setVisibleToUser(true);
                                }
                            }
                        }
                    }
                }
                return lVar;
            } else {
                throw new RuntimeException("Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
            }
        } else {
            throw new RuntimeException("Callbacks must set parent bounds in populateNodeForVirtualViewId()");
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v7, resolved type: K.l} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v8, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v9, resolved type: K.l} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v10, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v26, resolved type: K.l} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v27, resolved type: K.l} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x00ee  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean c(int r20, android.graphics.Rect r21) {
        /*
            r19 = this;
            r0 = r19
            r1 = r20
            r2 = r21
            r3 = 1
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r0.getVisibleVirtualViews(r4)
            p.l r5 = new p.l
            r5.<init>()
            r6 = 0
            r7 = r6
        L_0x0016:
            int r8 = r4.size()
            if (r7 >= r8) goto L_0x0039
            java.lang.Object r8 = r4.get(r7)
            java.lang.Integer r8 = (java.lang.Integer) r8
            int r8 = r8.intValue()
            K.l r8 = r0.b(r8)
            java.lang.Object r9 = r4.get(r7)
            java.lang.Integer r9 = (java.lang.Integer) r9
            int r9 = r9.intValue()
            r5.s(r9, r8)
            int r7 = r7 + r3
            goto L_0x0016
        L_0x0039:
            int r4 = r0.mKeyboardFocusedVirtualViewId
            r8 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r4 != r8) goto L_0x0041
            r4 = 0
            goto L_0x0047
        L_0x0041:
            java.lang.Object r4 = r5.r(r4)
            K.l r4 = (K.l) r4
        L_0x0047:
            r9 = 2
            r10 = -1
            if (r1 == r3) goto L_0x0148
            if (r1 == r9) goto L_0x0148
            r9 = 130(0x82, float:1.82E-43)
            r11 = 66
            r12 = 33
            r13 = 17
            if (r1 == r13) goto L_0x0066
            if (r1 == r12) goto L_0x0066
            if (r1 == r11) goto L_0x0066
            if (r1 != r9) goto L_0x005e
            goto L_0x0066
        L_0x005e:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}."
            r1.<init>(r2)
            throw r1
        L_0x0066:
            android.graphics.Rect r14 = new android.graphics.Rect
            r14.<init>()
            int r15 = r0.mKeyboardFocusedVirtualViewId
            java.lang.String r7 = "direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}."
            if (r15 == r8) goto L_0x0079
            K.l r2 = r0.obtainAccessibilityNodeInfo(r15)
            r2.f(r14)
            goto L_0x00a6
        L_0x0079:
            if (r2 == 0) goto L_0x007f
            r14.set(r2)
            goto L_0x00a6
        L_0x007f:
            android.view.View r2 = r0.mHost
            int r15 = r2.getWidth()
            int r2 = r2.getHeight()
            if (r1 == r13) goto L_0x00a3
            if (r1 == r12) goto L_0x009f
            if (r1 == r11) goto L_0x009b
            if (r1 != r9) goto L_0x0095
            r14.set(r6, r10, r15, r10)
            goto L_0x00a6
        L_0x0095:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            r1.<init>(r7)
            throw r1
        L_0x009b:
            r14.set(r10, r6, r10, r2)
            goto L_0x00a6
        L_0x009f:
            r14.set(r6, r2, r15, r2)
            goto L_0x00a6
        L_0x00a3:
            r14.set(r15, r6, r15, r2)
        L_0x00a6:
            androidx.customview.widget.d r2 = SPARSE_VALUES_ADAPTER
            androidx.customview.widget.c r15 = NODE_ADAPTER
            android.graphics.Rect r8 = new android.graphics.Rect
            r8.<init>(r14)
            if (r1 == r13) goto L_0x00d7
            if (r1 == r12) goto L_0x00d1
            if (r1 == r11) goto L_0x00c7
            if (r1 != r9) goto L_0x00c1
            int r7 = r14.height()
            int r7 = r7 + r3
            int r7 = -r7
        L_0x00bd:
            r8.offset(r6, r7)
            goto L_0x00dd
        L_0x00c1:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            r1.<init>(r7)
            throw r1
        L_0x00c7:
            int r7 = r14.width()
            int r7 = r7 + r3
            int r7 = -r7
        L_0x00cd:
            r8.offset(r7, r6)
            goto L_0x00dd
        L_0x00d1:
            int r7 = r14.height()
            int r7 = r7 + r3
            goto L_0x00bd
        L_0x00d7:
            int r7 = r14.width()
            int r7 = r7 + r3
            goto L_0x00cd
        L_0x00dd:
            T1.g r2 = (T1.g) r2
            r2.getClass()
            int r2 = r5.f5285f
            android.graphics.Rect r7 = new android.graphics.Rect
            r7.<init>()
            r9 = r6
            r16 = 0
        L_0x00ec:
            if (r9 >= r2) goto L_0x0144
            java.lang.Object[] r11 = r5.f5284d
            r11 = r11[r9]
            K.l r11 = (K.l) r11
            if (r11 != r4) goto L_0x00f7
            goto L_0x0142
        L_0x00f7:
            r12 = r15
            T1.g r12 = (T1.g) r12
            r12.getClass()
            r11.f(r7)
            boolean r12 = C0.f.s(r1, r14, r7)
            if (r12 != 0) goto L_0x0107
            goto L_0x0142
        L_0x0107:
            boolean r12 = C0.f.s(r1, r14, r8)
            if (r12 != 0) goto L_0x010e
            goto L_0x013d
        L_0x010e:
            boolean r12 = C0.f.c(r1, r14, r7, r8)
            if (r12 == 0) goto L_0x0115
            goto L_0x013d
        L_0x0115:
            boolean r12 = C0.f.c(r1, r14, r8, r7)
            if (r12 == 0) goto L_0x011c
            goto L_0x0142
        L_0x011c:
            int r12 = C0.f.v(r1, r14, r7)
            int r13 = C0.f.w(r1, r14, r7)
            int r17 = r12 * 13
            int r17 = r17 * r12
            int r13 = r13 * r13
            int r13 = r13 + r17
            int r12 = C0.f.v(r1, r14, r8)
            int r17 = C0.f.w(r1, r14, r8)
            int r18 = r12 * 13
            int r18 = r18 * r12
            int r17 = r17 * r17
            int r12 = r17 + r18
            if (r13 >= r12) goto L_0x0142
        L_0x013d:
            r8.set(r7)
            r16 = r11
        L_0x0142:
            int r9 = r9 + r3
            goto L_0x00ec
        L_0x0144:
            r1 = r16
            goto L_0x01b4
        L_0x0148:
            android.view.View r2 = r0.mHost
            java.util.WeakHashMap r7 = androidx.core.view.C0144b0.f2916a
            int r2 = r2.getLayoutDirection()
            if (r2 != r3) goto L_0x0154
            r2 = r3
            goto L_0x0155
        L_0x0154:
            r2 = r6
        L_0x0155:
            androidx.customview.widget.d r7 = SPARSE_VALUES_ADAPTER
            androidx.customview.widget.c r8 = NODE_ADAPTER
            T1.g r7 = (T1.g) r7
            r7.getClass()
            int r7 = r5.f5285f
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>(r7)
            r12 = r6
        L_0x0166:
            if (r12 >= r7) goto L_0x0173
            java.lang.Object[] r13 = r5.f5284d
            r13 = r13[r12]
            K.l r13 = (K.l) r13
            r11.add(r13)
            int r12 = r12 + r3
            goto L_0x0166
        L_0x0173:
            androidx.customview.widget.e r7 = new androidx.customview.widget.e
            r7.<init>(r2, r8)
            java.util.Collections.sort(r11, r7)
            if (r1 == r3) goto L_0x019d
            if (r1 != r9) goto L_0x0195
            int r1 = r11.size()
            if (r4 != 0) goto L_0x0187
            r2 = r10
            goto L_0x018b
        L_0x0187:
            int r2 = r11.lastIndexOf(r4)
        L_0x018b:
            int r2 = r2 + r3
            if (r2 >= r1) goto L_0x0193
            java.lang.Object r7 = r11.get(r2)
            goto L_0x01af
        L_0x0193:
            r7 = 0
            goto L_0x01af
        L_0x0195:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD}."
            r1.<init>(r2)
            throw r1
        L_0x019d:
            int r1 = r11.size()
            if (r4 != 0) goto L_0x01a4
            goto L_0x01a8
        L_0x01a4:
            int r1 = r11.indexOf(r4)
        L_0x01a8:
            int r1 = r1 - r3
            if (r1 < 0) goto L_0x0193
            java.lang.Object r7 = r11.get(r1)
        L_0x01af:
            r16 = r7
            K.l r16 = (K.l) r16
            goto L_0x0144
        L_0x01b4:
            if (r1 != 0) goto L_0x01b9
            r8 = -2147483648(0xffffffff80000000, float:-0.0)
            goto L_0x01cb
        L_0x01b9:
            int r2 = r5.f5285f
        L_0x01bb:
            if (r6 >= r2) goto L_0x01c7
            java.lang.Object[] r4 = r5.f5284d
            r4 = r4[r6]
            if (r4 != r1) goto L_0x01c5
            r10 = r6
            goto L_0x01c7
        L_0x01c5:
            int r6 = r6 + r3
            goto L_0x01bb
        L_0x01c7:
            int[] r1 = r5.f5283c
            r8 = r1[r10]
        L_0x01cb:
            boolean r1 = r0.requestKeyboardFocusForVirtualView(r8)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.customview.widget.b.c(int, android.graphics.Rect):boolean");
    }

    public final boolean clearKeyboardFocusForVirtualView(int i2) {
        if (this.mKeyboardFocusedVirtualViewId != i2) {
            return false;
        }
        this.mKeyboardFocusedVirtualViewId = Integer.MIN_VALUE;
        onVirtualViewKeyboardFocusChanged(i2, false);
        sendEventForVirtualView(i2, 8);
        return true;
    }

    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        int i2;
        if (!this.mManager.isEnabled() || !this.mManager.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 7 || action == 9) {
            int virtualViewAt = getVirtualViewAt(motionEvent.getX(), motionEvent.getY());
            int i3 = this.mHoveredVirtualViewId;
            if (i3 != virtualViewAt) {
                this.mHoveredVirtualViewId = virtualViewAt;
                sendEventForVirtualView(virtualViewAt, UserVerificationMethods.USER_VERIFY_PATTERN);
                sendEventForVirtualView(i3, 256);
            }
            if (virtualViewAt != Integer.MIN_VALUE) {
                return true;
            }
            return false;
        } else if (action != 10 || (i2 = this.mHoveredVirtualViewId) == Integer.MIN_VALUE) {
            return false;
        } else {
            if (i2 != Integer.MIN_VALUE) {
                this.mHoveredVirtualViewId = Integer.MIN_VALUE;
                sendEventForVirtualView(Integer.MIN_VALUE, UserVerificationMethods.USER_VERIFY_PATTERN);
                sendEventForVirtualView(i2, 256);
            }
            return true;
        }
    }

    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int i2 = 0;
        if (keyEvent.getAction() == 1) {
            return false;
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyCode != 61) {
            int i3 = 66;
            if (keyCode != 66) {
                switch (keyCode) {
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                        if (!keyEvent.hasNoModifiers()) {
                            return false;
                        }
                        if (keyCode == 19) {
                            i3 = 33;
                        } else if (keyCode == 21) {
                            i3 = 17;
                        } else if (keyCode != 22) {
                            i3 = 130;
                        }
                        int repeatCount = keyEvent.getRepeatCount() + 1;
                        boolean z2 = false;
                        while (i2 < repeatCount && c(i3, (Rect) null)) {
                            i2++;
                            z2 = true;
                        }
                        return z2;
                    case 23:
                        break;
                    default:
                        return false;
                }
            }
            if (!keyEvent.hasNoModifiers() || keyEvent.getRepeatCount() != 0) {
                return false;
            }
            int i4 = this.mKeyboardFocusedVirtualViewId;
            if (i4 != Integer.MIN_VALUE) {
                boolean onPerformActionForVirtualView = onPerformActionForVirtualView(i4, 16, (Bundle) null);
            }
            return true;
        } else if (keyEvent.hasNoModifiers()) {
            return c(2, (Rect) null);
        } else {
            if (keyEvent.hasModifiers(1)) {
                return c(1, (Rect) null);
            }
            return false;
        }
    }

    public final int getAccessibilityFocusedVirtualViewId() {
        return this.mAccessibilityFocusedVirtualViewId;
    }

    public o getAccessibilityNodeProvider(View view) {
        if (this.mNodeProvider == null) {
            this.mNodeProvider = new a(this);
        }
        return this.mNodeProvider;
    }

    @Deprecated
    public int getFocusedVirtualView() {
        return getAccessibilityFocusedVirtualViewId();
    }

    public final int getKeyboardFocusedVirtualViewId() {
        return this.mKeyboardFocusedVirtualViewId;
    }

    public abstract int getVirtualViewAt(float f2, float f3);

    public abstract void getVisibleVirtualViews(List list);

    public final void invalidateRoot() {
        invalidateVirtualView(-1, 1);
    }

    public final void invalidateVirtualView(int i2) {
        invalidateVirtualView(i2, 0);
    }

    public l obtainAccessibilityNodeInfo(int i2) {
        if (i2 != -1) {
            return b(i2);
        }
        AccessibilityNodeInfo obtain = AccessibilityNodeInfo.obtain(this.mHost);
        l lVar = new l(obtain);
        View view = this.mHost;
        WeakHashMap weakHashMap = C0144b0.f2916a;
        view.onInitializeAccessibilityNodeInfo(obtain);
        ArrayList arrayList = new ArrayList();
        getVisibleVirtualViews(arrayList);
        if (obtain.getChildCount() <= 0 || arrayList.size() <= 0) {
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                lVar.f1686a.addChild(this.mHost, ((Integer) arrayList.get(i3)).intValue());
            }
            return lVar;
        }
        throw new RuntimeException("Views cannot have both real and virtual children");
    }

    public final void onFocusChanged(boolean z2, int i2, Rect rect) {
        int i3 = this.mKeyboardFocusedVirtualViewId;
        if (i3 != Integer.MIN_VALUE) {
            clearKeyboardFocusForVirtualView(i3);
        }
        if (z2) {
            c(i2, rect);
        }
    }

    public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(view, accessibilityEvent);
        onPopulateEventForHost(accessibilityEvent);
    }

    public void onInitializeAccessibilityNodeInfo(View view, l lVar) {
        super.onInitializeAccessibilityNodeInfo(view, lVar);
        onPopulateNodeForHost(lVar);
    }

    public abstract boolean onPerformActionForVirtualView(int i2, int i3, Bundle bundle);

    public void onPopulateEventForHost(AccessibilityEvent accessibilityEvent) {
    }

    public void onPopulateEventForVirtualView(int i2, AccessibilityEvent accessibilityEvent) {
    }

    public abstract void onPopulateNodeForVirtualView(int i2, l lVar);

    public void onVirtualViewKeyboardFocusChanged(int i2, boolean z2) {
    }

    public boolean performAction(int i2, int i3, Bundle bundle) {
        int i4;
        if (i2 != -1) {
            boolean z2 = true;
            if (i3 == 1) {
                return requestKeyboardFocusForVirtualView(i2);
            }
            if (i3 == 2) {
                return clearKeyboardFocusForVirtualView(i2);
            }
            if (i3 != 64) {
                if (i3 != 128) {
                    return onPerformActionForVirtualView(i2, i3, bundle);
                }
                if (this.mAccessibilityFocusedVirtualViewId == i2) {
                    this.mAccessibilityFocusedVirtualViewId = Integer.MIN_VALUE;
                    this.mHost.invalidate();
                    sendEventForVirtualView(i2, ExecutionOptions.MAX_TRACKING_TAG_STRING_LENGTH);
                    return z2;
                }
            } else if (this.mManager.isEnabled() && this.mManager.isTouchExplorationEnabled() && (i4 = this.mAccessibilityFocusedVirtualViewId) != i2) {
                if (i4 != Integer.MIN_VALUE) {
                    this.mAccessibilityFocusedVirtualViewId = Integer.MIN_VALUE;
                    this.mHost.invalidate();
                    sendEventForVirtualView(i4, ExecutionOptions.MAX_TRACKING_TAG_STRING_LENGTH);
                }
                this.mAccessibilityFocusedVirtualViewId = i2;
                this.mHost.invalidate();
                sendEventForVirtualView(i2, 32768);
                return z2;
            }
            z2 = false;
            return z2;
        }
        View view = this.mHost;
        WeakHashMap weakHashMap = C0144b0.f2916a;
        return view.performAccessibilityAction(i3, bundle);
    }

    public final boolean requestKeyboardFocusForVirtualView(int i2) {
        int i3;
        if ((!this.mHost.isFocused() && !this.mHost.requestFocus()) || (i3 = this.mKeyboardFocusedVirtualViewId) == i2) {
            return false;
        }
        if (i3 != Integer.MIN_VALUE) {
            clearKeyboardFocusForVirtualView(i3);
        }
        if (i2 == Integer.MIN_VALUE) {
            return false;
        }
        this.mKeyboardFocusedVirtualViewId = i2;
        onVirtualViewKeyboardFocusChanged(i2, true);
        sendEventForVirtualView(i2, 8);
        return true;
    }

    public final boolean sendEventForVirtualView(int i2, int i3) {
        ViewParent parent;
        if (i2 == Integer.MIN_VALUE || !this.mManager.isEnabled() || (parent = this.mHost.getParent()) == null) {
            return false;
        }
        return parent.requestSendAccessibilityEvent(this.mHost, a(i2, i3));
    }

    public final void invalidateVirtualView(int i2, int i3) {
        ViewParent parent;
        if (i2 != Integer.MIN_VALUE && this.mManager.isEnabled() && (parent = this.mHost.getParent()) != null) {
            AccessibilityEvent a3 = a(i2, 2048);
            a3.setContentChangeTypes(i3);
            parent.requestSendAccessibilityEvent(this.mHost, a3);
        }
    }

    public void onPopulateNodeForHost(l lVar) {
    }
}
