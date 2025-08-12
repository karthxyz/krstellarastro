package U0;

import android.support.v4.media.session.b;
import e1.l;
import f1.g;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import t0.C0402G;

public abstract class f extends l {
    public static boolean M(Iterable iterable, Object obj) {
        int i2;
        g.e(iterable, "<this>");
        if (iterable instanceof Collection) {
            return ((Collection) iterable).contains(obj);
        }
        if (iterable instanceof List) {
            i2 = ((List) iterable).indexOf(obj);
        } else {
            int i3 = 0;
            for (Object next : iterable) {
                if (i3 < 0) {
                    throw new ArithmeticException("Index overflow has happened.");
                } else if (g.a(obj, next)) {
                    i2 = i3;
                } else {
                    i3++;
                }
            }
            return false;
        }
        if (i2 >= 0) {
            return true;
        }
        return false;
    }

    public static final void N(Collection collection, StringBuilder sb, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i2, CharSequence charSequence4, l lVar) {
        g.e(collection, "<this>");
        g.e(charSequence, "separator");
        g.e(charSequence2, "prefix");
        g.e(charSequence3, "postfix");
        g.e(charSequence4, "truncated");
        sb.append(charSequence2);
        int i3 = 0;
        for (Object next : collection) {
            i3++;
            if (i3 > 1) {
                sb.append(charSequence);
            }
            if (i2 >= 0 && i3 > i2) {
                break;
            }
            C0402G.a(sb, next, lVar);
        }
        if (i2 >= 0 && i3 > i2) {
            sb.append(charSequence4);
        }
        sb.append(charSequence3);
    }

    public static String O(Collection collection, String str, l lVar, int i2) {
        if ((i2 & 1) != 0) {
            str = ", ";
        }
        String str2 = str;
        if ((i2 & 32) != 0) {
            lVar = null;
        }
        g.e(collection, "<this>");
        g.e(str2, "separator");
        StringBuilder sb = new StringBuilder();
        N(collection, sb, str2, "", "", -1, "...", lVar);
        String sb2 = sb.toString();
        g.d(sb2, "joinTo(StringBuilder(), …ed, transform).toString()");
        return sb2;
    }

    public static int[] P(ArrayList arrayList) {
        int[] iArr = new int[arrayList.size()];
        Iterator it = arrayList.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            iArr[i2] = ((Number) it.next()).intValue();
            i2++;
        }
        return iArr;
    }

    public static List Q(Iterable iterable) {
        ArrayList arrayList;
        Object obj;
        g.e(iterable, "<this>");
        boolean z2 = iterable instanceof Collection;
        n nVar = n.f1787c;
        if (z2) {
            Collection collection = (Collection) iterable;
            int size = collection.size();
            if (size == 0) {
                return nVar;
            }
            if (size != 1) {
                return new ArrayList(collection);
            }
            if (iterable instanceof List) {
                obj = ((List) iterable).get(0);
            } else {
                obj = iterable.iterator().next();
            }
            return b.s(obj);
        }
        if (z2) {
            arrayList = new ArrayList((Collection) iterable);
        } else {
            arrayList = new ArrayList();
            for (Object add : iterable) {
                arrayList.add(add);
            }
        }
        int size2 = arrayList.size();
        if (size2 == 0) {
            return nVar;
        }
        if (size2 != 1) {
            return arrayList;
        }
        return b.s(arrayList.get(0));
    }
}
