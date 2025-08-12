package m1;

import e1.l;
import f1.g;
import java.util.concurrent.CancellationException;

/* renamed from: m1.l  reason: case insensitive filesystem */
public final class C0532l {

    /* renamed from: a  reason: collision with root package name */
    public final Object f6423a;

    /* renamed from: b  reason: collision with root package name */
    public final C0524d f6424b;

    /* renamed from: c  reason: collision with root package name */
    public final l f6425c;

    /* renamed from: d  reason: collision with root package name */
    public final Object f6426d;

    /* renamed from: e  reason: collision with root package name */
    public final Throwable f6427e;

    public C0532l(Object obj, C0524d dVar, l lVar, Object obj2, Throwable th) {
        this.f6423a = obj;
        this.f6424b = dVar;
        this.f6425c = lVar;
        this.f6426d = obj2;
        this.f6427e = th;
    }

    public static C0532l a(C0532l lVar, C0524d dVar, CancellationException cancellationException, int i2) {
        Object obj = lVar.f6423a;
        if ((i2 & 2) != 0) {
            dVar = lVar.f6424b;
        }
        C0524d dVar2 = dVar;
        l lVar2 = lVar.f6425c;
        Object obj2 = lVar.f6426d;
        Throwable th = cancellationException;
        if ((i2 & 16) != 0) {
            th = lVar.f6427e;
        }
        lVar.getClass();
        return new C0532l(obj, dVar2, lVar2, obj2, th);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0532l)) {
            return false;
        }
        C0532l lVar = (C0532l) obj;
        if (g.a(this.f6423a, lVar.f6423a) && g.a(this.f6424b, lVar.f6424b) && g.a(this.f6425c, lVar.f6425c) && g.a(this.f6426d, lVar.f6426d) && g.a(this.f6427e, lVar.f6427e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = 0;
        Object obj = this.f6423a;
        if (obj == null) {
            i2 = 0;
        } else {
            i2 = obj.hashCode();
        }
        int i7 = i2 * 31;
        C0524d dVar = this.f6424b;
        if (dVar == null) {
            i3 = 0;
        } else {
            i3 = dVar.hashCode();
        }
        int i8 = (i7 + i3) * 31;
        l lVar = this.f6425c;
        if (lVar == null) {
            i4 = 0;
        } else {
            i4 = lVar.hashCode();
        }
        int i9 = (i8 + i4) * 31;
        Object obj2 = this.f6426d;
        if (obj2 == null) {
            i5 = 0;
        } else {
            i5 = obj2.hashCode();
        }
        int i10 = (i9 + i5) * 31;
        Throwable th = this.f6427e;
        if (th != null) {
            i6 = th.hashCode();
        }
        return i10 + i6;
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.f6423a + ", cancelHandler=" + this.f6424b + ", onCancellation=" + this.f6425c + ", idempotentResume=" + this.f6426d + ", cancelCause=" + this.f6427e + ')';
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0532l(Object obj, C0524d dVar, l lVar, CancellationException cancellationException, int i2) {
        this(obj, (i2 & 2) != 0 ? null : dVar, (i2 & 4) != 0 ? null : lVar, (Object) null, (Throwable) (i2 & 16) != 0 ? null : cancellationException);
    }
}
