package R1;

import L1.C0513a;
import java.util.concurrent.ConcurrentHashMap;

public abstract class e {

    /* renamed from: a  reason: collision with root package name */
    public final ConcurrentHashMap f6052a;

    public e(C0513a... aVarArr) {
        this.f6052a = new ConcurrentHashMap(aVarArr.length);
        for (C0513a aVar : aVarArr) {
            this.f6052a.put(aVar.c(), aVar);
        }
    }
}
