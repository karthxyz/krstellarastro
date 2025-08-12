package t1;

import I0.g;
import m1.C0541v;

public final class i extends h {

    /* renamed from: f  reason: collision with root package name */
    public final Runnable f6705f;

    public i(Runnable runnable, long j2, g gVar) {
        super(j2, gVar);
        this.f6705f = runnable;
    }

    public final void run() {
        try {
            this.f6705f.run();
        } finally {
            this.f6704d.getClass();
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Task[");
        Runnable runnable = this.f6705f;
        sb.append(runnable.getClass().getSimpleName());
        sb.append('@');
        sb.append(C0541v.h(runnable));
        sb.append(", ");
        sb.append(this.f6703c);
        sb.append(", ");
        sb.append(this.f6704d);
        sb.append(']');
        return sb.toString();
    }
}
