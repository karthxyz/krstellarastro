package androidx.vectordrawable.graphics.drawable;

import a.C0073a;
import android.animation.TypeEvaluator;

public final class i implements TypeEvaluator {

    /* renamed from: a  reason: collision with root package name */
    public C.i[] f3892a;

    public final Object evaluate(float f2, Object obj, Object obj2) {
        C.i[] iVarArr = (C.i[]) obj;
        C.i[] iVarArr2 = (C.i[]) obj2;
        if (C0073a.d(iVarArr, iVarArr2)) {
            if (!C0073a.d(this.f3892a, iVarArr)) {
                this.f3892a = C0073a.m(iVarArr);
            }
            for (int i2 = 0; i2 < iVarArr.length; i2++) {
                C.i iVar = this.f3892a[i2];
                C.i iVar2 = iVarArr[i2];
                C.i iVar3 = iVarArr2[i2];
                iVar.getClass();
                iVar.f98a = iVar2.f98a;
                int i3 = 0;
                while (true) {
                    float[] fArr = iVar2.f99b;
                    if (i3 >= fArr.length) {
                        break;
                    }
                    iVar.f99b[i3] = (iVar3.f99b[i3] * f2) + ((1.0f - f2) * fArr[i3]);
                    i3++;
                }
            }
            return this.f3892a;
        }
        throw new IllegalArgumentException("Can't interpolate between two incompatible pathData");
    }
}
