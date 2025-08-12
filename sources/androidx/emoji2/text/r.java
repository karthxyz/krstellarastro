package androidx.emoji2.text;

import android.util.SparseArray;

public final class r {

    /* renamed from: a  reason: collision with root package name */
    public final SparseArray f3126a;

    /* renamed from: b  reason: collision with root package name */
    public u f3127b;

    public r(int i2) {
        this.f3126a = new SparseArray(i2);
    }

    public final void a(u uVar, int i2, int i3) {
        r rVar;
        int a3 = uVar.a(i2);
        SparseArray sparseArray = this.f3126a;
        if (sparseArray == null) {
            rVar = null;
        } else {
            rVar = (r) sparseArray.get(a3);
        }
        if (rVar == null) {
            rVar = new r(1);
            sparseArray.put(uVar.a(i2), rVar);
        }
        if (i3 > i2) {
            rVar.a(uVar, i2 + 1, i3);
        } else {
            rVar.f3127b = uVar;
        }
    }
}
