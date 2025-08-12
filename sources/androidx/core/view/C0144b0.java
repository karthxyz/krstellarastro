package androidx.core.view;

import C.j;
import D0.h;
import K.f;
import K.x;
import P.r;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import com.guruvashishta.brahmaved.R;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* renamed from: androidx.core.view.b0  reason: case insensitive filesystem */
public abstract class C0144b0 {

    /* renamed from: a  reason: collision with root package name */
    public static WeakHashMap f2916a = null;

    /* renamed from: b  reason: collision with root package name */
    public static Field f2917b = null;

    /* renamed from: c  reason: collision with root package name */
    public static boolean f2918c = false;

    /* renamed from: d  reason: collision with root package name */
    public static final int[] f2919d = {R.id.accessibility_custom_action_0, R.id.accessibility_custom_action_1, R.id.accessibility_custom_action_2, R.id.accessibility_custom_action_3, R.id.accessibility_custom_action_4, R.id.accessibility_custom_action_5, R.id.accessibility_custom_action_6, R.id.accessibility_custom_action_7, R.id.accessibility_custom_action_8, R.id.accessibility_custom_action_9, R.id.accessibility_custom_action_10, R.id.accessibility_custom_action_11, R.id.accessibility_custom_action_12, R.id.accessibility_custom_action_13, R.id.accessibility_custom_action_14, R.id.accessibility_custom_action_15, R.id.accessibility_custom_action_16, R.id.accessibility_custom_action_17, R.id.accessibility_custom_action_18, R.id.accessibility_custom_action_19, R.id.accessibility_custom_action_20, R.id.accessibility_custom_action_21, R.id.accessibility_custom_action_22, R.id.accessibility_custom_action_23, R.id.accessibility_custom_action_24, R.id.accessibility_custom_action_25, R.id.accessibility_custom_action_26, R.id.accessibility_custom_action_27, R.id.accessibility_custom_action_28, R.id.accessibility_custom_action_29, R.id.accessibility_custom_action_30, R.id.accessibility_custom_action_31};

    /* renamed from: e  reason: collision with root package name */
    public static final J f2920e = new Object();

    /* renamed from: f  reason: collision with root package name */
    public static final L f2921f = new L();

    public static C0164l0 a(View view) {
        if (f2916a == null) {
            f2916a = new WeakHashMap();
        }
        C0164l0 l0Var = (C0164l0) f2916a.get(view);
        if (l0Var != null) {
            return l0Var;
        }
        C0164l0 l0Var2 = new C0164l0(view);
        f2916a.put(view, l0Var2);
        return l0Var2;
    }

    public static L0 b(View view, L0 l02) {
        WindowInsets g = l02.g();
        if (g != null) {
            WindowInsets a3 = M.a(view, g);
            if (!a3.equals(g)) {
                return L0.h(view, a3);
            }
        }
        return l02;
    }

