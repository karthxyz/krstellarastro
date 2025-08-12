package androidx.viewpager2.widget;

import C0.i;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.core.view.C0144b0;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.H;
import androidx.recyclerview.widget.P;
import androidx.viewpager2.adapter.a;
import com.google.android.gms.drive.MetadataChangeSet;
import f.O;
import java.util.ArrayList;
import java.util.WeakHashMap;
import p.C0381h;
import r0.C0392a;
import s0.C0394b;
import s0.c;
import s0.d;
import s0.e;
import s0.f;
import s0.h;
import s0.j;
import s0.k;
import s0.l;
import s0.m;
import s0.n;

public final class ViewPager2 extends ViewGroup {

    /* renamed from: A  reason: collision with root package name */
    public int f4025A;

    /* renamed from: B  reason: collision with root package name */
    public final i f4026B;

    /* renamed from: c  reason: collision with root package name */
    public final Rect f4027c = new Rect();

    /* renamed from: d  reason: collision with root package name */
    public final Rect f4028d = new Rect();

    /* renamed from: f  reason: collision with root package name */
    public final a f4029f;
    public int g;

    /* renamed from: i  reason: collision with root package name */
    public boolean f4030i;

    /* renamed from: j  reason: collision with root package name */
    public final e f4031j;

    /* renamed from: o  reason: collision with root package name */
    public final h f4032o;

    /* renamed from: p  reason: collision with root package name */
    public int f4033p;

    /* renamed from: q  reason: collision with root package name */
    public Parcelable f4034q;

    /* renamed from: r  reason: collision with root package name */
    public final m f4035r;

    /* renamed from: s  reason: collision with root package name */
    public final l f4036s;

    /* renamed from: t  reason: collision with root package name */
    public final d f4037t;

    /* renamed from: u  reason: collision with root package name */
    public final a f4038u;

    /* renamed from: v  reason: collision with root package name */
    public final O f4039v;

    /* renamed from: w  reason: collision with root package name */
    public final C0394b f4040w;

    /* renamed from: x  reason: collision with root package name */
    public P f4041x;

    /* renamed from: y  reason: collision with root package name */
    public boolean f4042y;

    /* renamed from: z  reason: collision with root package name */
    public boolean f4043z;

