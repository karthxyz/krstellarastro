package Y1;

import java.io.EOFException;
import java.io.IOException;

public final class e extends EOFException {
    public e(IOException iOException) {
        initCause(iOException);
    }
}
