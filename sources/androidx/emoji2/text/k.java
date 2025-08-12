package androidx.emoji2.text;

import C0.i;
import a.C0073a;
import java.util.concurrent.ThreadPoolExecutor;

public final class k extends C0073a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0073a f3106a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ThreadPoolExecutor f3107b;

    public k(C0073a aVar, ThreadPoolExecutor threadPoolExecutor) {
        this.f3106a = aVar;
        this.f3107b = threadPoolExecutor;
    }

    public final void t(Throwable th) {
        ThreadPoolExecutor threadPoolExecutor = this.f3107b;
        try {
            this.f3106a.t(th);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    public final void u(i iVar) {
        ThreadPoolExecutor threadPoolExecutor = this.f3107b;
        try {
            this.f3106a.u(iVar);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
