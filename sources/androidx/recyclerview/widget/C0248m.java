package androidx.recyclerview.widget;

/* renamed from: androidx.recyclerview.widget.m  reason: case insensitive filesystem */
public final class C0248m extends C0233a0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0251p f3658a;

    public C0248m(C0251p pVar) {
        this.f3658a = pVar;
    }

    public final void onScrolled(RecyclerView recyclerView, int i2, int i3) {
        boolean z2;
        boolean z3;
        int computeHorizontalScrollOffset = recyclerView.computeHorizontalScrollOffset();
        int computeVerticalScrollOffset = recyclerView.computeVerticalScrollOffset();
        C0251p pVar = this.f3658a;
        int computeVerticalScrollRange = pVar.f3688s.computeVerticalScrollRange();
        int i4 = pVar.f3687r;
        int i5 = computeVerticalScrollRange - i4;
        int i6 = pVar.f3672a;
        if (i5 <= 0 || i4 < i6) {
            z2 = false;
        } else {
            z2 = true;
        }
        pVar.f3689t = z2;
        int computeHorizontalScrollRange = pVar.f3688s.computeHorizontalScrollRange();
        int i7 = pVar.f3686q;
        if (computeHorizontalScrollRange - i7 <= 0 || i7 < i6) {
            z3 = false;
        } else {
            z3 = true;
        }
        pVar.f3690u = z3;
        boolean z4 = pVar.f3689t;
        if (z4 || z3) {
            if (z4) {
                float f2 = (float) i4;
                pVar.f3682l = (int) ((((f2 / 2.0f) + ((float) computeVerticalScrollOffset)) * f2) / ((float) computeVerticalScrollRange));
                pVar.f3681k = Math.min(i4, (i4 * i4) / computeVerticalScrollRange);
            }
            if (pVar.f3690u) {
                float f3 = (float) computeHorizontalScrollOffset;
                float f4 = (float) i7;
                pVar.f3684o = (int) ((((f4 / 2.0f) + f3) * f4) / ((float) computeHorizontalScrollRange));
                pVar.n = Math.min(i7, (i7 * i7) / computeHorizontalScrollRange);
            }
            int i8 = pVar.f3691v;
            if (i8 == 0 || i8 == 1) {
                pVar.d(1);
            }
        } else if (pVar.f3691v != 0) {
            pVar.d(0);
        }
    }
}
