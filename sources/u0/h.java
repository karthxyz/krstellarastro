package U0;

import f1.g;
import java.util.Collection;

public abstract class h extends g {
    public static int K(Iterable iterable) {
        g.e(iterable, "<this>");
        if (iterable instanceof Collection) {
            return ((Collection) iterable).size();
        }
        return 10;
    }
}
