package v;

import com.google.common.math.a;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: v.f  reason: case insensitive filesystem */
public class C0450f implements C0448d {

    /* renamed from: a  reason: collision with root package name */
    public o f5798a = null;

    /* renamed from: b  reason: collision with root package name */
    public boolean f5799b = false;

    /* renamed from: c  reason: collision with root package name */
    public boolean f5800c = false;

    /* renamed from: d  reason: collision with root package name */
    public final o f5801d;

    /* renamed from: e  reason: collision with root package name */
    public int f5802e = 1;

    /* renamed from: f  reason: collision with root package name */
    public int f5803f;
    public int g;

    /* renamed from: h  reason: collision with root package name */
    public int f5804h = 1;

    /* renamed from: i  reason: collision with root package name */
    public C0451g f5805i = null;

    /* renamed from: j  reason: collision with root package name */
    public boolean f5806j = false;

    /* renamed from: k  reason: collision with root package name */
    public final ArrayList f5807k = new ArrayList();

    /* renamed from: l  reason: collision with root package name */
    public final ArrayList f5808l = new ArrayList();

    public C0450f(o oVar) {
        this.f5801d = oVar;
    }

    public final void a(C0448d dVar) {
        ArrayList arrayList = this.f5808l;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (!((C0450f) it.next()).f5806j) {
                return;
            }
        }
        this.f5800c = true;
        o oVar = this.f5798a;
        if (oVar != null) {
            oVar.a(this);
        }
        if (this.f5799b) {
            this.f5801d.a(this);
            return;
        }
        Iterator it2 = arrayList.iterator();
        C0450f fVar = null;
        int i2 = 0;
        while (it2.hasNext()) {
            C0450f fVar2 = (C0450f) it2.next();
            if (!(fVar2 instanceof C0451g)) {
                i2++;
                fVar = fVar2;
            }
        }
        if (fVar != null && i2 == 1 && fVar.f5806j) {
            C0451g gVar = this.f5805i;
            if (gVar != null) {
                if (gVar.f5806j) {
                    this.f5803f = this.f5804h * gVar.g;
                } else {
                    return;
                }
            }
            d(fVar.g + this.f5803f);
        }
        o oVar2 = this.f5798a;
        if (oVar2 != null) {
            oVar2.a(this);
        }
    }

    public final void b(C0448d dVar) {
        this.f5807k.add(dVar);
        if (this.f5806j) {
            dVar.a(dVar);
        }
    }

    public final void c() {
        this.f5808l.clear();
        this.f5807k.clear();
        this.f5806j = false;
        this.g = 0;
        this.f5800c = false;
        this.f5799b = false;
    }

    public void d(int i2) {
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

    public final String toString() {
        Object obj;
        StringBuilder sb = new StringBuilder();
        sb.append(this.f5801d.f5823b.f5572h0);
        sb.append(":");
        sb.append(a.v(this.f5802e));
        sb.append("(");
        if (this.f5806j) {
            obj = Integer.valueOf(this.g);
        } else {
            obj = "unresolved";
        }
        sb.append(obj);
        sb.append(") <t=");
        sb.append(this.f5808l.size());
        sb.append(":d=");
        sb.append(this.f5807k.size());
        sb.append(">");
        return sb.toString();
    }
}
