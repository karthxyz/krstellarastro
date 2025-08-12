package androidx.constraintlayout.widget;

import android.util.AttributeSet;
import u.C0415a;
import u.i;

public final class a extends c {

    /* renamed from: p  reason: collision with root package name */
    public int f2589p;

    /* renamed from: q  reason: collision with root package name */
    public int f2590q;

    /* renamed from: r  reason: collision with root package name */
    public C0415a f2591r;

    /* JADX WARNING: type inference failed for: r3v1, types: [u.i, u.a] */
    public final void g(AttributeSet attributeSet) {
        ? iVar = new i();
        iVar.f5507s0 = 0;
        iVar.f5508t0 = true;
        iVar.f5509u0 = 0;
        iVar.f5510v0 = false;
        this.f2591r = iVar;
        this.g = iVar;
        i();
    }

    public boolean getAllowsGoneWidget() {
        return this.f2591r.f5508t0;
    }

    public int getMargin() {
        return this.f2591r.f5509u0;
    }

    public int getType() {
        return this.f2589p;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x000f, code lost:
        if (r0 == 6) goto L_0x0011;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0017, code lost:
        if (r0 == 6) goto L_0x000c;
     */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x001e  */
    /* JADX WARNING: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void h(u.d r6, boolean r7) {
        /*
            r5 = this;
            int r0 = r5.f2589p
            r5.f2590q = r0
            r1 = 0
            r2 = 6
            r3 = 1
            r4 = 5
            if (r7 == 0) goto L_0x0014
            if (r0 != r4) goto L_0x000f
        L_0x000c:
            r5.f2590q = r3
            goto L_0x001a
        L_0x000f:
            if (r0 != r2) goto L_0x001a
        L_0x0011:
            r5.f2590q = r1
            goto L_0x001a
        L_0x0014:
            if (r0 != r4) goto L_0x0017
            goto L_0x0011
        L_0x0017:
            if (r0 != r2) goto L_0x001a
            goto L_0x000c
        L_0x001a:
            boolean r7 = r6 instanceof u.C0415a
            if (r7 == 0) goto L_0x0024
            u.a r6 = (u.C0415a) r6
            int r7 = r5.f2590q
            r6.f5507s0 = r7
        L_0x0024:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.a.h(u.d, boolean):void");
    }

    public void setAllowsGoneWidget(boolean z2) {
        this.f2591r.f5508t0 = z2;
    }

    public void setDpMargin(int i2) {
        this.f2591r.f5509u0 = (int) ((((float) i2) * getResources().getDisplayMetrics().density) + 0.5f);
    }

    public void setMargin(int i2) {
        this.f2591r.f5509u0 = i2;
    }

    public void setType(int i2) {
        this.f2589p = i2;
    }
}
