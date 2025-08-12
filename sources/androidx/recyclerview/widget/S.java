package androidx.recyclerview.widget;

import android.view.View;

public final class S implements z0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3534a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f3535b;

    public /* synthetic */ S(Object obj, int i2) {
        this.f3534a = i2;
        this.f3535b = obj;
    }

    public int a() {
        switch (this.f3534a) {
            case 0:
                V v2 = (V) this.f3535b;
                return v2.getWidth() - v2.getPaddingRight();
            default:
                V v3 = (V) this.f3535b;
                return v3.getHeight() - v3.getPaddingBottom();
        }
    }

    public int b(View view) {
        switch (this.f3534a) {
            case 0:
                return ((V) this.f3535b).getDecoratedLeft(view) - ((W) view.getLayoutParams()).leftMargin;
            default:
                return ((V) this.f3535b).getDecoratedTop(view) - ((W) view.getLayoutParams()).topMargin;
        }
    }

    public View c(int i2) {
        switch (this.f3534a) {
            case 0:
                return ((V) this.f3535b).getChildAt(i2);
            default:
                return ((V) this.f3535b).getChildAt(i2);
        }
    }

    public int d() {
        switch (this.f3534a) {
            case 0:
                return ((V) this.f3535b).getPaddingLeft();
            default:
                return ((V) this.f3535b).getPaddingTop();
        }
    }

    public int e(View view) {
        switch (this.f3534a) {
            case 0:
                return ((V) this.f3535b).getDecoratedRight(view) + ((W) view.getLayoutParams()).rightMargin;
            default:
                return ((V) this.f3535b).getDecoratedBottom(view) + ((W) view.getLayoutParams()).bottomMargin;
        }
    }
}
