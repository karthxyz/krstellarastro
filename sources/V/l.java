package v;

import java.util.ArrayList;

public final class l {

    /* renamed from: a  reason: collision with root package name */
    public o f5812a;

    /* renamed from: b  reason: collision with root package name */
    public ArrayList f5813b;

    public static long a(C0450f fVar, long j2) {
        o oVar = fVar.f5801d;
        if (oVar instanceof C0454j) {
            return j2;
        }
        ArrayList arrayList = fVar.f5807k;
        int size = arrayList.size();
        long j3 = j2;
        for (int i2 = 0; i2 < size; i2++) {
            C0448d dVar = (C0448d) arrayList.get(i2);
            if (dVar instanceof C0450f) {
                C0450f fVar2 = (C0450f) dVar;
                if (fVar2.f5801d != oVar) {
                    j3 = Math.min(j3, a(fVar2, ((long) fVar2.f5803f) + j2));
                }
            }
        }
        if (fVar != oVar.f5829i) {
            return j3;
        }
        long j4 = oVar.j();
        C0450f fVar3 = oVar.f5828h;
        long j5 = j2 - j4;
        return Math.min(Math.min(j3, a(fVar3, j5)), j5 - ((long) fVar3.f5803f));
    }

    public static long b(C0450f fVar, long j2) {
        o oVar = fVar.f5801d;
        if (oVar instanceof C0454j) {
            return j2;
        }
        ArrayList arrayList = fVar.f5807k;
        int size = arrayList.size();
        long j3 = j2;
        for (int i2 = 0; i2 < size; i2++) {
            C0448d dVar = (C0448d) arrayList.get(i2);
            if (dVar instanceof C0450f) {
                C0450f fVar2 = (C0450f) dVar;
                if (fVar2.f5801d != oVar) {
                    j3 = Math.max(j3, b(fVar2, ((long) fVar2.f5803f) + j2));
                }
            }
        }
        if (fVar != oVar.f5828h) {
            return j3;
        }
        long j4 = oVar.j();
        C0450f fVar3 = oVar.f5829i;
        long j5 = j2 + j4;
        return Math.max(Math.max(j3, b(fVar3, j5)), j5 - ((long) fVar3.f5803f));
    }
}
