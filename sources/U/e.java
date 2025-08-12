package u;

import C0.m;
import androidx.constraintlayout.widget.f;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import s.c;
import v.C0446b;
import v.C0449e;

public final class e extends d {

    /* renamed from: A0  reason: collision with root package name */
    public int f5598A0;

    /* renamed from: B0  reason: collision with root package name */
    public C0416b[] f5599B0;

    /* renamed from: C0  reason: collision with root package name */
    public C0416b[] f5600C0;

    /* renamed from: D0  reason: collision with root package name */
    public int f5601D0;

    /* renamed from: E0  reason: collision with root package name */
    public boolean f5602E0;

    /* renamed from: F0  reason: collision with root package name */
    public boolean f5603F0;

    /* renamed from: G0  reason: collision with root package name */
    public WeakReference f5604G0;

    /* renamed from: H0  reason: collision with root package name */
    public WeakReference f5605H0;

    /* renamed from: I0  reason: collision with root package name */
    public WeakReference f5606I0;

    /* renamed from: J0  reason: collision with root package name */
    public WeakReference f5607J0;

    /* renamed from: K0  reason: collision with root package name */
    public final HashSet f5608K0;
    public final C0446b L0;

    /* renamed from: q0  reason: collision with root package name */
    public ArrayList f5609q0 = new ArrayList();

    /* renamed from: r0  reason: collision with root package name */
    public final m f5610r0 = new m(this);

    /* renamed from: s0  reason: collision with root package name */
    public final C0449e f5611s0;

    /* renamed from: t0  reason: collision with root package name */
    public int f5612t0;

    /* renamed from: u0  reason: collision with root package name */
    public f f5613u0;

    /* renamed from: v0  reason: collision with root package name */
    public boolean f5614v0;

    /* renamed from: w0  reason: collision with root package name */
    public final c f5615w0;

    /* renamed from: x0  reason: collision with root package name */
    public int f5616x0;

    /* renamed from: y0  reason: collision with root package name */
    public int f5617y0;

    /* renamed from: z0  reason: collision with root package name */
    public int f5618z0;

    /* JADX WARNING: type inference failed for: r0v2, types: [java.lang.Object, v.e] */
    /* JADX WARNING: type inference failed for: r2v0, types: [java.lang.Object, v.b] */
    /* JADX WARNING: type inference failed for: r0v5, types: [java.lang.Object, v.b] */
    public e() {
        ? obj = new Object();
        obj.f5792b = true;
        obj.f5793c = true;
        obj.f5795e = new ArrayList();
        new ArrayList();
        obj.f5796f = null;
        obj.g = new Object();
        obj.f5797h = new ArrayList();
        obj.f5791a = this;
        obj.f5794d = this;
        this.f5611s0 = obj;
        this.f5613u0 = null;
        this.f5614v0 = false;
        this.f5615w0 = new c();
        this.f5618z0 = 0;
        this.f5598A0 = 0;
        this.f5599B0 = new C0416b[4];
        this.f5600C0 = new C0416b[4];
        this.f5601D0 = 257;
        this.f5602E0 = false;
        this.f5603F0 = false;
        this.f5604G0 = null;
        this.f5605H0 = null;
        this.f5606I0 = null;
        this.f5607J0 = null;
        this.f5608K0 = new HashSet();
        this.L0 = new Object();
    }

