package androidx.recyclerview.widget;

import A.a;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* renamed from: androidx.recyclerview.widget.d  reason: case insensitive filesystem */
public final class C0238d {

    /* renamed from: a  reason: collision with root package name */
    public final F f3583a;

    /* renamed from: b  reason: collision with root package name */
    public final C0236c f3584b;

    /* renamed from: c  reason: collision with root package name */
    public final ArrayList f3585c;

    /* renamed from: d  reason: collision with root package name */
    public int f3586d = 0;

    /* renamed from: e  reason: collision with root package name */
    public View f3587e;

    public C0238d(F f2) {
        this.f3583a = f2;
        this.f3584b = new C0236c();
        this.f3585c = new ArrayList();
    }

    public final void a(View view, int i2, boolean z2) {
        int i3;
        F f2 = this.f3583a;
        if (i2 < 0) {
            i3 = f2.f3512c.getChildCount();
        } else {
            i3 = f(i2);
        }
        this.f3584b.e(i3, z2);
        if (z2) {
            i(view);
        }
        RecyclerView recyclerView = f2.f3512c;
        recyclerView.addView(view, i3);
        recyclerView.dispatchChildAttached(view);
    }

    public final void b(View view, int i2, ViewGroup.LayoutParams layoutParams, boolean z2) {
        int i3;
        F f2 = this.f3583a;
        if (i2 < 0) {
            i3 = f2.f3512c.getChildCount();
        } else {
            i3 = f(i2);
        }
        this.f3584b.e(i3, z2);
        if (z2) {
            i(view);
        }
        f2.getClass();
        o0 childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
        RecyclerView recyclerView = f2.f3512c;
        if (childViewHolderInt != null) {
            if (childViewHolderInt.isTmpDetached() || childViewHolderInt.shouldIgnore()) {
                if (RecyclerView.sVerboseLoggingEnabled) {
                    Log.d("RecyclerView", "reAttach " + childViewHolderInt);
                }
                childViewHolderInt.clearTmpDetachFlag();
            } else {
                StringBuilder sb = new StringBuilder("Called attach on a child which is not detached: ");
                sb.append(childViewHolderInt);
                throw new IllegalArgumentException(a.o(recyclerView, sb));
            }
        } else if (RecyclerView.sDebugAssertionsEnabled) {
            StringBuilder sb2 = new StringBuilder("No ViewHolder found for child: ");
            sb2.append(view);
            sb2.append(", index: ");
            sb2.append(i3);
            throw new IllegalArgumentException(a.o(recyclerView, sb2));
        }
        recyclerView.attachViewToParent(view, i3, layoutParams);
    }

    public final void c(int i2) {
        int f2 = f(i2);
        this.f3584b.f(f2);
        RecyclerView recyclerView = this.f3583a.f3512c;
        View childAt = recyclerView.getChildAt(f2);
        if (childAt != null) {
            o0 childViewHolderInt = RecyclerView.getChildViewHolderInt(childAt);
            if (childViewHolderInt != null) {
                if (!childViewHolderInt.isTmpDetached() || childViewHolderInt.shouldIgnore()) {
                    if (RecyclerView.sVerboseLoggingEnabled) {
                        Log.d("RecyclerView", "tmpDetach " + childViewHolderInt);
                    }
                    childViewHolderInt.addFlags(256);
                } else {
                    StringBuilder sb = new StringBuilder("called detach on an already detached child ");
                    sb.append(childViewHolderInt);
                    throw new IllegalArgumentException(a.o(recyclerView, sb));
                }
            }
        } else if (RecyclerView.sDebugAssertionsEnabled) {
            StringBuilder sb2 = new StringBuilder("No view at offset ");
            sb2.append(f2);
            throw new IllegalArgumentException(a.o(recyclerView, sb2));
        }
        recyclerView.detachViewFromParent(f2);
    }

    public final View d(int i2) {
        return this.f3583a.f3512c.getChildAt(f(i2));
    }

    public final int e() {
        return this.f3583a.f3512c.getChildCount() - this.f3585c.size();
    }

    public final int f(int i2) {
        if (i2 < 0) {
            return -1;
        }
        int childCount = this.f3583a.f3512c.getChildCount();
        int i3 = i2;
        while (i3 < childCount) {
            C0236c cVar = this.f3584b;
            int b3 = i2 - (i3 - cVar.b(i3));
            if (b3 == 0) {
                while (cVar.d(i3)) {
                    i3++;
                }
                return i3;
            }
            i3 += b3;
        }
        return -1;
    }

    public final View g(int i2) {
        return this.f3583a.f3512c.getChildAt(i2);
    }

    public final int h() {
        return this.f3583a.f3512c.getChildCount();
    }

    public final void i(View view) {
        this.f3585c.add(view);
        F f2 = this.f3583a;
        f2.getClass();
        o0 childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
        if (childViewHolderInt != null) {
            childViewHolderInt.onEnteredHiddenState(f2.f3512c);
        }
    }

    public final int j(View view) {
        int indexOfChild = this.f3583a.f3512c.indexOfChild(view);
        if (indexOfChild == -1) {
            return -1;
        }
        C0236c cVar = this.f3584b;
        if (cVar.d(indexOfChild)) {
            return -1;
        }
        return indexOfChild - cVar.b(indexOfChild);
    }

    public final boolean k(View view) {
        return this.f3585c.contains(view);
    }

    public final void l(int i2) {
        F f2 = this.f3583a;
        int i3 = this.f3586d;
        if (i3 == 1) {
            throw new IllegalStateException("Cannot call removeView(At) within removeView(At)");
        } else if (i3 != 2) {
            try {
                int f3 = f(i2);
                View childAt = f2.f3512c.getChildAt(f3);
                if (childAt == null) {
                    this.f3586d = 0;
                    this.f3587e = null;
                    return;
                }
                this.f3586d = 1;
                this.f3587e = childAt;
                if (this.f3584b.f(f3)) {
                    m(childAt);
                }
                f2.c(f3);
                this.f3586d = 0;
                this.f3587e = null;
            } catch (Throwable th) {
                this.f3586d = 0;
                this.f3587e = null;
                throw th;
            }
        } else {
            throw new IllegalStateException("Cannot call removeView(At) within removeViewIfHidden");
        }
    }

    public final void m(View view) {
        if (this.f3585c.remove(view)) {
            F f2 = this.f3583a;
            f2.getClass();
            o0 childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
            if (childViewHolderInt != null) {
                childViewHolderInt.onLeftHiddenState(f2.f3512c);
            }
        }
    }

    public final String toString() {
        return this.f3584b.toString() + ", hidden list:" + this.f3585c.size();
    }
}
