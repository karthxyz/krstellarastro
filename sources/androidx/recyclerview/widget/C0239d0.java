package androidx.recyclerview.widget;

import android.support.v4.media.session.b;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.C0143b;
import androidx.core.view.C0144b0;
import com.google.common.math.a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Set;

/* renamed from: androidx.recyclerview.widget.d0  reason: case insensitive filesystem */
public final class C0239d0 {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f3588a;

    /* renamed from: b  reason: collision with root package name */
    public ArrayList f3589b = null;

    /* renamed from: c  reason: collision with root package name */
    public final ArrayList f3590c = new ArrayList();

    /* renamed from: d  reason: collision with root package name */
    public final List f3591d;

    /* renamed from: e  reason: collision with root package name */
    public int f3592e;

    /* renamed from: f  reason: collision with root package name */
    public int f3593f;
    public C0237c0 g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ RecyclerView f3594h;

    public C0239d0(RecyclerView recyclerView) {
        this.f3594h = recyclerView;
        ArrayList arrayList = new ArrayList();
        this.f3588a = arrayList;
        this.f3591d = Collections.unmodifiableList(arrayList);
        this.f3592e = 2;
        this.f3593f = 2;
    }

    public static void d(ViewGroup viewGroup, boolean z2) {
        for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = viewGroup.getChildAt(childCount);
            if (childAt instanceof ViewGroup) {
                d((ViewGroup) childAt, true);
            }
        }
        if (z2) {
            if (viewGroup.getVisibility() == 4) {
                viewGroup.setVisibility(0);
                viewGroup.setVisibility(4);
                return;
            }
            int visibility = viewGroup.getVisibility();
            viewGroup.setVisibility(4);
            viewGroup.setVisibility(visibility);
        }
    }

    public final void a(o0 o0Var, boolean z2) {
        C0143b bVar;
        RecyclerView.clearNestedRecyclerViewIfNotNested(o0Var);
        View view = o0Var.itemView;
        RecyclerView recyclerView = this.f3594h;
        q0 q0Var = recyclerView.mAccessibilityDelegate;
        if (q0Var != null) {
            C0143b itemDelegate = q0Var.getItemDelegate();
            if (itemDelegate instanceof p0) {
                bVar = (C0143b) ((p0) itemDelegate).f3697b.remove(view);
            } else {
                bVar = null;
            }
            C0144b0.o(view, bVar);
        }
        if (z2) {
            if (recyclerView.mRecyclerListeners.size() <= 0) {
                H h2 = recyclerView.mAdapter;
                if (h2 != null) {
                    h2.onViewRecycled(o0Var);
                }
                if (recyclerView.mState != null) {
                    recyclerView.mViewInfoStore.d(o0Var);
                }
                if (RecyclerView.sVerboseLoggingEnabled) {
                    Log.d("RecyclerView", "dispatchViewRecycled: " + o0Var);
                }
            } else {
                a.n(recyclerView.mRecyclerListeners.get(0));
                throw null;
            }
        }
        o0Var.mBindingAdapter = null;
        o0Var.mOwnerRecyclerView = null;
        C0237c0 c3 = c();
        c3.getClass();
        int itemViewType = o0Var.getItemViewType();
        ArrayList arrayList = c3.a(itemViewType).f3574a;
        if (((C0235b0) c3.f3580a.get(itemViewType)).f3575b <= arrayList.size()) {
            b.b(o0Var.itemView);
        } else if (!RecyclerView.sDebugAssertionsEnabled || !arrayList.contains(o0Var)) {
            o0Var.resetInternal();
            arrayList.add(o0Var);
        } else {
            throw new IllegalArgumentException("this scrap item already exists");
        }
    }

    public final int b(int i2) {
        RecyclerView recyclerView = this.f3594h;
        if (i2 < 0 || i2 >= recyclerView.mState.b()) {
            throw new IndexOutOfBoundsException("invalid position " + i2 + ". State item count is " + recyclerView.mState.b() + recyclerView.exceptionLabel());
        } else if (!recyclerView.mState.g) {
            return i2;
        } else {
            return recyclerView.mAdapterHelper.f(i2, 0);
        }
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [java.lang.Object, androidx.recyclerview.widget.c0] */
    public final C0237c0 c() {
        if (this.g == null) {
            ? obj = new Object();
            obj.f3580a = new SparseArray();
            obj.f3581b = 0;
            obj.f3582c = Collections.newSetFromMap(new IdentityHashMap());
            this.g = obj;
            e();
        }
        return this.g;
    }

    public final void e() {
        if (this.g != null) {
            RecyclerView recyclerView = this.f3594h;
            if (recyclerView.mAdapter != null && recyclerView.isAttachedToWindow()) {
                C0237c0 c0Var = this.g;
                c0Var.f3582c.add(recyclerView.mAdapter);
            }
        }
    }

    public final void f(H h2, boolean z2) {
        C0237c0 c0Var = this.g;
        if (c0Var != null) {
            Set set = c0Var.f3582c;
            set.remove(h2);
            if (set.size() == 0 && !z2) {
                int i2 = 0;
                while (true) {
                    SparseArray sparseArray = c0Var.f3580a;
                    if (i2 < sparseArray.size()) {
                        ArrayList arrayList = ((C0235b0) sparseArray.get(sparseArray.keyAt(i2))).f3574a;
                        for (int i3 = 0; i3 < arrayList.size(); i3++) {
                            b.b(((o0) arrayList.get(i3)).itemView);
                        }
                        i2++;
                    } else {
                        return;
                    }
                }
            }
        }
    }

    public final void g() {
        ArrayList arrayList = this.f3590c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            h(size);
        }
        arrayList.clear();
        if (RecyclerView.ALLOW_THREAD_GAP_WORK) {
            C0252q qVar = this.f3594h.mPrefetchRegistry;
            int[] iArr = qVar.f3700c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            qVar.f3701d = 0;
        }
    }

    public final void h(int i2) {
        if (RecyclerView.sVerboseLoggingEnabled) {
            Log.d("RecyclerView", "Recycling cached view at index " + i2);
        }
        ArrayList arrayList = this.f3590c;
        o0 o0Var = (o0) arrayList.get(i2);
        if (RecyclerView.sVerboseLoggingEnabled) {
            Log.d("RecyclerView", "CachedViewHolder to be recycled: " + o0Var);
        }
        a(o0Var, true);
        arrayList.remove(i2);
    }

    public final void i(View view) {
        o0 childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
        boolean isTmpDetached = childViewHolderInt.isTmpDetached();
        RecyclerView recyclerView = this.f3594h;
        if (isTmpDetached) {
            recyclerView.removeDetachedView(view, false);
        }
        if (childViewHolderInt.isScrap()) {
            childViewHolderInt.unScrap();
        } else if (childViewHolderInt.wasReturnedFromScrap()) {
            childViewHolderInt.clearReturnedFromScrapFlag();
        }
        j(childViewHolderInt);
        if (recyclerView.mItemAnimator != null && !childViewHolderInt.isRecyclable()) {
            recyclerView.mItemAnimator.d(childViewHolderInt);
        }
    }

    public final void j(o0 o0Var) {
        boolean z2;
        boolean z3;
        boolean isScrap = o0Var.isScrap();
        boolean z4 = false;
        boolean z5 = true;
        RecyclerView recyclerView = this.f3594h;
        if (isScrap || o0Var.itemView.getParent() != null) {
            StringBuilder sb = new StringBuilder("Scrapped or attached views may not be recycled. isScrap:");
            sb.append(o0Var.isScrap());
            sb.append(" isAttached:");
            if (o0Var.itemView.getParent() != null) {
                z4 = true;
            }
            sb.append(z4);
            sb.append(recyclerView.exceptionLabel());
            throw new IllegalArgumentException(sb.toString());
        } else if (o0Var.isTmpDetached()) {
            StringBuilder sb2 = new StringBuilder("Tmp detached view should be removed from RecyclerView before it can be recycled: ");
            sb2.append(o0Var);
            throw new IllegalArgumentException(A.a.o(recyclerView, sb2));
        } else if (!o0Var.shouldIgnore()) {
            boolean doesTransientStatePreventRecycling = o0Var.doesTransientStatePreventRecycling();
            H h2 = recyclerView.mAdapter;
            if (h2 == null || !doesTransientStatePreventRecycling || !h2.onFailedToRecycleView(o0Var)) {
                z2 = false;
            } else {
                z2 = true;
            }
            boolean z6 = RecyclerView.sDebugAssertionsEnabled;
            ArrayList arrayList = this.f3590c;
            if (!z6 || !arrayList.contains(o0Var)) {
                if (z2 || o0Var.isRecyclable()) {
                    if (this.f3593f <= 0 || o0Var.hasAnyOfTheFlags(526)) {
                        z3 = false;
                    } else {
                        int size = arrayList.size();
                        if (size >= this.f3593f && size > 0) {
                            h(0);
                            size--;
                        }
                        if (RecyclerView.ALLOW_THREAD_GAP_WORK && size > 0) {
                            C0252q qVar = recyclerView.mPrefetchRegistry;
                            int i2 = o0Var.mPosition;
                            if (qVar.f3700c != null) {
                                int i3 = qVar.f3701d * 2;
                                int i4 = 0;
                                while (true) {
                                    if (i4 >= i3) {
                                        break;
                                    } else if (qVar.f3700c[i4] == i2) {
                                        break;
                                    } else {
                                        i4 += 2;
                                    }
                                }
                            }
                            int i5 = size - 1;
                            loop1:
                            while (i5 >= 0) {
                                int i6 = ((o0) arrayList.get(i5)).mPosition;
                                C0252q qVar2 = recyclerView.mPrefetchRegistry;
                                if (qVar2.f3700c == null) {
                                    break;
                                }
                                int i7 = qVar2.f3701d * 2;
                                int i8 = 0;
                                while (i8 < i7) {
                                    if (qVar2.f3700c[i8] == i6) {
                                        i5--;
                                    } else {
                                        i8 += 2;
                                    }
                                }
                                break loop1;
                            }
                            size = i5 + 1;
                        }
                        arrayList.add(size, o0Var);
                        z3 = true;
                    }
                    if (!z3) {
                        a(o0Var, true);
                    } else {
                        z5 = false;
                    }
                    z4 = z3;
                } else {
                    if (RecyclerView.sVerboseLoggingEnabled) {
                        Log.d("RecyclerView", "trying to recycle a non-recycleable holder. Hopefully, it will re-visit here. We are still removing it from animation lists" + recyclerView.exceptionLabel());
                    }
                    z5 = false;
                }
                recyclerView.mViewInfoStore.d(o0Var);
                if (!z4 && !z5 && doesTransientStatePreventRecycling) {
                    b.b(o0Var.itemView);
                    o0Var.mBindingAdapter = null;
                    o0Var.mOwnerRecyclerView = null;
                    return;
                }
                return;
            }
            StringBuilder sb3 = new StringBuilder("cached view received recycle internal? ");
            sb3.append(o0Var);
            throw new IllegalArgumentException(A.a.o(recyclerView, sb3));
        } else {
            throw new IllegalArgumentException(A.a.o(recyclerView, new StringBuilder("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle.")));
        }
    }

    public final void k(View view) {
        o0 childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
        boolean hasAnyOfTheFlags = childViewHolderInt.hasAnyOfTheFlags(12);
        RecyclerView recyclerView = this.f3594h;
        if (!hasAnyOfTheFlags && childViewHolderInt.isUpdated() && !recyclerView.canReuseUpdatedViewHolder(childViewHolderInt)) {
            if (this.f3589b == null) {
                this.f3589b = new ArrayList();
            }
            childViewHolderInt.setScrapContainer(this, true);
            this.f3589b.add(childViewHolderInt);
        } else if (!childViewHolderInt.isInvalid() || childViewHolderInt.isRemoved() || recyclerView.mAdapter.hasStableIds()) {
            childViewHolderInt.setScrapContainer(this, false);
            this.f3588a.add(childViewHolderInt);
        } else {
            throw new IllegalArgumentException(A.a.o(recyclerView, new StringBuilder("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool.")));
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v0, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v8, resolved type: androidx.recyclerview.widget.o0} */
    /* JADX WARNING: type inference failed for: r5v28, types: [androidx.recyclerview.widget.O, java.lang.Object] */
    /* JADX WARNING: Code restructure failed: missing block: B:100:0x01db, code lost:
        if (r2.mState.g == false) goto L_0x0218;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:108:0x01fc, code lost:
        if (r2.mAdapter.getItemViewType(r9.mPosition) != r9.getItemViewType()) goto L_0x0218;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:112:0x0215, code lost:
        if (r9.getItemId() != r2.mAdapter.getItemId(r9.mPosition)) goto L_0x0218;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:156:0x02fe, code lost:
        r14 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:236:0x0497, code lost:
        if ((r12 + r10) >= r29) goto L_0x044f;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:177:0x035b  */
    /* JADX WARNING: Removed duplicated region for block: B:272:0x0534  */
    /* JADX WARNING: Removed duplicated region for block: B:274:0x0540  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0085  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x0087  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final androidx.recyclerview.widget.o0 l(int r28, long r29) {
        /*
            r27 = this;
            r0 = r27
            r1 = r28
            androidx.recyclerview.widget.RecyclerView r2 = r0.f3594h
            if (r1 < 0) goto L_0x0558
            androidx.recyclerview.widget.k0 r3 = r2.mState
            int r3 = r3.b()
            if (r1 >= r3) goto L_0x0558
            androidx.recyclerview.widget.k0 r3 = r2.mState
            boolean r3 = r3.g
            r4 = 0
            r6 = 1
            r7 = 32
            if (r3 == 0) goto L_0x0089
            java.util.ArrayList r3 = r0.f3589b
            if (r3 == 0) goto L_0x0082
            int r3 = r3.size()
            if (r3 != 0) goto L_0x0025
            goto L_0x0082
        L_0x0025:
            r8 = r4
        L_0x0026:
            if (r8 >= r3) goto L_0x0043
            java.util.ArrayList r9 = r0.f3589b
            java.lang.Object r9 = r9.get(r8)
            androidx.recyclerview.widget.o0 r9 = (androidx.recyclerview.widget.o0) r9
            boolean r10 = r9.wasReturnedFromScrap()
            if (r10 != 0) goto L_0x0040
            int r10 = r9.getLayoutPosition()
            if (r10 != r1) goto L_0x0040
            r9.addFlags(r7)
            goto L_0x0083
        L_0x0040:
            int r8 = r8 + 1
            goto L_0x0026
        L_0x0043:
            androidx.recyclerview.widget.H r8 = r2.mAdapter
            boolean r8 = r8.hasStableIds()
            if (r8 == 0) goto L_0x0082
            androidx.recyclerview.widget.b r8 = r2.mAdapterHelper
            int r8 = r8.f(r1, r4)
            if (r8 <= 0) goto L_0x0082
            androidx.recyclerview.widget.H r9 = r2.mAdapter
            int r9 = r9.getItemCount()
            if (r8 >= r9) goto L_0x0082
            androidx.recyclerview.widget.H r9 = r2.mAdapter
            long r8 = r9.getItemId(r8)
            r10 = r4
        L_0x0062:
            if (r10 >= r3) goto L_0x0082
            java.util.ArrayList r11 = r0.f3589b
            java.lang.Object r11 = r11.get(r10)
            androidx.recyclerview.widget.o0 r11 = (androidx.recyclerview.widget.o0) r11
            boolean r12 = r11.wasReturnedFromScrap()
            if (r12 != 0) goto L_0x007f
            long r12 = r11.getItemId()
            int r12 = (r12 > r8 ? 1 : (r12 == r8 ? 0 : -1))
            if (r12 != 0) goto L_0x007f
            r11.addFlags(r7)
            r9 = r11
            goto L_0x0083
        L_0x007f:
            int r10 = r10 + 1
            goto L_0x0062
        L_0x0082:
            r9 = 0
        L_0x0083:
            if (r9 == 0) goto L_0x0087
            r3 = r6
            goto L_0x008b
        L_0x0087:
            r3 = r4
            goto L_0x008b
        L_0x0089:
            r3 = r4
            r9 = 0
        L_0x008b:
            java.util.ArrayList r8 = r0.f3590c
            java.util.ArrayList r10 = r0.f3588a
            java.lang.String r11 = "RecyclerView"
            if (r9 != 0) goto L_0x024f
            int r9 = r10.size()
            r12 = r4
        L_0x0098:
            if (r12 >= r9) goto L_0x00c7
            java.lang.Object r13 = r10.get(r12)
            androidx.recyclerview.widget.o0 r13 = (androidx.recyclerview.widget.o0) r13
            boolean r14 = r13.wasReturnedFromScrap()
            if (r14 != 0) goto L_0x00c4
            int r14 = r13.getLayoutPosition()
            if (r14 != r1) goto L_0x00c4
            boolean r14 = r13.isInvalid()
            if (r14 != 0) goto L_0x00c4
            androidx.recyclerview.widget.k0 r14 = r2.mState
            boolean r14 = r14.g
            if (r14 != 0) goto L_0x00be
            boolean r14 = r13.isRemoved()
            if (r14 != 0) goto L_0x00c4
        L_0x00be:
            r13.addFlags(r7)
            r9 = r13
            goto L_0x01b3
        L_0x00c4:
            int r12 = r12 + 1
            goto L_0x0098
        L_0x00c7:
            androidx.recyclerview.widget.d r9 = r2.mChildHelper
            java.util.ArrayList r12 = r9.f3585c
            int r13 = r12.size()
            r14 = r4
        L_0x00d0:
            if (r14 >= r13) goto L_0x00f9
            java.lang.Object r15 = r12.get(r14)
            android.view.View r15 = (android.view.View) r15
            androidx.recyclerview.widget.F r5 = r9.f3583a
            r5.getClass()
            androidx.recyclerview.widget.o0 r5 = androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt(r15)
            int r7 = r5.getLayoutPosition()
            if (r7 != r1) goto L_0x00f4
            boolean r7 = r5.isInvalid()
            if (r7 != 0) goto L_0x00f4
            boolean r5 = r5.isRemoved()
            if (r5 != 0) goto L_0x00f4
            goto L_0x00fa
        L_0x00f4:
            int r14 = r14 + 1
            r7 = 32
            goto L_0x00d0
        L_0x00f9:
            r15 = 0
        L_0x00fa:
            if (r15 == 0) goto L_0x016f
            androidx.recyclerview.widget.o0 r5 = androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt(r15)
            androidx.recyclerview.widget.d r7 = r2.mChildHelper
            androidx.recyclerview.widget.F r9 = r7.f3583a
            androidx.recyclerview.widget.RecyclerView r9 = r9.f3512c
            int r9 = r9.indexOfChild(r15)
            if (r9 < 0) goto L_0x015b
            androidx.recyclerview.widget.c r12 = r7.f3584b
            boolean r13 = r12.d(r9)
            if (r13 == 0) goto L_0x0147
            r12.a(r9)
            r7.m(r15)
            androidx.recyclerview.widget.d r7 = r2.mChildHelper
            int r7 = r7.j(r15)
            r9 = -1
            if (r7 == r9) goto L_0x0133
            androidx.recyclerview.widget.d r9 = r2.mChildHelper
            r9.c(r7)
            r0.k(r15)
            r7 = 8224(0x2020, float:1.1524E-41)
            r5.addFlags(r7)
            r9 = r5
            goto L_0x01b3
        L_0x0133:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "layout index should not be -1 after unhiding a view:"
            r3.<init>(r4)
            r3.append(r5)
            java.lang.String r2 = A.a.o(r2, r3)
            r1.<init>(r2)
            throw r1
        L_0x0147:
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "trying to unhide a view that was not hidden"
            r2.<init>(r3)
            r2.append(r15)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L_0x015b:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "view is not a child, cannot hide "
            r2.<init>(r3)
            r2.append(r15)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L_0x016f:
            int r5 = r8.size()
            r7 = r4
        L_0x0174:
            if (r7 >= r5) goto L_0x01b2
            java.lang.Object r9 = r8.get(r7)
            androidx.recyclerview.widget.o0 r9 = (androidx.recyclerview.widget.o0) r9
            boolean r12 = r9.isInvalid()
            if (r12 != 0) goto L_0x01af
            int r12 = r9.getLayoutPosition()
            if (r12 != r1) goto L_0x01af
            boolean r12 = r9.isAttachedToTransitionOverlay()
            if (r12 != 0) goto L_0x01af
            r8.remove(r7)
            boolean r5 = androidx.recyclerview.widget.RecyclerView.sVerboseLoggingEnabled
            if (r5 == 0) goto L_0x01b3
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r7 = "getScrapOrHiddenOrCachedHolderForPosition("
            r5.<init>(r7)
            r5.append(r1)
            java.lang.String r7 = ") found match in cache: "
            r5.append(r7)
            r5.append(r9)
            java.lang.String r5 = r5.toString()
            android.util.Log.d(r11, r5)
            goto L_0x01b3
        L_0x01af:
            int r7 = r7 + 1
            goto L_0x0174
        L_0x01b2:
            r9 = 0
        L_0x01b3:
            if (r9 == 0) goto L_0x024f
            boolean r5 = r9.isRemoved()
            if (r5 == 0) goto L_0x01de
            boolean r5 = androidx.recyclerview.widget.RecyclerView.sDebugAssertionsEnabled
            if (r5 == 0) goto L_0x01d7
            androidx.recyclerview.widget.k0 r5 = r2.mState
            boolean r5 = r5.g
            if (r5 == 0) goto L_0x01c6
            goto L_0x01d7
        L_0x01c6:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "should not receive a removed view unless it is pre layout"
            r3.<init>(r4)
            java.lang.String r2 = A.a.o(r2, r3)
            r1.<init>(r2)
            throw r1
        L_0x01d7:
            androidx.recyclerview.widget.k0 r5 = r2.mState
            boolean r5 = r5.g
            if (r5 != 0) goto L_0x0239
            goto L_0x0218
        L_0x01de:
            int r5 = r9.mPosition
            if (r5 < 0) goto L_0x023b
            androidx.recyclerview.widget.H r7 = r2.mAdapter
            int r7 = r7.getItemCount()
            if (r5 >= r7) goto L_0x023b
            androidx.recyclerview.widget.k0 r5 = r2.mState
            boolean r5 = r5.g
            if (r5 != 0) goto L_0x01ff
            androidx.recyclerview.widget.H r5 = r2.mAdapter
            int r7 = r9.mPosition
            int r5 = r5.getItemViewType(r7)
            int r7 = r9.getItemViewType()
            if (r5 == r7) goto L_0x01ff
            goto L_0x0218
        L_0x01ff:
            androidx.recyclerview.widget.H r5 = r2.mAdapter
            boolean r5 = r5.hasStableIds()
            if (r5 == 0) goto L_0x0239
            long r12 = r9.getItemId()
            androidx.recyclerview.widget.H r5 = r2.mAdapter
            int r7 = r9.mPosition
            long r14 = r5.getItemId(r7)
            int r5 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r5 != 0) goto L_0x0218
            goto L_0x0239
        L_0x0218:
            r5 = 4
            r9.addFlags(r5)
            boolean r5 = r9.isScrap()
            if (r5 == 0) goto L_0x022b
            android.view.View r5 = r9.itemView
            r2.removeDetachedView(r5, r4)
            r9.unScrap()
            goto L_0x0234
        L_0x022b:
            boolean r5 = r9.wasReturnedFromScrap()
            if (r5 == 0) goto L_0x0234
            r9.clearReturnedFromScrapFlag()
        L_0x0234:
            r0.j(r9)
            r9 = 0
            goto L_0x024f
        L_0x0239:
            r3 = r6
            goto L_0x024f
        L_0x023b:
            java.lang.IndexOutOfBoundsException r1 = new java.lang.IndexOutOfBoundsException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Inconsistency detected. Invalid view holder adapter position"
            r3.<init>(r4)
            r3.append(r9)
            java.lang.String r2 = A.a.o(r2, r3)
            r1.<init>(r2)
            throw r1
        L_0x024f:
            r18 = 0
            r20 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            if (r9 != 0) goto L_0x03fe
            androidx.recyclerview.widget.b r5 = r2.mAdapterHelper
            int r5 = r5.f(r1, r4)
            if (r5 < 0) goto L_0x03cd
            androidx.recyclerview.widget.H r7 = r2.mAdapter
            int r7 = r7.getItemCount()
            if (r5 >= r7) goto L_0x03cd
            androidx.recyclerview.widget.H r7 = r2.mAdapter
            int r7 = r7.getItemViewType(r5)
            androidx.recyclerview.widget.H r12 = r2.mAdapter
            boolean r12 = r12.hasStableIds()
            if (r12 == 0) goto L_0x0309
            androidx.recyclerview.widget.H r9 = r2.mAdapter
            long r12 = r9.getItemId(r5)
            int r9 = r10.size()
            int r9 = r9 - r6
        L_0x0281:
            if (r9 < 0) goto L_0x02d5
            java.lang.Object r24 = r10.get(r9)
            r14 = r24
            androidx.recyclerview.widget.o0 r14 = (androidx.recyclerview.widget.o0) r14
            long r25 = r14.getItemId()
            int r15 = (r25 > r12 ? 1 : (r25 == r12 ? 0 : -1))
            if (r15 != 0) goto L_0x02d2
            boolean r15 = r14.wasReturnedFromScrap()
            if (r15 != 0) goto L_0x02d2
            int r15 = r14.getItemViewType()
            if (r7 != r15) goto L_0x02b7
            r15 = 32
            r14.addFlags(r15)
            boolean r8 = r14.isRemoved()
            if (r8 == 0) goto L_0x0303
            androidx.recyclerview.widget.k0 r8 = r2.mState
            boolean r8 = r8.g
            if (r8 != 0) goto L_0x0303
            r8 = 2
            r9 = 14
            r14.setFlags(r8, r9)
            goto L_0x0303
        L_0x02b7:
            r15 = 32
            r10.remove(r9)
            android.view.View r15 = r14.itemView
            r2.removeDetachedView(r15, r4)
            android.view.View r14 = r14.itemView
            androidx.recyclerview.widget.o0 r14 = androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt(r14)
            r15 = 0
            r14.mScrapContainer = r15
            r14.mInChangeScrap = r4
            r14.clearReturnedFromScrapFlag()
            r0.j(r14)
        L_0x02d2:
            int r9 = r9 + -1
            goto L_0x0281
        L_0x02d5:
            int r9 = r8.size()
            int r9 = r9 - r6
        L_0x02da:
            if (r9 < 0) goto L_0x02fe
            java.lang.Object r10 = r8.get(r9)
            androidx.recyclerview.widget.o0 r10 = (androidx.recyclerview.widget.o0) r10
            long r14 = r10.getItemId()
            int r14 = (r14 > r12 ? 1 : (r14 == r12 ? 0 : -1))
            if (r14 != 0) goto L_0x0300
            boolean r14 = r10.isAttachedToTransitionOverlay()
            if (r14 != 0) goto L_0x0300
            int r12 = r10.getItemViewType()
            if (r7 != r12) goto L_0x02fb
            r8.remove(r9)
            r14 = r10
            goto L_0x0303
        L_0x02fb:
            r0.h(r9)
        L_0x02fe:
            r14 = 0
            goto L_0x0303
        L_0x0300:
            int r9 = r9 + -1
            goto L_0x02da
        L_0x0303:
            if (r14 == 0) goto L_0x0308
            r14.mPosition = r5
            r3 = r6
        L_0x0308:
            r9 = r14
        L_0x0309:
            if (r9 != 0) goto L_0x036e
            boolean r5 = androidx.recyclerview.widget.RecyclerView.sVerboseLoggingEnabled
            if (r5 == 0) goto L_0x0325
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r8 = "tryGetViewHolderForPositionByDeadline("
            r5.<init>(r8)
            r5.append(r1)
            java.lang.String r8 = ") fetching from shared pool"
            r5.append(r8)
            java.lang.String r5 = r5.toString()
            android.util.Log.d(r11, r5)
        L_0x0325:
            androidx.recyclerview.widget.c0 r5 = r27.c()
            android.util.SparseArray r5 = r5.f3580a
            java.lang.Object r5 = r5.get(r7)
            androidx.recyclerview.widget.b0 r5 = (androidx.recyclerview.widget.C0235b0) r5
            if (r5 == 0) goto L_0x0358
            java.util.ArrayList r5 = r5.f3574a
            boolean r8 = r5.isEmpty()
            if (r8 != 0) goto L_0x0358
            int r8 = r5.size()
            int r8 = r8 - r6
        L_0x0340:
            if (r8 < 0) goto L_0x0358
            java.lang.Object r9 = r5.get(r8)
            androidx.recyclerview.widget.o0 r9 = (androidx.recyclerview.widget.o0) r9
            boolean r9 = r9.isAttachedToTransitionOverlay()
            if (r9 != 0) goto L_0x0355
            java.lang.Object r5 = r5.remove(r8)
            androidx.recyclerview.widget.o0 r5 = (androidx.recyclerview.widget.o0) r5
            goto L_0x0359
        L_0x0355:
            int r8 = r8 + -1
            goto L_0x0340
        L_0x0358:
            r5 = 0
        L_0x0359:
            if (r5 == 0) goto L_0x036d
            r5.resetInternal()
            boolean r8 = androidx.recyclerview.widget.RecyclerView.FORCE_INVALIDATE_DISPLAY_LIST
            if (r8 == 0) goto L_0x036d
            android.view.View r8 = r5.itemView
            boolean r9 = r8 instanceof android.view.ViewGroup
            if (r9 == 0) goto L_0x036d
            android.view.ViewGroup r8 = (android.view.ViewGroup) r8
            d(r8, r4)
        L_0x036d:
            r9 = r5
        L_0x036e:
            if (r9 != 0) goto L_0x03fe
            long r8 = r2.getNanoTime()
            int r5 = (r29 > r20 ? 1 : (r29 == r20 ? 0 : -1))
            if (r5 == 0) goto L_0x038c
            androidx.recyclerview.widget.c0 r5 = r0.g
            androidx.recyclerview.widget.b0 r5 = r5.a(r7)
            long r12 = r5.f3576c
            int r5 = (r12 > r18 ? 1 : (r12 == r18 ? 0 : -1))
            if (r5 == 0) goto L_0x038c
            long r12 = r12 + r8
            int r5 = (r12 > r29 ? 1 : (r12 == r29 ? 0 : -1))
            if (r5 >= 0) goto L_0x038a
            goto L_0x038c
        L_0x038a:
            r5 = 0
            return r5
        L_0x038c:
            androidx.recyclerview.widget.H r5 = r2.mAdapter
            androidx.recyclerview.widget.o0 r5 = r5.createViewHolder(r2, r7)
            boolean r10 = androidx.recyclerview.widget.RecyclerView.ALLOW_THREAD_GAP_WORK
            if (r10 == 0) goto L_0x03a5
            android.view.View r10 = r5.itemView
            androidx.recyclerview.widget.RecyclerView r10 = androidx.recyclerview.widget.RecyclerView.findNestedRecyclerView(r10)
            if (r10 == 0) goto L_0x03a5
            java.lang.ref.WeakReference r12 = new java.lang.ref.WeakReference
            r12.<init>(r10)
            r5.mNestedRecyclerView = r12
        L_0x03a5:
            long r12 = r2.getNanoTime()
            androidx.recyclerview.widget.c0 r10 = r0.g
            long r12 = r12 - r8
            androidx.recyclerview.widget.b0 r7 = r10.a(r7)
            long r8 = r7.f3576c
            int r10 = (r8 > r18 ? 1 : (r8 == r18 ? 0 : -1))
            if (r10 != 0) goto L_0x03b7
            goto L_0x03c0
        L_0x03b7:
            r14 = 4
            long r8 = r8 / r14
            r22 = 3
            long r8 = r8 * r22
            long r12 = r12 / r14
            long r12 = r12 + r8
        L_0x03c0:
            r7.f3576c = r12
            boolean r7 = androidx.recyclerview.widget.RecyclerView.sVerboseLoggingEnabled
            if (r7 == 0) goto L_0x03cb
            java.lang.String r7 = "tryGetViewHolderForPositionByDeadline created new ViewHolder"
            android.util.Log.d(r11, r7)
        L_0x03cb:
            r9 = r5
            goto L_0x03fe
        L_0x03cd:
            java.lang.IndexOutOfBoundsException r3 = new java.lang.IndexOutOfBoundsException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r6 = "Inconsistency detected. Invalid item position "
            r4.<init>(r6)
            r4.append(r1)
            java.lang.String r1 = "(offset:"
            r4.append(r1)
            r4.append(r5)
            java.lang.String r1 = ").state:"
            r4.append(r1)
            androidx.recyclerview.widget.k0 r1 = r2.mState
            int r1 = r1.b()
            r4.append(r1)
            java.lang.String r1 = r2.exceptionLabel()
            r4.append(r1)
            java.lang.String r1 = r4.toString()
            r3.<init>(r1)
            throw r3
        L_0x03fe:
            if (r3 == 0) goto L_0x042d
            androidx.recyclerview.widget.k0 r5 = r2.mState
            boolean r5 = r5.g
            if (r5 != 0) goto L_0x042d
            r5 = 8192(0x2000, float:1.14794E-41)
            boolean r7 = r9.hasAnyOfTheFlags(r5)
            if (r7 == 0) goto L_0x042d
            r9.setFlags(r4, r5)
            androidx.recyclerview.widget.k0 r5 = r2.mState
            boolean r5 = r5.f3652j
            if (r5 == 0) goto L_0x042d
            androidx.recyclerview.widget.P.b(r9)
            androidx.recyclerview.widget.P r5 = r2.mItemAnimator
            r9.getUnmodifiedPayloads()
            r5.getClass()
            androidx.recyclerview.widget.O r5 = new androidx.recyclerview.widget.O
            r5.<init>()
            r5.a(r9)
            r2.recordAnimationInfoIfBouncedHiddenView(r9, r5)
        L_0x042d:
            androidx.recyclerview.widget.k0 r5 = r2.mState
            boolean r5 = r5.g
            if (r5 == 0) goto L_0x043c
            boolean r5 = r9.isBound()
            if (r5 == 0) goto L_0x043c
            r9.mPreLayoutPosition = r1
            goto L_0x044f
        L_0x043c:
            boolean r5 = r9.isBound()
            if (r5 == 0) goto L_0x0452
            boolean r5 = r9.needsUpdate()
            if (r5 != 0) goto L_0x0452
            boolean r5 = r9.isInvalid()
            if (r5 == 0) goto L_0x044f
            goto L_0x0452
        L_0x044f:
            r1 = r4
            goto L_0x052c
        L_0x0452:
            boolean r5 = androidx.recyclerview.widget.RecyclerView.sDebugAssertionsEnabled
            if (r5 == 0) goto L_0x0471
            boolean r5 = r9.isRemoved()
            if (r5 != 0) goto L_0x045d
            goto L_0x0471
        L_0x045d:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Removed holder should be bound and it should come here only in pre-layout. Holder: "
            r3.<init>(r4)
            r3.append(r9)
            java.lang.String r2 = A.a.o(r2, r3)
            r1.<init>(r2)
            throw r1
        L_0x0471:
            androidx.recyclerview.widget.b r5 = r2.mAdapterHelper
            int r5 = r5.f(r1, r4)
            r7 = 0
            r9.mBindingAdapter = r7
            r9.mOwnerRecyclerView = r2
            int r8 = r9.getItemViewType()
            long r10 = r2.getNanoTime()
            int r12 = (r29 > r20 ? 1 : (r29 == r20 ? 0 : -1))
            if (r12 == 0) goto L_0x0499
            androidx.recyclerview.widget.c0 r12 = r0.g
            androidx.recyclerview.widget.b0 r8 = r12.a(r8)
            long r12 = r8.f3577d
            int r8 = (r12 > r18 ? 1 : (r12 == r18 ? 0 : -1))
            if (r8 == 0) goto L_0x0499
            long r12 = r12 + r10
            int r8 = (r12 > r29 ? 1 : (r12 == r29 ? 0 : -1))
            if (r8 >= 0) goto L_0x044f
        L_0x0499:
            boolean r8 = r9.isTmpDetached()
            if (r8 == 0) goto L_0x04b0
            android.view.View r8 = r9.itemView
            int r12 = r2.getChildCount()
            android.view.View r13 = r9.itemView
            android.view.ViewGroup$LayoutParams r13 = r13.getLayoutParams()
            r2.attachViewToParent(r8, r12, r13)
            r8 = r6
            goto L_0x04b1
        L_0x04b0:
            r8 = r4
        L_0x04b1:
            androidx.recyclerview.widget.H r12 = r2.mAdapter
            r12.bindViewHolder(r9, r5)
            if (r8 == 0) goto L_0x04bd
            android.view.View r5 = r9.itemView
            r2.detachViewFromParent(r5)
        L_0x04bd:
            long r12 = r2.getNanoTime()
            androidx.recyclerview.widget.c0 r5 = r0.g
            int r8 = r9.getItemViewType()
            long r12 = r12 - r10
            androidx.recyclerview.widget.b0 r5 = r5.a(r8)
            long r10 = r5.f3577d
            int r8 = (r10 > r18 ? 1 : (r10 == r18 ? 0 : -1))
            if (r8 != 0) goto L_0x04d3
            goto L_0x04dc
        L_0x04d3:
            r14 = 4
            long r10 = r10 / r14
            r16 = 3
            long r10 = r10 * r16
            long r12 = r12 / r14
            long r12 = r12 + r10
        L_0x04dc:
            r5.f3577d = r12
            boolean r5 = r2.isAccessibilityEnabled()
            if (r5 == 0) goto L_0x0523
            android.view.View r5 = r9.itemView
            int r8 = r5.getImportantForAccessibility()
            if (r8 != 0) goto L_0x04ef
            r5.setImportantForAccessibility(r6)
        L_0x04ef:
            androidx.recyclerview.widget.q0 r8 = r2.mAccessibilityDelegate
            if (r8 != 0) goto L_0x04f4
            goto L_0x0523
        L_0x04f4:
            androidx.core.view.b r8 = r8.getItemDelegate()
            boolean r10 = r8 instanceof androidx.recyclerview.widget.p0
            if (r10 == 0) goto L_0x0520
            r10 = r8
            androidx.recyclerview.widget.p0 r10 = (androidx.recyclerview.widget.p0) r10
            r10.getClass()
            android.view.View$AccessibilityDelegate r11 = androidx.core.view.C0144b0.d(r5)
            if (r11 != 0) goto L_0x0509
            goto L_0x0517
        L_0x0509:
            boolean r7 = r11 instanceof androidx.core.view.C0141a
            if (r7 == 0) goto L_0x0512
            androidx.core.view.a r11 = (androidx.core.view.C0141a) r11
            androidx.core.view.b r7 = r11.f2911a
            goto L_0x0517
        L_0x0512:
            androidx.core.view.b r7 = new androidx.core.view.b
            r7.<init>(r11)
        L_0x0517:
            if (r7 == 0) goto L_0x0520
            if (r7 == r10) goto L_0x0520
            java.util.WeakHashMap r10 = r10.f3697b
            r10.put(r5, r7)
        L_0x0520:
            androidx.core.view.C0144b0.o(r5, r8)
        L_0x0523:
            androidx.recyclerview.widget.k0 r5 = r2.mState
            boolean r5 = r5.g
            if (r5 == 0) goto L_0x052b
            r9.mPreLayoutPosition = r1
        L_0x052b:
            r1 = r6
        L_0x052c:
            android.view.View r5 = r9.itemView
            android.view.ViewGroup$LayoutParams r5 = r5.getLayoutParams()
            if (r5 != 0) goto L_0x0540
            android.view.ViewGroup$LayoutParams r2 = r2.generateDefaultLayoutParams()
        L_0x0538:
            androidx.recyclerview.widget.W r2 = (androidx.recyclerview.widget.W) r2
            android.view.View r5 = r9.itemView
            r5.setLayoutParams(r2)
            goto L_0x054e
        L_0x0540:
            boolean r7 = r2.checkLayoutParams(r5)
            if (r7 != 0) goto L_0x054b
            android.view.ViewGroup$LayoutParams r2 = r2.generateLayoutParams((android.view.ViewGroup.LayoutParams) r5)
            goto L_0x0538
        L_0x054b:
            r2 = r5
            androidx.recyclerview.widget.W r2 = (androidx.recyclerview.widget.W) r2
        L_0x054e:
            r2.f3560a = r9
            if (r3 == 0) goto L_0x0555
            if (r1 == 0) goto L_0x0555
            r4 = r6
        L_0x0555:
            r2.f3563d = r4
            return r9
        L_0x0558:
            java.lang.IndexOutOfBoundsException r3 = new java.lang.IndexOutOfBoundsException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "Invalid item position "
            r4.<init>(r5)
            r4.append(r1)
            java.lang.String r5 = "("
            r4.append(r5)
            r4.append(r1)
            java.lang.String r1 = "). Item count:"
            r4.append(r1)
            androidx.recyclerview.widget.k0 r1 = r2.mState
            int r1 = r1.b()
            r4.append(r1)
            java.lang.String r1 = r2.exceptionLabel()
            r4.append(r1)
            java.lang.String r1 = r4.toString()
            r3.<init>(r1)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.C0239d0.l(int, long):androidx.recyclerview.widget.o0");
    }

    public final void m(o0 o0Var) {
        (o0Var.mInChangeScrap ? this.f3589b : this.f3588a).remove(o0Var);
        o0Var.mScrapContainer = null;
        o0Var.mInChangeScrap = false;
        o0Var.clearReturnedFromScrapFlag();
    }

    public final void n() {
        V v2 = this.f3594h.mLayout;
        this.f3593f = this.f3592e + (v2 != null ? v2.mPrefetchMaxCountObserved : 0);
        ArrayList arrayList = this.f3590c;
        for (int size = arrayList.size() - 1; size >= 0 && arrayList.size() > this.f3593f; size--) {
            h(size);
        }
    }
}
