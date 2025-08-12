package H0;

import java.util.Comparator;

public final class D implements Comparator {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f372c;

    public /* synthetic */ D(int i2) {
        this.f372c = i2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x003a, code lost:
        if (r3 == null) goto L_0x003c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0045, code lost:
        if (r3 != false) goto L_0x003d;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int compare(java.lang.Object r7, java.lang.Object r8) {
        /*
            r6 = this;
            r0 = -1
            r1 = 1
            r2 = 0
            int r3 = r6.f372c
            switch(r3) {
                case 0: goto L_0x00b6;
                case 1: goto L_0x00a9;
                case 2: goto L_0x0090;
                case 3: goto L_0x0082;
                case 4: goto L_0x0074;
                case 5: goto L_0x0059;
                case 6: goto L_0x0026;
                case 7: goto L_0x001c;
                case 8: goto L_0x0012;
                default: goto L_0x0008;
            }
        L_0x0008:
            int[] r7 = (int[]) r7
            int[] r8 = (int[]) r8
            r7 = r7[r2]
            r8 = r8[r2]
            int r7 = r7 - r8
            return r7
        L_0x0012:
            s.g r7 = (s.g) r7
            s.g r8 = (s.g) r8
            int r7 = r7.f5382d
            int r8 = r8.f5382d
            int r7 = r7 - r8
            return r7
        L_0x001c:
            q0.c r7 = (q0.c) r7
            q0.c r8 = (q0.c) r8
            int r7 = r7.f5301b
            int r8 = r8.f5301b
            int r7 = r7 - r8
            return r7
        L_0x0026:
            androidx.recyclerview.widget.r r7 = (androidx.recyclerview.widget.r) r7
            androidx.recyclerview.widget.r r8 = (androidx.recyclerview.widget.r) r8
            androidx.recyclerview.widget.RecyclerView r3 = r7.f3705d
            if (r3 != 0) goto L_0x0030
            r4 = r1
            goto L_0x0031
        L_0x0030:
            r4 = r2
        L_0x0031:
            androidx.recyclerview.widget.RecyclerView r5 = r8.f3705d
            if (r5 != 0) goto L_0x0037
            r5 = r1
            goto L_0x0038
        L_0x0037:
            r5 = r2
        L_0x0038:
            if (r4 == r5) goto L_0x003f
            if (r3 != 0) goto L_0x003d
        L_0x003c:
            r0 = r1
        L_0x003d:
            r2 = r0
            goto L_0x0058
        L_0x003f:
            boolean r3 = r7.f3702a
            boolean r4 = r8.f3702a
            if (r3 == r4) goto L_0x0048
            if (r3 == 0) goto L_0x003c
            goto L_0x003d
        L_0x0048:
            int r0 = r8.f3703b
            int r1 = r7.f3703b
            int r0 = r0 - r1
            if (r0 == 0) goto L_0x0050
            goto L_0x003d
        L_0x0050:
            int r7 = r7.f3704c
            int r8 = r8.f3704c
            int r7 = r7 - r8
            if (r7 == 0) goto L_0x0058
            r2 = r7
        L_0x0058:
            return r2
        L_0x0059:
            android.view.View r7 = (android.view.View) r7
            android.view.View r8 = (android.view.View) r8
            java.util.WeakHashMap r3 = androidx.core.view.C0144b0.f2916a
            float r7 = androidx.core.view.O.m(r7)
            float r8 = androidx.core.view.O.m(r8)
            int r3 = (r7 > r8 ? 1 : (r7 == r8 ? 0 : -1))
            if (r3 <= 0) goto L_0x006c
            goto L_0x0073
        L_0x006c:
            int r7 = (r7 > r8 ? 1 : (r7 == r8 ? 0 : -1))
            if (r7 >= 0) goto L_0x0072
            r0 = r1
            goto L_0x0073
        L_0x0072:
            r0 = r2
        L_0x0073:
            return r0
        L_0x0074:
            java.lang.Integer r7 = (java.lang.Integer) r7
            java.lang.Integer r8 = (java.lang.Integer) r8
            int r7 = r7.intValue()
            int r8 = r8.intValue()
            int r7 = r7 - r8
            return r7
        L_0x0082:
            java.lang.Integer r7 = (java.lang.Integer) r7
            java.lang.Integer r8 = (java.lang.Integer) r8
            int r7 = r7.intValue()
            int r8 = r8.intValue()
            int r7 = r7 - r8
            return r7
        L_0x0090:
            java.io.File r7 = (java.io.File) r7
            java.io.File r8 = (java.io.File) r8
            long r0 = r7.lastModified()
            java.lang.Long r7 = java.lang.Long.valueOf(r0)
            long r0 = r8.lastModified()
            java.lang.Long r8 = java.lang.Long.valueOf(r0)
            int r7 = r7.compareTo(r8)
            return r7
        L_0x00a9:
            H0.B1 r7 = (H0.B1) r7
            H0.B1 r8 = (H0.B1) r8
            java.lang.String r7 = r7.f352a
            java.lang.String r8 = r8.f352a
            int r7 = r7.compareToIgnoreCase(r8)
            return r7
        L_0x00b6:
            H0.F r7 = (H0.F) r7
            H0.F r8 = (H0.F) r8
            java.lang.String r7 = r7.f398b
            java.lang.String r8 = r8.f398b
            int r7 = r7.compareToIgnoreCase(r8)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: H0.D.compare(java.lang.Object, java.lang.Object):int");
    }
}
