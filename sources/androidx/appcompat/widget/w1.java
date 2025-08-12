package androidx.appcompat.widget;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;

public final class w1 implements C0132v0 {

    /* renamed from: a  reason: collision with root package name */
    public Toolbar f2529a;

    /* renamed from: b  reason: collision with root package name */
    public int f2530b;

    /* renamed from: c  reason: collision with root package name */
    public View f2531c;

    /* renamed from: d  reason: collision with root package name */
    public Drawable f2532d;

    /* renamed from: e  reason: collision with root package name */
    public Drawable f2533e;

    /* renamed from: f  reason: collision with root package name */
    public Drawable f2534f;
    public boolean g;

    /* renamed from: h  reason: collision with root package name */
    public CharSequence f2535h;

    /* renamed from: i  reason: collision with root package name */
    public CharSequence f2536i;

    /* renamed from: j  reason: collision with root package name */
    public CharSequence f2537j;

    /* renamed from: k  reason: collision with root package name */
    public Window.Callback f2538k;

    /* renamed from: l  reason: collision with root package name */
    public boolean f2539l;

    /* renamed from: m  reason: collision with root package name */
    public C0116n f2540m;
    public int n;

    /* renamed from: o  reason: collision with root package name */
    public Drawable f2541o;

    public final void a(int i2) {
        View view;
        int i3 = this.f2530b ^ i2;
        this.f2530b = i2;
        if (i3 != 0) {
            if ((i3 & 4) != 0) {
                if ((i2 & 4) != 0) {
                    b();
                }
                int i4 = this.f2530b & 4;
                Toolbar toolbar = this.f2529a;
                if (i4 != 0) {
                    Drawable drawable = this.f2534f;
                    if (drawable == null) {
                        drawable = this.f2541o;
                    }
                    toolbar.setNavigationIcon(drawable);
                } else {
                    toolbar.setNavigationIcon((Drawable) null);
                }
            }
            if ((i3 & 3) != 0) {
                c();
            }
            int i5 = i3 & 8;
            Toolbar toolbar2 = this.f2529a;
            if (i5 != 0) {
                if ((i2 & 8) != 0) {
                    toolbar2.setTitle(this.f2535h);
                    toolbar2.setSubtitle(this.f2536i);
                } else {
                    toolbar2.setTitle((CharSequence) null);
                    toolbar2.setSubtitle((CharSequence) null);
                }
            }
            if ((i3 & 16) != 0 && (view = this.f2531c) != null) {
                if ((i2 & 16) != 0) {
                    toolbar2.addView(view);
                } else {
                    toolbar2.removeView(view);
                }
            }
        }
    }

    public final void b() {
        if ((this.f2530b & 4) != 0) {
            boolean isEmpty = TextUtils.isEmpty(this.f2537j);
            Toolbar toolbar = this.f2529a;
            if (isEmpty) {
                toolbar.setNavigationContentDescription(this.n);
            } else {
                toolbar.setNavigationContentDescription(this.f2537j);
            }
        }
    }

    public final void c() {
        Drawable drawable;
        int i2 = this.f2530b;
        if ((i2 & 2) == 0) {
            drawable = null;
        } else if ((i2 & 1) == 0 || (drawable = this.f2533e) == null) {
            drawable = this.f2532d;
        }
        this.f2529a.setLogo(drawable);
    }
}
