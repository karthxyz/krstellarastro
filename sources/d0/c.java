package D0;

import T0.i;
import androidx.work.impl.WorkDatabase;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import e1.a;
import f1.g;
import f1.h;
import java.util.UUID;
import u0.C0436j;
import u0.u;
import z0.C0489a;
import z0.C0491c;

public final class c extends h implements a {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f194d;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ Object f195f;
    public final /* synthetic */ Object g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(int i2, Object obj, Object obj2) {
        super(0);
        this.f194d = i2;
        this.f195f = obj;
        this.g = obj2;
    }

    /* JADX INFO: finally extract failed */
    public final Object a() {
        switch (this.f194d) {
            case 0:
                u uVar = (u) this.f195f;
                WorkDatabase workDatabase = uVar.f5766r;
                g.d(workDatabase, "workManagerImpl.workDatabase");
                UUID uuid = (UUID) this.g;
                workDatabase.c();
                try {
                    String uuid2 = uuid.toString();
                    g.d(uuid2, "id.toString()");
                    l.a(uVar, uuid2);
                    workDatabase.o();
                    workDatabase.k();
                    C0436j.b(uVar.f5765q, uVar.f5766r, uVar.f5768t);
                    return i.f1776a;
                } catch (Throwable th) {
                    workDatabase.k();
                    throw th;
                }
            default:
                A0.h hVar = ((C0491c) this.f195f).f5986a;
                C0489a aVar = (C0489a) this.g;
                hVar.getClass();
                g.e(aVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
                synchronized (hVar.f13c) {
                    if (hVar.f14d.remove(aVar) && hVar.f14d.isEmpty()) {
                        hVar.d();
                    }
                }
                return i.f1776a;
        }
    }
}
