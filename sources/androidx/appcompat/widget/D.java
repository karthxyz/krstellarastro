package androidx.appcompat.widget;

import C.j;
import K1.C0512d;
import android.content.res.TypedArray;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.TextView;
import e.C0310a;

public final class D {

    /* renamed from: a  reason: collision with root package name */
    public final TextView f2268a;

    /* renamed from: b  reason: collision with root package name */
    public final j f2269b;

    public D(TextView textView) {
        this.f2268a = textView;
        this.f2269b = new j(textView);
    }

    public final InputFilter[] a(InputFilter[] inputFilterArr) {
        return ((C0512d) this.f2269b.f101d).p(inputFilterArr);
    }

    public final boolean b() {
        return ((C0512d) this.f2269b.f101d).y();
    }

    /* JADX INFO: finally extract failed */
    public final void c(AttributeSet attributeSet, int i2) {
        TypedArray obtainStyledAttributes = this.f2268a.getContext().obtainStyledAttributes(attributeSet, C0310a.f4614i, i2, 0);
        try {
            boolean z2 = true;
            if (obtainStyledAttributes.hasValue(14)) {
                z2 = obtainStyledAttributes.getBoolean(14, true);
            }
            obtainStyledAttributes.recycle();
            e(z2);
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    public final void d(boolean z2) {
        ((C0512d) this.f2269b.f101d).D(z2);
    }

    public final void e(boolean z2) {
        ((C0512d) this.f2269b.f101d).E(z2);
    }
}
