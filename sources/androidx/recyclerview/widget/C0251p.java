package androidx.recyclerview.widget;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;

/* renamed from: androidx.recyclerview.widget.p  reason: case insensitive filesystem */
public final class C0251p extends Q implements Z {

    /* renamed from: C  reason: collision with root package name */
    public static final int[] f3668C = {16842919};

    /* renamed from: D  reason: collision with root package name */
    public static final int[] f3669D = new int[0];

    /* renamed from: A  reason: collision with root package name */
    public int f3670A;

    /* renamed from: B  reason: collision with root package name */
    public final C0247l f3671B;

    /* renamed from: a  reason: collision with root package name */
    public final int f3672a;

    /* renamed from: b  reason: collision with root package name */
    public final int f3673b;

    /* renamed from: c  reason: collision with root package name */
    public final StateListDrawable f3674c;

    /* renamed from: d  reason: collision with root package name */
    public final Drawable f3675d;

    /* renamed from: e  reason: collision with root package name */
    public final int f3676e;

    /* renamed from: f  reason: collision with root package name */
    public final int f3677f;
    public final StateListDrawable g;

    /* renamed from: h  reason: collision with root package name */
    public final Drawable f3678h;

    /* renamed from: i  reason: collision with root package name */
    public final int f3679i;

    /* renamed from: j  reason: collision with root package name */
    public final int f3680j;

    /* renamed from: k  reason: collision with root package name */
    public int f3681k;

    /* renamed from: l  reason: collision with root package name */
    public int f3682l;

    /* renamed from: m  reason: collision with root package name */
    public float f3683m;
    public int n;

    /* renamed from: o  reason: collision with root package name */
    public int f3684o;

    /* renamed from: p  reason: collision with root package name */
    public float f3685p;

    /* renamed from: q  reason: collision with root package name */
    public int f3686q = 0;

    /* renamed from: r  reason: collision with root package name */
    public int f3687r = 0;

    /* renamed from: s  reason: collision with root package name */
    public final RecyclerView f3688s;

    /* renamed from: t  reason: collision with root package name */
    public boolean f3689t = false;

    /* renamed from: u  reason: collision with root package name */
    public boolean f3690u = false;

    /* renamed from: v  reason: collision with root package name */
    public int f3691v = 0;

    /* renamed from: w  reason: collision with root package name */
    public int f3692w = 0;

    /* renamed from: x  reason: collision with root package name */
    public final int[] f3693x = new int[2];

    /* renamed from: y  reason: collision with root package name */
    public final int[] f3694y = new int[2];

    /* renamed from: z  reason: collision with root package name */
    public final ValueAnimator f3695z;

