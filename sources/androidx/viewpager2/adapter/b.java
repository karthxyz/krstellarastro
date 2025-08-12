package androidx.viewpager2.adapter;

import androidx.recyclerview.widget.J;

public final class b extends J {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ c f4009a;

    public b(c cVar) {
        this.f4009a = cVar;
    }

    public final void onChanged() {
        this.f4009a.b(true);
    }

    public final void onItemRangeChanged(int i2, int i3, Object obj) {
        onChanged();
    }

    public final void onItemRangeInserted(int i2, int i3) {
        onChanged();
    }

    public final void onItemRangeMoved(int i2, int i3, int i4) {
        onChanged();
    }

    public final void onItemRangeRemoved(int i2, int i3) {
        onChanged();
    }
}
