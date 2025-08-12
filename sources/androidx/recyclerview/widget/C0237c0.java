package androidx.recyclerview.widget;

import android.util.SparseArray;
import java.util.Set;

/* renamed from: androidx.recyclerview.widget.c0  reason: case insensitive filesystem */
public final class C0237c0 {

    /* renamed from: a  reason: collision with root package name */
    public SparseArray f3580a;

    /* renamed from: b  reason: collision with root package name */
    public int f3581b;

    /* renamed from: c  reason: collision with root package name */
    public Set f3582c;

    public final C0235b0 a(int i2) {
        SparseArray sparseArray = this.f3580a;
        C0235b0 b0Var = (C0235b0) sparseArray.get(i2);
        if (b0Var != null) {
            return b0Var;
        }
        C0235b0 b0Var2 = new C0235b0();
        sparseArray.put(i2, b0Var2);
        return b0Var2;
    }
}
