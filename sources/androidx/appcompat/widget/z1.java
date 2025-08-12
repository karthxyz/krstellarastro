package androidx.appcompat.widget;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import android.widget.TextView;
import androidx.core.view.C0144b0;
import androidx.core.view.C0148d0;
import androidx.core.view.C0152f0;
import com.guruvashishta.brahmaved.R;
import java.lang.reflect.Method;
import java.util.WeakHashMap;

public final class z1 implements View.OnLongClickListener, View.OnHoverListener, View.OnAttachStateChangeListener {

    /* renamed from: s  reason: collision with root package name */
    public static z1 f2562s;

    /* renamed from: t  reason: collision with root package name */
    public static z1 f2563t;

    /* renamed from: c  reason: collision with root package name */
    public final View f2564c;

    /* renamed from: d  reason: collision with root package name */
    public final CharSequence f2565d;

    /* renamed from: f  reason: collision with root package name */
    public final int f2566f;
    public final y1 g = new y1(this, 0);

    /* renamed from: i  reason: collision with root package name */
    public final y1 f2567i = new y1(this, 1);

    /* renamed from: j  reason: collision with root package name */
    public int f2568j;

    /* renamed from: o  reason: collision with root package name */
    public int f2569o;

    /* renamed from: p  reason: collision with root package name */
    public A1 f2570p;

    /* renamed from: q  reason: collision with root package name */
    public boolean f2571q;

    /* renamed from: r  reason: collision with root package name */
    public boolean f2572r;

    public z1(View view, CharSequence charSequence) {
        int i2;
        this.f2564c = view;
        this.f2565d = charSequence;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(view.getContext());
        Method method = C0152f0.f2928a;
        if (Build.VERSION.SDK_INT >= 28) {
            i2 = C0148d0.a(viewConfiguration);
        } else {
            i2 = viewConfiguration.getScaledTouchSlop() / 2;
        }
        this.f2566f = i2;
        this.f2572r = true;
        view.setOnLongClickListener(this);
        view.setOnHoverListener(this);
    }

    public static void b(z1 z1Var) {
        z1 z1Var2 = f2562s;
        if (z1Var2 != null) {
            z1Var2.f2564c.removeCallbacks(z1Var2.g);
        }
        f2562s = z1Var;
        if (z1Var != null) {
            z1Var.f2564c.postDelayed(z1Var.g, (long) ViewConfiguration.getLongPressTimeout());
        }
    }

    public final void a() {
        z1 z1Var = f2563t;
        View view = this.f2564c;
        if (z1Var == this) {
            f2563t = null;
            A1 a12 = this.f2570p;
            if (a12 != null) {
                View view2 = (View) a12.f2181b;
                if (view2.getParent() != null) {
                    ((WindowManager) a12.f2180a.getSystemService("window")).removeView(view2);
                }
                this.f2570p = null;
                this.f2572r = true;
                view.removeOnAttachStateChangeListener(this);
            } else {
                Log.e("TooltipCompatHandler", "sActiveHandler.mPopup == null");
            }
        }
        if (f2562s == this) {
            b((z1) null);
        }
        view.removeCallbacks(this.f2567i);
    }

