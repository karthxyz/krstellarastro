package U0;

import java.util.AbstractSet;
import java.util.Set;

public abstract class b extends AbstractSet implements Set {
    public abstract int a();

    public final /* bridge */ int size() {
        return a();
    }
}
