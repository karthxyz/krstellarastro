package v;

import java.util.Iterator;

/* renamed from: v.g  reason: case insensitive filesystem */
public class C0451g extends C0450f {

    /* renamed from: m  reason: collision with root package name */
    public int f5809m;

    public C0451g(o oVar) {
        super(oVar);
        int i2;
        if (oVar instanceof k) {
            i2 = 2;
        } else {
            i2 = 3;
        }
        this.f5802e = i2;
    }

    public final void d(int i2) {
        if (!this.f5806j) {
            this.f5806j = true;
            this.g = i2;
            Iterator it = this.f5807k.iterator();
            while (it.hasNext()) {
                C0448d dVar = (C0448d) it.next();
                dVar.a(dVar);
            }
        }
    }
}
