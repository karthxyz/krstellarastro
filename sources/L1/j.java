package l1;

import T0.i;
import com.google.common.util.concurrent.ListenableFuture;
import e1.l;
import f1.g;
import f1.h;
import i1.c;
import m1.C0525e;
import m1.C0526f;

public final class j extends h implements l {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f5234d;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ Object f5235f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j(Object obj, int i2) {
        super(1);
        this.f5234d = i2;
        this.f5235f = obj;
    }

    public final Object f(Object obj) {
        switch (this.f5234d) {
            case 0:
                c cVar = (c) obj;
                g.e(cVar, "it");
                CharSequence charSequence = (CharSequence) this.f5235f;
                g.e(charSequence, "<this>");
                return charSequence.subSequence(cVar.f5101c, cVar.f5102d + 1).toString();
            case 1:
                Throwable th = (Throwable) obj;
                i iVar = i.f1776a;
                ((C0526f) ((C0525e) this.f5235f)).i(iVar);
                return iVar;
            default:
                Throwable th2 = (Throwable) obj;
                ((ListenableFuture) this.f5235f).cancel(false);
                return i.f1776a;
        }
    }
}
