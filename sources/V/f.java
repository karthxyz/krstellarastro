package V;

import K1.C0512d;
import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import android.widget.TextView;

public final class f extends C0512d {

    /* renamed from: b  reason: collision with root package name */
    public final TextView f1803b;

    /* renamed from: c  reason: collision with root package name */
    public final d f1804c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f1805d = true;

    public f(TextView textView) {
        this.f1803b = textView;
        this.f1804c = new d(textView);
    }

    public final void D(boolean z2) {
        if (z2) {
            TextView textView = this.f1803b;
            textView.setTransformationMethod(K(textView.getTransformationMethod()));
        }
    }

    public final void E(boolean z2) {
        this.f1805d = z2;
        TextView textView = this.f1803b;
        textView.setTransformationMethod(K(textView.getTransformationMethod()));
        textView.setFilters(p(textView.getFilters()));
    }

    public final TransformationMethod K(TransformationMethod transformationMethod) {
        if (this.f1805d) {
            if (!(transformationMethod instanceof j) && !(transformationMethod instanceof PasswordTransformationMethod)) {
                return new j(transformationMethod);
            }
            return transformationMethod;
        } else if (transformationMethod instanceof j) {
            return ((j) transformationMethod).f1811a;
        } else {
            return transformationMethod;
        }
    }

    public final InputFilter[] p(InputFilter[] inputFilterArr) {
        if (!this.f1805d) {
            SparseArray sparseArray = new SparseArray(1);
            for (int i2 = 0; i2 < inputFilterArr.length; i2++) {
                InputFilter inputFilter = inputFilterArr[i2];
                if (inputFilter instanceof d) {
                    sparseArray.put(i2, inputFilter);
                }
            }
            if (sparseArray.size() == 0) {
                return inputFilterArr;
            }
            int length = inputFilterArr.length;
            InputFilter[] inputFilterArr2 = new InputFilter[(inputFilterArr.length - sparseArray.size())];
            int i3 = 0;
            for (int i4 = 0; i4 < length; i4++) {
                if (sparseArray.indexOfKey(i4) < 0) {
                    inputFilterArr2[i3] = inputFilterArr[i4];
                    i3++;
                }
            }
            return inputFilterArr2;
        }
        int length2 = inputFilterArr.length;
        int i5 = 0;
        while (true) {
            d dVar = this.f1804c;
            if (i5 >= length2) {
                InputFilter[] inputFilterArr3 = new InputFilter[(inputFilterArr.length + 1)];
                System.arraycopy(inputFilterArr, 0, inputFilterArr3, 0, length2);
                inputFilterArr3[length2] = dVar;
                return inputFilterArr3;
            } else if (inputFilterArr[i5] == dVar) {
                return inputFilterArr;
            } else {
                i5++;
            }
        }
    }

    public final boolean y() {
        return this.f1805d;
    }
}
