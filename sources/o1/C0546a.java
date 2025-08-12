package o1;

import C0.f;
import J0.a;
import K1.C0512d;
import W0.d;
import W0.i;
import e1.l;
import f1.g;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import m1.C0526f;
import m1.C0541v;
import m1.m0;
import r1.p;
import r1.u;
import r1.v;

/* renamed from: o1.a  reason: case insensitive filesystem */
public final class C0546a implements m0 {

    /* renamed from: c  reason: collision with root package name */
    public Object f6461c = C0551f.f6492p;

    /* renamed from: d  reason: collision with root package name */
    public C0526f f6462d;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ C0549d f6463f;

    public C0546a(C0549d dVar) {
        this.f6463f = dVar;
    }

    public final void a(u uVar, int i2) {
        C0526f fVar = this.f6462d;
        if (fVar != null) {
            fVar.a(uVar, i2);
        }
    }

    public final Object b(d dVar) {
        C0526f fVar;
        Boolean bool;
        int i2;
        Object h2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C0549d.f6472p;
        C0549d dVar2 = this.f6463f;
        C0557l lVar = (C0557l) atomicReferenceFieldUpdater.get(dVar2);
        while (true) {
            dVar2.getClass();
            if (dVar2.v(C0549d.f6468f.get(dVar2), true)) {
                this.f6461c = C0551f.f6489l;
                Throwable r2 = dVar2.r();
                if (r2 == null) {
                    return Boolean.FALSE;
                }
                int i3 = v.f6673a;
                throw r2;
            }
            long andIncrement = C0549d.g.getAndIncrement(dVar2);
            long j2 = (long) C0551f.f6480b;
            long j3 = andIncrement / j2;
            int i4 = (int) (andIncrement % j2);
            if (lVar.f6672f != j3) {
                C0557l q2 = dVar2.q(j3, lVar);
                if (q2 == null) {
                    continue;
                } else {
                    lVar = q2;
                }
            }
            Object F = dVar2.F(lVar, i4, andIncrement, (Object) null);
            a aVar = C0551f.f6490m;
            if (F != aVar) {
                a aVar2 = C0551f.f6491o;
                if (F == aVar2) {
                    if (andIncrement < dVar2.t()) {
                        lVar.a();
                    }
                } else if (F == C0551f.n) {
                    C0549d dVar3 = this.f6463f;
                    C0526f i5 = C0541v.i(f.r(dVar));
                    try {
                        this.f6462d = i5;
                        fVar = i5;
                        try {
                            Object F2 = dVar3.F(lVar, i4, andIncrement, this);
                            if (F2 == aVar) {
                                a(lVar, i4);
                            } else {
                                p pVar = null;
                                i iVar = fVar.f6416i;
                                l lVar2 = dVar3.f6477d;
                                if (F2 == aVar2) {
                                    if (andIncrement < dVar3.t()) {
                                        lVar.a();
                                    }
                                    C0557l lVar3 = (C0557l) C0549d.f6472p.get(dVar3);
                                    while (true) {
                                        if (dVar3.v(C0549d.f6468f.get(dVar3), true)) {
                                            C0526f fVar2 = this.f6462d;
                                            g.b(fVar2);
                                            this.f6462d = null;
                                            this.f6461c = C0551f.f6489l;
                                            Throwable r3 = dVar2.r();
                                            if (r3 == null) {
                                                h2 = Boolean.FALSE;
                                            } else {
                                                h2 = C0512d.h(r3);
                                            }
                                            fVar2.i(h2);
                                        } else {
                                            long andIncrement2 = C0549d.g.getAndIncrement(dVar3);
                                            long j4 = (long) C0551f.f6480b;
                                            long j5 = andIncrement2 / j4;
                                            int i6 = (int) (andIncrement2 % j4);
                                            if (lVar3.f6672f != j5) {
                                                C0557l q3 = dVar3.q(j5, lVar3);
                                                if (q3 != null) {
                                                    lVar3 = q3;
                                                }
                                            }
                                            l lVar4 = lVar2;
                                            Object F3 = dVar3.F(lVar3, i6, andIncrement2, this);
                                            if (F3 == C0551f.f6490m) {
                                                a(lVar3, i6);
                                                break;
                                            } else if (F3 == C0551f.f6491o) {
                                                if (andIncrement2 < dVar3.t()) {
                                                    lVar3.a();
                                                }
                                                lVar2 = lVar4;
                                            } else if (F3 != C0551f.n) {
                                                lVar3.a();
                                                this.f6461c = F3;
                                                this.f6462d = null;
                                                bool = Boolean.TRUE;
                                                if (lVar4 != null) {
                                                    pVar = new p(lVar4, F3, iVar);
                                                }
                                                i2 = fVar.f6372f;
                                            } else {
                                                throw new IllegalStateException("unexpected".toString());
                                            }
                                        }
                                    }
                                } else {
                                    l lVar5 = lVar2;
                                    lVar.a();
                                    this.f6461c = F2;
                                    this.f6462d = null;
                                    bool = Boolean.TRUE;
                                    if (lVar5 != null) {
                                        pVar = new p(lVar5, F2, iVar);
                                    }
                                    i2 = fVar.f6372f;
                                }
                                fVar.y(bool, i2, pVar);
                            }
                            return fVar.q();
                        } catch (Throwable th) {
                            th = th;
                            fVar.x();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        fVar = i5;
                        fVar.x();
                        throw th;
                    }
                } else {
                    lVar.a();
                    this.f6461c = F;
                    return Boolean.TRUE;
                }
            } else {
                throw new IllegalStateException("unreachable".toString());
            }
        }
    }

    public final Object c() {
        Object obj = this.f6461c;
        a aVar = C0551f.f6492p;
        if (obj != aVar) {
            this.f6461c = aVar;
            if (obj != C0551f.f6489l) {
                return obj;
            }
            Throwable r2 = this.f6463f.r();
            if (r2 == null) {
                r2 = new NoSuchElementException("Channel was closed");
            }
            int i2 = v.f6673a;
            throw r2;
        }
        throw new IllegalStateException("`hasNext()` has not been invoked".toString());
    }
}
