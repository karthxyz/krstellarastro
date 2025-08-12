package P1;

import E1.C0493a;
import K1.C0512d;
import java.util.concurrent.atomic.AtomicLong;

public final class a implements C0493a {
    static {
        new AtomicLong();
    }

    public final C0512d a() {
        return null;
    }

    public final void finalize() {
        try {
            shutdown();
        } finally {
            super.finalize();
        }
    }

    public final void shutdown() {
        synchronized (this) {
        }
    }
}
