package androidx.recyclerview.widget;

import G.o;
import H0.D;
import android.os.Trace;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;

/* renamed from: androidx.recyclerview.widget.s  reason: case insensitive filesystem */
public final class C0253s implements Runnable {

    /* renamed from: i  reason: collision with root package name */
    public static final ThreadLocal f3709i = new ThreadLocal();

    /* renamed from: j  reason: collision with root package name */
    public static final D f3710j = new D(6);

    /* renamed from: c  reason: collision with root package name */
    public final ArrayList f3711c = new ArrayList();

    /* renamed from: d  reason: collision with root package name */
    public long f3712d;

    /* renamed from: f  reason: collision with root package name */
    public long f3713f;
    public final ArrayList g = new ArrayList();

    public static o0 c(RecyclerView recyclerView, int i2, long j2) {
        int h2 = recyclerView.mChildHelper.h();
        for (int i3 = 0; i3 < h2; i3++) {
            o0 childViewHolderInt = RecyclerView.getChildViewHolderInt(recyclerView.mChildHelper.g(i3));
            if (childViewHolderInt.mPosition == i2 && !childViewHolderInt.isInvalid()) {
                return null;
            }
        }
        C0239d0 d0Var = recyclerView.mRecycler;
        if (j2 == Long.MAX_VALUE) {
            try {
                if (o.a()) {
                    Trace.beginSection("RV Prefetch forced - needed next frame");
                }
            } catch (Throwable th) {
                recyclerView.onExitLayoutOrScroll(false);
                Trace.endSection();
                throw th;
            }
        }
        recyclerView.onEnterLayoutOrScroll();
        o0 l2 = d0Var.l(i2, j2);
        if (l2 != null) {
            if (!l2.isBound() || l2.isInvalid()) {
                d0Var.a(l2, false);
            } else {
                d0Var.i(l2.itemView);
            }
        }
        recyclerView.onExitLayoutOrScroll(false);
        Trace.endSection();
        return l2;
    }

