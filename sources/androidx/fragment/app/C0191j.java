package androidx.fragment.app;

/* renamed from: androidx.fragment.app.j  reason: case insensitive filesystem */
public final class C0191j extends C0192k {

    /* renamed from: c  reason: collision with root package name */
    public boolean f3315c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f3316d;

    /* renamed from: e  reason: collision with root package name */
    public C0187f f3317e;

    /* JADX WARNING: Missing exception handler attribute for start block: B:71:0x00e2 */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x00e2 A[SYNTHETIC, Splitter:B:71:0x00e2] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final androidx.fragment.app.C0187f c(android.content.Context r9) {
        /*
            r8 = this;
            boolean r0 = r8.f3316d
            if (r0 == 0) goto L_0x0007
            androidx.fragment.app.f r9 = r8.f3317e
            return r9
        L_0x0007:
            androidx.fragment.app.t0 r0 = r8.f3320a
            androidx.fragment.app.Fragment r1 = r0.f3361c
            int r0 = r0.f3359a
            r2 = 2
            r3 = 0
            r4 = 1
            if (r0 != r2) goto L_0x0014
            r0 = r4
            goto L_0x0015
        L_0x0014:
            r0 = r3
        L_0x0015:
            int r2 = r1.getNextTransition()
            boolean r5 = r8.f3315c
            if (r5 == 0) goto L_0x0029
            if (r0 == 0) goto L_0x0024
            int r5 = r1.getPopEnterAnim()
            goto L_0x0034
        L_0x0024:
            int r5 = r1.getPopExitAnim()
            goto L_0x0034
        L_0x0029:
            if (r0 == 0) goto L_0x0030
            int r5 = r1.getEnterAnim()
            goto L_0x0034
        L_0x0030:
            int r5 = r1.getExitAnim()
        L_0x0034:
            r1.setAnimations(r3, r3, r3, r3)
            android.view.ViewGroup r3 = r1.mContainer
            r6 = 0
            if (r3 == 0) goto L_0x004a
            r7 = 2131297959(0x7f0906a7, float:1.8213878E38)
            java.lang.Object r3 = r3.getTag(r7)
            if (r3 == 0) goto L_0x004a
            android.view.ViewGroup r3 = r1.mContainer
            r3.setTag(r7, r6)
        L_0x004a:
            android.view.ViewGroup r3 = r1.mContainer
            if (r3 == 0) goto L_0x0056
            android.animation.LayoutTransition r3 = r3.getLayoutTransition()
            if (r3 == 0) goto L_0x0056
            goto L_0x00fe
        L_0x0056:
            android.view.animation.Animation r3 = r1.onCreateAnimation(r2, r0, r5)
            if (r3 == 0) goto L_0x0063
            androidx.fragment.app.f r6 = new androidx.fragment.app.f
            r6.<init>((android.view.animation.Animation) r3)
            goto L_0x00fe
        L_0x0063:
            android.animation.Animator r1 = r1.onCreateAnimator(r2, r0, r5)
            if (r1 == 0) goto L_0x0070
            androidx.fragment.app.f r6 = new androidx.fragment.app.f
            r6.<init>((android.animation.Animator) r1)
            goto L_0x00fe
        L_0x0070:
            if (r5 != 0) goto L_0x00c1
            if (r2 == 0) goto L_0x00c1
            r1 = 4097(0x1001, float:5.741E-42)
            if (r2 == r1) goto L_0x00b7
            r1 = 8194(0x2002, float:1.1482E-41)
            if (r2 == r1) goto L_0x00ad
            r1 = 8197(0x2005, float:1.1486E-41)
            if (r2 == r1) goto L_0x00a3
            r1 = 4099(0x1003, float:5.744E-42)
            if (r2 == r1) goto L_0x0099
            r1 = 4100(0x1004, float:5.745E-42)
            if (r2 == r1) goto L_0x008b
            r0 = -1
        L_0x0089:
            r5 = r0
            goto L_0x00c1
        L_0x008b:
            if (r0 == 0) goto L_0x0095
            r0 = 16842936(0x10100b8, float:2.3694074E-38)
        L_0x0090:
            int r0 = C0.f.C(r9, r0)
            goto L_0x0089
        L_0x0095:
            r0 = 16842937(0x10100b9, float:2.3694076E-38)
            goto L_0x0090
        L_0x0099:
            if (r0 == 0) goto L_0x009f
            r0 = 2130837509(0x7f020005, float:1.7279974E38)
            goto L_0x0089
        L_0x009f:
            r0 = 2130837510(0x7f020006, float:1.7279976E38)
            goto L_0x0089
        L_0x00a3:
            if (r0 == 0) goto L_0x00a9
            r0 = 16842938(0x10100ba, float:2.369408E-38)
            goto L_0x0090
        L_0x00a9:
            r0 = 16842939(0x10100bb, float:2.3694082E-38)
            goto L_0x0090
        L_0x00ad:
            if (r0 == 0) goto L_0x00b3
            r0 = 2130837507(0x7f020003, float:1.727997E38)
            goto L_0x0089
        L_0x00b3:
            r0 = 2130837508(0x7f020004, float:1.7279972E38)
            goto L_0x0089
        L_0x00b7:
            if (r0 == 0) goto L_0x00bd
            r0 = 2130837511(0x7f020007, float:1.7279978E38)
            goto L_0x0089
        L_0x00bd:
            r0 = 2130837512(0x7f020008, float:1.727998E38)
            goto L_0x0089
        L_0x00c1:
            if (r5 == 0) goto L_0x00fe
            android.content.res.Resources r0 = r9.getResources()
            java.lang.String r0 = r0.getResourceTypeName(r5)
            java.lang.String r1 = "anim"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L_0x00e2
            android.view.animation.Animation r1 = android.view.animation.AnimationUtils.loadAnimation(r9, r5)     // Catch:{ NotFoundException -> 0x00e0, RuntimeException -> 0x00e2 }
            if (r1 == 0) goto L_0x00fe
            androidx.fragment.app.f r2 = new androidx.fragment.app.f     // Catch:{ NotFoundException -> 0x00e0, RuntimeException -> 0x00e2 }
            r2.<init>((android.view.animation.Animation) r1)     // Catch:{ NotFoundException -> 0x00e0, RuntimeException -> 0x00e2 }
        L_0x00de:
            r6 = r2
            goto L_0x00fe
        L_0x00e0:
            r9 = move-exception
            throw r9
        L_0x00e2:
            android.animation.Animator r1 = android.animation.AnimatorInflater.loadAnimator(r9, r5)     // Catch:{ RuntimeException -> 0x00ee }
            if (r1 == 0) goto L_0x00fe
            androidx.fragment.app.f r2 = new androidx.fragment.app.f     // Catch:{ RuntimeException -> 0x00ee }
            r2.<init>((android.animation.Animator) r1)     // Catch:{ RuntimeException -> 0x00ee }
            goto L_0x00de
        L_0x00ee:
            r1 = move-exception
            if (r0 != 0) goto L_0x00fd
            android.view.animation.Animation r9 = android.view.animation.AnimationUtils.loadAnimation(r9, r5)
            if (r9 == 0) goto L_0x00fe
            androidx.fragment.app.f r6 = new androidx.fragment.app.f
            r6.<init>((android.view.animation.Animation) r9)
            goto L_0x00fe
        L_0x00fd:
            throw r1
        L_0x00fe:
            r8.f3317e = r6
            r8.f3316d = r4
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.C0191j.c(android.content.Context):androidx.fragment.app.f");
    }
}
