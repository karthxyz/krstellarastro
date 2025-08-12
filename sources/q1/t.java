package q1;

import W0.g;
import e1.p;
import f1.h;
import m1.C0529i;
import m1.C0538s;
import m1.S;
import m1.a0;

public final class t extends h implements p {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ q f6627d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public t(q qVar) {
        super(2);
        this.f6627d = qVar;
    }

    public final Object e(Object obj, Object obj2) {
        int i2;
        int intValue = ((Number) obj).intValue();
        g gVar = (g) obj2;
        W0.h key = gVar.getKey();
        g e2 = this.f6627d.f6621i.e(key);
        if (key != C0538s.f6442d) {
            if (gVar != e2) {
                i2 = Integer.MIN_VALUE;
            } else {
                i2 = intValue + 1;
            }
            return Integer.valueOf(i2);
        }
        S s2 = (S) e2;
        S s3 = (S) gVar;
        while (true) {
            if (s3 != null) {
                if (s3 == s2 || !(s3 instanceof r1.t)) {
                    break;
                }
                C0529i iVar = (C0529i) a0.f6407d.get((a0) s3);
                if (iVar != null) {
                    s3 = iVar.getParent();
                } else {
                    s3 = null;
                }
            } else {
                s3 = null;
                break;
            }
        }
        if (s3 == s2) {
            if (s2 != null) {
                intValue++;
            }
            return Integer.valueOf(intValue);
        }
        throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + s3 + ", expected child of " + s2 + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
    }
}
