package f;

import android.app.LocaleManager;
import android.os.LocaleList;

/* renamed from: f.q  reason: case insensitive filesystem */
public abstract class C0328q {
    public static LocaleList a(Object obj) {
        return ((LocaleManager) obj).getApplicationLocales();
    }

    public static void b(Object obj, LocaleList localeList) {
        ((LocaleManager) obj).setApplicationLocales(localeList);
    }
}
