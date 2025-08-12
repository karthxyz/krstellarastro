package androidx.recyclerview.widget;

import J.d;
import java.util.ArrayList;

/* renamed from: androidx.recyclerview.widget.b  reason: case insensitive filesystem */
public final class C0234b {

    /* renamed from: a  reason: collision with root package name */
    public final d f3568a = new d(30);

    /* renamed from: b  reason: collision with root package name */
    public final ArrayList f3569b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    public final ArrayList f3570c = new ArrayList();

    /* renamed from: d  reason: collision with root package name */
    public final F f3571d;

    /* renamed from: e  reason: collision with root package name */
    public final S f3572e;

    /* renamed from: f  reason: collision with root package name */
    public int f3573f = 0;

    public C0234b(F f2) {
        this.f3571d = f2;
        this.f3572e = new S(this, 2);
    }

    public final boolean a(int i2) {
        ArrayList arrayList = this.f3570c;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            C0232a aVar = (C0232a) arrayList.get(i3);
            int i4 = aVar.f3564a;
            if (i4 == 8) {
                if (f(aVar.f3567d, i3 + 1) == i2) {
                    return true;
                }
            } else if (i4 == 1) {
                int i5 = aVar.f3565b;
                int i6 = aVar.f3567d + i5;
                while (i5 < i6) {
                    if (f(i5, i3 + 1) == i2) {
                        return true;
                    }
                    i5++;
                }
                continue;
            } else {
                continue;
            }
        }
        return false;
    }

    public final void b() {
        ArrayList arrayList = this.f3570c;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.f3571d.a((C0232a) arrayList.get(i2));
        }
        l(arrayList);
        this.f3573f = 0;
    }

    public final void c() {
        b();
        ArrayList arrayList = this.f3569b;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            C0232a aVar = (C0232a) arrayList.get(i2);
            int i3 = aVar.f3564a;
            F f2 = this.f3571d;
            if (i3 == 1) {
                f2.a(aVar);
                int i4 = aVar.f3565b;
                int i5 = aVar.f3567d;
                RecyclerView recyclerView = f2.f3512c;
                recyclerView.offsetPositionRecordsForInsert(i4, i5);
                recyclerView.mItemsAddedOrRemoved = true;
            } else if (i3 == 2) {
                f2.a(aVar);
                int i6 = aVar.f3565b;
                int i7 = aVar.f3567d;
                RecyclerView recyclerView2 = f2.f3512c;
                recyclerView2.offsetPositionRecordsForRemove(i6, i7, true);
                recyclerView2.mItemsAddedOrRemoved = true;
                recyclerView2.mState.f3646c += i7;
            } else if (i3 == 4) {
                f2.a(aVar);
                int i8 = aVar.f3565b;
                int i9 = aVar.f3567d;
                Object obj = aVar.f3566c;
                RecyclerView recyclerView3 = f2.f3512c;
                recyclerView3.viewRangeUpdate(i8, i9, obj);
                recyclerView3.mItemsChanged = true;
            } else if (i3 == 8) {
                f2.a(aVar);
                int i10 = aVar.f3565b;
                int i11 = aVar.f3567d;
                RecyclerView recyclerView4 = f2.f3512c;
                recyclerView4.offsetPositionRecordsForMove(i10, i11);
                recyclerView4.mItemsAddedOrRemoved = true;
            }
        }
        l(arrayList);
        this.f3573f = 0;
    }

    public final void d(C0232a aVar) {
        int i2;
        int i3 = aVar.f3564a;
        if (i3 == 1 || i3 == 8) {
            throw new IllegalArgumentException("should not dispatch add or move for pre layout");
        }
        int m2 = m(aVar.f3565b, i3);
        int i4 = aVar.f3565b;
        int i5 = aVar.f3564a;
        if (i5 == 2) {
            i2 = 0;
        } else if (i5 == 4) {
            i2 = 1;
        } else {
            throw new IllegalArgumentException("op should be remove or update." + aVar);
        }
        int i6 = 1;
        for (int i7 = 1; i7 < aVar.f3567d; i7++) {
            int m3 = m((i2 * i7) + aVar.f3565b, aVar.f3564a);
            int i8 = aVar.f3564a;
            if (i8 == 2 ? m3 != m2 : !(i8 == 4 && m3 == m2 + 1)) {
                C0232a h2 = h(i8, aVar.f3566c, m2, i6);
                e(h2, i4);
                h2.f3566c = null;
                this.f3568a.a(h2);
                if (aVar.f3564a == 4) {
                    i4 += i6;
                }
                i6 = 1;
                m2 = m3;
            } else {
                i6++;
            }
        }
        Object obj = aVar.f3566c;
        aVar.f3566c = null;
        this.f3568a.a(aVar);
        if (i6 > 0) {
            C0232a h3 = h(aVar.f3564a, obj, m2, i6);
            e(h3, i4);
            h3.f3566c = null;
            this.f3568a.a(h3);
        }
    }

    public final void e(C0232a aVar, int i2) {
        F f2 = this.f3571d;
        f2.a(aVar);
        int i3 = aVar.f3564a;
        RecyclerView recyclerView = f2.f3512c;
        if (i3 == 2) {
            int i4 = aVar.f3567d;
            recyclerView.offsetPositionRecordsForRemove(i2, i4, true);
            recyclerView.mItemsAddedOrRemoved = true;
            recyclerView.mState.f3646c += i4;
        } else if (i3 == 4) {
            recyclerView.viewRangeUpdate(i2, aVar.f3567d, aVar.f3566c);
            recyclerView.mItemsChanged = true;
        } else {
            throw new IllegalArgumentException("only remove and update ops can be dispatched in first pass");
        }
    }

    public final int f(int i2, int i3) {
        ArrayList arrayList = this.f3570c;
        int size = arrayList.size();
        while (i3 < size) {
            C0232a aVar = (C0232a) arrayList.get(i3);
            int i4 = aVar.f3564a;
            if (i4 == 8) {
                int i5 = aVar.f3565b;
                if (i5 == i2) {
                    i2 = aVar.f3567d;
                } else {
                    if (i5 < i2) {
                        i2--;
                    }
                    if (aVar.f3567d <= i2) {
                        i2++;
                    }
                }
            } else {
                int i6 = aVar.f3565b;
                if (i6 > i2) {
                    continue;
                } else if (i4 == 2) {
                    int i7 = aVar.f3567d;
                    if (i2 < i6 + i7) {
                        return -1;
                    }
                    i2 -= i7;
                } else if (i4 == 1) {
                    i2 += aVar.f3567d;
                }
            }
            i3++;
        }
        return i2;
    }

    public final boolean g() {
        return this.f3569b.size() > 0;
    }

    /* JADX WARNING: type inference failed for: r0v3, types: [java.lang.Object, androidx.recyclerview.widget.a] */
    public final C0232a h(int i2, Object obj, int i3, int i4) {
        C0232a aVar = (C0232a) this.f3568a.b();
        if (aVar == null) {
            ? obj2 = new Object();
            obj2.f3564a = i2;
            obj2.f3565b = i3;
            obj2.f3567d = i4;
            obj2.f3566c = obj;
            return obj2;
        }
        aVar.f3564a = i2;
        aVar.f3565b = i3;
        aVar.f3567d = i4;
        aVar.f3566c = obj;
        return aVar;
    }

    public final void i(C0232a aVar) {
        this.f3570c.add(aVar);
        int i2 = aVar.f3564a;
        F f2 = this.f3571d;
        if (i2 == 1) {
            int i3 = aVar.f3565b;
            int i4 = aVar.f3567d;
            RecyclerView recyclerView = f2.f3512c;
            recyclerView.offsetPositionRecordsForInsert(i3, i4);
            recyclerView.mItemsAddedOrRemoved = true;
        } else if (i2 == 2) {
            int i5 = aVar.f3565b;
            int i6 = aVar.f3567d;
            RecyclerView recyclerView2 = f2.f3512c;
            recyclerView2.offsetPositionRecordsForRemove(i5, i6, false);
            recyclerView2.mItemsAddedOrRemoved = true;
        } else if (i2 == 4) {
            int i7 = aVar.f3565b;
            int i8 = aVar.f3567d;
            Object obj = aVar.f3566c;
            RecyclerView recyclerView3 = f2.f3512c;
            recyclerView3.viewRangeUpdate(i7, i8, obj);
            recyclerView3.mItemsChanged = true;
        } else if (i2 == 8) {
            int i9 = aVar.f3565b;
            int i10 = aVar.f3567d;
            RecyclerView recyclerView4 = f2.f3512c;
            recyclerView4.offsetPositionRecordsForMove(i9, i10);
            recyclerView4.mItemsAddedOrRemoved = true;
        } else {
            throw new IllegalArgumentException("Unknown update op type for " + aVar);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:82:0x0152, code lost:
        if (r5 > r12.f3565b) goto L_0x0154;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:95:0x0181, code lost:
        if (r5 >= r12.f3565b) goto L_0x0154;
     */
    /* JADX WARNING: Removed duplicated region for block: B:174:0x0009 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x006b  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0070  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x008c  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0090  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x009f  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00a4  */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x0117  */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x0129  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void j() {
        /*
            r17 = this;
            r0 = r17
            java.util.ArrayList r1 = r0.f3569b
            androidx.recyclerview.widget.S r2 = r0.f3572e
            r2.getClass()
        L_0x0009:
            int r3 = r1.size()
            r4 = 1
            int r3 = r3 - r4
            r6 = 0
        L_0x0010:
            r7 = -1
            r8 = 8
            if (r3 < 0) goto L_0x0026
            java.lang.Object r9 = r1.get(r3)
            androidx.recyclerview.widget.a r9 = (androidx.recyclerview.widget.C0232a) r9
            int r9 = r9.f3564a
            if (r9 != r8) goto L_0x0022
            if (r6 == 0) goto L_0x0023
            goto L_0x0027
        L_0x0022:
            r6 = r4
        L_0x0023:
            int r3 = r3 + -1
            goto L_0x0010
        L_0x0026:
            r3 = r7
        L_0x0027:
            r6 = 0
            r9 = 4
            r10 = 2
            if (r3 == r7) goto L_0x01c5
            int r8 = r3 + 1
            java.lang.Object r11 = r1.get(r3)
            androidx.recyclerview.widget.a r11 = (androidx.recyclerview.widget.C0232a) r11
            java.lang.Object r12 = r1.get(r8)
            androidx.recyclerview.widget.a r12 = (androidx.recyclerview.widget.C0232a) r12
            int r13 = r12.f3564a
            if (r13 == r4) goto L_0x019b
            java.lang.Object r7 = r2.f3535b
            androidx.recyclerview.widget.b r7 = (androidx.recyclerview.widget.C0234b) r7
            if (r13 == r10) goto L_0x00a9
            if (r13 == r9) goto L_0x0047
            goto L_0x0009
        L_0x0047:
            int r5 = r11.f3567d
            int r10 = r12.f3565b
            if (r5 >= r10) goto L_0x0052
            int r10 = r10 + -1
            r12.f3565b = r10
            goto L_0x0064
        L_0x0052:
            int r13 = r12.f3567d
            int r10 = r10 + r13
            if (r5 >= r10) goto L_0x0064
            int r13 = r13 + -1
            r12.f3567d = r13
            int r5 = r11.f3565b
            java.lang.Object r10 = r12.f3566c
            androidx.recyclerview.widget.a r4 = r7.h(r9, r10, r5, r4)
            goto L_0x0065
        L_0x0064:
            r4 = r6
        L_0x0065:
            int r5 = r11.f3565b
            int r10 = r12.f3565b
            if (r5 > r10) goto L_0x0070
            int r10 = r10 + 1
            r12.f3565b = r10
            goto L_0x0084
        L_0x0070:
            int r13 = r12.f3567d
            int r10 = r10 + r13
            if (r5 >= r10) goto L_0x0084
            int r10 = r10 - r5
            int r5 = r5 + 1
            java.lang.Object r13 = r12.f3566c
            androidx.recyclerview.widget.a r5 = r7.h(r9, r13, r5, r10)
            int r9 = r12.f3567d
            int r9 = r9 - r10
            r12.f3567d = r9
            goto L_0x0085
        L_0x0084:
            r5 = r6
        L_0x0085:
            r1.set(r8, r11)
            int r8 = r12.f3567d
            if (r8 <= 0) goto L_0x0090
            r1.set(r3, r12)
            goto L_0x009d
        L_0x0090:
            r1.remove(r3)
            r7.getClass()
            r12.f3566c = r6
            J.d r6 = r7.f3568a
            r6.a(r12)
        L_0x009d:
            if (r4 == 0) goto L_0x00a2
            r1.add(r3, r4)
        L_0x00a2:
            if (r5 == 0) goto L_0x0009
            r1.add(r3, r5)
            goto L_0x0009
        L_0x00a9:
            int r9 = r11.f3565b
            int r13 = r11.f3567d
            int r14 = r12.f3565b
            if (r9 >= r13) goto L_0x00be
            if (r14 != r9) goto L_0x00bc
            int r14 = r12.f3567d
            int r9 = r13 - r9
            if (r14 != r9) goto L_0x00bc
            r5 = r4
        L_0x00ba:
            r9 = 0
            goto L_0x00cc
        L_0x00bc:
            r5 = 0
            goto L_0x00ba
        L_0x00be:
            int r15 = r13 + 1
            if (r14 != r15) goto L_0x00ca
            int r14 = r12.f3567d
            int r9 = r9 - r13
            if (r14 != r9) goto L_0x00ca
            r5 = r4
            r9 = r5
            goto L_0x00cc
        L_0x00ca:
            r9 = r4
            r5 = 0
        L_0x00cc:
            int r14 = r12.f3565b
            if (r13 >= r14) goto L_0x00d5
            int r14 = r14 + -1
            r12.f3565b = r14
            goto L_0x00f5
        L_0x00d5:
            int r15 = r12.f3567d
            int r14 = r14 + r15
            if (r13 >= r14) goto L_0x00f5
            int r15 = r15 + -1
            r12.f3567d = r15
            r11.f3564a = r10
            r11.f3567d = r4
            int r3 = r12.f3567d
            if (r3 != 0) goto L_0x0009
            r1.remove(r8)
            r7.getClass()
            r12.f3566c = r6
            J.d r3 = r7.f3568a
            r3.a(r12)
            goto L_0x0009
        L_0x00f5:
            int r4 = r11.f3565b
            int r13 = r12.f3565b
            if (r4 > r13) goto L_0x0100
            int r13 = r13 + 1
            r12.f3565b = r13
            goto L_0x0114
        L_0x0100:
            int r14 = r12.f3567d
            int r13 = r13 + r14
            if (r4 >= r13) goto L_0x0114
            int r13 = r13 - r4
            int r4 = r4 + 1
            androidx.recyclerview.widget.a r4 = r7.h(r10, r6, r4, r13)
            int r10 = r11.f3565b
            int r13 = r12.f3565b
            int r10 = r10 - r13
            r12.f3567d = r10
            goto L_0x0115
        L_0x0114:
            r4 = r6
        L_0x0115:
            if (r5 == 0) goto L_0x0129
            r1.set(r3, r12)
            r1.remove(r8)
            r7.getClass()
            r11.f3566c = r6
            J.d r3 = r7.f3568a
            r3.a(r11)
            goto L_0x0009
        L_0x0129:
            if (r9 == 0) goto L_0x015a
            if (r4 == 0) goto L_0x0143
            int r5 = r11.f3565b
            int r6 = r4.f3565b
            if (r5 <= r6) goto L_0x0138
            int r6 = r4.f3567d
            int r5 = r5 - r6
            r11.f3565b = r5
        L_0x0138:
            int r5 = r11.f3567d
            int r6 = r4.f3565b
            if (r5 <= r6) goto L_0x0143
            int r6 = r4.f3567d
            int r5 = r5 - r6
            r11.f3567d = r5
        L_0x0143:
            int r5 = r11.f3565b
            int r6 = r12.f3565b
            if (r5 <= r6) goto L_0x014e
            int r6 = r12.f3567d
            int r5 = r5 - r6
            r11.f3565b = r5
        L_0x014e:
            int r5 = r11.f3567d
            int r6 = r12.f3565b
            if (r5 <= r6) goto L_0x0184
        L_0x0154:
            int r6 = r12.f3567d
            int r5 = r5 - r6
            r11.f3567d = r5
            goto L_0x0184
        L_0x015a:
            if (r4 == 0) goto L_0x0172
            int r5 = r11.f3565b
            int r6 = r4.f3565b
            if (r5 < r6) goto L_0x0167
            int r6 = r4.f3567d
            int r5 = r5 - r6
            r11.f3565b = r5
        L_0x0167:
            int r5 = r11.f3567d
            int r6 = r4.f3565b
            if (r5 < r6) goto L_0x0172
            int r6 = r4.f3567d
            int r5 = r5 - r6
            r11.f3567d = r5
        L_0x0172:
            int r5 = r11.f3565b
            int r6 = r12.f3565b
            if (r5 < r6) goto L_0x017d
            int r6 = r12.f3567d
            int r5 = r5 - r6
            r11.f3565b = r5
        L_0x017d:
            int r5 = r11.f3567d
            int r6 = r12.f3565b
            if (r5 < r6) goto L_0x0184
            goto L_0x0154
        L_0x0184:
            r1.set(r3, r12)
            int r5 = r11.f3565b
            int r6 = r11.f3567d
            if (r5 == r6) goto L_0x0191
            r1.set(r8, r11)
            goto L_0x0194
        L_0x0191:
            r1.remove(r8)
        L_0x0194:
            if (r4 == 0) goto L_0x0009
            r1.add(r3, r4)
            goto L_0x0009
        L_0x019b:
            int r4 = r11.f3567d
            int r6 = r12.f3565b
            if (r4 >= r6) goto L_0x01a3
            r5 = r7
            goto L_0x01a4
        L_0x01a3:
            r5 = 0
        L_0x01a4:
            int r7 = r11.f3565b
            if (r7 >= r6) goto L_0x01aa
            int r5 = r5 + 1
        L_0x01aa:
            if (r6 > r7) goto L_0x01b1
            int r6 = r12.f3567d
            int r7 = r7 + r6
            r11.f3565b = r7
        L_0x01b1:
            int r6 = r12.f3565b
            if (r6 > r4) goto L_0x01ba
            int r7 = r12.f3567d
            int r4 = r4 + r7
            r11.f3567d = r4
        L_0x01ba:
            int r6 = r6 + r5
            r12.f3565b = r6
            r1.set(r3, r12)
            r1.set(r8, r11)
            goto L_0x0009
        L_0x01c5:
            int r2 = r1.size()
            r3 = 0
        L_0x01ca:
            if (r3 >= r2) goto L_0x029a
            java.lang.Object r11 = r1.get(r3)
            androidx.recyclerview.widget.a r11 = (androidx.recyclerview.widget.C0232a) r11
            int r12 = r11.f3564a
            if (r12 == r4) goto L_0x0292
            androidx.recyclerview.widget.F r13 = r0.f3571d
            if (r12 == r10) goto L_0x0239
            if (r12 == r9) goto L_0x01e5
            if (r12 == r8) goto L_0x01e0
            goto L_0x0295
        L_0x01e0:
            r0.i(r11)
            goto L_0x0295
        L_0x01e5:
            int r12 = r11.f3565b
            int r14 = r11.f3567d
            int r14 = r14 + r12
            r15 = r12
            r5 = 0
        L_0x01ec:
            if (r12 >= r14) goto L_0x021c
            androidx.recyclerview.widget.o0 r16 = r13.b(r12)
            if (r16 != 0) goto L_0x020a
            boolean r16 = r0.a(r12)
            if (r16 == 0) goto L_0x01fb
            goto L_0x020a
        L_0x01fb:
            if (r7 != r4) goto L_0x0208
            java.lang.Object r7 = r11.f3566c
            androidx.recyclerview.widget.a r5 = r0.h(r9, r7, r15, r5)
            r0.i(r5)
            r15 = r12
            r5 = 0
        L_0x0208:
            r7 = 0
            goto L_0x0218
        L_0x020a:
            if (r7 != 0) goto L_0x0217
            java.lang.Object r7 = r11.f3566c
            androidx.recyclerview.widget.a r5 = r0.h(r9, r7, r15, r5)
            r0.d(r5)
            r15 = r12
            r5 = 0
        L_0x0217:
            r7 = r4
        L_0x0218:
            int r5 = r5 + r4
            int r12 = r12 + 1
            goto L_0x01ec
        L_0x021c:
            int r12 = r11.f3567d
            if (r5 == r12) goto L_0x022d
            java.lang.Object r12 = r11.f3566c
            r11.f3566c = r6
            J.d r13 = r0.f3568a
            r13.a(r11)
            androidx.recyclerview.widget.a r11 = r0.h(r9, r12, r15, r5)
        L_0x022d:
            if (r7 != 0) goto L_0x0234
            r0.d(r11)
            goto L_0x0295
        L_0x0234:
            r0.i(r11)
            goto L_0x0295
        L_0x0239:
            int r5 = r11.f3565b
            int r7 = r11.f3567d
            int r7 = r7 + r5
            r12 = r5
            r14 = 0
            r15 = -1
        L_0x0241:
            if (r12 >= r7) goto L_0x0279
            androidx.recyclerview.widget.o0 r16 = r13.b(r12)
            if (r16 != 0) goto L_0x025f
            boolean r16 = r0.a(r12)
            if (r16 == 0) goto L_0x0250
            goto L_0x025f
        L_0x0250:
            if (r15 != r4) goto L_0x025b
            androidx.recyclerview.widget.a r15 = r0.h(r10, r6, r5, r14)
            r0.i(r15)
            r15 = r4
            goto L_0x025c
        L_0x025b:
            r15 = 0
        L_0x025c:
            r16 = 0
            goto L_0x026d
        L_0x025f:
            if (r15 != 0) goto L_0x026a
            androidx.recyclerview.widget.a r15 = r0.h(r10, r6, r5, r14)
            r0.d(r15)
            r15 = r4
            goto L_0x026b
        L_0x026a:
            r15 = 0
        L_0x026b:
            r16 = r4
        L_0x026d:
            if (r15 == 0) goto L_0x0273
            int r12 = r12 - r14
            int r7 = r7 - r14
            r14 = r4
            goto L_0x0275
        L_0x0273:
            int r14 = r14 + 1
        L_0x0275:
            int r12 = r12 + r4
            r15 = r16
            goto L_0x0241
        L_0x0279:
            int r7 = r11.f3567d
            if (r14 == r7) goto L_0x0288
            r11.f3566c = r6
            J.d r7 = r0.f3568a
            r7.a(r11)
            androidx.recyclerview.widget.a r11 = r0.h(r10, r6, r5, r14)
        L_0x0288:
            if (r15 != 0) goto L_0x028e
            r0.d(r11)
            goto L_0x0295
        L_0x028e:
            r0.i(r11)
            goto L_0x0295
        L_0x0292:
            r0.i(r11)
        L_0x0295:
            int r3 = r3 + 1
            r7 = -1
            goto L_0x01ca
        L_0x029a:
            r1.clear()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.C0234b.j():void");
    }

    public final void k(C0232a aVar) {
        aVar.f3566c = null;
        this.f3568a.a(aVar);
    }

    public final void l(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            k((C0232a) arrayList.get(i2));
        }
        arrayList.clear();
    }

    public final int m(int i2, int i3) {
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        ArrayList arrayList = this.f3570c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            C0232a aVar = (C0232a) arrayList.get(size);
            int i10 = aVar.f3564a;
            if (i10 == 8) {
                int i11 = aVar.f3565b;
                int i12 = aVar.f3567d;
                if (i11 < i12) {
                    i6 = i11;
                    i5 = i12;
                } else {
                    i5 = i11;
                    i6 = i12;
                }
                if (i2 < i6 || i2 > i5) {
                    if (i2 < i11) {
                        if (i3 == 1) {
                            aVar.f3565b = i11 + 1;
                            i7 = i12 + 1;
                        } else if (i3 == 2) {
                            aVar.f3565b = i11 - 1;
                            i7 = i12 - 1;
                        }
                        aVar.f3567d = i7;
                    }
                } else if (i6 == i11) {
                    if (i3 == 1) {
                        i9 = i12 + 1;
                    } else {
                        if (i3 == 2) {
                            i9 = i12 - 1;
                        }
                        i2++;
                    }
                    aVar.f3567d = i9;
                    i2++;
                } else {
                    if (i3 == 1) {
                        i8 = i11 + 1;
                    } else {
                        if (i3 == 2) {
                            i8 = i11 - 1;
                        }
                        i2--;
                    }
                    aVar.f3565b = i8;
                    i2--;
                }
            } else {
                int i13 = aVar.f3565b;
                if (i13 > i2) {
                    if (i3 == 1) {
                        i4 = i13 + 1;
                    } else if (i3 == 2) {
                        i4 = i13 - 1;
                    }
                    aVar.f3565b = i4;
                } else if (i10 == 1) {
                    i2 -= aVar.f3567d;
                } else if (i10 == 2) {
                    i2 += aVar.f3567d;
                }
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            C0232a aVar2 = (C0232a) arrayList.get(size2);
            if (aVar2.f3564a == 8) {
                int i14 = aVar2.f3567d;
                if (i14 != aVar2.f3565b && i14 >= 0) {
                }
            } else if (aVar2.f3567d > 0) {
            }
            arrayList.remove(size2);
            k(aVar2);
        }
        return i2;
    }
}
