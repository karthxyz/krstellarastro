package k1;

import U0.n;
import android.support.v4.media.session.b;
import java.util.ArrayList;
import java.util.List;

public abstract class d extends e {
    public static List L(b bVar) {
        ArrayList arrayList = new ArrayList();
        for (Object add : bVar) {
            arrayList.add(add);
        }
        int size = arrayList.size();
        if (size == 0) {
            return n.f1787c;
        }
        if (size != 1) {
            return arrayList;
        }
        return b.s(arrayList.get(0));
    }
}
