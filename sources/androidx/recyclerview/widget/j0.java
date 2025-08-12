package androidx.recyclerview.widget;

import android.graphics.PointF;
import android.util.Log;
import android.view.View;

public abstract class j0 {
    private V mLayoutManager;
    private boolean mPendingInitialRun;
    private RecyclerView mRecyclerView;
    private final h0 mRecyclingAction;
    private boolean mRunning;
    private boolean mStarted;
    private int mTargetPosition = -1;
    private View mTargetView;

    /* JADX WARNING: type inference failed for: r1v0, types: [androidx.recyclerview.widget.h0, java.lang.Object] */
    public j0() {
        ? obj = new Object();
        obj.f3619d = -1;
        obj.f3621f = false;
        obj.g = 0;
        obj.f3616a = 0;
        obj.f3617b = 0;
        obj.f3618c = Integer.MIN_VALUE;
        obj.f3620e = null;
        this.mRecyclingAction = obj;
    }

    public PointF computeScrollVectorForPosition(int i2) {
        V layoutManager = getLayoutManager();
        if (layoutManager instanceof i0) {
            return ((i0) layoutManager).computeScrollVectorForPosition(i2);
        }
        Log.w("RecyclerView", "You should override computeScrollVectorForPosition when the LayoutManager does not implement " + i0.class.getCanonicalName());
        return null;
    }

    public View findViewByPosition(int i2) {
        return this.mRecyclerView.mLayout.findViewByPosition(i2);
    }

    public int getChildCount() {
        return this.mRecyclerView.mLayout.getChildCount();
    }

    public int getChildPosition(View view) {
        return this.mRecyclerView.getChildLayoutPosition(view);
    }

    public V getLayoutManager() {
        return this.mLayoutManager;
    }

    public int getTargetPosition() {
        return this.mTargetPosition;
    }

    @Deprecated
    public void instantScrollToPosition(int i2) {
        this.mRecyclerView.scrollToPosition(i2);
    }

    public boolean isPendingInitialRun() {
        return this.mPendingInitialRun;
    }

    public boolean isRunning() {
        return this.mRunning;
    }

    public void normalize(PointF pointF) {
        float f2 = pointF.x;
        float f3 = pointF.y;
        float sqrt = (float) Math.sqrt((double) ((f3 * f3) + (f2 * f2)));
        pointF.x /= sqrt;
        pointF.y /= sqrt;
    }

    public void onAnimation(int i2, int i3) {
        PointF computeScrollVectorForPosition;
        RecyclerView recyclerView = this.mRecyclerView;
        if (this.mTargetPosition == -1 || recyclerView == null) {
            stop();
        }
        if (this.mPendingInitialRun && this.mTargetView == null && this.mLayoutManager != null && (computeScrollVectorForPosition = computeScrollVectorForPosition(this.mTargetPosition)) != null) {
            float f2 = computeScrollVectorForPosition.x;
            if (!(f2 == 0.0f && computeScrollVectorForPosition.y == 0.0f)) {
                recyclerView.scrollStep((int) Math.signum(f2), (int) Math.signum(computeScrollVectorForPosition.y), (int[]) null);
            }
        }
        boolean z2 = false;
        this.mPendingInitialRun = false;
        View view = this.mTargetView;
        if (view != null) {
            if (getChildPosition(view) == this.mTargetPosition) {
                onTargetFound(this.mTargetView, recyclerView.mState, this.mRecyclingAction);
                this.mRecyclingAction.a(recyclerView);
                stop();
            } else {
                Log.e("RecyclerView", "Passed over target position while smooth scrolling.");
                this.mTargetView = null;
            }
        }
        if (this.mRunning) {
            onSeekTargetStep(i2, i3, recyclerView.mState, this.mRecyclingAction);
            h0 h0Var = this.mRecyclingAction;
            if (h0Var.f3619d >= 0) {
                z2 = true;
            }
            h0Var.a(recyclerView);
            if (z2 && this.mRunning) {
                this.mPendingInitialRun = true;
                recyclerView.mViewFlinger.b();
            }
        }
    }

    public void onChildAttachedToWindow(View view) {
        if (getChildPosition(view) == getTargetPosition()) {
            this.mTargetView = view;
            if (RecyclerView.sVerboseLoggingEnabled) {
                Log.d("RecyclerView", "smooth scroll target view has been attached");
            }
        }
    }

    public abstract void onSeekTargetStep(int i2, int i3, k0 k0Var, h0 h0Var);

    public abstract void onStart();

    public abstract void onStop();

    public abstract void onTargetFound(View view, k0 k0Var, h0 h0Var);

    public void setTargetPosition(int i2) {
        this.mTargetPosition = i2;
    }

    public void start(RecyclerView recyclerView, V v2) {
        n0 n0Var = recyclerView.mViewFlinger;
        n0Var.f3666o.removeCallbacks(n0Var);
        n0Var.f3663f.abortAnimation();
        if (this.mStarted) {
            Log.w("RecyclerView", "An instance of " + getClass().getSimpleName() + " was started more than once. Each instance of" + getClass().getSimpleName() + " is intended to only be used once. You should create a new instance for each use.");
        }
        this.mRecyclerView = recyclerView;
        this.mLayoutManager = v2;
        int i2 = this.mTargetPosition;
        if (i2 != -1) {
            recyclerView.mState.f3644a = i2;
            this.mRunning = true;
            this.mPendingInitialRun = true;
            this.mTargetView = findViewByPosition(getTargetPosition());
            onStart();
            this.mRecyclerView.mViewFlinger.b();
            this.mStarted = true;
            return;
        }
        throw new IllegalArgumentException("Invalid target position");
    }

    public final void stop() {
        if (this.mRunning) {
            this.mRunning = false;
            onStop();
            this.mRecyclerView.mState.f3644a = -1;
            this.mTargetView = null;
            this.mTargetPosition = -1;
            this.mPendingInitialRun = false;
            this.mLayoutManager.onSmoothScrollerStopped(this);
            this.mLayoutManager = null;
            this.mRecyclerView = null;
        }
    }
}
