package androidx.coordinatorlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import x.C0469a;

public final class f extends ViewGroup.MarginLayoutParams {

    /* renamed from: a  reason: collision with root package name */
    public c f2817a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f2818b = false;

    /* renamed from: c  reason: collision with root package name */
    public int f2819c = 0;

    /* renamed from: d  reason: collision with root package name */
    public int f2820d = 0;

    /* renamed from: e  reason: collision with root package name */
    public final int f2821e = -1;

    /* renamed from: f  reason: collision with root package name */
    public final int f2822f = -1;
    public int g = 0;

    /* renamed from: h  reason: collision with root package name */
    public int f2823h = 0;

    /* renamed from: i  reason: collision with root package name */
    public int f2824i;

    /* renamed from: j  reason: collision with root package name */
    public int f2825j;

    /* renamed from: k  reason: collision with root package name */
    public View f2826k;

    /* renamed from: l  reason: collision with root package name */
    public View f2827l;

    /* renamed from: m  reason: collision with root package name */
    public boolean f2828m;
    public boolean n;

    /* renamed from: o  reason: collision with root package name */
    public boolean f2829o;

    /* renamed from: p  reason: collision with root package name */
    public boolean f2830p;

    /* renamed from: q  reason: collision with root package name */
    public final Rect f2831q = new Rect();

    /* renamed from: r  reason: collision with root package name */
    public Object f2832r;

    public f() {
        super(-2, -2);
    }

    public final boolean a(int i2) {
        if (i2 == 0) {
            return this.n;
        }
        if (i2 != 1) {
            return false;
        }
        return this.f2829o;
    }

    public final void b(c cVar) {
        c cVar2 = this.f2817a;
        if (cVar2 != cVar) {
            if (cVar2 != null) {
                cVar2.onDetachedFromLayoutParams();
            }
            this.f2817a = cVar;
            this.f2832r = null;
            this.f2818b = true;
            if (cVar != null) {
                cVar.onAttachedToLayoutParams(this);
            }
        }
    }

    public f(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0469a.f5899b);
        this.f2819c = obtainStyledAttributes.getInteger(0, 0);
        this.f2822f = obtainStyledAttributes.getResourceId(1, -1);
        this.f2820d = obtainStyledAttributes.getInteger(2, 0);
        this.f2821e = obtainStyledAttributes.getInteger(6, -1);
        this.g = obtainStyledAttributes.getInt(5, 0);
        this.f2823h = obtainStyledAttributes.getInt(4, 0);
        boolean hasValue = obtainStyledAttributes.hasValue(3);
        this.f2818b = hasValue;
        if (hasValue) {
            this.f2817a = CoordinatorLayout.parseBehavior(context, attributeSet, obtainStyledAttributes.getString(3));
        }
        obtainStyledAttributes.recycle();
        c cVar = this.f2817a;
        if (cVar != null) {
            cVar.onAttachedToLayoutParams(this);
        }
    }

    public f(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
    }

    public f(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
    }

    public f(f fVar) {
        super(fVar);
    }
}
