package s0;

import androidx.recyclerview.widget.C0233a0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;

public final class d extends C0233a0 {

    /* renamed from: a  reason: collision with root package name */
    public i f5396a;

    /* renamed from: b  reason: collision with root package name */
    public final ViewPager2 f5397b;

    /* renamed from: c  reason: collision with root package name */
    public final RecyclerView f5398c;

    /* renamed from: d  reason: collision with root package name */
    public final LinearLayoutManager f5399d;

    /* renamed from: e  reason: collision with root package name */
    public int f5400e;

    /* renamed from: f  reason: collision with root package name */
    public int f5401f;
    public final c g = new Object();

    /* renamed from: h  reason: collision with root package name */
    public int f5402h;

    /* renamed from: i  reason: collision with root package name */
    public int f5403i;

    /* renamed from: j  reason: collision with root package name */
    public boolean f5404j;

    /* renamed from: k  reason: collision with root package name */
    public boolean f5405k;

    /* renamed from: l  reason: collision with root package name */
    public boolean f5406l;

    /* renamed from: m  reason: collision with root package name */
    public boolean f5407m;

    /* JADX WARNING: type inference failed for: r1v4, types: [s0.c, java.lang.Object] */
    public d(ViewPager2 viewPager2) {
        this.f5397b = viewPager2;
        m mVar = viewPager2.f4035r;
        this.f5398c = mVar;
        this.f5399d = (LinearLayoutManager) mVar.getLayoutManager();
        b();
    }

    public final void a(int i2) {
        if ((this.f5400e != 3 || this.f5401f != 0) && this.f5401f != i2) {
            this.f5401f = i2;
            i iVar = this.f5396a;
            if (iVar != null) {
                iVar.onPageScrollStateChanged(i2);
            }
        }
    }

