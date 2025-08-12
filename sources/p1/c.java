package p1;

import W0.i;
import e1.p;
import q1.d;

public final class c extends d {

    /* renamed from: d  reason: collision with root package name */
    public final p f6537d;

    /* renamed from: e  reason: collision with root package name */
    public final p f6538e;

    public c(p pVar, i iVar, int i2, int i3) {
        super(iVar, i2, i3);
        this.f6537d = pVar;
        this.f6538e = pVar;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0033  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0051 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0052  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object b(o1.q r6, W0.d r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof p1.C0559b
            if (r0 == 0) goto L_0x0013
            r0 = r7
            p1.b r0 = (p1.C0559b) r0
            int r1 = r0.f6536o
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f6536o = r1
            goto L_0x0018
        L_0x0013:
            p1.b r0 = new p1.b
            r0.<init>(r5, r7)
        L_0x0018:
            java.lang.Object r7 = r0.f6534i
            X0.a r1 = X0.a.f1858c
            int r2 = r0.f6536o
            T0.i r3 = T0.i.f1776a
            r4 = 1
            if (r2 == 0) goto L_0x0033
            if (r2 != r4) goto L_0x002b
            o1.q r6 = r0.g
            K1.C0512d.G(r7)
            goto L_0x0047
        L_0x002b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x0033:
            K1.C0512d.G(r7)
            r0.g = r6
            r0.f6536o = r4
            e1.p r7 = r5.f6537d
            java.lang.Object r7 = r7.e(r6, r0)
            if (r7 != r1) goto L_0x0043
            goto L_0x0044
        L_0x0043:
            r7 = r3
        L_0x0044:
            if (r7 != r1) goto L_0x0047
            return r1
        L_0x0047:
            o1.p r6 = (o1.p) r6
            o1.h r6 = r6.g
            boolean r6 = r6.o()
            if (r6 == 0) goto L_0x0052
            return r3
        L_0x0052:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "'awaitClose { yourCallbackOrListener.cancel() }' should be used in the end of callbackFlow block.\nOtherwise, a callback/listener may leak in case of external cancellation.\nSee callbackFlow API documentation for the details."
            r6.<init>(r7)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p1.c.b(o1.q, W0.d):java.lang.Object");
    }

    public final d c(i iVar, int i2, int i3) {
        return new c(this.f6538e, iVar, i2, i3);
    }

    public final String toString() {
        return "block[" + this.f6537d + "] -> " + super.toString();
    }
}