    public static void V(d dVar, f fVar, C0446b bVar) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        int i2;
        int i3;
        int i4;
        if (fVar != null) {
            if (dVar.f5570g0 == 8 || (dVar instanceof h) || (dVar instanceof C0415a)) {
                bVar.f5784e = 0;
                bVar.f5785f = 0;
                return;
            }
            int[] iArr = dVar.f5587p0;
            bVar.f5780a = iArr[0];
            bVar.f5781b = iArr[1];
            bVar.f5782c = dVar.q();
            bVar.f5783d = dVar.k();
            bVar.f5787i = false;
            bVar.f5788j = 0;
            if (bVar.f5780a == 3) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (bVar.f5781b == 3) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (!z2 || dVar.f5554W <= 0.0f) {
                z4 = false;
            } else {
                z4 = true;
            }
            if (!z3 || dVar.f5554W <= 0.0f) {
                z5 = false;
            } else {
                z5 = true;
            }
            if (z2 && dVar.t(0) && dVar.f5589r == 0 && !z4) {
                bVar.f5780a = 2;
                if (z3 && dVar.f5590s == 0) {
                    bVar.f5780a = 1;
                }
                z2 = false;
            }
            if (z3 && dVar.t(1) && dVar.f5590s == 0 && !z5) {
                bVar.f5781b = 2;
                if (z2 && dVar.f5589r == 0) {
                    bVar.f5781b = 1;
                }
                z3 = false;
            }
            if (dVar.A()) {
                bVar.f5780a = 1;
                z2 = false;
            }
            if (dVar.B()) {
                bVar.f5781b = 1;
                z3 = false;
            }
            int[] iArr2 = dVar.f5591t;
            if (z4) {
                if (iArr2[0] == 4) {
                    bVar.f5780a = 1;
                } else if (!z3) {
                    if (bVar.f5781b == 1) {
                        i4 = bVar.f5783d;
                    } else {
                        bVar.f5780a = 2;
                        fVar.b(dVar, bVar);
                        i4 = bVar.f5785f;
                    }
                    bVar.f5780a = 1;
                    bVar.f5782c = (int) (dVar.f5554W * ((float) i4));
                }
            }
            if (z5) {
                if (iArr2[1] == 4) {
                    bVar.f5781b = 1;
                } else if (!z2) {
                    if (bVar.f5780a == 1) {
                        i2 = bVar.f5782c;
                    } else {
                        bVar.f5781b = 2;
                        fVar.b(dVar, bVar);
                        i2 = bVar.f5784e;
                    }
                    bVar.f5781b = 1;
                    if (dVar.f5555X == -1) {
                        i3 = (int) (((float) i2) / dVar.f5554W);
                    } else {
                        i3 = (int) (dVar.f5554W * ((float) i2));
                    }
                    bVar.f5783d = i3;
                }
            }
            fVar.b(dVar, bVar);
            dVar.O(bVar.f5784e);
            dVar.L(bVar.f5785f);
            dVar.f5538E = bVar.f5786h;
            dVar.I(bVar.g);
            bVar.f5788j = 0;
        }
    }

    public final void C() {
        this.f5615w0.t();
        this.f5616x0 = 0;
        this.f5617y0 = 0;
        X();
    }

    public final void F(m mVar) {
        super.F(mVar);
        int size = this.f5609q0.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((d) this.f5609q0.get(i2)).F(mVar);
        }
    }

    public final void P(boolean z2, boolean z3) {
        super.P(z2, z3);
        int size = this.f5609q0.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((d) this.f5609q0.get(i2)).P(z2, z3);
        }
    }

    public final void R(d dVar, int i2) {
        if (i2 == 0) {
            int i3 = this.f5618z0 + 1;
            C0416b[] bVarArr = this.f5600C0;
            if (i3 >= bVarArr.length) {
                this.f5600C0 = (C0416b[]) Arrays.copyOf(bVarArr, bVarArr.length * 2);
            }
            C0416b[] bVarArr2 = this.f5600C0;
            int i4 = this.f5618z0;
            bVarArr2[i4] = new C0416b(dVar, 0, this.f5614v0);
            this.f5618z0 = i4 + 1;
        } else if (i2 == 1) {
            int i5 = this.f5598A0 + 1;
            C0416b[] bVarArr3 = this.f5599B0;
            if (i5 >= bVarArr3.length) {
                this.f5599B0 = (C0416b[]) Arrays.copyOf(bVarArr3, bVarArr3.length * 2);
            }
            C0416b[] bVarArr4 = this.f5599B0;
            int i6 = this.f5598A0;
            bVarArr4[i6] = new C0416b(dVar, 1, this.f5614v0);
            this.f5598A0 = i6 + 1;
        }
    }

    public final void S(c cVar) {
        int i2;
        boolean W2 = W(64);
        b(cVar, W2);
        int size = this.f5609q0.size();
        boolean z2 = false;
        for (int i3 = 0; i3 < size; i3++) {
            d dVar = (d) this.f5609q0.get(i3);
            boolean[] zArr = dVar.S;
            zArr[0] = false;
            zArr[1] = false;
            if (dVar instanceof C0415a) {
                z2 = true;
            }
        }
        if (z2) {
            for (int i4 = 0; i4 < size; i4++) {
                d dVar2 = (d) this.f5609q0.get(i4);
                if (dVar2 instanceof C0415a) {
                    C0415a aVar = (C0415a) dVar2;
                    for (int i5 = 0; i5 < aVar.f5677r0; i5++) {
                        d dVar3 = aVar.f5676q0[i5];
                        if (aVar.f5508t0 || dVar3.c()) {
                            int i6 = aVar.f5507s0;
                            if (i6 == 0 || i6 == 1) {
                                dVar3.S[0] = true;
                            } else if (i6 == 2 || i6 == 3) {
                                dVar3.S[1] = true;
                            }
                        }
                    }
                }
            }
        }
        HashSet hashSet = this.f5608K0;
        hashSet.clear();
        for (int i7 = 0; i7 < size; i7++) {
            d dVar4 = (d) this.f5609q0.get(i7);
            dVar4.getClass();
            boolean z3 = dVar4 instanceof g;
            if (z3 || (dVar4 instanceof h)) {
                if (z3) {
                    hashSet.add(dVar4);
                } else {
                    dVar4.b(cVar, W2);
                }
            }
        }
        while (hashSet.size() > 0) {
            int size2 = hashSet.size();
            Iterator it = hashSet.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                g gVar = (g) ((d) it.next());
                int i8 = 0;
                while (true) {
                    if (i8 < gVar.f5677r0) {
                        if (hashSet.contains(gVar.f5676q0[i8])) {
                            gVar.b(cVar, W2);
                            hashSet.remove(gVar);
                            break;
                        }
                        i8++;
                    }
                }
            }
            if (size2 == hashSet.size()) {
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    ((d) it2.next()).b(cVar, W2);
                }
                hashSet.clear();
            }
        }
        if (c.f5362q) {
            HashSet hashSet2 = new HashSet();
            for (int i9 = 0; i9 < size; i9++) {
                d dVar5 = (d) this.f5609q0.get(i9);
                dVar5.getClass();
                if (!(dVar5 instanceof g) && !(dVar5 instanceof h)) {
                    hashSet2.add(dVar5);
                }
            }
            if (this.f5587p0[0] == 2) {
                i2 = 0;
            } else {
                i2 = 1;
            }
            a(this, cVar, hashSet2, i2, false);
            Iterator it3 = hashSet2.iterator();
            while (it3.hasNext()) {
                d dVar6 = (d) it3.next();
                j.b(this, cVar, dVar6);
                dVar6.b(cVar, W2);
            }
        } else {
            for (int i10 = 0; i10 < size; i10++) {
                d dVar7 = (d) this.f5609q0.get(i10);
                if (dVar7 instanceof e) {
                    int[] iArr = dVar7.f5587p0;
                    int i11 = iArr[0];
                    int i12 = iArr[1];
                    if (i11 == 2) {
                        dVar7.M(1);
                    }
                    if (i12 == 2) {
                        dVar7.N(1);
                    }
                    dVar7.b(cVar, W2);
                    if (i11 == 2) {
                        dVar7.M(i11);
                    }
                    if (i12 == 2) {
                        dVar7.N(i12);
                    }
                } else {
                    j.b(this, cVar, dVar7);
                    if (!(dVar7 instanceof g) && !(dVar7 instanceof h)) {
                        dVar7.b(cVar, W2);
                    }
                }
            }
        }
        if (this.f5618z0 > 0) {
            j.a(this, cVar, (ArrayList) null, 0);
        }
        if (this.f5598A0 > 0) {
            j.a(this, cVar, (ArrayList) null, 1);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:36:0x00ba  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x00dc  */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x0108 A[EDGE_INSN: B:75:0x0108->B:60:0x0108 ?: BREAK  , SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean T(int r14, boolean r15) {
        /*
            r13 = this;
            r0 = 1
            r15 = r15 & r0
            v.e r1 = r13.f5611s0
            u.e r2 = r1.f5791a
            r3 = 0
            int r4 = r2.j(r3)
            int r5 = r2.j(r0)
            int r6 = r2.r()
            int r7 = r2.s()
            java.util.ArrayList r8 = r1.f5795e
            if (r15 == 0) goto L_0x006e
            r9 = 2
            if (r4 == r9) goto L_0x0020
            if (r5 != r9) goto L_0x006e
        L_0x0020:
            java.util.Iterator r10 = r8.iterator()
        L_0x0024:
            boolean r11 = r10.hasNext()
            if (r11 == 0) goto L_0x003b
            java.lang.Object r11 = r10.next()
            v.o r11 = (v.o) r11
            int r12 = r11.f5827f
            if (r12 != r14) goto L_0x0024
            boolean r11 = r11.k()
            if (r11 != 0) goto L_0x0024
            r15 = r3
        L_0x003b:
            if (r14 != 0) goto L_0x0057
            if (r15 == 0) goto L_0x006e
            if (r4 != r9) goto L_0x006e
            r2.M(r0)
            int r15 = r1.d(r2, r3)
            r2.O(r15)
            v.k r15 = r2.f5564d
            v.g r15 = r15.f5826e
            int r9 = r2.q()
        L_0x0053:
            r15.d(r9)
            goto L_0x006e
        L_0x0057:
            if (r15 == 0) goto L_0x006e
            if (r5 != r9) goto L_0x006e
            r2.N(r0)
            int r15 = r1.d(r2, r0)
            r2.L(r15)
            v.m r15 = r2.f5566e
            v.g r15 = r15.f5826e
            int r9 = r2.k()
            goto L_0x0053
        L_0x006e:
            int[] r15 = r2.f5587p0
            r9 = 4
            if (r14 != 0) goto L_0x008f
            r15 = r15[r3]
            if (r15 == r0) goto L_0x0079
            if (r15 != r9) goto L_0x0096
        L_0x0079:
            int r15 = r2.q()
            int r15 = r15 + r6
            v.k r7 = r2.f5564d
            v.f r7 = r7.f5829i
            r7.d(r15)
            v.k r7 = r2.f5564d
            v.g r7 = r7.f5826e
            int r15 = r15 - r6
            r7.d(r15)
        L_0x008d:
            r15 = r0
            goto L_0x00ad
        L_0x008f:
            r15 = r15[r0]
            if (r15 == r0) goto L_0x0098
            if (r15 != r9) goto L_0x0096
            goto L_0x0098
        L_0x0096:
            r15 = r3
            goto L_0x00ad
        L_0x0098:
            int r15 = r2.k()
            int r15 = r15 + r7
            v.m r6 = r2.f5566e
            v.f r6 = r6.f5829i
            r6.d(r15)
            v.m r6 = r2.f5566e
            v.g r6 = r6.f5826e
            int r15 = r15 - r7
            r6.d(r15)
            goto L_0x008d
        L_0x00ad:
            r1.g()
            java.util.Iterator r1 = r8.iterator()
        L_0x00b4:
            boolean r6 = r1.hasNext()
            if (r6 == 0) goto L_0x00d2
            java.lang.Object r6 = r1.next()
            v.o r6 = (v.o) r6
            int r7 = r6.f5827f
            if (r7 == r14) goto L_0x00c5
            goto L_0x00b4
        L_0x00c5:
            u.d r7 = r6.f5823b
            if (r7 != r2) goto L_0x00ce
            boolean r7 = r6.g
            if (r7 != 0) goto L_0x00ce
            goto L_0x00b4
        L_0x00ce:
            r6.e()
            goto L_0x00b4
        L_0x00d2:
            java.util.Iterator r1 = r8.iterator()
        L_0x00d6:
            boolean r6 = r1.hasNext()
            if (r6 == 0) goto L_0x0108
            java.lang.Object r6 = r1.next()
            v.o r6 = (v.o) r6
            int r7 = r6.f5827f
            if (r7 == r14) goto L_0x00e7
            goto L_0x00d6
        L_0x00e7:
            if (r15 != 0) goto L_0x00ee
            u.d r7 = r6.f5823b
            if (r7 != r2) goto L_0x00ee
            goto L_0x00d6
        L_0x00ee:
            v.f r7 = r6.f5828h
            boolean r7 = r7.f5806j
            if (r7 != 0) goto L_0x00f6
        L_0x00f4:
            r0 = r3
            goto L_0x0108
        L_0x00f6:
            v.f r7 = r6.f5829i
            boolean r7 = r7.f5806j
            if (r7 != 0) goto L_0x00fd
            goto L_0x00f4
        L_0x00fd:
            boolean r7 = r6 instanceof v.C0447c
            if (r7 != 0) goto L_0x00d6
            v.g r6 = r6.f5826e
            boolean r6 = r6.f5806j
            if (r6 != 0) goto L_0x00d6
            goto L_0x00f4
        L_0x0108:
            r2.M(r4)
            r2.N(r5)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: u.e.T(int, boolean):boolean");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r23v0, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v1, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v6, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v10, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v3, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v18, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v20, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v15, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v90, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v72, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v41, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r23v1, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r23v2, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v87, resolved type: u.a} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v88, resolved type: u.a} */
    /* JADX WARNING: type inference failed for: r6v4, types: [boolean] */
    /* JADX WARNING: type inference failed for: r6v9 */
    /* JADX WARNING: type inference failed for: r6v10 */
    /* JADX WARNING: type inference failed for: r5v53, types: [java.lang.Object, v.b] */
    /* JADX WARNING: Code restructure failed: missing block: B:157:0x029c, code lost:
        r27 = r0;
        r26 = r4;
        r25 = r8;
        r28 = r9;
        r8 = r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:356:0x0605, code lost:
        r5 = r21;
        r4 = r25;
        r3 = r27;
        r2 = r28;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:341:0x05d1  */
    /* JADX WARNING: Removed duplicated region for block: B:358:0x0610  */
    /* JADX WARNING: Removed duplicated region for block: B:364:0x0629  */
    /* JADX WARNING: Removed duplicated region for block: B:367:0x062f  */
    /* JADX WARNING: Removed duplicated region for block: B:372:0x0645  */
    /* JADX WARNING: Removed duplicated region for block: B:379:0x065c  */
    /* JADX WARNING: Removed duplicated region for block: B:380:0x065e  */
    /* JADX WARNING: Removed duplicated region for block: B:390:0x067c  */
    /* JADX WARNING: Removed duplicated region for block: B:391:0x067e  */
    /* JADX WARNING: Removed duplicated region for block: B:394:0x0688  */
    /* JADX WARNING: Removed duplicated region for block: B:400:0x06a5  */
    /* JADX WARNING: Removed duplicated region for block: B:432:0x070d A[SYNTHETIC, Splitter:B:432:0x070d] */
    /* JADX WARNING: Removed duplicated region for block: B:439:0x0733 A[SYNTHETIC, Splitter:B:439:0x0733] */
    /* JADX WARNING: Removed duplicated region for block: B:456:0x0766 A[Catch:{ Exception -> 0x078b }] */
    /* JADX WARNING: Removed duplicated region for block: B:473:0x078f A[Catch:{ Exception -> 0x0783 }] */
    /* JADX WARNING: Removed duplicated region for block: B:482:0x07c9  */
    /* JADX WARNING: Removed duplicated region for block: B:489:0x07ed  */
    /* JADX WARNING: Removed duplicated region for block: B:495:0x0807 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:513:0x087f  */
    /* JADX WARNING: Removed duplicated region for block: B:514:0x088a  */
    /* JADX WARNING: Removed duplicated region for block: B:517:0x089d  */
    /* JADX WARNING: Removed duplicated region for block: B:518:0x08a5  */
    /* JADX WARNING: Removed duplicated region for block: B:520:0x08a9  */
    /* JADX WARNING: Removed duplicated region for block: B:533:0x08dc  */
    /* JADX WARNING: Removed duplicated region for block: B:535:0x08e0  */
    /* JADX WARNING: Removed duplicated region for block: B:536:0x08e2  */
    /* JADX WARNING: Removed duplicated region for block: B:540:0x08f1  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void U() {
        /*
            r30 = this;
            r1 = r30
            boolean[] r2 = u.j.f5678a
            r3 = 0
            r1.f5556Y = r3
            r1.f5557Z = r3
            r1.f5602E0 = r3
            r1.f5603F0 = r3
            java.util.ArrayList r0 = r1.f5609q0
            int r4 = r0.size()
            int r0 = r30.q()
            int r0 = java.lang.Math.max(r3, r0)
            int r5 = r30.k()
            int r5 = java.lang.Math.max(r3, r5)
            int[] r6 = r1.f5587p0
            r7 = 1
            r8 = r6[r7]
            r9 = r6[r3]
            int r10 = r1.f5612t0
            u.c r11 = r1.f5542J
            u.c r12 = r1.f5541I
            if (r10 != 0) goto L_0x024e
            int r10 = r1.f5601D0
            boolean r10 = u.j.c(r10, r7)
            if (r10 == 0) goto L_0x024e
            androidx.constraintlayout.widget.f r10 = r1.f5613u0
            r15 = r6[r3]
            r13 = r6[r7]
            r30.E()
            java.util.ArrayList r14 = r1.f5609q0
            int r3 = r14.size()
            r7 = 0
        L_0x004a:
            if (r7 >= r3) goto L_0x0058
            java.lang.Object r18 = r14.get(r7)
            u.d r18 = (u.d) r18
            r18.E()
            int r7 = r7 + 1
            goto L_0x004a
        L_0x0058:
            boolean r7 = r1.f5614v0
            r18 = r2
            r2 = 1
            if (r15 != r2) goto L_0x0068
            int r2 = r30.q()
            r15 = 0
            r1.J(r15, r2)
            goto L_0x006e
        L_0x0068:
            r15 = 0
            r12.l(r15)
            r1.f5556Y = r15
        L_0x006e:
            r2 = 0
            r15 = 0
            r19 = 0
        L_0x0072:
            r20 = 1056964608(0x3f000000, float:0.5)
            if (r2 >= r3) goto L_0x00d7
            java.lang.Object r21 = r14.get(r2)
            r22 = r12
            r12 = r21
            u.d r12 = (u.d) r12
            r21 = r5
            boolean r5 = r12 instanceof u.h
            if (r5 == 0) goto L_0x00be
            u.h r12 = (u.h) r12
            int r5 = r12.f5674u0
            r23 = r6
            r6 = 1
            if (r5 != r6) goto L_0x00ce
            int r5 = r12.f5671r0
            r6 = -1
            if (r5 == r6) goto L_0x0098
        L_0x0094:
            r12.R(r5)
            goto L_0x00bc
        L_0x0098:
            int r5 = r12.f5672s0
            if (r5 == r6) goto L_0x00aa
            boolean r5 = r30.A()
            if (r5 == 0) goto L_0x00aa
            int r5 = r30.q()
            int r6 = r12.f5672s0
            int r5 = r5 - r6
            goto L_0x0094
        L_0x00aa:
            boolean r5 = r30.A()
            if (r5 == 0) goto L_0x00bc
            float r5 = r12.f5670q0
            int r6 = r30.q()
            float r6 = (float) r6
            float r5 = r5 * r6
            float r5 = r5 + r20
            int r5 = (int) r5
            goto L_0x0094
        L_0x00bc:
            r15 = 1
            goto L_0x00ce
        L_0x00be:
            r23 = r6
            boolean r5 = r12 instanceof u.C0415a
            if (r5 == 0) goto L_0x00ce
            u.a r12 = (u.C0415a) r12
            int r5 = r12.U()
            if (r5 != 0) goto L_0x00ce
            r19 = 1
        L_0x00ce:
            int r2 = r2 + 1
            r5 = r21
            r12 = r22
            r6 = r23
            goto L_0x0072
        L_0x00d7:
            r21 = r5
            r23 = r6
            r22 = r12
            if (r15 == 0) goto L_0x00fc
            r2 = 0
        L_0x00e0:
            if (r2 >= r3) goto L_0x00fc
            java.lang.Object r5 = r14.get(r2)
            u.d r5 = (u.d) r5
            boolean r6 = r5 instanceof u.h
            if (r6 == 0) goto L_0x00f8
            u.h r5 = (u.h) r5
            int r6 = r5.f5674u0
            r12 = 1
            if (r6 != r12) goto L_0x00f8
            r6 = 0
            v.C0452h.c(r6, r10, r5, r7)
            goto L_0x00f9
        L_0x00f8:
            r6 = 0
        L_0x00f9:
            int r2 = r2 + 1
            goto L_0x00e0
        L_0x00fc:
            r6 = 0
            v.C0452h.c(r6, r10, r1, r7)
            if (r19 == 0) goto L_0x0126
            r2 = 0
        L_0x0103:
            if (r2 >= r3) goto L_0x0126
            java.lang.Object r5 = r14.get(r2)
            u.d r5 = (u.d) r5
            boolean r6 = r5 instanceof u.C0415a
            if (r6 == 0) goto L_0x0122
            u.a r5 = (u.C0415a) r5
            int r6 = r5.U()
            if (r6 != 0) goto L_0x0122
            boolean r6 = r5.T()
            if (r6 == 0) goto L_0x0122
            r6 = 1
            v.C0452h.c(r6, r10, r5, r7)
            goto L_0x0123
        L_0x0122:
            r6 = 1
        L_0x0123:
            int r2 = r2 + 1
            goto L_0x0103
        L_0x0126:
            r6 = 1
            if (r13 != r6) goto L_0x0132
            int r2 = r30.k()
            r5 = 0
            r1.K(r5, r2)
            goto L_0x0138
        L_0x0132:
            r5 = 0
            r11.l(r5)
            r1.f5557Z = r5
        L_0x0138:
            r2 = 0
            r5 = 0
            r6 = 0
        L_0x013b:
            if (r2 >= r3) goto L_0x018d
            java.lang.Object r12 = r14.get(r2)
            u.d r12 = (u.d) r12
            boolean r13 = r12 instanceof u.h
            if (r13 == 0) goto L_0x017c
            u.h r12 = (u.h) r12
            int r13 = r12.f5674u0
            if (r13 != 0) goto L_0x018a
            int r5 = r12.f5671r0
            r13 = -1
            if (r5 == r13) goto L_0x0156
        L_0x0152:
            r12.R(r5)
            goto L_0x017a
        L_0x0156:
            int r5 = r12.f5672s0
            if (r5 == r13) goto L_0x0168
            boolean r5 = r30.B()
            if (r5 == 0) goto L_0x0168
            int r5 = r30.k()
            int r13 = r12.f5672s0
            int r5 = r5 - r13
            goto L_0x0152
        L_0x0168:
            boolean r5 = r30.B()
            if (r5 == 0) goto L_0x017a
            float r5 = r12.f5670q0
            int r13 = r30.k()
            float r13 = (float) r13
            float r5 = r5 * r13
            float r5 = r5 + r20
            int r5 = (int) r5
            goto L_0x0152
        L_0x017a:
            r5 = 1
            goto L_0x018a
        L_0x017c:
            boolean r13 = r12 instanceof u.C0415a
            if (r13 == 0) goto L_0x018a
            u.a r12 = (u.C0415a) r12
            int r12 = r12.U()
            r13 = 1
            if (r12 != r13) goto L_0x018a
            r6 = 1
        L_0x018a:
            int r2 = r2 + 1
            goto L_0x013b
        L_0x018d:
            if (r5 == 0) goto L_0x01a9
            r2 = 0
        L_0x0190:
            if (r2 >= r3) goto L_0x01a9
            java.lang.Object r5 = r14.get(r2)
            u.d r5 = (u.d) r5
            boolean r12 = r5 instanceof u.h
            if (r12 == 0) goto L_0x01a6
            u.h r5 = (u.h) r5
            int r12 = r5.f5674u0
            if (r12 != 0) goto L_0x01a6
            r12 = 1
            v.C0452h.i(r12, r10, r5)
        L_0x01a6:
            int r2 = r2 + 1
            goto L_0x0190
        L_0x01a9:
            r2 = 0
            v.C0452h.i(r2, r10, r1)
            if (r6 == 0) goto L_0x01d1
            r2 = 0
        L_0x01b0:
            if (r2 >= r3) goto L_0x01d1
            java.lang.Object r5 = r14.get(r2)
            u.d r5 = (u.d) r5
            boolean r6 = r5 instanceof u.C0415a
            if (r6 == 0) goto L_0x01ce
            u.a r5 = (u.C0415a) r5
            int r6 = r5.U()
            r12 = 1
            if (r6 != r12) goto L_0x01ce
            boolean r6 = r5.T()
            if (r6 == 0) goto L_0x01ce
            v.C0452h.i(r12, r10, r5)
        L_0x01ce:
            int r2 = r2 + 1
            goto L_0x01b0
        L_0x01d1:
            r2 = 0
        L_0x01d2:
            if (r2 >= r3) goto L_0x0208
            java.lang.Object r5 = r14.get(r2)
            u.d r5 = (u.d) r5
            boolean r6 = r5.z()
            if (r6 == 0) goto L_0x0205
            boolean r6 = v.C0452h.a(r5)
            if (r6 == 0) goto L_0x0205
            v.b r6 = v.C0452h.f5810a
            V(r5, r10, r6)
            boolean r6 = r5 instanceof u.h
            if (r6 == 0) goto L_0x0200
            r6 = r5
            u.h r6 = (u.h) r6
            int r6 = r6.f5674u0
            if (r6 != 0) goto L_0x01fb
            r6 = 0
        L_0x01f7:
            v.C0452h.i(r6, r10, r5)
            goto L_0x0205
        L_0x01fb:
            r6 = 0
            v.C0452h.c(r6, r10, r5, r7)
            goto L_0x0205
        L_0x0200:
            r6 = 0
            v.C0452h.c(r6, r10, r5, r7)
            goto L_0x01f7
        L_0x0205:
            int r2 = r2 + 1
            goto L_0x01d2
        L_0x0208:
            r2 = 0
        L_0x0209:
            if (r2 >= r4) goto L_0x0256
            java.util.ArrayList r3 = r1.f5609q0
            java.lang.Object r3 = r3.get(r2)
            u.d r3 = (u.d) r3
            boolean r5 = r3.z()
            if (r5 == 0) goto L_0x024b
            boolean r5 = r3 instanceof u.h
            if (r5 != 0) goto L_0x024b
            boolean r5 = r3 instanceof u.C0415a
            if (r5 != 0) goto L_0x024b
            boolean r5 = r3 instanceof u.g
            if (r5 != 0) goto L_0x024b
            boolean r5 = r3.F
            if (r5 != 0) goto L_0x024b
            r5 = 0
            int r6 = r3.j(r5)
            r5 = 1
            int r7 = r3.j(r5)
            r10 = 3
            if (r6 != r10) goto L_0x0241
            int r6 = r3.f5589r
            if (r6 == r5) goto L_0x0241
            if (r7 != r10) goto L_0x0241
            int r6 = r3.f5590s
            if (r6 == r5) goto L_0x0241
            goto L_0x024b
        L_0x0241:
            v.b r5 = new v.b
            r5.<init>()
            androidx.constraintlayout.widget.f r6 = r1.f5613u0
            V(r3, r6, r5)
        L_0x024b:
            int r2 = r2 + 1
            goto L_0x0209
        L_0x024e:
            r18 = r2
            r21 = r5
            r23 = r6
            r22 = r12
        L_0x0256:
            s.c r2 = r1.f5615w0
            r5 = 2
            if (r4 <= r5) goto L_0x0260
            if (r9 == r5) goto L_0x026c
            if (r8 != r5) goto L_0x0260
            goto L_0x026c
        L_0x0260:
            r3 = r0
            r26 = r4
            r4 = r8
            r24 = r11
            r5 = r21
            r8 = r2
            r2 = r9
            goto L_0x064a
        L_0x026c:
            int r7 = r1.f5601D0
            r10 = 1024(0x400, float:1.435E-42)
            boolean r7 = u.j.c(r7, r10)
            if (r7 == 0) goto L_0x0260
            androidx.constraintlayout.widget.f r7 = r1.f5613u0
            java.util.ArrayList r10 = r1.f5609q0
            int r12 = r10.size()
            r13 = 0
        L_0x027f:
            if (r13 >= r12) goto L_0x02b2
            java.lang.Object r14 = r10.get(r13)
            u.d r14 = (u.d) r14
            r15 = 0
            r6 = r23[r15]
            r17 = 1
            r5 = r23[r17]
            int[] r3 = r14.f5587p0
            r24 = r11
            r11 = r3[r15]
            r3 = r3[r17]
            boolean r3 = v.C0452h.h(r6, r5, r11, r3)
            if (r3 != 0) goto L_0x02a7
        L_0x029c:
            r27 = r0
            r26 = r4
            r25 = r8
            r28 = r9
            r8 = r2
            goto L_0x0605
        L_0x02a7:
            boolean r3 = r14 instanceof u.g
            if (r3 == 0) goto L_0x02ac
            goto L_0x029c
        L_0x02ac:
            int r13 = r13 + 1
            r11 = r24
            r5 = 2
            goto L_0x027f
        L_0x02b2:
            r24 = r11
            r3 = 0
            r5 = 0
            r6 = 0
            r11 = 0
            r13 = 0
            r14 = 0
            r15 = 0
        L_0x02bb:
            if (r3 >= r12) goto L_0x0399
            java.lang.Object r25 = r10.get(r3)
            r26 = r4
            r4 = r25
            u.d r4 = (u.d) r4
            r25 = r8
            r16 = 0
            r8 = r23[r16]
            r27 = r0
            r17 = 1
            r0 = r23[r17]
            r28 = r9
            int[] r9 = r4.f5587p0
            r29 = r2
            r2 = r9[r16]
            r9 = r9[r17]
            boolean r0 = v.C0452h.h(r8, r0, r2, r9)
            if (r0 != 0) goto L_0x02e8
            v.b r0 = r1.L0
            V(r4, r7, r0)
        L_0x02e8:
            boolean r0 = r4 instanceof u.h
            if (r0 == 0) goto L_0x030c
            r2 = r4
            u.h r2 = (u.h) r2
            int r8 = r2.f5674u0
            if (r8 != 0) goto L_0x02fd
            if (r11 != 0) goto L_0x02fa
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
        L_0x02fa:
            r11.add(r2)
        L_0x02fd:
            int r8 = r2.f5674u0
            r9 = 1
            if (r8 != r9) goto L_0x030c
            if (r5 != 0) goto L_0x0309
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
        L_0x0309:
            r5.add(r2)
        L_0x030c:
            boolean r2 = r4 instanceof u.i
            if (r2 == 0) goto L_0x034d
            boolean r2 = r4 instanceof u.C0415a
            if (r2 == 0) goto L_0x0336
            r2 = r4
            u.a r2 = (u.C0415a) r2
            int r8 = r2.U()
            if (r8 != 0) goto L_0x0327
            if (r6 != 0) goto L_0x0324
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
        L_0x0324:
            r6.add(r2)
        L_0x0327:
            int r8 = r2.U()
            r9 = 1
            if (r8 != r9) goto L_0x034d
            if (r13 != 0) goto L_0x034a
            java.util.ArrayList r13 = new java.util.ArrayList
            r13.<init>()
            goto L_0x034a
        L_0x0336:
            r2 = r4
            u.i r2 = (u.i) r2
            if (r6 != 0) goto L_0x0340
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
        L_0x0340:
            r6.add(r2)
            if (r13 != 0) goto L_0x034a
            java.util.ArrayList r13 = new java.util.ArrayList
            r13.<init>()
        L_0x034a:
            r13.add(r2)
        L_0x034d:
            u.c r2 = r4.f5541I
            u.c r2 = r2.f5531f
            if (r2 != 0) goto L_0x0369
            u.c r2 = r4.f5543K
            u.c r2 = r2.f5531f
            if (r2 != 0) goto L_0x0369
            if (r0 != 0) goto L_0x0369
            boolean r2 = r4 instanceof u.C0415a
            if (r2 != 0) goto L_0x0369
            if (r14 != 0) goto L_0x0366
            java.util.ArrayList r14 = new java.util.ArrayList
            r14.<init>()
        L_0x0366:
            r14.add(r4)
        L_0x0369:
            u.c r2 = r4.f5542J
            u.c r2 = r2.f5531f
            if (r2 != 0) goto L_0x038b
            u.c r2 = r4.f5544L
            u.c r2 = r2.f5531f
            if (r2 != 0) goto L_0x038b
            u.c r2 = r4.f5545M
            u.c r2 = r2.f5531f
            if (r2 != 0) goto L_0x038b
            if (r0 != 0) goto L_0x038b
            boolean r0 = r4 instanceof u.C0415a
            if (r0 != 0) goto L_0x038b
            if (r15 != 0) goto L_0x0388
            java.util.ArrayList r15 = new java.util.ArrayList
            r15.<init>()
        L_0x0388:
            r15.add(r4)
        L_0x038b:
            int r3 = r3 + 1
            r8 = r25
            r4 = r26
            r0 = r27
            r9 = r28
            r2 = r29
            goto L_0x02bb
        L_0x0399:
            r27 = r0
            r29 = r2
            r26 = r4
            r25 = r8
            r28 = r9
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            if (r5 == 0) goto L_0x03c0
            java.util.Iterator r2 = r5.iterator()
        L_0x03ae:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x03c0
            java.lang.Object r3 = r2.next()
            u.h r3 = (u.h) r3
            r4 = 0
            r5 = 0
            v.C0452h.b(r3, r4, r0, r5)
            goto L_0x03ae
        L_0x03c0:
            r4 = 0
            r5 = 0
            if (r6 == 0) goto L_0x03e1
            java.util.Iterator r2 = r6.iterator()
        L_0x03c8:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x03e1
            java.lang.Object r3 = r2.next()
            u.i r3 = (u.i) r3
            v.n r6 = v.C0452h.b(r3, r4, r0, r5)
            r3.R(r4, r0, r6)
            r6.a(r0)
            r4 = 0
            r5 = 0
            goto L_0x03c8
        L_0x03e1:
            r2 = 2
            u.c r3 = r1.i(r2)
            java.util.HashSet r2 = r3.f5526a
            if (r2 == 0) goto L_0x0402
            java.util.Iterator r2 = r2.iterator()
        L_0x03ee:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x0402
            java.lang.Object r3 = r2.next()
            u.c r3 = (u.C0417c) r3
            u.d r3 = r3.f5529d
            r4 = 0
            r5 = 0
            v.C0452h.b(r3, r4, r0, r5)
            goto L_0x03ee
        L_0x0402:
            r2 = 4
            u.c r2 = r1.i(r2)
            java.util.HashSet r2 = r2.f5526a
            if (r2 == 0) goto L_0x0423
            java.util.Iterator r2 = r2.iterator()
        L_0x040f:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x0423
            java.lang.Object r3 = r2.next()
            u.c r3 = (u.C0417c) r3
            u.d r3 = r3.f5529d
            r4 = 0
            r5 = 0
            v.C0452h.b(r3, r4, r0, r5)
            goto L_0x040f
        L_0x0423:
            r2 = 7
            u.c r3 = r1.i(r2)
            java.util.HashSet r3 = r3.f5526a
            if (r3 == 0) goto L_0x0444
            java.util.Iterator r3 = r3.iterator()
        L_0x0430:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x0444
            java.lang.Object r4 = r3.next()
            u.c r4 = (u.C0417c) r4
            u.d r4 = r4.f5529d
            r5 = 0
            r6 = 0
            v.C0452h.b(r4, r5, r0, r6)
            goto L_0x0430
        L_0x0444:
            r5 = 0
            r6 = 0
            if (r14 == 0) goto L_0x045c
            java.util.Iterator r3 = r14.iterator()
        L_0x044c:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x045c
            java.lang.Object r4 = r3.next()
            u.d r4 = (u.d) r4
            v.C0452h.b(r4, r5, r0, r6)
            goto L_0x044c
        L_0x045c:
            if (r11 == 0) goto L_0x0473
            java.util.Iterator r3 = r11.iterator()
        L_0x0462:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x0473
            java.lang.Object r4 = r3.next()
            u.h r4 = (u.h) r4
            r5 = 1
            v.C0452h.b(r4, r5, r0, r6)
            goto L_0x0462
        L_0x0473:
            r5 = 1
            if (r13 == 0) goto L_0x0493
            java.util.Iterator r3 = r13.iterator()
        L_0x047a:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x0493
            java.lang.Object r4 = r3.next()
            u.i r4 = (u.i) r4
            v.n r7 = v.C0452h.b(r4, r5, r0, r6)
            r4.R(r5, r0, r7)
            r7.a(r0)
            r5 = 1
            r6 = 0
            goto L_0x047a
        L_0x0493:
            r3 = 3
            u.c r4 = r1.i(r3)
            java.util.HashSet r3 = r4.f5526a
            if (r3 == 0) goto L_0x04b4
            java.util.Iterator r3 = r3.iterator()
        L_0x04a0:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x04b4
            java.lang.Object r4 = r3.next()
            u.c r4 = (u.C0417c) r4
            u.d r4 = r4.f5529d
            r5 = 1
            r6 = 0
            v.C0452h.b(r4, r5, r0, r6)
            goto L_0x04a0
        L_0x04b4:
            r3 = 6
            u.c r3 = r1.i(r3)
            java.util.HashSet r3 = r3.f5526a
            if (r3 == 0) goto L_0x04d5
            java.util.Iterator r3 = r3.iterator()
        L_0x04c1:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x04d5
            java.lang.Object r4 = r3.next()
            u.c r4 = (u.C0417c) r4
            u.d r4 = r4.f5529d
            r5 = 1
            r6 = 0
            v.C0452h.b(r4, r5, r0, r6)
            goto L_0x04c1
        L_0x04d5:
            r3 = 5
            u.c r4 = r1.i(r3)
            java.util.HashSet r3 = r4.f5526a
            if (r3 == 0) goto L_0x04f6
            java.util.Iterator r3 = r3.iterator()
        L_0x04e2:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x04f6
            java.lang.Object r4 = r3.next()
            u.c r4 = (u.C0417c) r4
            u.d r4 = r4.f5529d
            r5 = 1
            r6 = 0
            v.C0452h.b(r4, r5, r0, r6)
            goto L_0x04e2
        L_0x04f6:
            u.c r2 = r1.i(r2)
            java.util.HashSet r2 = r2.f5526a
            if (r2 == 0) goto L_0x0516
            java.util.Iterator r2 = r2.iterator()
        L_0x0502:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x0516
            java.lang.Object r3 = r2.next()
            u.c r3 = (u.C0417c) r3
            u.d r3 = r3.f5529d
            r4 = 1
            r5 = 0
            v.C0452h.b(r3, r4, r0, r5)
            goto L_0x0502
        L_0x0516:
            r4 = 1
            r5 = 0
            if (r15 == 0) goto L_0x052e
            java.util.Iterator r2 = r15.iterator()
        L_0x051e:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x052e
            java.lang.Object r3 = r2.next()
            u.d r3 = (u.d) r3
            v.C0452h.b(r3, r4, r0, r5)
            goto L_0x051e
        L_0x052e:
            r2 = 0
        L_0x052f:
            if (r2 >= r12) goto L_0x0585
            java.lang.Object r3 = r10.get(r2)
            u.d r3 = (u.d) r3
            int[] r4 = r3.f5587p0
            r5 = 0
            r6 = r4[r5]
            r5 = 3
            if (r6 != r5) goto L_0x0582
            r6 = 1
            r4 = r4[r6]
            if (r4 != r5) goto L_0x0582
            int r4 = r3.f5583n0
            int r6 = r0.size()
            r7 = 0
        L_0x054b:
            if (r7 >= r6) goto L_0x055b
            java.lang.Object r8 = r0.get(r7)
            v.n r8 = (v.n) r8
            int r9 = r8.f5818b
            if (r4 != r9) goto L_0x0558
            goto L_0x055c
        L_0x0558:
            int r7 = r7 + 1
            goto L_0x054b
        L_0x055b:
            r8 = 0
        L_0x055c:
            int r3 = r3.f5585o0
            int r4 = r0.size()
            r6 = 0
        L_0x0563:
            if (r6 >= r4) goto L_0x0573
            java.lang.Object r7 = r0.get(r6)
            v.n r7 = (v.n) r7
            int r9 = r7.f5818b
            if (r3 != r9) goto L_0x0570
            goto L_0x0574
        L_0x0570:
            int r6 = r6 + 1
            goto L_0x0563
        L_0x0573:
            r7 = 0
        L_0x0574:
            if (r8 == 0) goto L_0x0582
            if (r7 == 0) goto L_0x0582
            r3 = 0
            r8.c(r3, r7)
            r3 = 2
            r7.f5819c = r3
            r0.remove(r8)
        L_0x0582:
            int r2 = r2 + 1
            goto L_0x052f
        L_0x0585:
            int r2 = r0.size()
            r3 = 1
            if (r2 > r3) goto L_0x0590
            r8 = r29
            goto L_0x0605
        L_0x0590:
            r2 = 0
            r3 = r23[r2]
            r2 = 2
            if (r3 != r2) goto L_0x05c8
            java.util.Iterator r2 = r0.iterator()
            r3 = 0
            r4 = 0
        L_0x059c:
            boolean r5 = r2.hasNext()
            if (r5 == 0) goto L_0x05bc
            java.lang.Object r5 = r2.next()
            v.n r5 = (v.n) r5
            int r6 = r5.f5819c
            r7 = 1
            if (r6 != r7) goto L_0x05ae
            goto L_0x059c
        L_0x05ae:
            r8 = r29
            r6 = 0
            int r9 = r5.b(r8, r6)
            if (r9 <= r3) goto L_0x05b9
            r4 = r5
            r3 = r9
        L_0x05b9:
            r29 = r8
            goto L_0x059c
        L_0x05bc:
            r8 = r29
            r7 = 1
            if (r4 == 0) goto L_0x05cb
            r1.M(r7)
            r1.O(r3)
            goto L_0x05cc
        L_0x05c8:
            r8 = r29
            r7 = 1
        L_0x05cb:
            r4 = 0
        L_0x05cc:
            r2 = r23[r7]
            r3 = 2
            if (r2 != r3) goto L_0x05fc
            java.util.Iterator r0 = r0.iterator()
            r2 = 0
            r3 = 0
        L_0x05d7:
            boolean r5 = r0.hasNext()
            if (r5 == 0) goto L_0x05f2
            java.lang.Object r5 = r0.next()
            v.n r5 = (v.n) r5
            int r6 = r5.f5819c
            if (r6 != 0) goto L_0x05e8
            goto L_0x05d7
        L_0x05e8:
            r6 = 1
            int r7 = r5.b(r8, r6)
            if (r7 <= r2) goto L_0x05d7
            r3 = r5
            r2 = r7
            goto L_0x05d7
        L_0x05f2:
            r6 = 1
            if (r3 == 0) goto L_0x05fc
            r1.N(r6)
            r1.L(r2)
            goto L_0x05fd
        L_0x05fc:
            r3 = 0
        L_0x05fd:
            if (r4 != 0) goto L_0x0601
            if (r3 == 0) goto L_0x0605
        L_0x0601:
            r2 = r28
            r3 = 2
            goto L_0x060e
        L_0x0605:
            r5 = r21
            r4 = r25
            r3 = r27
            r2 = r28
            goto L_0x064a
        L_0x060e:
            if (r2 != r3) goto L_0x0629
            int r0 = r30.q()
            r3 = r27
            if (r3 >= r0) goto L_0x0621
            if (r3 <= 0) goto L_0x0621
            r1.O(r3)
            r4 = 1
            r1.f5602E0 = r4
            goto L_0x062b
        L_0x0621:
            int r0 = r30.q()
        L_0x0625:
            r4 = r25
            r3 = 2
            goto L_0x062d
        L_0x0629:
            r3 = r27
        L_0x062b:
            r0 = r3
            goto L_0x0625
        L_0x062d:
            if (r4 != r3) goto L_0x0645
            int r3 = r30.k()
            r5 = r21
            if (r5 >= r3) goto L_0x0640
            if (r5 <= 0) goto L_0x0640
            r1.L(r5)
            r3 = 1
            r1.f5603F0 = r3
            goto L_0x0647
        L_0x0640:
            int r5 = r30.k()
            goto L_0x0647
        L_0x0645:
            r5 = r21
        L_0x0647:
            r3 = r0
            r0 = 1
            goto L_0x064b
        L_0x064a:
            r0 = 0
        L_0x064b:
            r6 = 64
            boolean r7 = r1.W(r6)
            if (r7 != 0) goto L_0x065e
            r7 = 128(0x80, float:1.794E-43)
            boolean r7 = r1.W(r7)
            if (r7 == 0) goto L_0x065c
            goto L_0x065e
        L_0x065c:
            r7 = 0
            goto L_0x065f
        L_0x065e:
            r7 = 1
        L_0x065f:
            r8.getClass()
            r9 = 0
            r8.f5369h = r9
            int r10 = r1.f5601D0
            if (r10 == 0) goto L_0x066f
            if (r7 == 0) goto L_0x066f
            r7 = 1
            r8.f5369h = r7
            goto L_0x0670
        L_0x066f:
            r7 = 1
        L_0x0670:
            java.util.ArrayList r10 = r1.f5609q0
            r11 = r23[r9]
            r12 = 2
            if (r11 == r12) goto L_0x067e
            r11 = r23[r7]
            if (r11 != r12) goto L_0x067c
            goto L_0x067e
        L_0x067c:
            r7 = r9
            goto L_0x067f
        L_0x067e:
            r7 = 1
        L_0x067f:
            r1.f5618z0 = r9
            r1.f5598A0 = r9
            r11 = r26
            r9 = 0
        L_0x0686:
            if (r9 >= r11) goto L_0x069c
            java.util.ArrayList r12 = r1.f5609q0
            java.lang.Object r12 = r12.get(r9)
            u.d r12 = (u.d) r12
            boolean r13 = r12 instanceof u.e
            if (r13 == 0) goto L_0x0699
            u.e r12 = (u.e) r12
            r12.U()
        L_0x0699:
            int r9 = r9 + 1
            goto L_0x0686
        L_0x069c:
            boolean r9 = r1.W(r6)
            r12 = r0
            r0 = 0
            r13 = 1
        L_0x06a3:
            if (r13 == 0) goto L_0x08eb
            r14 = 1
            int r15 = r0 + 1
            r8.t()     // Catch:{ Exception -> 0x06c4 }
            r14 = 0
            r1.f5618z0 = r14     // Catch:{ Exception -> 0x06c4 }
            r1.f5598A0 = r14     // Catch:{ Exception -> 0x06c4 }
            r1.g(r8)     // Catch:{ Exception -> 0x06c4 }
            r0 = 0
        L_0x06b4:
            if (r0 >= r11) goto L_0x06cb
            java.util.ArrayList r14 = r1.f5609q0     // Catch:{ Exception -> 0x06c4 }
            java.lang.Object r14 = r14.get(r0)     // Catch:{ Exception -> 0x06c4 }
            u.d r14 = (u.d) r14     // Catch:{ Exception -> 0x06c4 }
            r14.g(r8)     // Catch:{ Exception -> 0x06c4 }
            int r0 = r0 + 1
            goto L_0x06b4
        L_0x06c4:
            r0 = move-exception
            r21 = r12
            r6 = 0
        L_0x06c8:
            r14 = 5
            goto L_0x079b
        L_0x06cb:
            r1.S(r8)     // Catch:{ Exception -> 0x06c4 }
            java.lang.ref.WeakReference r0 = r1.f5604G0     // Catch:{ Exception -> 0x0797 }
            if (r0 == 0) goto L_0x0707
            java.lang.Object r0 = r0.get()     // Catch:{ Exception -> 0x0703 }
            if (r0 == 0) goto L_0x0707
            java.lang.ref.WeakReference r0 = r1.f5604G0     // Catch:{ Exception -> 0x0703 }
            java.lang.Object r0 = r0.get()     // Catch:{ Exception -> 0x0703 }
            u.c r0 = (u.C0417c) r0     // Catch:{ Exception -> 0x0703 }
            r14 = r24
            s.g r13 = r8.k(r14)     // Catch:{ Exception -> 0x06fd }
            s.c r6 = r1.f5615w0     // Catch:{ Exception -> 0x06fd }
            s.g r0 = r6.k(r0)     // Catch:{ Exception -> 0x06fd }
            r21 = r12
            r24 = r14
            r12 = 5
            r14 = 0
            r6.f(r0, r13, r14, r12)     // Catch:{ Exception -> 0x06f9 }
            r6 = 0
            r1.f5604G0 = r6     // Catch:{ Exception -> 0x06f9 }
            goto L_0x0709
        L_0x06f9:
            r0 = move-exception
        L_0x06fa:
            r6 = 0
            r13 = 1
            goto L_0x06c8
        L_0x06fd:
            r0 = move-exception
            r21 = r12
            r24 = r14
            goto L_0x06fa
        L_0x0703:
            r0 = move-exception
            r21 = r12
            goto L_0x06fa
        L_0x0707:
            r21 = r12
        L_0x0709:
            java.lang.ref.WeakReference r0 = r1.f5606I0     // Catch:{ Exception -> 0x078b }
            if (r0 == 0) goto L_0x072f
            java.lang.Object r0 = r0.get()     // Catch:{ Exception -> 0x06f9 }
            if (r0 == 0) goto L_0x072f
            java.lang.ref.WeakReference r0 = r1.f5606I0     // Catch:{ Exception -> 0x06f9 }
            java.lang.Object r0 = r0.get()     // Catch:{ Exception -> 0x06f9 }
            u.c r0 = (u.C0417c) r0     // Catch:{ Exception -> 0x06f9 }
            u.c r6 = r1.f5544L     // Catch:{ Exception -> 0x06f9 }
            s.g r6 = r8.k(r6)     // Catch:{ Exception -> 0x06f9 }
            s.c r12 = r1.f5615w0     // Catch:{ Exception -> 0x06f9 }
            s.g r0 = r12.k(r0)     // Catch:{ Exception -> 0x06f9 }
            r13 = 0
            r14 = 5
            r12.f(r6, r0, r13, r14)     // Catch:{ Exception -> 0x06f9 }
            r6 = 0
            r1.f5606I0 = r6     // Catch:{ Exception -> 0x06f9 }
        L_0x072f:
            java.lang.ref.WeakReference r0 = r1.f5605H0     // Catch:{ Exception -> 0x078b }
            if (r0 == 0) goto L_0x075c
            java.lang.Object r0 = r0.get()     // Catch:{ Exception -> 0x06f9 }
            if (r0 == 0) goto L_0x075c
            java.lang.ref.WeakReference r0 = r1.f5605H0     // Catch:{ Exception -> 0x06f9 }
            java.lang.Object r0 = r0.get()     // Catch:{ Exception -> 0x06f9 }
            u.c r0 = (u.C0417c) r0     // Catch:{ Exception -> 0x06f9 }
            r6 = r22
            s.g r12 = r8.k(r6)     // Catch:{ Exception -> 0x0758 }
            s.c r13 = r1.f5615w0     // Catch:{ Exception -> 0x0758 }
            s.g r0 = r13.k(r0)     // Catch:{ Exception -> 0x0758 }
            r22 = r6
            r6 = 5
            r14 = 0
            r13.f(r0, r12, r14, r6)     // Catch:{ Exception -> 0x06f9 }
            r6 = 0
            r1.f5605H0 = r6     // Catch:{ Exception -> 0x06f9 }
            goto L_0x075c
        L_0x0758:
            r0 = move-exception
            r22 = r6
            goto L_0x06fa
        L_0x075c:
            java.lang.ref.WeakReference r0 = r1.f5607J0     // Catch:{ Exception -> 0x078b }
            if (r0 == 0) goto L_0x078f
            java.lang.Object r0 = r0.get()     // Catch:{ Exception -> 0x078b }
            if (r0 == 0) goto L_0x078f
            java.lang.ref.WeakReference r0 = r1.f5607J0     // Catch:{ Exception -> 0x078b }
            java.lang.Object r0 = r0.get()     // Catch:{ Exception -> 0x078b }
            u.c r0 = (u.C0417c) r0     // Catch:{ Exception -> 0x078b }
            u.c r6 = r1.f5543K     // Catch:{ Exception -> 0x078b }
            s.g r6 = r8.k(r6)     // Catch:{ Exception -> 0x078b }
            s.c r12 = r1.f5615w0     // Catch:{ Exception -> 0x0789 }
            s.g r0 = r12.k(r0)     // Catch:{ Exception -> 0x0789 }
            r13 = 0
            r14 = 5
            r12.f(r6, r0, r13, r14)     // Catch:{ Exception -> 0x0786 }
            r6 = 0
            r1.f5607J0 = r6     // Catch:{ Exception -> 0x0783 }
            goto L_0x0791
        L_0x0783:
            r0 = move-exception
        L_0x0784:
            r13 = 1
            goto L_0x079b
        L_0x0786:
            r0 = move-exception
            r6 = 0
            goto L_0x0784
        L_0x0789:
            r0 = move-exception
            goto L_0x078c
        L_0x078b:
            r0 = move-exception
        L_0x078c:
            r6 = 0
            r14 = 5
            goto L_0x0784
        L_0x078f:
            r6 = 0
            r14 = 5
        L_0x0791:
            r8.p()     // Catch:{ Exception -> 0x0783 }
        L_0x0794:
            r6 = 0
            r12 = 2
            goto L_0x07b4
        L_0x0797:
            r0 = move-exception
            r21 = r12
            goto L_0x078c
        L_0x079b:
            r0.printStackTrace()
            java.io.PrintStream r12 = java.lang.System.out
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r14 = "EXCEPTION : "
            r6.<init>(r14)
            r6.append(r0)
            java.lang.String r0 = r6.toString()
            r12.println(r0)
            if (r13 == 0) goto L_0x07ed
            goto L_0x0794
        L_0x07b4:
            r18[r12] = r6
            r6 = 64
            boolean r0 = r1.W(r6)
            r1.Q(r8, r0)
            java.util.ArrayList r12 = r1.f5609q0
            int r12 = r12.size()
            r13 = 0
            r14 = 0
        L_0x07c7:
            if (r13 >= r12) goto L_0x07eb
            java.util.ArrayList r6 = r1.f5609q0
            java.lang.Object r6 = r6.get(r13)
            u.d r6 = (u.d) r6
            r6.Q(r8, r0)
            r25 = r0
            int r0 = r6.f5571h
            r26 = r12
            r12 = -1
            if (r0 != r12) goto L_0x07e1
            int r0 = r6.f5573i
            if (r0 == r12) goto L_0x07e2
        L_0x07e1:
            r14 = 1
        L_0x07e2:
            int r13 = r13 + 1
            r0 = r25
            r12 = r26
            r6 = 64
            goto L_0x07c7
        L_0x07eb:
            r12 = -1
            goto L_0x0803
        L_0x07ed:
            r12 = -1
            r1.Q(r8, r9)
            r0 = 0
        L_0x07f2:
            if (r0 >= r11) goto L_0x0802
            java.util.ArrayList r6 = r1.f5609q0
            java.lang.Object r6 = r6.get(r0)
            u.d r6 = (u.d) r6
            r6.Q(r8, r9)
            int r0 = r0 + 1
            goto L_0x07f2
        L_0x0802:
            r14 = 0
        L_0x0803:
            r0 = 8
            if (r7 == 0) goto L_0x086d
            if (r15 >= r0) goto L_0x086d
            r6 = 2
            boolean r13 = r18[r6]
            if (r13 == 0) goto L_0x086d
            r6 = 0
            r12 = 0
            r13 = 0
        L_0x0811:
            if (r6 >= r11) goto L_0x083b
            java.util.ArrayList r0 = r1.f5609q0
            java.lang.Object r0 = r0.get(r6)
            u.d r0 = (u.d) r0
            r26 = r7
            int r7 = r0.f5556Y
            int r27 = r0.q()
            int r7 = r27 + r7
            int r13 = java.lang.Math.max(r13, r7)
            int r7 = r0.f5557Z
            int r0 = r0.k()
            int r0 = r0 + r7
            int r12 = java.lang.Math.max(r12, r0)
            int r6 = r6 + 1
            r7 = r26
            r0 = 8
            goto L_0x0811
        L_0x083b:
            r26 = r7
            int r0 = r1.f5561b0
            int r0 = java.lang.Math.max(r0, r13)
            int r6 = r1.f5563c0
            int r6 = java.lang.Math.max(r6, r12)
            r7 = 2
            if (r2 != r7) goto L_0x085b
            int r12 = r30.q()
            if (r12 >= r0) goto L_0x085b
            r1.O(r0)
            r12 = 0
            r23[r12] = r7
            r14 = 1
            r21 = 1
        L_0x085b:
            if (r4 != r7) goto L_0x086f
            int r0 = r30.k()
            if (r0 >= r6) goto L_0x086f
            r1.L(r6)
            r6 = 1
            r23[r6] = r7
            r14 = 1
            r21 = 1
            goto L_0x086f
        L_0x086d:
            r26 = r7
        L_0x086f:
            int r0 = r1.f5561b0
            int r6 = r30.q()
            int r0 = java.lang.Math.max(r0, r6)
            int r6 = r30.q()
            if (r0 <= r6) goto L_0x088a
            r1.O(r0)
            r6 = 1
            r7 = 0
            r23[r7] = r6
            r14 = r6
            r17 = r14
            goto L_0x088d
        L_0x088a:
            r6 = 1
            r17 = r21
        L_0x088d:
            int r0 = r1.f5563c0
            int r7 = r30.k()
            int r0 = java.lang.Math.max(r0, r7)
            int r7 = r30.k()
            if (r0 <= r7) goto L_0x08a5
            r1.L(r0)
            r23[r6] = r6
            r0 = r6
            r14 = r0
            goto L_0x08a7
        L_0x08a5:
            r0 = r17
        L_0x08a7:
            if (r0 != 0) goto L_0x08dc
            r7 = 0
            r12 = r23[r7]
            r13 = 2
            if (r12 != r13) goto L_0x08c0
            if (r3 <= 0) goto L_0x08c0
            int r12 = r30.q()
            if (r12 <= r3) goto L_0x08c0
            r1.f5602E0 = r6
            r23[r7] = r6
            r1.O(r3)
            r0 = r6
            r14 = r0
        L_0x08c0:
            r7 = r23[r6]
            r12 = 2
            if (r7 != r12) goto L_0x08d9
            if (r5 <= 0) goto L_0x08d9
            int r7 = r30.k()
            if (r7 <= r5) goto L_0x08d9
            r1.f5603F0 = r6
            r23[r6] = r6
            r1.L(r5)
            r0 = 1
            r6 = 8
            r14 = 1
            goto L_0x08de
        L_0x08d9:
            r6 = 8
            goto L_0x08de
        L_0x08dc:
            r12 = 2
            goto L_0x08d9
        L_0x08de:
            if (r15 <= r6) goto L_0x08e2
            r13 = 0
            goto L_0x08e3
        L_0x08e2:
            r13 = r14
        L_0x08e3:
            r12 = r0
            r0 = r15
            r7 = r26
            r6 = 64
            goto L_0x06a3
        L_0x08eb:
            r21 = r12
            r1.f5609q0 = r10
            if (r21 == 0) goto L_0x08f7
            r3 = 0
            r23[r3] = r2
            r2 = 1
            r23[r2] = r4
        L_0x08f7:
            C0.m r0 = r8.f5374m
            r1.F(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: u.e.U():void");
    }

    public final boolean W(int i2) {
        if ((this.f5601D0 & i2) == i2) {
            return true;
        }
        return false;
    }

    public final void X() {
        this.f5609q0.clear();
        super.C();
    }

    public final void n(StringBuilder sb) {
        sb.append(this.f5575j + ":{\n");
        StringBuilder sb2 = new StringBuilder("  actualWidth:");
        sb2.append(this.f5552U);
        sb.append(sb2.toString());
        sb.append("\n");
        sb.append("  actualHeight:" + this.f5553V);
        sb.append("\n");
        Iterator it = this.f5609q0.iterator();
        while (it.hasNext()) {
            ((d) it.next()).n(sb);
            sb.append(",\n");
        }
        sb.append("}");
    }
}
