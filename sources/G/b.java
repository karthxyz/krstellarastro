package G;

import android.os.Build;
import f1.g;
import java.util.Locale;

public abstract class b {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int f278a = 0;

    static {
        int i2 = Build.VERSION.SDK_INT;
        a aVar = a.f277a;
        if (i2 >= 30) {
            aVar.a(30);
        }
        if (i2 >= 30) {
            aVar.a(31);
        }
        if (i2 >= 30) {
            aVar.a(33);
        }
        if (i2 >= 30) {
            aVar.a(1000000);
        }
    }

    public static final boolean a(String str, String str2) {
        if (g.a("REL", str2)) {
            return false;
        }
        Locale locale = Locale.ROOT;
        String upperCase = str2.toUpperCase(locale);
        g.d(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
        String upperCase2 = str.toUpperCase(locale);
        g.d(upperCase2, "this as java.lang.String).toUpperCase(Locale.ROOT)");
        if (upperCase.compareTo(upperCase2) >= 0) {
            return true;
        }
        return false;
    }
}
