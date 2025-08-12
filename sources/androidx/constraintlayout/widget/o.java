package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;

public final class o {

    /* renamed from: a  reason: collision with root package name */
    public int f2781a;

    /* renamed from: b  reason: collision with root package name */
    public int f2782b;

    /* renamed from: c  reason: collision with root package name */
    public float f2783c;

    /* renamed from: d  reason: collision with root package name */
    public float f2784d;

    public final void a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, u.g);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i2 = 0; i2 < indexCount; i2++) {
            int index = obtainStyledAttributes.getIndex(i2);
            if (index == 1) {
                this.f2783c = obtainStyledAttributes.getFloat(index, this.f2783c);
            } else if (index == 0) {
                int i3 = obtainStyledAttributes.getInt(index, this.f2781a);
                this.f2781a = i3;
                this.f2781a = q.f2797d[i3];
            } else if (index == 4) {
                this.f2782b = obtainStyledAttributes.getInt(index, this.f2782b);
            } else if (index == 3) {
                this.f2784d = obtainStyledAttributes.getFloat(index, this.f2784d);
            }
        }
        obtainStyledAttributes.recycle();
    }
}
