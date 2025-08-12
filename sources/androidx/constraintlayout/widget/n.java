package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import t.C0395a;

public final class n {

    /* renamed from: j  reason: collision with root package name */
    public static final SparseIntArray f2772j;

    /* renamed from: a  reason: collision with root package name */
    public int f2773a;

    /* renamed from: b  reason: collision with root package name */
    public int f2774b;

    /* renamed from: c  reason: collision with root package name */
    public int f2775c;

    /* renamed from: d  reason: collision with root package name */
    public float f2776d;

    /* renamed from: e  reason: collision with root package name */
    public float f2777e;

    /* renamed from: f  reason: collision with root package name */
    public float f2778f;
    public int g;

    /* renamed from: h  reason: collision with root package name */
    public String f2779h;

    /* renamed from: i  reason: collision with root package name */
    public int f2780i;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f2772j = sparseIntArray;
        sparseIntArray.append(3, 1);
        sparseIntArray.append(5, 2);
        sparseIntArray.append(9, 3);
        sparseIntArray.append(2, 4);
        sparseIntArray.append(1, 5);
        sparseIntArray.append(0, 6);
        sparseIntArray.append(4, 7);
        sparseIntArray.append(8, 8);
        sparseIntArray.append(7, 9);
        sparseIntArray.append(6, 10);
    }

    public final void a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, u.f2809f);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i2 = 0; i2 < indexCount; i2++) {
            int index = obtainStyledAttributes.getIndex(i2);
            switch (f2772j.get(index)) {
                case 1:
                    this.f2777e = obtainStyledAttributes.getFloat(index, this.f2777e);
                    break;
                case 2:
                    this.f2775c = obtainStyledAttributes.getInt(index, this.f2775c);
                    break;
                case 3:
                    if (obtainStyledAttributes.peekValue(index).type != 3) {
                        String str = C0395a.f5420a[obtainStyledAttributes.getInteger(index, 0)];
                        break;
                    } else {
                        obtainStyledAttributes.getString(index);
                        break;
                    }
                case 4:
                    obtainStyledAttributes.getInt(index, 0);
                    break;
                case 5:
                    this.f2773a = q.f(obtainStyledAttributes, index, this.f2773a);
                    break;
                case 6:
                    this.f2774b = obtainStyledAttributes.getInteger(index, this.f2774b);
                    break;
                case 7:
                    this.f2776d = obtainStyledAttributes.getFloat(index, this.f2776d);
                    break;
                case 8:
                    this.g = obtainStyledAttributes.getInteger(index, this.g);
                    break;
                case 9:
                    this.f2778f = obtainStyledAttributes.getFloat(index, this.f2778f);
                    break;
                case 10:
                    int i3 = obtainStyledAttributes.peekValue(index).type;
                    if (i3 != 1) {
                        if (i3 != 3) {
                            obtainStyledAttributes.getInteger(index, this.f2780i);
                            break;
                        } else {
                            String string = obtainStyledAttributes.getString(index);
                            this.f2779h = string;
                            if (string.indexOf("/") <= 0) {
                                break;
                            }
                        }
                    }
                    this.f2780i = obtainStyledAttributes.getResourceId(index, -1);
                    break;
            }
        }
        obtainStyledAttributes.recycle();
    }
}
