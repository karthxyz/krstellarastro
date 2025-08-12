package l1;

import U0.e;
import f1.g;
import i1.a;
import i1.b;
import java.util.Collection;
import java.util.Iterator;

public abstract class k extends h {
    public static boolean G(String str, String str2) {
        if (L(str, str2, 0, false, 2) >= 0) {
            return true;
        }
        return false;
    }

    public static boolean H(String str, String str2) {
        if (str != null) {
            return str.equalsIgnoreCase(str2);
        }
        if (str2 == null) {
            return true;
        }
        return false;
    }

    public static final int I(CharSequence charSequence) {
        g.e(charSequence, "<this>");
        return charSequence.length() - 1;
    }

    public static final int J(CharSequence charSequence, String str, int i2, boolean z2) {
        g.e(charSequence, "<this>");
        g.e(str, "string");
        if (!z2 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(str, i2);
        }
        return K(charSequence, str, i2, charSequence.length(), z2, false);
    }

    public static final int K(CharSequence charSequence, CharSequence charSequence2, int i2, int i3, boolean z2, boolean z3) {
        a aVar;
        if (!z3) {
            if (i2 < 0) {
                i2 = 0;
            }
            int length = charSequence.length();
            if (i3 > length) {
                i3 = length;
            }
            aVar = new a(i2, i3, 1);
        } else {
            int I2 = I(charSequence);
            if (i2 > I2) {
                i2 = I2;
            }
            if (i3 < 0) {
                i3 = 0;
            }
            aVar = new a(i2, i3, -1);
        }
        boolean z4 = charSequence instanceof String;
        int i4 = aVar.f5103f;
        int i5 = aVar.f5102d;
        int i6 = aVar.f5101c;
        if (!z4 || !(charSequence2 instanceof String)) {
            if ((i4 > 0 && i6 <= i5) || (i4 < 0 && i5 <= i6)) {
                while (!P(charSequence2, charSequence, i6, charSequence2.length(), z2)) {
                    if (i6 != i5) {
                        i6 += i4;
                    }
                }
                return i6;
            }
        } else if ((i4 > 0 && i6 <= i5) || (i4 < 0 && i5 <= i6)) {
            while (true) {
                if (!O(0, i6, ((String) charSequence2).length(), (String) charSequence2, (String) charSequence, z2)) {
                    if (i6 == i5) {
                        break;
                    }
                    i6 += i4;
                } else {
                    return i6;
                }
            }
        }
        return -1;
    }

    public static /* synthetic */ int L(CharSequence charSequence, String str, int i2, boolean z2, int i3) {
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        if ((i3 & 4) != 0) {
            z2 = false;
        }
        return J(charSequence, str, i2, z2);
    }

    public static boolean M(String str) {
        g.e(str, "<this>");
        if (str.length() == 0) {
            return true;
        }
        a aVar = new a(0, str.length() - 1, 1);
        if ((aVar instanceof Collection) && ((Collection) aVar).isEmpty()) {
            return true;
        }
        Iterator it = aVar.iterator();
        while (((b) it).f5106f) {
            char charAt = str.charAt(((b) it).a());
            if (!Character.isWhitespace(charAt) && !Character.isSpaceChar(charAt)) {
                return false;
            }
        }
        return true;
    }

    public static b N(CharSequence charSequence, String[] strArr, boolean z2, int i2) {
        if (i2 >= 0) {
            return new b(charSequence, 0, i2, new i(e.E(strArr), z2));
        }
        throw new IllegalArgumentException(A.a.n(i2, "Limit must be non-negative, but was ").toString());
    }

    public static final boolean O(int i2, int i3, int i4, String str, String str2, boolean z2) {
        g.e(str, "<this>");
        g.e(str2, "other");
        if (!z2) {
            return str.regionMatches(i2, str2, i3, i4);
        }
        return str.regionMatches(z2, i2, str2, i3, i4);
    }

    public static final boolean P(CharSequence charSequence, CharSequence charSequence2, int i2, int i3, boolean z2) {
        char upperCase;
        char upperCase2;
        g.e(charSequence, "<this>");
        g.e(charSequence2, "other");
        if (i2 < 0 || charSequence.length() - i3 < 0 || i2 > charSequence2.length() - i3) {
            return false;
        }
        for (int i4 = 0; i4 < i3; i4++) {
            char charAt = charSequence.charAt(i4);
            char charAt2 = charSequence2.charAt(i2 + i4);
            if (charAt != charAt2 && (!z2 || ((upperCase = Character.toUpperCase(charAt)) != (upperCase2 = Character.toUpperCase(charAt2)) && Character.toLowerCase(upperCase) != Character.toLowerCase(upperCase2)))) {
                return false;
            }
        }
        return true;
    }

    public static boolean Q(String str, String str2) {
        g.e(str, "<this>");
        return str.startsWith(str2);
    }

    public static String R(String str, String str2) {
        g.e(str2, "delimiter");
        int L2 = L(str, str2, 0, false, 6);
        if (L2 == -1) {
            return str;
        }
        String substring = str.substring(str2.length() + L2, str.length());
        g.d(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    public static String S(String str) {
        g.e(str, "<this>");
        g.e(str, "missingDelimiterValue");
        int lastIndexOf = str.lastIndexOf(46, I(str));
        if (lastIndexOf == -1) {
            return str;
        }
        String substring = str.substring(lastIndexOf + 1, str.length());
        g.d(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    public static CharSequence T(String str) {
        int i2;
        boolean z2;
        int length = str.length() - 1;
        int i3 = 0;
        boolean z3 = false;
        while (i3 <= length) {
            if (!z3) {
                i2 = i3;
            } else {
                i2 = length;
            }
            char charAt = str.charAt(i2);
            if (Character.isWhitespace(charAt) || Character.isSpaceChar(charAt)) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z3) {
                if (!z2) {
                    z3 = true;
                } else {
                    i3++;
                }
            } else if (!z2) {
                break;
            } else {
                length--;
            }
        }
        return str.subSequence(i3, length + 1);
    }
}
