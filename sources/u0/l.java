package U0;

import f1.g;
import java.util.ArrayList;
import java.util.NoSuchElementException;

public abstract class l extends k {
    public static Object L(ArrayList arrayList) {
        g.e(arrayList, "<this>");
        if (!arrayList.isEmpty()) {
            return arrayList.remove(g.H(arrayList));
        }
        throw new NoSuchElementException("List is empty.");
    }
}
