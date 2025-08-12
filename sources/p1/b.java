package P1;

import java.io.Closeable;

public final class b implements Closeable {
    public final void close() {
        throw null;
    }

    public final void finalize() {
        try {
            throw null;
        } catch (Throwable th) {
            super.finalize();
            throw th;
        }
    }
}
