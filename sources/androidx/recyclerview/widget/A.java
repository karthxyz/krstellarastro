package androidx.recyclerview.widget;

import android.graphics.Rect;
import android.view.View;

public final class A extends B {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f3494d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ A(V v2, int i2) {
        super(v2);
        this.f3494d = i2;
    }

    public final int b(View view) {
        switch (this.f3494d) {
            case 0:
                return this.f3497a.getDecoratedRight(view) + ((W) view.getLayoutParams()).rightMargin;
            default:
                return this.f3497a.getDecoratedBottom(view) + ((W) view.getLayoutParams()).bottomMargin;
        }
    }

    public final int c(View view) {
        switch (this.f3494d) {
            case 0:
                W w2 = (W) view.getLayoutParams();
                return this.f3497a.getDecoratedMeasuredWidth(view) + w2.leftMargin + w2.rightMargin;
            default:
                W w3 = (W) view.getLayoutParams();
                return this.f3497a.getDecoratedMeasuredHeight(view) + w3.topMargin + w3.bottomMargin;
        }
    }

    public final int d(View view) {
        switch (this.f3494d) {
            case 0:
                W w2 = (W) view.getLayoutParams();
                return this.f3497a.getDecoratedMeasuredHeight(view) + w2.topMargin + w2.bottomMargin;
            default:
                W w3 = (W) view.getLayoutParams();
                return this.f3497a.getDecoratedMeasuredWidth(view) + w3.leftMargin + w3.rightMargin;
        }
    }

    public final int e(View view) {
        switch (this.f3494d) {
            case 0:
                return this.f3497a.getDecoratedLeft(view) - ((W) view.getLayoutParams()).leftMargin;
            default:
                return this.f3497a.getDecoratedTop(view) - ((W) view.getLayoutParams()).topMargin;
        }
    }

    public final int f() {
        switch (this.f3494d) {
            case 0:
                return this.f3497a.getWidth();
            default:
                return this.f3497a.getHeight();
        }
    }

    public final int g() {
        switch (this.f3494d) {
            case 0:
                V v2 = this.f3497a;
                return v2.getWidth() - v2.getPaddingRight();
            default:
                V v3 = this.f3497a;
                return v3.getHeight() - v3.getPaddingBottom();
        }
    }

    public final int h() {
        switch (this.f3494d) {
            case 0:
                return this.f3497a.getPaddingRight();
            default:
                return this.f3497a.getPaddingBottom();
        }
    }

    public final int i() {
        switch (this.f3494d) {
            case 0:
                return this.f3497a.getWidthMode();
            default:
                return this.f3497a.getHeightMode();
        }
    }

    public final int j() {
        switch (this.f3494d) {
            case 0:
                return this.f3497a.getHeightMode();
            default:
                return this.f3497a.getWidthMode();
        }
    }

    public final int k() {
        switch (this.f3494d) {
            case 0:
                return this.f3497a.getPaddingLeft();
            default:
                return this.f3497a.getPaddingTop();
        }
    }

    public final int l() {
        switch (this.f3494d) {
            case 0:
                V v2 = this.f3497a;
                return (v2.getWidth() - v2.getPaddingLeft()) - v2.getPaddingRight();
            default:
                V v3 = this.f3497a;
                return (v3.getHeight() - v3.getPaddingTop()) - v3.getPaddingBottom();
        }
    }

    public final int n(View view) {
        switch (this.f3494d) {
            case 0:
                V v2 = this.f3497a;
                Rect rect = this.f3499c;
                v2.getTransformedBoundingBox(view, true, rect);
                return rect.right;
            default:
                V v3 = this.f3497a;
                Rect rect2 = this.f3499c;
                v3.getTransformedBoundingBox(view, true, rect2);
                return rect2.bottom;
        }
    }

    public final int o(View view) {
        switch (this.f3494d) {
            case 0:
                V v2 = this.f3497a;
                Rect rect = this.f3499c;
                v2.getTransformedBoundingBox(view, true, rect);
                return rect.left;
            default:
                V v3 = this.f3497a;
                Rect rect2 = this.f3499c;
                v3.getTransformedBoundingBox(view, true, rect2);
                return rect2.top;
        }
    }

    public final void p(int i2) {
        switch (this.f3494d) {
            case 0:
                this.f3497a.offsetChildrenHorizontal(i2);
                return;
            default:
                this.f3497a.offsetChildrenVertical(i2);
                return;
        }
    }
}
