package androidx.recyclerview.widget;

public abstract class J {
    public abstract void onChanged();

    public abstract void onItemRangeChanged(int i2, int i3, Object obj);

    public abstract void onItemRangeInserted(int i2, int i3);

    public abstract void onItemRangeMoved(int i2, int i3, int i4);

    public abstract void onItemRangeRemoved(int i2, int i3);

    public void onStateRestorationPolicyChanged() {
    }
}
