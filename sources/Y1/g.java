package Y1;

import a2.b;
import java.io.IOException;
import java.io.PrintWriter;

public final class g extends PrintWriter {
    public final void close() {
        try {
            this.out.close();
        } catch (IOException e2) {
            b.c(e2);
            setError();
        }
    }
}
