package androidx.recyclerview.widget;

import java.util.Arrays;

/* renamed from: androidx.recyclerview.widget.q  reason: case insensitive filesystem */
public final class C0252q implements T {

    /* renamed from: a  reason: collision with root package name */
    public int f3698a;

    /* renamed from: b  reason: collision with root package name */
    public int f3699b;

    /* renamed from: c  reason: collision with root package name */
    public int[] f3700c;

    /* renamed from: d  reason: collision with root package name */
    public int f3701d;

    public final void a(int i2, int i3) {
        if (i2 < 0) {
            throw new IllegalArgumentException("Layout positions must be non-negative");
        } else if (i3 >= 0) {
            int i4 = this.f3701d;
            int i5 = i4 * 2;
            int[] iArr = this.f3700c;
            if (iArr == null) {
                int[] iArr2 = new int[4];
                this.f3700c = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i5 >= iArr.length) {
                int[] iArr3 = new int[(i4 * 4)];
                this.f3700c = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            }
            int[] iArr4 = this.f3700c;
            iArr4[i5] = i2;
            iArr4[i5 + 1] = i3;
            this.f3701d++;
        } else {
            throw new IllegalArgumentException("Pixel distance must be non-negative");
        }
    }

    public final void b(RecyclerView recyclerView, boolean z2) {
        this.f3701d = 0;
        int[] iArr = this.f3700c;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
        V v2 = recyclerView.mLayout;
        if (recyclerView.mAdapter != null && v2 != null && v2.isItemPrefetchEnabled()) {
            if (z2) {
                if (!recyclerView.mAdapterHelper.g()) {
                    v2.collectInitialPrefetchPositions(recyclerView.mAdapter.getItemCount(), this);
                }
            } else if (!recyclerView.hasPendingAdapterUpdates()) {
                v2.collectAdjacentPrefetchPositions(this.f3698a, this.f3699b, recyclerView.mState, this);
            }
            int i2 = this.f3701d;
            if (i2 > v2.mPrefetchMaxCountObserved) {
                v2.mPrefetchMaxCountObserved = i2;
                v2.mPrefetchMaxObservedInInitialPrefetch = z2;
                recyclerView.mRecycler.n();
            }
        }
    }
}
