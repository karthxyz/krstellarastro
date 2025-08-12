package androidx.recyclerview.widget;

import G.o;
import android.database.Observable;
import android.os.Trace;
import android.view.ViewGroup;
import java.util.List;

public abstract class H {
    private boolean mHasStableIds = false;
    private final I mObservable = new Observable();
    private G mStateRestorationPolicy = G.f3513c;

    public final void bindViewHolder(o0 o0Var, int i2) {
        boolean z2 = o0Var.mBindingAdapter == null;
        if (z2) {
            o0Var.mPosition = i2;
            if (hasStableIds()) {
                o0Var.mItemId = getItemId(i2);
            }
            o0Var.setFlags(1, 519);
            if (o.a()) {
                Trace.beginSection(String.format("RV onBindViewHolder type=0x%X", new Object[]{Integer.valueOf(o0Var.mItemViewType)}));
            }
        }
        o0Var.mBindingAdapter = this;
        if (RecyclerView.sDebugAssertionsEnabled) {
            if (o0Var.itemView.getParent() == null && o0Var.itemView.isAttachedToWindow() != o0Var.isTmpDetached()) {
                throw new IllegalStateException("Temp-detached state out of sync with reality. holder.isTmpDetached(): " + o0Var.isTmpDetached() + ", attached to window: " + o0Var.itemView.isAttachedToWindow() + ", holder: " + o0Var);
            } else if (o0Var.itemView.getParent() == null && o0Var.itemView.isAttachedToWindow()) {
                throw new IllegalStateException("Attempting to bind attached holder with no parent (AKA temp detached): " + o0Var);
            }
        }
        onBindViewHolder(o0Var, i2, o0Var.getUnmodifiedPayloads());
        if (z2) {
            o0Var.clearPayload();
            ViewGroup.LayoutParams layoutParams = o0Var.itemView.getLayoutParams();
            if (layoutParams instanceof W) {
                ((W) layoutParams).f3562c = true;
            }
            Trace.endSection();
        }
    }

    public boolean canRestoreState() {
        int ordinal = this.mStateRestorationPolicy.ordinal();
        return ordinal != 1 ? ordinal != 2 : getItemCount() > 0;
    }

    public final o0 createViewHolder(ViewGroup viewGroup, int i2) {
        try {
            if (o.a()) {
                Trace.beginSection(String.format("RV onCreateViewHolder type=0x%X", new Object[]{Integer.valueOf(i2)}));
            }
            o0 onCreateViewHolder = onCreateViewHolder(viewGroup, i2);
            if (onCreateViewHolder.itemView.getParent() == null) {
                onCreateViewHolder.mItemViewType = i2;
                Trace.endSection();
                return onCreateViewHolder;
            }
            throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    public int findRelativeAdapterPositionIn(H h2, o0 o0Var, int i2) {
        if (h2 == this) {
            return i2;
        }
        return -1;
    }

    public abstract int getItemCount();

    public long getItemId(int i2) {
        return -1;
    }

    public int getItemViewType(int i2) {
        return 0;
    }

    public final G getStateRestorationPolicy() {
        return this.mStateRestorationPolicy;
    }

    public final boolean hasObservers() {
        return this.mObservable.a();
    }

    public final boolean hasStableIds() {
        return this.mHasStableIds;
    }

    public final void notifyDataSetChanged() {
        this.mObservable.b();
    }

    public final void notifyItemChanged(int i2) {
        this.mObservable.d(i2, 1, (Object) null);
    }

    public final void notifyItemInserted(int i2) {
        this.mObservable.e(i2, 1);
    }

    public final void notifyItemMoved(int i2, int i3) {
        this.mObservable.c(i2, i3);
    }

    public final void notifyItemRangeChanged(int i2, int i3) {
        this.mObservable.d(i2, i3, (Object) null);
    }

    public final void notifyItemRangeInserted(int i2, int i3) {
        this.mObservable.e(i2, i3);
    }

    public final void notifyItemRangeRemoved(int i2, int i3) {
        this.mObservable.f(i2, i3);
    }

    public final void notifyItemRemoved(int i2) {
        this.mObservable.f(i2, 1);
    }

    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
    }

    public abstract void onBindViewHolder(o0 o0Var, int i2);

    public void onBindViewHolder(o0 o0Var, int i2, List<Object> list) {
        onBindViewHolder(o0Var, i2);
    }

    public abstract o0 onCreateViewHolder(ViewGroup viewGroup, int i2);

    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
    }

    public boolean onFailedToRecycleView(o0 o0Var) {
        return false;
    }

    public void onViewAttachedToWindow(o0 o0Var) {
    }

    public void onViewDetachedFromWindow(o0 o0Var) {
    }

    public void onViewRecycled(o0 o0Var) {
    }

    public void registerAdapterDataObserver(J j2) {
        this.mObservable.registerObserver(j2);
    }

    public void setHasStableIds(boolean z2) {
        if (!hasObservers()) {
            this.mHasStableIds = z2;
            return;
        }
        throw new IllegalStateException("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
    }

    public void setStateRestorationPolicy(G g) {
        this.mStateRestorationPolicy = g;
        this.mObservable.g();
    }

    public void unregisterAdapterDataObserver(J j2) {
        this.mObservable.unregisterObserver(j2);
    }

    public final void notifyItemChanged(int i2, Object obj) {
        this.mObservable.d(i2, 1, obj);
    }

    public final void notifyItemRangeChanged(int i2, int i3, Object obj) {
        this.mObservable.d(i2, i3, obj);
    }
}
