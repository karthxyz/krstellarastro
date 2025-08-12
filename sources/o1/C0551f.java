package o1;

import J0.a;
import e1.l;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import m1.C0525e;
import m1.C0526f;
import m1.C0532l;
import m1.C0541v;
import m1.e0;
import r1.C0560a;

/* renamed from: o1.f  reason: case insensitive filesystem */
public abstract class C0551f {

    /* renamed from: a  reason: collision with root package name */
    public static final C0557l f6479a = new C0557l(-1, (C0557l) null, (C0549d) null, 0);

    /* renamed from: b  reason: collision with root package name */
    public static final int f6480b = C0560a.k("kotlinx.coroutines.bufferedChannel.segmentSize", 32, 0, 0, 12);

    /* renamed from: c  reason: collision with root package name */
    public static final int f6481c = C0560a.k("kotlinx.coroutines.bufferedChannel.expandBufferCompletionWaitIterations", 10000, 0, 0, 12);

    /* renamed from: d  reason: collision with root package name */
    public static final a f6482d = new a("BUFFERED", 3);

    /* renamed from: e  reason: collision with root package name */
    public static final a f6483e = new a("SHOULD_BUFFER", 3);

    /* renamed from: f  reason: collision with root package name */
    public static final a f6484f = new a("S_RESUMING_BY_RCV", 3);
    public static final a g = new a("RESUMING_BY_EB", 3);

    /* renamed from: h  reason: collision with root package name */
    public static final a f6485h = new a("POISONED", 3);

    /* renamed from: i  reason: collision with root package name */
    public static final a f6486i = new a("DONE_RCV", 3);

    /* renamed from: j  reason: collision with root package name */
    public static final a f6487j = new a("INTERRUPTED_SEND", 3);

    /* renamed from: k  reason: collision with root package name */
    public static final a f6488k = new a("INTERRUPTED_RCV", 3);

    /* renamed from: l  reason: collision with root package name */
    public static final a f6489l = new a("CHANNEL_CLOSED", 3);

    /* renamed from: m  reason: collision with root package name */
    public static final a f6490m = new a("SUSPEND", 3);
    public static final a n = new a("SUSPEND_NO_WAITER", 3);

    /* renamed from: o  reason: collision with root package name */
    public static final a f6491o = new a("FAILED", 3);

    /* renamed from: p  reason: collision with root package name */
    public static final a f6492p = new a("NO_RECEIVE_RESULT", 3);

    /* renamed from: q  reason: collision with root package name */
    public static final a f6493q = new a("CLOSE_HANDLER_CLOSED", 3);

    /* renamed from: r  reason: collision with root package name */
    public static final a f6494r = new a("CLOSE_HANDLER_INVOKED", 3);

    /* renamed from: s  reason: collision with root package name */
    public static final a f6495s = new a("NO_CLOSE_CAUSE", 3);

    public static final boolean a(C0525e eVar, Object obj, l lVar) {
        a aVar;
        C0526f fVar = (C0526f) eVar;
        fVar.getClass();
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C0526f.f6414o;
            Object obj2 = atomicReferenceFieldUpdater.get(fVar);
            boolean z2 = obj2 instanceof e0;
            aVar = C0541v.f6443a;
            if (!z2) {
                boolean z3 = obj2 instanceof C0532l;
                aVar = null;
                break;
            }
            Object A2 = C0526f.A((e0) obj2, obj, fVar.f6372f, lVar);
            while (true) {
                if (atomicReferenceFieldUpdater.compareAndSet(fVar, obj2, A2)) {
                    if (!fVar.v()) {
                        fVar.o();
                    }
                } else if (atomicReferenceFieldUpdater.get(fVar) != obj2) {
                }
            }
        }
        if (aVar == null) {
            return false;
        }
        fVar.p(fVar.f6372f);
        return true;
    }
}