    public final void c(boolean z2) {
        int i2;
        int i3;
        int i4;
        String str;
        long j2;
        long longPressTimeout;
        long j3;
        String str2;
        int i5;
        int i6;
        View view = this.f2564c;
        if (view.isAttachedToWindow()) {
            b((z1) null);
            z1 z1Var = f2563t;
            if (z1Var != null) {
                z1Var.a();
            }
            f2563t = this;
            this.f2571q = z2;
            A1 a12 = new A1(view.getContext());
            this.f2570p = a12;
            int i7 = this.f2568j;
            int i8 = this.f2569o;
            boolean z3 = this.f2571q;
            View view2 = (View) a12.f2181b;
            ViewParent parent = view2.getParent();
            Context context = a12.f2180a;
            if (!(parent == null || view2.getParent() == null)) {
                ((WindowManager) context.getSystemService("window")).removeView(view2);
            }
            ((TextView) a12.f2182c).setText(this.f2565d);
            WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) a12.f2183d;
            layoutParams.token = view.getApplicationWindowToken();
            int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(R.dimen.tooltip_precise_anchor_threshold);
            if (view.getWidth() < dimensionPixelOffset) {
                i7 = view.getWidth() / 2;
            }
            if (view.getHeight() >= dimensionPixelOffset) {
                int dimensionPixelOffset2 = context.getResources().getDimensionPixelOffset(R.dimen.tooltip_precise_anchor_extra_offset);
                i2 = i8 + dimensionPixelOffset2;
                i3 = i8 - dimensionPixelOffset2;
            } else {
                i2 = view.getHeight();
                i3 = 0;
            }
            layoutParams.gravity = 49;
            Resources resources = context.getResources();
            if (z3) {
                i4 = R.dimen.tooltip_y_offset_touch;
            } else {
                i4 = R.dimen.tooltip_y_offset_non_touch;
            }
            int dimensionPixelOffset3 = resources.getDimensionPixelOffset(i4);
            View rootView = view.getRootView();
            ViewGroup.LayoutParams layoutParams2 = rootView.getLayoutParams();
            if (!(layoutParams2 instanceof WindowManager.LayoutParams) || ((WindowManager.LayoutParams) layoutParams2).type != 2) {
                Context context2 = view.getContext();
                while (true) {
                    if (!(context2 instanceof ContextWrapper)) {
                        break;
                    } else if (context2 instanceof Activity) {
                        rootView = ((Activity) context2).getWindow().getDecorView();
                        break;
                    } else {
                        context2 = ((ContextWrapper) context2).getBaseContext();
                    }
                }
            }
            if (rootView == null) {
                Log.e("TooltipPopup", "Cannot find app view");
                str = "window";
            } else {
                Rect rect = (Rect) a12.f2184e;
                rootView.getWindowVisibleDisplayFrame(rect);
                if (rect.left >= 0 || rect.top >= 0) {
                    str2 = "window";
                    i5 = 0;
                } else {
                    Resources resources2 = context.getResources();
                    str2 = "window";
                    int identifier = resources2.getIdentifier("status_bar_height", "dimen", "android");
                    if (identifier != 0) {
                        i6 = resources2.getDimensionPixelSize(identifier);
                    } else {
                        i6 = 0;
                    }
                    DisplayMetrics displayMetrics = resources2.getDisplayMetrics();
                    i5 = 0;
                    rect.set(0, i6, displayMetrics.widthPixels, displayMetrics.heightPixels);
                }
                int[] iArr = (int[]) a12.g;
                rootView.getLocationOnScreen(iArr);
                int[] iArr2 = (int[]) a12.f2185f;
                view.getLocationOnScreen(iArr2);
                int i9 = iArr2[i5] - iArr[i5];
                iArr2[i5] = i9;
                iArr2[1] = iArr2[1] - iArr[1];
                layoutParams.x = (i9 + i7) - (rootView.getWidth() / 2);
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i5, i5);
                view2.measure(makeMeasureSpec, makeMeasureSpec);
                int measuredHeight = view2.getMeasuredHeight();
                int i10 = iArr2[1];
                int i11 = ((i3 + i10) - dimensionPixelOffset3) - measuredHeight;
                int i12 = i10 + i2 + dimensionPixelOffset3;
                if (!z3 ? measuredHeight + i12 > rect.height() : i11 >= 0) {
                    layoutParams.y = i11;
                } else {
                    layoutParams.y = i12;
                }
                str = str2;
            }
            ((WindowManager) context.getSystemService(str)).addView(view2, layoutParams);
            view.addOnAttachStateChangeListener(this);
            if (this.f2571q) {
                j2 = 2500;
            } else {
                WeakHashMap weakHashMap = C0144b0.f2916a;
                if ((view.getWindowSystemUiVisibility() & 1) == 1) {
                    longPressTimeout = (long) ViewConfiguration.getLongPressTimeout();
                    j3 = 3000;
                } else {
                    longPressTimeout = (long) ViewConfiguration.getLongPressTimeout();
                    j3 = 15000;
                }
                j2 = j3 - longPressTimeout;
            }
            y1 y1Var = this.f2567i;
            view.removeCallbacks(y1Var);
            view.postDelayed(y1Var, j2);
        }
    }

    public final boolean onHover(View view, MotionEvent motionEvent) {
        int i2;
        if (this.f2570p != null && this.f2571q) {
            return false;
        }
        View view2 = this.f2564c;
        AccessibilityManager accessibilityManager = (AccessibilityManager) view2.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 7) {
            if (action == 10) {
                this.f2572r = true;
                a();
            }
        } else if (view2.isEnabled() && this.f2570p == null) {
            int x2 = (int) motionEvent.getX();
            int y2 = (int) motionEvent.getY();
            if (this.f2572r || Math.abs(x2 - this.f2568j) > (i2 = this.f2566f) || Math.abs(y2 - this.f2569o) > i2) {
                this.f2568j = x2;
                this.f2569o = y2;
                this.f2572r = false;
                b(this);
            }
        }
        return false;
    }

    public final boolean onLongClick(View view) {
        this.f2568j = view.getWidth() / 2;
        this.f2569o = view.getHeight() / 2;
        c(true);
        return true;
    }

    public final void onViewAttachedToWindow(View view) {
    }

    public final void onViewDetachedFromWindow(View view) {
        a();
    }
}
