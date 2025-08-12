package V;

import K1.C0512d;
import android.text.InputFilter;
import android.text.method.TransformationMethod;
import android.widget.TextView;
import androidx.emoji2.text.j;

public final class g extends C0512d {

    /* renamed from: b  reason: collision with root package name */
    public final f f1806b;

    public g(TextView textView) {
        this.f1806b = new f(textView);
    }

    public final void D(boolean z2) {
        boolean z3;
        if (j.f3097k != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!(!z3)) {
            this.f1806b.D(z2);
        }
    }

    public final void E(boolean z2) {
        boolean z3;
        if (j.f3097k != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        boolean z4 = !z3;
        f fVar = this.f1806b;
        if (z4) {
            fVar.f1805d = z2;
        } else {
            fVar.E(z2);
        }
    }

    public final TransformationMethod K(TransformationMethod transformationMethod) {
        boolean z2;
        if (j.f3097k != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            return transformationMethod;
        }
        return this.f1806b.K(transformationMethod);
    }

    public final InputFilter[] p(InputFilter[] inputFilterArr) {
        boolean z2;
        if (j.f3097k != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            return inputFilterArr;
        }
        return this.f1806b.p(inputFilterArr);
    }

    public final boolean y() {
        return this.f1806b.f1805d;
    }
}
