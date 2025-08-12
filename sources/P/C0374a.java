package p;

import java.util.AbstractSet;
import java.util.Iterator;

/* renamed from: p.a  reason: case insensitive filesystem */
public final class C0374a extends AbstractSet {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ C0379f f5260c;

    public C0374a(C0379f fVar) {
        this.f5260c = fVar;
    }

    public final Iterator iterator() {
        return new C0377d(this.f5260c);
    }

    public final int size() {
        return this.f5260c.f5282f;
    }
}
