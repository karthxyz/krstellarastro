package e0;

import java.io.Serializable;

/* renamed from: e0.a  reason: case insensitive filesystem */
public final /* synthetic */ class C0311a implements Runnable {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ b f4631c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f4632d;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ Object f4633f;

    public /* synthetic */ C0311a(b bVar, int i2, Serializable serializable) {
        this.f4631c = bVar;
        this.f4632d = i2;
        this.f4633f = serializable;
    }

    public final void run() {
        this.f4631c.f4635b.k(this.f4632d, this.f4633f);
    }
}
