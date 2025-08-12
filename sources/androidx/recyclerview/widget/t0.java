package androidx.recyclerview.widget;

import java.util.Arrays;

public final class t0 {

    /* renamed from: a  reason: collision with root package name */
    public int f3716a;

    /* renamed from: b  reason: collision with root package name */
    public int f3717b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f3718c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f3719d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f3720e;

    /* renamed from: f  reason: collision with root package name */
    public int[] f3721f;
    public final /* synthetic */ StaggeredGridLayoutManager g;

    public t0(StaggeredGridLayoutManager staggeredGridLayoutManager) {
        this.g = staggeredGridLayoutManager;
        a();
    }

    public final void a() {
        this.f3716a = -1;
        this.f3717b = Integer.MIN_VALUE;
        this.f3718c = false;
        this.f3719d = false;
        this.f3720e = false;
        int[] iArr = this.f3721f;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
    }
}