    /* JADX WARNING: type inference failed for: r1v5, types: [androidx.core.view.a0, java.lang.Object] */
    public static boolean c(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        ArrayList arrayList = C0142a0.f2912d;
        C0142a0 a0Var = (C0142a0) view.getTag(R.id.tag_unhandled_key_event_manager);
        C0142a0 a0Var2 = a0Var;
        if (a0Var == null) {
            ? obj = new Object();
            obj.f2913a = null;
            obj.f2914b = null;
            obj.f2915c = null;
            view.setTag(R.id.tag_unhandled_key_event_manager, obj);
            a0Var2 = obj;
        }
        if (keyEvent.getAction() == 0) {
            WeakHashMap weakHashMap = a0Var2.f2913a;
            if (weakHashMap != null) {
                weakHashMap.clear();
            }
            ArrayList arrayList2 = C0142a0.f2912d;
            if (!arrayList2.isEmpty()) {
                synchronized (arrayList2) {
                    try {
                        if (a0Var2.f2913a == null) {
                            a0Var2.f2913a = new WeakHashMap();
                        }
                        for (int size = arrayList2.size() - 1; size >= 0; size--) {
                            ArrayList arrayList3 = C0142a0.f2912d;
                            View view2 = (View) ((WeakReference) arrayList3.get(size)).get();
                            if (view2 == null) {
                                arrayList3.remove(size);
                            } else {
                                a0Var2.f2913a.put(view2, Boolean.TRUE);
                                for (ViewParent parent = view2.getParent(); parent instanceof View; parent = parent.getParent()) {
                                    a0Var2.f2913a.put((View) parent, Boolean.TRUE);
                                }
                            }
                        }
                    } finally {
                    }
                }
            }
        }
        View a3 = a0Var2.a(view);
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (a3 != null && !KeyEvent.isModifierKey(keyCode)) {
                if (a0Var2.f2914b == null) {
                    a0Var2.f2914b = new SparseArray();
                }
                a0Var2.f2914b.put(keyCode, new WeakReference(a3));
            }
        }
        if (a3 != null) {
            return true;
        }
        return false;
    }

    public static View.AccessibilityDelegate d(View view) {
        if (Build.VERSION.SDK_INT >= 29) {
            return V.a(view);
        }
        if (f2918c) {
            return null;
        }
        if (f2917b == null) {
            try {
                Field declaredField = View.class.getDeclaredField("mAccessibilityDelegate");
                f2917b = declaredField;
                declaredField.setAccessible(true);
            } catch (Throwable unused) {
                f2918c = true;
                return null;
            }
        }
        Object obj = f2917b.get(view);
        if (obj instanceof View.AccessibilityDelegate) {
            return (View.AccessibilityDelegate) obj;
        }
        return null;
    }

    public static CharSequence e(View view) {
        Object obj;
        if (Build.VERSION.SDK_INT >= 28) {
            obj = U.b(view);
        } else {
            obj = view.getTag(R.id.tag_accessibility_pane_title);
            if (!CharSequence.class.isInstance(obj)) {
                obj = null;
            }
        }
        return (CharSequence) obj;
    }

    public static ArrayList f(View view) {
        ArrayList arrayList = (ArrayList) view.getTag(R.id.tag_accessibility_actions);
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        view.setTag(R.id.tag_accessibility_actions, arrayList2);
        return arrayList2;
    }

    public static String[] g(View view) {
        return Build.VERSION.SDK_INT >= 31 ? X.a(view) : (String[]) view.getTag(R.id.tag_on_receive_content_mime_types);
    }

    public static P0 h(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            return W.c(view);
        }
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                Window window = ((Activity) context).getWindow();
                if (window != null) {
                    return new P0(window, view);
                }
                return null;
            }
        }
        return null;
    }

    public static void i(int i2, View view) {
        boolean z2;
        AccessibilityManager accessibilityManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            if (e(view) == null || !view.isShown() || view.getWindowVisibility() != 0) {
                z2 = false;
            } else {
                z2 = true;
            }
            int i3 = 32;
            if (view.getAccessibilityLiveRegion() != 0 || z2) {
                AccessibilityEvent obtain = AccessibilityEvent.obtain();
                if (!z2) {
                    i3 = 2048;
                }
                obtain.setEventType(i3);
                obtain.setContentChangeTypes(i2);
                if (z2) {
                    obtain.getText().add(e(view));
                    if (view.getImportantForAccessibility() == 0) {
                        view.setImportantForAccessibility(1);
                    }
                }
                view.sendAccessibilityEventUnchecked(obtain);
            } else if (i2 == 32) {
                AccessibilityEvent obtain2 = AccessibilityEvent.obtain();
                view.onInitializeAccessibilityEvent(obtain2);
                obtain2.setEventType(32);
                obtain2.setContentChangeTypes(i2);
                obtain2.setSource(view);
                view.onPopulateAccessibilityEvent(obtain2);
                obtain2.getText().add(e(view));
                accessibilityManager.sendAccessibilityEvent(obtain2);
            } else if (view.getParent() != null) {
                try {
                    view.getParent().notifySubtreeAccessibilityStateChanged(view, view, i2);
                } catch (AbstractMethodError e2) {
                    Log.e("ViewCompat", view.getParent().getClass().getSimpleName().concat(" does not fully implement ViewParent"), e2);
                }
            }
        }
    }

    public static L0 j(View view, L0 l02) {
        WindowInsets g = l02.g();
        if (g != null) {
            WindowInsets b3 = M.b(view, g);
            if (!b3.equals(g)) {
                return L0.h(view, b3);
            }
        }
        return l02;
    }

    public static C0151f k(View view, C0151f fVar) {
        if (Log.isLoggable("ViewCompat", 3)) {
            Log.d("ViewCompat", "performReceiveContent: " + fVar + ", view=" + view.getClass().getSimpleName() + "[" + view.getId() + "]");
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return X.b(view, fVar);
        }
        C0180y yVar = (C0180y) view.getTag(R.id.tag_on_receive_content_listener);
        C0181z zVar = f2920e;
        if (yVar != null) {
            C0151f a3 = ((r) yVar).a(view, fVar);
            if (a3 == null) {
                return null;
            }
            if (view instanceof C0181z) {
                zVar = (C0181z) view;
            }
            return zVar.onReceiveContent(a3);
        }
        if (view instanceof C0181z) {
            zVar = (C0181z) view;
        }
        return zVar.onReceiveContent(fVar);
    }

    public static void l(int i2, View view) {
        ArrayList f2 = f(view);
        for (int i3 = 0; i3 < f2.size(); i3++) {
            if (((f) f2.get(i3)).a() == i2) {
                f2.remove(i3);
                return;
            }
        }
    }

    public static void m(View view, f fVar, String str, x xVar) {
        C0143b bVar;
        if (xVar == null && str == null) {
            l(fVar.a(), view);
            i(0, view);
            return;
        }
        f fVar2 = new f((Object) null, fVar.f1680b, str, xVar, fVar.f1681c);
        View.AccessibilityDelegate d2 = d(view);
        if (d2 == null) {
            bVar = null;
        } else if (d2 instanceof C0141a) {
            bVar = ((C0141a) d2).f2911a;
        } else {
            bVar = new C0143b(d2);
        }
        if (bVar == null) {
            bVar = new C0143b();
        }
        o(view, bVar);
        l(fVar2.a(), view);
        f(view).add(fVar2);
        i(0, view);
    }

    public static void n(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i2) {
        if (Build.VERSION.SDK_INT >= 29) {
            V.d(view, context, iArr, attributeSet, typedArray, i2, 0);
        }
    }

    public static void o(View view, C0143b bVar) {
        View.AccessibilityDelegate accessibilityDelegate;
        if (bVar == null && (d(view) instanceof C0141a)) {
            bVar = new C0143b();
        }
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
        }
        if (bVar == null) {
            accessibilityDelegate = null;
        } else {
            accessibilityDelegate = bVar.getBridge();
        }
        view.setAccessibilityDelegate(accessibilityDelegate);
    }

    public static void p(View view, CharSequence charSequence) {
        boolean z2;
        new K(R.id.tag_accessibility_pane_title, CharSequence.class, 8, 28, 1).e(view, charSequence);
        L l2 = f2921f;
        if (charSequence != null) {
            WeakHashMap weakHashMap = l2.f2898c;
            if (!view.isShown() || view.getWindowVisibility() != 0) {
                z2 = false;
            } else {
                z2 = true;
            }
            weakHashMap.put(view, Boolean.valueOf(z2));
            view.addOnAttachStateChangeListener(l2);
            if (view.isAttachedToWindow()) {
                view.getViewTreeObserver().addOnGlobalLayoutListener(l2);
                return;
            }
            return;
        }
        l2.f2898c.remove(view);
        view.removeOnAttachStateChangeListener(l2);
        view.getViewTreeObserver().removeOnGlobalLayoutListener(l2);
    }

    public static void q(View view, j jVar) {
        PointerIcon pointerIcon;
        if (Build.VERSION.SDK_INT >= 24) {
            if (jVar != null) {
                pointerIcon = (PointerIcon) jVar.f101d;
            } else {
                pointerIcon = null;
            }
            Q.d(view, h.h(pointerIcon));
        }
    }
}