    /* JADX INFO: finally extract failed */
    /* JADX WARNING: type inference failed for: r4v0, types: [C0.i, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r13v2, types: [androidx.recyclerview.widget.X, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r12v18, types: [s0.b, java.lang.Object] */
    public ViewPager2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a aVar = new a();
        this.f4029f = aVar;
        this.f4030i = false;
        this.f4031j = new e(this, 0);
        this.f4033p = -1;
        this.f4041x = null;
        this.f4042y = false;
        this.f4043z = true;
        this.f4025A = -1;
        ? obj = new Object();
        obj.g = this;
        obj.f137c = new j(obj, 0);
        obj.f138d = new j(obj, 1);
        this.f4026B = obj;
        m mVar = new m(this, context);
        this.f4035r = mVar;
        WeakHashMap weakHashMap = C0144b0.f2916a;
        mVar.setId(View.generateViewId());
        this.f4035r.setDescendantFocusability(MetadataChangeSet.INDEXABLE_TEXT_SIZE_LIMIT_BYTES);
        h hVar = new h(this);
        this.f4032o = hVar;
        this.f4035r.setLayoutManager(hVar);
        this.f4035r.setScrollingTouchSlop(1);
        int[] iArr = C0392a.f5347a;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr);
        C0144b0.n(this, context, iArr, attributeSet, obtainStyledAttributes, 0);
        try {
            setOrientation(obtainStyledAttributes.getInt(0, 0));
            obtainStyledAttributes.recycle();
            this.f4035r.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            this.f4035r.addOnChildAttachStateChangeListener(new Object());
            d dVar = new d(this);
            this.f4037t = dVar;
            this.f4039v = new O((Object) dVar);
            l lVar = new l(this);
            this.f4036s = lVar;
            lVar.attachToRecyclerView(this.f4035r);
            this.f4035r.addOnScrollListener(this.f4037t);
            a aVar2 = new a();
            this.f4038u = aVar2;
            this.f4037t.f5396a = aVar2;
            f fVar = new f(this, 0);
            f fVar2 = new f(this, 1);
            ((ArrayList) aVar2.f4008b).add(fVar);
            ((ArrayList) this.f4038u.f4008b).add(fVar2);
            this.f4026B.n(this.f4035r);
            ((ArrayList) this.f4038u.f4008b).add(aVar);
            ? obj2 = new Object();
            this.f4040w = obj2;
            ((ArrayList) this.f4038u.f4008b).add(obj2);
            m mVar2 = this.f4035r;
            attachViewToParent(mVar2, 0, mVar2.getLayoutParams());
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    public final void a() {
        H adapter;
        if (this.f4033p != -1 && (adapter = getAdapter()) != null) {
            Parcelable parcelable = this.f4034q;
            if (parcelable != null) {
                if (adapter instanceof androidx.viewpager2.adapter.d) {
                    ((androidx.viewpager2.adapter.d) adapter).h(parcelable);
                }
                this.f4034q = null;
            }
            int max = Math.max(0, Math.min(this.f4033p, adapter.getItemCount() - 1));
            this.g = max;
            this.f4033p = -1;
            this.f4035r.scrollToPosition(max);
            this.f4026B.p();
        }
    }

    public final void b(int i2, boolean z2) {
        int i3;
        int i4;
        s0.i iVar;
        H adapter = getAdapter();
        boolean z3 = false;
        if (adapter == null) {
            if (this.f4033p != -1) {
                this.f4033p = Math.max(i2, 0);
            }
        } else if (adapter.getItemCount() > 0) {
            int min = Math.min(Math.max(i2, 0), adapter.getItemCount() - 1);
            int i5 = this.g;
            if (min != i5 || this.f4037t.f5401f != 0) {
                if (min != i5 || !z2) {
                    double d2 = (double) i5;
                    this.g = min;
                    this.f4026B.p();
                    d dVar = this.f4037t;
                    if (dVar.f5401f != 0) {
                        dVar.c();
                        c cVar = dVar.g;
                        d2 = ((double) cVar.f5393a) + ((double) cVar.f5394b);
                    }
                    d dVar2 = this.f4037t;
                    dVar2.getClass();
                    if (z2) {
                        i3 = 2;
                    } else {
                        i3 = 3;
                    }
                    dVar2.f5400e = i3;
                    dVar2.f5407m = false;
                    if (dVar2.f5403i != min) {
                        z3 = true;
                    }
                    dVar2.f5403i = min;
                    dVar2.a(2);
                    if (z3 && (iVar = dVar2.f5396a) != null) {
                        iVar.onPageSelected(min);
                    }
                    if (!z2) {
                        this.f4035r.scrollToPosition(min);
                        return;
                    }
                    double d3 = (double) min;
                    if (Math.abs(d3 - d2) > 3.0d) {
                        m mVar = this.f4035r;
                        if (d3 > d2) {
                            i4 = min - 3;
                        } else {
                            i4 = min + 3;
                        }
                        mVar.scrollToPosition(i4);
                        m mVar2 = this.f4035r;
                        mVar2.post(new H.a(min, mVar2));
                        return;
                    }
                    this.f4035r.smoothScrollToPosition(min);
                }
            }
        }
    }

    public final void c() {
        l lVar = this.f4036s;
        if (lVar != null) {
            View findSnapView = lVar.findSnapView(this.f4032o);
            if (findSnapView != null) {
                int position = this.f4032o.getPosition(findSnapView);
                if (position != this.g && getScrollState() == 0) {
                    this.f4038u.onPageSelected(position);
                }
                this.f4030i = false;
                return;
            }
            return;
        }
        throw new IllegalStateException("Design assumption violated.");
    }

    public final boolean canScrollHorizontally(int i2) {
        return this.f4035r.canScrollHorizontally(i2);
    }

    public final boolean canScrollVertically(int i2) {
        return this.f4035r.canScrollVertically(i2);
    }

    public final void dispatchRestoreInstanceState(SparseArray sparseArray) {
        Parcelable parcelable = (Parcelable) sparseArray.get(getId());
        if (parcelable instanceof n) {
            int i2 = ((n) parcelable).f5417c;
            sparseArray.put(this.f4035r.getId(), (Parcelable) sparseArray.get(i2));
            sparseArray.remove(i2);
        }
        super.dispatchRestoreInstanceState(sparseArray);
        a();
    }

    public CharSequence getAccessibilityClassName() {
        this.f4026B.getClass();
        this.f4026B.getClass();
        return "androidx.viewpager.widget.ViewPager";
    }

    public H getAdapter() {
        return this.f4035r.getAdapter();
    }

    public int getCurrentItem() {
        return this.g;
    }

    public int getItemDecorationCount() {
        return this.f4035r.getItemDecorationCount();
    }

    public int getOffscreenPageLimit() {
        return this.f4025A;
    }

    public int getOrientation() {
        return this.f4032o.getOrientation() == 1 ? 1 : 0;
    }

    public int getPageSize() {
        int height;
        int paddingBottom;
        m mVar = this.f4035r;
        if (getOrientation() == 0) {
            height = mVar.getWidth() - mVar.getPaddingLeft();
            paddingBottom = mVar.getPaddingRight();
        } else {
            height = mVar.getHeight() - mVar.getPaddingTop();
            paddingBottom = mVar.getPaddingBottom();
        }
        return height - paddingBottom;
    }

    public int getScrollState() {
        return this.f4037t.f5401f;
    }

    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        int i2;
        int i3;
        int itemCount;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        ViewPager2 viewPager2 = (ViewPager2) this.f4026B.g;
        if (viewPager2.getAdapter() == null) {
            i3 = 0;
            i2 = 0;
        } else if (viewPager2.getOrientation() == 1) {
            i3 = viewPager2.getAdapter().getItemCount();
            i2 = 1;
        } else {
            i2 = viewPager2.getAdapter().getItemCount();
            i3 = 1;
        }
        accessibilityNodeInfo.setCollectionInfo((AccessibilityNodeInfo.CollectionInfo) K.j.a(i3, i2, 0, false).f1683a);
        H adapter = viewPager2.getAdapter();
        if (adapter != null && (itemCount = adapter.getItemCount()) != 0 && viewPager2.f4043z) {
            if (viewPager2.g > 0) {
                accessibilityNodeInfo.addAction(8192);
            }
            if (viewPager2.g < itemCount - 1) {
                accessibilityNodeInfo.addAction(4096);
            }
            accessibilityNodeInfo.setScrollable(true);
        }
    }

    public final void onLayout(boolean z2, int i2, int i3, int i4, int i5) {
        int measuredWidth = this.f4035r.getMeasuredWidth();
        int measuredHeight = this.f4035r.getMeasuredHeight();
        int paddingLeft = getPaddingLeft();
        Rect rect = this.f4027c;
        rect.left = paddingLeft;
        rect.right = (i4 - i2) - getPaddingRight();
        rect.top = getPaddingTop();
        rect.bottom = (i5 - i3) - getPaddingBottom();
        Rect rect2 = this.f4028d;
        Gravity.apply(8388659, measuredWidth, measuredHeight, rect, rect2);
        this.f4035r.layout(rect2.left, rect2.top, rect2.right, rect2.bottom);
        if (this.f4030i) {
            c();
        }
    }

    public final void onMeasure(int i2, int i3) {
        measureChild(this.f4035r, i2, i3);
        int measuredWidth = this.f4035r.getMeasuredWidth();
        int measuredHeight = this.f4035r.getMeasuredHeight();
        int measuredState = this.f4035r.getMeasuredState();
        int paddingRight = getPaddingRight() + getPaddingLeft() + measuredWidth;
        int paddingTop = getPaddingTop();
        setMeasuredDimension(View.resolveSizeAndState(Math.max(paddingRight, getSuggestedMinimumWidth()), i2, measuredState), View.resolveSizeAndState(Math.max(getPaddingBottom() + paddingTop + measuredHeight, getSuggestedMinimumHeight()), i3, measuredState << 16));
    }

    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof n)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        n nVar = (n) parcelable;
        super.onRestoreInstanceState(nVar.getSuperState());
        this.f4033p = nVar.f5418d;
        this.f4034q = nVar.f5419f;
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [android.view.View$BaseSavedState, android.os.Parcelable, s0.n] */
    public final Parcelable onSaveInstanceState() {
        ? baseSavedState = new View.BaseSavedState(super.onSaveInstanceState());
        baseSavedState.f5417c = this.f4035r.getId();
        int i2 = this.f4033p;
        if (i2 == -1) {
            i2 = this.g;
        }
        baseSavedState.f5418d = i2;
        Parcelable parcelable = this.f4034q;
        if (parcelable != null) {
            baseSavedState.f5419f = parcelable;
        } else {
            H adapter = this.f4035r.getAdapter();
            if (adapter instanceof androidx.viewpager2.adapter.d) {
                androidx.viewpager2.adapter.d dVar = (androidx.viewpager2.adapter.d) adapter;
                dVar.getClass();
                C0381h hVar = dVar.f4018c;
                int x2 = hVar.x();
                C0381h hVar2 = dVar.f4019d;
                Bundle bundle = new Bundle(hVar2.x() + x2);
                for (int i3 = 0; i3 < hVar.x(); i3++) {
                    long u2 = hVar.u(i3);
                    Fragment fragment = (Fragment) hVar.r(u2);
                    if (fragment != null && fragment.isAdded()) {
                        dVar.f4017b.Q(bundle, "f#" + u2, fragment);
                    }
                }
                for (int i4 = 0; i4 < hVar2.x(); i4++) {
                    long u3 = hVar2.u(i4);
                    if (dVar.b(u3)) {
                        bundle.putParcelable("s#" + u3, (Parcelable) hVar2.r(u3));
                    }
                }
                baseSavedState.f5419f = bundle;
            }
        }
        return baseSavedState;
    }

    public final void onViewAdded(View view) {
        throw new IllegalStateException("ViewPager2 does not support direct child views");
    }

    public final boolean performAccessibilityAction(int i2, Bundle bundle) {
        int i3;
        this.f4026B.getClass();
        if (i2 != 8192 && i2 != 4096) {
            return super.performAccessibilityAction(i2, bundle);
        }
        i iVar = this.f4026B;
        iVar.getClass();
        if (i2 == 8192 || i2 == 4096) {
            ViewPager2 viewPager2 = (ViewPager2) iVar.g;
            if (i2 == 8192) {
                i3 = viewPager2.getCurrentItem() - 1;
            } else {
                i3 = viewPager2.getCurrentItem() + 1;
            }
            if (viewPager2.f4043z) {
                viewPager2.b(i3, true);
            }
            return true;
        }
        throw new IllegalStateException();
    }

    public void setAdapter(H h2) {
        H adapter = this.f4035r.getAdapter();
        i iVar = this.f4026B;
        if (adapter != null) {
            adapter.unregisterAdapterDataObserver((e) iVar.f139f);
        } else {
            iVar.getClass();
        }
        e eVar = this.f4031j;
        if (adapter != null) {
            adapter.unregisterAdapterDataObserver(eVar);
        }
        this.f4035r.setAdapter(h2);
        this.g = 0;
        a();
        i iVar2 = this.f4026B;
        iVar2.p();
        if (h2 != null) {
            h2.registerAdapterDataObserver((e) iVar2.f139f);
        }
        if (h2 != null) {
            h2.registerAdapterDataObserver(eVar);
        }
    }

    public void setCurrentItem(int i2) {
        if (!((d) this.f4039v.f4755a).f5407m) {
            b(i2, true);
            return;
        }
        throw new IllegalStateException("Cannot change current item when ViewPager2 is fake dragging");
    }

    public void setLayoutDirection(int i2) {
        super.setLayoutDirection(i2);
        this.f4026B.p();
    }

    public void setOffscreenPageLimit(int i2) {
        if (i2 >= 1 || i2 == -1) {
            this.f4025A = i2;
            this.f4035r.requestLayout();
            return;
        }
        throw new IllegalArgumentException("Offscreen page limit must be OFFSCREEN_PAGE_LIMIT_DEFAULT or a number > 0");
    }

    public void setOrientation(int i2) {
        this.f4032o.setOrientation(i2);
        this.f4026B.p();
    }

    public void setPageTransformer(k kVar) {
        boolean z2 = this.f4042y;
        if (kVar != null) {
            if (!z2) {
                this.f4041x = this.f4035r.getItemAnimator();
                this.f4042y = true;
            }
            this.f4035r.setItemAnimator((P) null);
        } else if (z2) {
            this.f4035r.setItemAnimator(this.f4041x);
            this.f4041x = null;
            this.f4042y = false;
        }
        this.f4040w.getClass();
        if (kVar != null) {
            this.f4040w.getClass();
            this.f4040w.getClass();
        }
    }

    public void setUserInputEnabled(boolean z2) {
        this.f4043z = z2;
        this.f4026B.p();
    }
}
