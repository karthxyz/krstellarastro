package U0;

import java.util.AbstractList;
import java.util.List;

public abstract class a extends AbstractList implements List {
    public abstract int a();

    public abstract Object b(int i2);

    public final /* bridge */ Object remove(int i2) {
        return b(i2);
    }

    public final /* bridge */ int size() {
        return a();
    }
}
