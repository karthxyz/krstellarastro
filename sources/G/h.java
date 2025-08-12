package G;

import I.e;
import java.util.Locale;

public abstract class h {

    /* renamed from: a  reason: collision with root package name */
    public static final Locale[] f282a = {new Locale("en", "XA"), new Locale("ar", "XB")};

    public static Locale a(String str) {
        return Locale.forLanguageTag(str);
    }

    public static boolean b(Locale locale, Locale locale2) {
        if (locale.equals(locale2)) {
            return true;
        }
        if (!locale.getLanguage().equals(locale2.getLanguage())) {
            return false;
        }
        Locale[] localeArr = f282a;
        int length = localeArr.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                int length2 = localeArr.length;
                int i3 = 0;
                while (i3 < length2) {
                    if (!localeArr[i3].equals(locale2)) {
                        i3++;
                    }
                }
                String a3 = e.a(locale);
                if (!a3.isEmpty()) {
                    return a3.equals(e.a(locale2));
                }
                String country = locale.getCountry();
                if (country.isEmpty() || country.equals(locale2.getCountry())) {
                    return true;
                }
                return false;
            } else if (localeArr[i2].equals(locale)) {
                break;
            } else {
                i2++;
            }
        }
        return false;
    }
}
