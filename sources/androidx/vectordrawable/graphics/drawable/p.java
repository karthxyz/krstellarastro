package androidx.vectordrawable.graphics.drawable;

import C.i;
import a.C0073a;

public abstract class p extends o {

    /* renamed from: a  reason: collision with root package name */
    public i[] f3915a = null;

    /* renamed from: b  reason: collision with root package name */
    public String f3916b;

    /* renamed from: c  reason: collision with root package name */
    public int f3917c = 0;

    /* renamed from: d  reason: collision with root package name */
    public final int f3918d;

    public p() {
    }

    public i[] getPathData() {
        return this.f3915a;
    }

    public String getPathName() {
        return this.f3916b;
    }

    public void setPathData(i[] iVarArr) {
        if (!C0073a.d(this.f3915a, iVarArr)) {
            this.f3915a = C0073a.m(iVarArr);
            return;
        }
        i[] iVarArr2 = this.f3915a;
        for (int i2 = 0; i2 < iVarArr.length; i2++) {
            iVarArr2[i2].f98a = iVarArr[i2].f98a;
            int i3 = 0;
            while (true) {
                float[] fArr = iVarArr[i2].f99b;
                if (i3 >= fArr.length) {
                    break;
                }
                iVarArr2[i2].f99b[i3] = fArr[i3];
                i3++;
            }
        }
    }

    public p(p pVar) {
        this.f3916b = pVar.f3916b;
        this.f3918d = pVar.f3918d;
        this.f3915a = C0073a.m(pVar.f3915a);
    }
}