    public final void b() {
        this.f5400e = 0;
        this.f5401f = 0;
        c cVar = this.g;
        cVar.f5393a = -1;
        cVar.f5394b = 0.0f;
        cVar.f5395c = 0;
        this.f5402h = -1;
        this.f5403i = -1;
        this.f5404j = false;
        this.f5405k = false;
        this.f5407m = false;
        this.f5406l = false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:55:0x011c, code lost:
        if (r5[r1 - 1][1] >= r6) goto L_0x011f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x0123, code lost:
        if (r0.getChildCount() <= 1) goto L_0x0125;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void c() {
        /*
            r13 = this;
            androidx.recyclerview.widget.LinearLayoutManager r0 = r13.f5399d
            int r1 = r0.findFirstVisibleItemPosition()
            s0.c r2 = r13.g
            r2.f5393a = r1
            r3 = 0
            r4 = 0
            r5 = -1
            if (r1 != r5) goto L_0x0016
            r2.f5393a = r5
            r2.f5394b = r4
            r2.f5395c = r3
            return
        L_0x0016:
            android.view.View r1 = r0.findViewByPosition(r1)
            if (r1 != 0) goto L_0x0023
            r2.f5393a = r5
            r2.f5394b = r4
            r2.f5395c = r3
            return
        L_0x0023:
            int r5 = r0.getLeftDecorationWidth(r1)
            int r6 = r0.getRightDecorationWidth(r1)
            int r7 = r0.getTopDecorationHeight(r1)
            int r8 = r0.getBottomDecorationHeight(r1)
            android.view.ViewGroup$LayoutParams r9 = r1.getLayoutParams()
            boolean r10 = r9 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r10 == 0) goto L_0x0049
            android.view.ViewGroup$MarginLayoutParams r9 = (android.view.ViewGroup.MarginLayoutParams) r9
            int r10 = r9.leftMargin
            int r5 = r5 + r10
            int r10 = r9.rightMargin
            int r6 = r6 + r10
            int r10 = r9.topMargin
            int r7 = r7 + r10
            int r9 = r9.bottomMargin
            int r8 = r8 + r9
        L_0x0049:
            int r9 = r1.getHeight()
            int r9 = r9 + r7
            int r9 = r9 + r8
            int r8 = r1.getWidth()
            int r8 = r8 + r5
            int r8 = r8 + r6
            int r6 = r0.getOrientation()
            r10 = 1
            androidx.recyclerview.widget.RecyclerView r11 = r13.f5398c
            if (r6 != 0) goto L_0x0075
            int r1 = r1.getLeft()
            int r1 = r1 - r5
            int r5 = r11.getPaddingLeft()
            int r1 = r1 - r5
            androidx.viewpager2.widget.ViewPager2 r5 = r13.f5397b
            s0.h r5 = r5.f4032o
            int r5 = r5.getLayoutDirection()
            if (r5 != r10) goto L_0x0073
            int r1 = -r1
        L_0x0073:
            r9 = r8
            goto L_0x007f
        L_0x0075:
            int r1 = r1.getTop()
            int r1 = r1 - r7
            int r5 = r11.getPaddingTop()
            int r1 = r1 - r5
        L_0x007f:
            int r1 = -r1
            r2.f5395c = r1
            if (r1 >= 0) goto L_0x0150
            s0.a r1 = new s0.a
            int r1 = r0.getChildCount()
            if (r1 != 0) goto L_0x008e
            goto L_0x011f
        L_0x008e:
            int r4 = r0.getOrientation()
            if (r4 != 0) goto L_0x0096
            r4 = r10
            goto L_0x0097
        L_0x0096:
            r4 = r3
        L_0x0097:
            r5 = 2
            int[] r6 = new int[r5]
            r6[r10] = r5
            r6[r3] = r1
            java.lang.Class r5 = java.lang.Integer.TYPE
            java.lang.Object r5 = java.lang.reflect.Array.newInstance(r5, r6)
            int[][] r5 = (int[][]) r5
            r6 = r3
        L_0x00a7:
            if (r6 >= r1) goto L_0x00f1
            android.view.View r7 = r0.getChildAt(r6)
            if (r7 == 0) goto L_0x00e9
            android.view.ViewGroup$LayoutParams r8 = r7.getLayoutParams()
            boolean r9 = r8 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r9 == 0) goto L_0x00ba
            android.view.ViewGroup$MarginLayoutParams r8 = (android.view.ViewGroup.MarginLayoutParams) r8
            goto L_0x00bc
        L_0x00ba:
            android.view.ViewGroup$MarginLayoutParams r8 = s0.C0393a.f5392a
        L_0x00bc:
            r9 = r5[r6]
            if (r4 == 0) goto L_0x00c8
            int r11 = r7.getLeft()
            int r12 = r8.leftMargin
        L_0x00c6:
            int r11 = r11 - r12
            goto L_0x00cf
        L_0x00c8:
            int r11 = r7.getTop()
            int r12 = r8.topMargin
            goto L_0x00c6
        L_0x00cf:
            r9[r3] = r11
            r9 = r5[r6]
            if (r4 == 0) goto L_0x00dd
            int r7 = r7.getRight()
            int r8 = r8.rightMargin
        L_0x00db:
            int r7 = r7 + r8
            goto L_0x00e4
        L_0x00dd:
            int r7 = r7.getBottom()
            int r8 = r8.bottomMargin
            goto L_0x00db
        L_0x00e4:
            r9[r10] = r7
            int r6 = r6 + 1
            goto L_0x00a7
        L_0x00e9:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "null view contained in the view hierarchy"
            r0.<init>(r1)
            throw r0
        L_0x00f1:
            H0.D r4 = new H0.D
            r6 = 9
            r4.<init>(r6)
            java.util.Arrays.sort(r5, r4)
            r4 = r10
        L_0x00fc:
            if (r4 >= r1) goto L_0x010e
            int r6 = r4 + -1
            r6 = r5[r6]
            r6 = r6[r10]
            r7 = r5[r4]
            r7 = r7[r3]
            if (r6 == r7) goto L_0x010b
            goto L_0x0125
        L_0x010b:
            int r4 = r4 + 1
            goto L_0x00fc
        L_0x010e:
            r4 = r5[r3]
            r6 = r4[r10]
            r4 = r4[r3]
            int r6 = r6 - r4
            if (r4 > 0) goto L_0x0125
            int r1 = r1 - r10
            r1 = r5[r1]
            r1 = r1[r10]
            if (r1 >= r6) goto L_0x011f
            goto L_0x0125
        L_0x011f:
            int r1 = r0.getChildCount()
            if (r1 > r10) goto L_0x0140
        L_0x0125:
            int r1 = r0.getChildCount()
        L_0x0129:
            if (r3 >= r1) goto L_0x0140
            android.view.View r4 = r0.getChildAt(r3)
            boolean r4 = s0.C0393a.a(r4)
            if (r4 != 0) goto L_0x0138
            int r3 = r3 + 1
            goto L_0x0129
        L_0x0138:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Page(s) contain a ViewGroup with a LayoutTransition (or animateLayoutChanges=\"true\"), which interferes with the scrolling animation. Make sure to call getLayoutTransition().setAnimateParentHierarchy(false) on all ViewGroups with a LayoutTransition before an animation is started."
            r0.<init>(r1)
            throw r0
        L_0x0140:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.util.Locale r1 = java.util.Locale.US
            int r1 = r2.f5395c
            java.lang.String r2 = "Page can only be offset by a positive amount, not by "
            java.lang.String r1 = A.a.n(r1, r2)
            r0.<init>(r1)
            throw r0
        L_0x0150:
            if (r9 != 0) goto L_0x0153
            goto L_0x0157
        L_0x0153:
            float r0 = (float) r1
            float r1 = (float) r9
            float r4 = r0 / r1
        L_0x0157:
            r2.f5394b = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: s0.d.c():void");
    }

    public final void onScrollStateChanged(RecyclerView recyclerView, int i2) {
        boolean z2;
        i iVar;
        i iVar2;
        int i3 = this.f5400e;
        boolean z3 = true;
        if (!(i3 == 1 && this.f5401f == 1) && i2 == 1) {
            this.f5407m = false;
            this.f5400e = 1;
            int i4 = this.f5403i;
            if (i4 != -1) {
                this.f5402h = i4;
                this.f5403i = -1;
            } else if (this.f5402h == -1) {
                this.f5402h = this.f5399d.findFirstVisibleItemPosition();
            }
            a(1);
            return;
        }
        if (i3 == 1 || i3 == 4) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2 || i2 != 2) {
            if (!(i3 == 1 || i3 == 4)) {
                z3 = false;
            }
            c cVar = this.g;
            if (z3 && i2 == 0) {
                c();
                if (!this.f5405k) {
                    int i5 = cVar.f5393a;
                    if (!(i5 == -1 || (iVar2 = this.f5396a) == null)) {
                        iVar2.onPageScrolled(i5, 0.0f, 0);
                    }
                } else if (cVar.f5395c == 0) {
                    int i6 = this.f5402h;
                    int i7 = cVar.f5393a;
                    if (!(i6 == i7 || (iVar = this.f5396a) == null)) {
                        iVar.onPageSelected(i7);
                    }
                }
                a(0);
                b();
            }
            if (this.f5400e == 2 && i2 == 0 && this.f5406l) {
                c();
                if (cVar.f5395c == 0) {
                    int i8 = this.f5403i;
                    int i9 = cVar.f5393a;
                    if (i8 != i9) {
                        if (i9 == -1) {
                            i9 = 0;
                        }
                        i iVar3 = this.f5396a;
                        if (iVar3 != null) {
                            iVar3.onPageSelected(i9);
                        }
                    }
                    a(0);
                    b();
                }
            }
        } else if (this.f5405k) {
            a(2);
            this.f5404j = true;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0026, code lost:
        if (r7 == r8) goto L_0x0028;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x003a, code lost:
        if (r8 != null) goto L_0x003c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x004b, code lost:
        if (r8 != null) goto L_0x003c;
     */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0038  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0052  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x005b  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x0064 A[ADDED_TO_REGION] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onScrolled(androidx.recyclerview.widget.RecyclerView r6, int r7, int r8) {
        /*
            r5 = this;
            r6 = 1
            r5.f5405k = r6
            r5.c()
            boolean r0 = r5.f5404j
            s0.c r1 = r5.g
            r2 = -1
            r3 = 0
            if (r0 == 0) goto L_0x0040
            r5.f5404j = r3
            if (r8 > 0) goto L_0x0028
            if (r8 != 0) goto L_0x0030
            if (r7 >= 0) goto L_0x0018
            r7 = r6
            goto L_0x0019
        L_0x0018:
            r7 = r3
        L_0x0019:
            androidx.viewpager2.widget.ViewPager2 r8 = r5.f5397b
            s0.h r8 = r8.f4032o
            int r8 = r8.getLayoutDirection()
            if (r8 != r6) goto L_0x0025
            r8 = r6
            goto L_0x0026
        L_0x0025:
            r8 = r3
        L_0x0026:
            if (r7 != r8) goto L_0x0030
        L_0x0028:
            int r7 = r1.f5395c
            if (r7 == 0) goto L_0x0030
            int r7 = r1.f5393a
            int r7 = r7 + r6
            goto L_0x0032
        L_0x0030:
            int r7 = r1.f5393a
        L_0x0032:
            r5.f5403i = r7
            int r8 = r5.f5402h
            if (r8 == r7) goto L_0x004e
            s0.i r8 = r5.f5396a
            if (r8 == 0) goto L_0x004e
        L_0x003c:
            r8.onPageSelected(r7)
            goto L_0x004e
        L_0x0040:
            int r7 = r5.f5400e
            if (r7 != 0) goto L_0x004e
            int r7 = r1.f5393a
            if (r7 != r2) goto L_0x0049
            r7 = r3
        L_0x0049:
            s0.i r8 = r5.f5396a
            if (r8 == 0) goto L_0x004e
            goto L_0x003c
        L_0x004e:
            int r7 = r1.f5393a
            if (r7 != r2) goto L_0x0053
            r7 = r3
        L_0x0053:
            float r8 = r1.f5394b
            int r0 = r1.f5395c
            s0.i r4 = r5.f5396a
            if (r4 == 0) goto L_0x005e
            r4.onPageScrolled(r7, r8, r0)
        L_0x005e:
            int r7 = r1.f5393a
            int r8 = r5.f5403i
            if (r7 == r8) goto L_0x0066
            if (r8 != r2) goto L_0x0074
        L_0x0066:
            int r7 = r1.f5395c
            if (r7 != 0) goto L_0x0074
            int r7 = r5.f5401f
            if (r7 == r6) goto L_0x0074
            r5.a(r3)
            r5.b()
        L_0x0074:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: s0.d.onScrolled(androidx.recyclerview.widget.RecyclerView, int, int):void");
    }
}