    public final void a(RecyclerView recyclerView, int i2, int i3) {
        if (recyclerView.isAttachedToWindow()) {
            if (RecyclerView.sDebugAssertionsEnabled && !this.f3711c.contains(recyclerView)) {
                throw new IllegalStateException("attempting to post unregistered view!");
            } else if (this.f3712d == 0) {
                this.f3712d = recyclerView.getNanoTime();
                recyclerView.post(this);
            }
        }
        C0252q qVar = recyclerView.mPrefetchRegistry;
        qVar.f3698a = i2;
        qVar.f3699b = i3;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v3, resolved type: androidx.recyclerview.widget.r} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v6, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v7, resolved type: androidx.recyclerview.widget.r} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v8, resolved type: androidx.recyclerview.widget.r} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b(long r18) {
        /*
            r17 = this;
            r1 = r17
            r2 = r18
            java.util.ArrayList r0 = r1.f3711c
            int r4 = r0.size()
            r5 = 0
            r6 = r5
            r7 = r6
        L_0x000d:
            if (r6 >= r4) goto L_0x0028
            java.lang.Object r8 = r0.get(r6)
            androidx.recyclerview.widget.RecyclerView r8 = (androidx.recyclerview.widget.RecyclerView) r8
            int r9 = r8.getWindowVisibility()
            if (r9 != 0) goto L_0x0025
            androidx.recyclerview.widget.q r9 = r8.mPrefetchRegistry
            r9.b(r8, r5)
            androidx.recyclerview.widget.q r8 = r8.mPrefetchRegistry
            int r8 = r8.f3701d
            int r7 = r7 + r8
        L_0x0025:
            int r6 = r6 + 1
            goto L_0x000d
        L_0x0028:
            java.util.ArrayList r6 = r1.g
            r6.ensureCapacity(r7)
            r7 = r5
            r8 = r7
        L_0x002f:
            if (r7 >= r4) goto L_0x008a
            java.lang.Object r10 = r0.get(r7)
            androidx.recyclerview.widget.RecyclerView r10 = (androidx.recyclerview.widget.RecyclerView) r10
            int r11 = r10.getWindowVisibility()
            if (r11 == 0) goto L_0x003e
            goto L_0x0086
        L_0x003e:
            androidx.recyclerview.widget.q r11 = r10.mPrefetchRegistry
            int r12 = r11.f3698a
            int r12 = java.lang.Math.abs(r12)
            int r13 = r11.f3699b
            int r13 = java.lang.Math.abs(r13)
            int r13 = r13 + r12
            r12 = r5
        L_0x004e:
            int r14 = r11.f3701d
            int r14 = r14 * 2
            if (r12 >= r14) goto L_0x0086
            int r14 = r6.size()
            if (r8 < r14) goto L_0x0063
            androidx.recyclerview.widget.r r14 = new androidx.recyclerview.widget.r
            r14.<init>()
            r6.add(r14)
            goto L_0x0069
        L_0x0063:
            java.lang.Object r14 = r6.get(r8)
            androidx.recyclerview.widget.r r14 = (androidx.recyclerview.widget.r) r14
        L_0x0069:
            int[] r15 = r11.f3700c
            int r16 = r12 + 1
            r5 = r15[r16]
            if (r5 > r13) goto L_0x0073
            r9 = 1
            goto L_0x0074
        L_0x0073:
            r9 = 0
        L_0x0074:
            r14.f3702a = r9
            r14.f3703b = r13
            r14.f3704c = r5
            r14.f3705d = r10
            r5 = r15[r12]
            r14.f3706e = r5
            int r8 = r8 + 1
            int r12 = r12 + 2
            r5 = 0
            goto L_0x004e
        L_0x0086:
            int r7 = r7 + 1
            r5 = 0
            goto L_0x002f
        L_0x008a:
            H0.D r0 = f3710j
            java.util.Collections.sort(r6, r0)
            r0 = 0
        L_0x0090:
            int r4 = r6.size()
            if (r0 >= r4) goto L_0x0138
            java.lang.Object r4 = r6.get(r0)
            androidx.recyclerview.widget.r r4 = (androidx.recyclerview.widget.r) r4
            androidx.recyclerview.widget.RecyclerView r5 = r4.f3705d
            if (r5 != 0) goto L_0x00a2
            goto L_0x0138
        L_0x00a2:
            boolean r7 = r4.f3702a
            r8 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            if (r7 == 0) goto L_0x00ad
            r10 = r8
            goto L_0x00ae
        L_0x00ad:
            r10 = r2
        L_0x00ae:
            int r7 = r4.f3706e
            androidx.recyclerview.widget.o0 r5 = c(r5, r7, r10)
            if (r5 == 0) goto L_0x0127
            java.lang.ref.WeakReference<androidx.recyclerview.widget.RecyclerView> r7 = r5.mNestedRecyclerView
            if (r7 == 0) goto L_0x0127
            boolean r7 = r5.isBound()
            if (r7 == 0) goto L_0x0127
            boolean r7 = r5.isInvalid()
            if (r7 != 0) goto L_0x0127
            java.lang.ref.WeakReference<androidx.recyclerview.widget.RecyclerView> r5 = r5.mNestedRecyclerView
            java.lang.Object r5 = r5.get()
            androidx.recyclerview.widget.RecyclerView r5 = (androidx.recyclerview.widget.RecyclerView) r5
            if (r5 != 0) goto L_0x00d1
            goto L_0x0127
        L_0x00d1:
            boolean r7 = r5.mDataSetHasChangedAfterLayout
            if (r7 == 0) goto L_0x00e0
            androidx.recyclerview.widget.d r7 = r5.mChildHelper
            int r7 = r7.h()
            if (r7 == 0) goto L_0x00e0
            r5.removeAndRecycleViews()
        L_0x00e0:
            androidx.recyclerview.widget.q r7 = r5.mPrefetchRegistry
            r10 = 1
            r7.b(r5, r10)
            int r10 = r7.f3701d
            if (r10 == 0) goto L_0x0127
            int r8 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
            if (r8 != 0) goto L_0x00f3
            java.lang.String r8 = "RV Nested Prefetch"
            goto L_0x00f5
        L_0x00f1:
            r0 = move-exception
            goto L_0x0121
        L_0x00f3:
            java.lang.String r8 = "RV Nested Prefetch forced - needed next frame"
        L_0x00f5:
            android.os.Trace.beginSection(r8)     // Catch:{ all -> 0x00f1 }
            androidx.recyclerview.widget.k0 r8 = r5.mState     // Catch:{ all -> 0x00f1 }
            androidx.recyclerview.widget.H r9 = r5.mAdapter     // Catch:{ all -> 0x00f1 }
            r10 = 1
            r8.f3647d = r10     // Catch:{ all -> 0x00f1 }
            int r9 = r9.getItemCount()     // Catch:{ all -> 0x00f1 }
            r8.f3648e = r9     // Catch:{ all -> 0x00f1 }
            r9 = 0
            r8.g = r9     // Catch:{ all -> 0x00f1 }
            r8.f3650h = r9     // Catch:{ all -> 0x00f1 }
            r8.f3651i = r9     // Catch:{ all -> 0x00f1 }
            r9 = 0
        L_0x010d:
            int r8 = r7.f3701d     // Catch:{ all -> 0x00f1 }
            int r8 = r8 * 2
            if (r9 >= r8) goto L_0x011d
            int[] r8 = r7.f3700c     // Catch:{ all -> 0x00f1 }
            r8 = r8[r9]     // Catch:{ all -> 0x00f1 }
            c(r5, r8, r2)     // Catch:{ all -> 0x00f1 }
            int r9 = r9 + 2
            goto L_0x010d
        L_0x011d:
            android.os.Trace.endSection()
            goto L_0x0125
        L_0x0121:
            android.os.Trace.endSection()
            throw r0
        L_0x0125:
            r5 = 0
            goto L_0x0129
        L_0x0127:
            r10 = 1
            goto L_0x0125
        L_0x0129:
            r4.f3702a = r5
            r4.f3703b = r5
            r4.f3704c = r5
            r7 = 0
            r4.f3705d = r7
            r4.f3706e = r5
            int r0 = r0 + 1
            goto L_0x0090
        L_0x0138:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.C0253s.b(long):void");
    }

    public final void run() {
        try {
            Trace.beginSection("RV Prefetch");
            ArrayList arrayList = this.f3711c;
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                long j2 = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    RecyclerView recyclerView = (RecyclerView) arrayList.get(i2);
                    if (recyclerView.getWindowVisibility() == 0) {
                        j2 = Math.max(recyclerView.getDrawingTime(), j2);
                    }
                }
                if (j2 != 0) {
                    b(TimeUnit.MILLISECONDS.toNanos(j2) + this.f3713f);
                    this.f3712d = 0;
                    Trace.endSection();
                }
            }
        } finally {
            this.f3712d = 0;
            Trace.endSection();
        }
    }
}
