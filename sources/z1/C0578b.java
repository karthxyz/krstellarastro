package z1;

import E1.C0494b;
import E1.C0497e;
import S1.c;
import a.C0073a;
import java.util.concurrent.atomic.AtomicMarkableReference;
import org.apache.http.message.a;
import org.apache.http.message.j;
import v1.i;

/* renamed from: z1.b  reason: case insensitive filesystem */
public abstract class C0578b extends a implements Cloneable, i {
    private final AtomicMarkableReference<D1.a> cancellableRef = new AtomicMarkableReference<>((Object) null, false);

    public void abort() {
        while (!this.cancellableRef.isMarked()) {
            D1.a reference = this.cancellableRef.getReference();
            if (this.cancellableRef.compareAndSet(reference, reference, false, true) && reference != null) {
                reference.cancel();
            }
        }
    }

    public Object clone() {
        C0578b bVar = (C0578b) super.clone();
        bVar.headergroup = (j) C0073a.h(this.headergroup);
        bVar.params = (c) C0073a.h(this.params);
        return bVar;
    }

    @Deprecated
    public void completed() {
        this.cancellableRef.set((Object) null, false);
    }

    public boolean isAborted() {
        return this.cancellableRef.isMarked();
    }

    public void reset() {
        boolean isMarked;
        D1.a reference;
        do {
            isMarked = this.cancellableRef.isMarked();
            reference = this.cancellableRef.getReference();
            if (reference != null) {
                reference.cancel();
            }
        } while (!this.cancellableRef.compareAndSet(reference, (Object) null, isMarked, false));
    }

    public void setCancellable(D1.a aVar) {
        if (!this.cancellableRef.compareAndSet(this.cancellableRef.getReference(), aVar, false, false)) {
            aVar.cancel();
        }
    }

    @Deprecated
    public void setConnectionRequest(C0494b bVar) {
        setCancellable(new C0577a(bVar, 0));
    }

    @Deprecated
    public void setReleaseTrigger(C0497e eVar) {
        setCancellable(new C0577a(eVar, 1));
    }
}