    public C0251p(RecyclerView recyclerView, StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2, int i2, int i3, int i4) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        this.f3695z = ofFloat;
        this.f3670A = 0;
        C0247l lVar = new C0247l(this, 0);
        this.f3671B = lVar;
        C0248m mVar = new C0248m(this);
        this.f3674c = stateListDrawable;
        this.f3675d = drawable;
        this.g = stateListDrawable2;
        this.f3678h = drawable2;
        this.f3676e = Math.max(i2, stateListDrawable.getIntrinsicWidth());
        this.f3677f = Math.max(i2, drawable.getIntrinsicWidth());
        this.f3679i = Math.max(i2, stateListDrawable2.getIntrinsicWidth());
        this.f3680j = Math.max(i2, drawable2.getIntrinsicWidth());
        this.f3672a = i3;
        this.f3673b = i4;
        stateListDrawable.setAlpha(255);
        drawable.setAlpha(255);
        ofFloat.addListener(new C0249n(this));
        ofFloat.addUpdateListener(new C0250o(this));
        RecyclerView recyclerView2 = this.f3688s;
        if (recyclerView2 != recyclerView) {
            if (recyclerView2 != null) {
                recyclerView2.removeItemDecoration(this);
                this.f3688s.removeOnItemTouchListener(this);
                this.f3688s.removeOnScrollListener(mVar);
                this.f3688s.removeCallbacks(lVar);
            }
            this.f3688s = recyclerView;
            if (recyclerView != null) {
                recyclerView.addItemDecoration(this);
                this.f3688s.addOnItemTouchListener(this);
                this.f3688s.addOnScrollListener(mVar);
            }
        }
    }

    public static int c(float f2, float f3, int[] iArr, int i2, int i3, int i4) {
        int i5 = iArr[1] - iArr[0];
        if (i5 == 0) {
            return 0;
        }
        int i6 = i2 - i4;
        int i7 = (int) (((f3 - f2) / ((float) i5)) * ((float) i6));
        int i8 = i3 + i7;
        if (i8 >= i6 || i8 < 0) {
            return 0;
        }
        return i7;
    }

    public final boolean a(float f2, float f3) {
        if (f3 >= ((float) (this.f3687r - this.f3679i))) {
            int i2 = this.f3684o;
            int i3 = this.n;
            return f2 >= ((float) (i2 - (i3 / 2))) && f2 <= ((float) ((i3 / 2) + i2));
        }
    }

    public final boolean b(float f2, float f3) {
        boolean z2;
        if (this.f3688s.getLayoutDirection() == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        int i2 = this.f3676e;
        if (z2) {
            if (f2 > ((float) i2)) {
                return false;
            }
        } else if (f2 < ((float) (this.f3686q - i2))) {
            return false;
        }
        int i3 = this.f3682l;
        int i4 = this.f3681k / 2;
        if (f3 < ((float) (i3 - i4)) || f3 > ((float) (i4 + i3))) {
            return false;
        }
        return true;
    }

    public final void d(int i2) {
        RecyclerView recyclerView;
        int i3;
        C0247l lVar = this.f3671B;
        StateListDrawable stateListDrawable = this.f3674c;
        if (i2 == 2 && this.f3691v != 2) {
            stateListDrawable.setState(f3668C);
            this.f3688s.removeCallbacks(lVar);
        }
        if (i2 == 0) {
            this.f3688s.invalidate();
        } else {
            e();
        }
        if (this.f3691v != 2 || i2 == 2) {
            if (i2 == 1) {
                this.f3688s.removeCallbacks(lVar);
                recyclerView = this.f3688s;
                i3 = 1500;
            }
            this.f3691v = i2;
        }
        stateListDrawable.setState(f3669D);
        this.f3688s.removeCallbacks(lVar);
        recyclerView = this.f3688s;
        i3 = 1200;
        recyclerView.postDelayed(lVar, (long) i3);
        this.f3691v = i2;
    }

    public final void e() {
        int i2 = this.f3670A;
        ValueAnimator valueAnimator = this.f3695z;
        if (i2 != 0) {
            if (i2 == 3) {
                valueAnimator.cancel();
            } else {
                return;
            }
        }
        this.f3670A = 1;
        valueAnimator.setFloatValues(new float[]{((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f});
        valueAnimator.setDuration(500);
        valueAnimator.setStartDelay(0);
        valueAnimator.start();
    }

    public final void onDrawOver(Canvas canvas, RecyclerView recyclerView, k0 k0Var) {
        int i2;
        if (this.f3686q != this.f3688s.getWidth() || this.f3687r != this.f3688s.getHeight()) {
            this.f3686q = this.f3688s.getWidth();
            this.f3687r = this.f3688s.getHeight();
            d(0);
        } else if (this.f3670A != 0) {
            if (this.f3689t) {
                int i3 = this.f3686q;
                int i4 = this.f3676e;
                int i5 = i3 - i4;
                int i6 = this.f3682l;
                int i7 = this.f3681k;
                int i8 = i6 - (i7 / 2);
                StateListDrawable stateListDrawable = this.f3674c;
                stateListDrawable.setBounds(0, 0, i4, i7);
                int i9 = this.f3687r;
                int i10 = this.f3677f;
                Drawable drawable = this.f3675d;
                drawable.setBounds(0, 0, i10, i9);
                if (this.f3688s.getLayoutDirection() == 1) {
                    drawable.draw(canvas);
                    canvas.translate((float) i4, (float) i8);
                    canvas.scale(-1.0f, 1.0f);
                    stateListDrawable.draw(canvas);
                    canvas.scale(-1.0f, 1.0f);
                    i2 = -i4;
                } else {
                    canvas.translate((float) i5, 0.0f);
                    drawable.draw(canvas);
                    canvas.translate(0.0f, (float) i8);
                    stateListDrawable.draw(canvas);
                    i2 = -i5;
                }
                canvas.translate((float) i2, (float) (-i8));
            }
            if (this.f3690u) {
                int i11 = this.f3687r;
                int i12 = this.f3679i;
                int i13 = i11 - i12;
                int i14 = this.f3684o;
                int i15 = this.n;
                int i16 = i14 - (i15 / 2);
                StateListDrawable stateListDrawable2 = this.g;
                stateListDrawable2.setBounds(0, 0, i15, i12);
                int i17 = this.f3686q;
                int i18 = this.f3680j;
                Drawable drawable2 = this.f3678h;
                drawable2.setBounds(0, 0, i17, i18);
                canvas.translate(0.0f, (float) i13);
                drawable2.draw(canvas);
                canvas.translate((float) i16, 0.0f);
                stateListDrawable2.draw(canvas);
                canvas.translate((float) (-i16), (float) (-i13));
            }
        }
    }
}
