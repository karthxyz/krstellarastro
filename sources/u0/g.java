package U0;

import android.support.v4.media.session.b;
import java.util.ArrayList;
import java.util.List;

public abstract class g extends b {
    public static int H(List list) {
        f1.g.e(list, "<this>");
        return list.size() - 1;
    }

    public static List I(Object... objArr) {
        if (objArr.length > 0) {
            return e.E(objArr);
        }
        return n.f1787c;
    }

    public static ArrayList J(Object... objArr) {
        if (objArr.length == 0) {
            return new ArrayList();
        }
        return new ArrayList(new c(objArr, true));
    }
}
