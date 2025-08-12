package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.ViewGroup;

public final class i {

    /* renamed from: a  reason: collision with root package name */
    public final float f2680a = Float.NaN;

    /* renamed from: b  reason: collision with root package name */
    public final float f2681b = Float.NaN;

    /* renamed from: c  reason: collision with root package name */
    public final float f2682c = Float.NaN;

    /* renamed from: d  reason: collision with root package name */
    public final float f2683d = Float.NaN;

    /* renamed from: e  reason: collision with root package name */
    public final int f2684e = -1;

    /* renamed from: f  reason: collision with root package name */
    public final q f2685f;

    public i(Context context, XmlResourceParser xmlResourceParser) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), u.f2812j);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i2 = 0; i2 < indexCount; i2++) {
            int index = obtainStyledAttributes.getIndex(i2);
            if (index == 0) {
                int resourceId = obtainStyledAttributes.getResourceId(index, this.f2684e);
                this.f2684e = resourceId;
                String resourceTypeName = context.getResources().getResourceTypeName(resourceId);
                context.getResources().getResourceName(resourceId);
                if ("layout".equals(resourceTypeName)) {
                    q qVar = new q();
                    this.f2685f = qVar;
                    qVar.b((ConstraintLayout) LayoutInflater.from(context).inflate(resourceId, (ViewGroup) null));
                }
            } else if (index == 1) {
                this.f2683d = obtainStyledAttributes.getDimension(index, this.f2683d);
            } else if (index == 2) {
                this.f2681b = obtainStyledAttributes.getDimension(index, this.f2681b);
            } else if (index == 3) {
                this.f2682c = obtainStyledAttributes.getDimension(index, this.f2682c);
            } else if (index == 4) {
                this.f2680a = obtainStyledAttributes.getDimension(index, this.f2680a);
            } else {
                Log.v("ConstraintLayoutStates", "Unknown tag");
            }
        }
        obtainStyledAttributes.recycle();
    }

    public final boolean a(float f2, float f3) {
        float f4 = this.f2680a;
        if (!Float.isNaN(f4) && f2 < f4) {
            return false;
        }
        float f5 = this.f2681b;
        if (!Float.isNaN(f5) && f3 < f5) {
            return false;
        }
        float f6 = this.f2682c;
        if (!Float.isNaN(f6) && f2 > f6) {
            return false;
        }
        float f7 = this.f2683d;
        return Float.isNaN(f7) || f3 <= f7;
    }
}
