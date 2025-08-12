package l1;

import A.a;
import U0.f;
import e1.l;
import f1.g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import k1.d;
import k1.h;
import t0.C0402G;

public abstract class c extends C0402G {
    public static String F(String str) {
        Comparable comparable;
        int i2;
        String str2;
        boolean z2;
        g.e(str, "<this>");
        int i3 = 0;
        List L2 = d.L(new h(k.N(str, new String[]{"\r\n", "\n", "\r"}, false, 0), new j(str, 0)));
        ArrayList arrayList = new ArrayList();
        for (Object next : L2) {
            if (true ^ k.M((String) next)) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList(U0.h.K(arrayList));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str3 = (String) it.next();
            int length = str3.length();
            int i4 = 0;
            while (true) {
                if (i4 >= length) {
                    i4 = -1;
                    break;
                }
                char charAt = str3.charAt(i4);
                if (Character.isWhitespace(charAt) || Character.isSpaceChar(charAt)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!z2) {
                    break;
                }
                i4++;
            }
            if (i4 == -1) {
                i4 = str3.length();
            }
            arrayList2.add(Integer.valueOf(i4));
        }
        Iterator it2 = arrayList2.iterator();
        if (!it2.hasNext()) {
            comparable = null;
        } else {
            comparable = (Comparable) it2.next();
            while (it2.hasNext()) {
                Comparable comparable2 = (Comparable) it2.next();
                if (comparable.compareTo(comparable2) > 0) {
                    comparable = comparable2;
                }
            }
        }
        Integer num = (Integer) comparable;
        if (num != null) {
            i2 = num.intValue();
        } else {
            i2 = 0;
        }
        int length2 = str.length();
        L2.size();
        int H2 = U0.g.H(L2);
        ArrayList arrayList3 = new ArrayList();
        for (Object next2 : L2) {
            int i5 = i3 + 1;
            if (i3 >= 0) {
                String str4 = (String) next2;
                if ((i3 == 0 || i3 == H2) && k.M(str4)) {
                    str2 = null;
                } else {
                    g.e(str4, "<this>");
                    if (i2 >= 0) {
                        int length3 = str4.length();
                        if (i2 <= length3) {
                            length3 = i2;
                        }
                        str2 = str4.substring(length3);
                        g.d(str2, "this as java.lang.String).substring(startIndex)");
                    } else {
                        throw new IllegalArgumentException(a.p("Requested character count ", i2, " is less than zero.").toString());
                    }
                }
                if (str2 != null) {
                    arrayList3.add(str2);
                }
                i3 = i5;
            } else {
                throw new ArithmeticException("Index overflow has happened.");
            }
        }
        StringBuilder sb = new StringBuilder(length2);
        f.N(arrayList3, sb, "\n", "", "", -1, "...", (l) null);
        String sb2 = sb.toString();
        g.d(sb2, "mapIndexedNotNull { inde…\"\\n\")\n        .toString()");
        return sb2;
    }
}
