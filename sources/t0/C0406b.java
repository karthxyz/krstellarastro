package t0;

import f1.g;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import s.f;

/* renamed from: t0.b  reason: case insensitive filesystem */
public final class C0406b implements ThreadFactory {

    /* renamed from: a  reason: collision with root package name */
    public final AtomicInteger f5458a = new AtomicInteger(0);

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f5459b;

    public C0406b(boolean z2) {
        this.f5459b = z2;
    }

    public final Thread newThread(Runnable runnable) {
        String str;
        g.e(runnable, "runnable");
        if (this.f5459b) {
            str = "WM.task-";
        } else {
            str = "androidx.work-";
        }
        StringBuilder b3 = f.b(str);
        b3.append(this.f5458a.incrementAndGet());
        return new Thread(runnable, b3.toString());
    }
}
