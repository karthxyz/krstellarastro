package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseIntArray;

public final class p {
    public static final SparseIntArray n;

    /* renamed from: a  reason: collision with root package name */
    public float f2785a;

    /* renamed from: b  reason: collision with root package name */
    public float f2786b;

    /* renamed from: c  reason: collision with root package name */
    public float f2787c;

    /* renamed from: d  reason: collision with root package name */
    public float f2788d;

    /* renamed from: e  reason: collision with root package name */
    public float f2789e;

    /* renamed from: f  reason: collision with root package name */
    public float f2790f;
    public float g;

    /* renamed from: h  reason: collision with root package name */
    public int f2791h;

    /* renamed from: i  reason: collision with root package name */
    public float f2792i;

    /* renamed from: j  reason: collision with root package name */
    public float f2793j;

    /* renamed from: k  reason: collision with root package name */
    public float f2794k;

    /* renamed from: l  reason: collision with root package name */
    public boolean f2795l;

    /* renamed from: m  reason: collision with root package name */
    public float f2796m;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        n = sparseIntArray;
        sparseIntArray.append(6, 1);
        sparseIntArray.append(7, 2);
        sparseIntArray.append(8, 3);
        sparseIntArray.append(4, 4);
        sparseIntArray.append(5, 5);
        sparseIntArray.append(0, 6);
        sparseIntArray.append(1, 7);
        sparseIntArray.append(2, 8);
        sparseIntArray.append(3, 9);
        sparseIntArray.append(9, 10);
        sparseIntArray.append(10, 11);
        sparseIntArray.append(11, 12);
    }

    public final void a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, u.f2811i);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i2 = 0; i2 < indexCount; i2++) {
            int index = obtainStyledAttributes.getIndex(i2);
            switch (n.get(index)) {
                case 1:
                    this.f2785a = obtainStyledAttributes.getFloat(index, this.f2785a);
                    break;
                case 2:
                    this.f2786b = obtainStyledAttributes.getFloat(index, this.f2786b);
                    break;
                case 3:
                    this.f2787c = obtainStyledAttributes.getFloat(index, this.f2787c);
                    break;
                case 4:
                    this.f2788d = obtainStyledAttributes.getFloat(index, this.f2788d);
                    break;
                case 5:
                    this.f2789e = obtainStyledAttributes.getFloat(index, this.f2789e);
                    break;
                case 6:
                    this.f2790f = obtainStyledAttributes.getDimension(index, this.f2790f);
                    break;
                case 7:
                    this.g = obtainStyledAttributes.getDimension(index, this.g);
                    break;
                case 8:
                    this.f2792i = obtainStyledAttributes.getDimension(index, this.f2792i);
                    break;
                case 9:
                    this.f2793j = obtainStyledAttributes.getDimension(index, this.f2793j);
                    break;
                case 10:
                    this.f2794k = obtainStyledAttributes.getDimension(index, this.f2794k);
                    break;
                case 11:
                    this.f2795l = true;
                    this.f2796m = obtainStyledAttributes.getDimension(index, this.f2796m);
                    break;
                case 12:
                    this.f2791h = q.f(obtainStyledAttributes, index, this.f2791h);
                    break;
            }
        }
        obtainStyledAttributes.recycle();
    }
}
