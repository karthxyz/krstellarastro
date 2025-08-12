package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.ViewGroup;

public class W extends ViewGroup.MarginLayoutParams {

    /* renamed from: a  reason: collision with root package name */
    public o0 f3560a;

    /* renamed from: b  reason: collision with root package name */
    public final Rect f3561b = new Rect();

    /* renamed from: c  reason: collision with root package name */
    public boolean f3562c = true;

    /* renamed from: d  reason: collision with root package name */
    public boolean f3563d = false;

    public W(int i2, int i3) {
        super(i2, i3);
    }

    public W(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public W(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
    }

    public W(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
    }

    public W(W w2) {
        super(w2);
    }
}
