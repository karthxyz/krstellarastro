package f;

import G.j;
import android.content.res.Configuration;
import android.os.LocaleList;

public abstract class x {
    public static void a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
        LocaleList f2 = configuration.getLocales();
        LocaleList f3 = configuration2.getLocales();
        if (!f2.equals(f3)) {
            configuration3.setLocales(f3);
            configuration3.locale = configuration2.locale;
        }
    }

    public static j b(Configuration configuration) {
        return j.b(configuration.getLocales().toLanguageTags());
    }

    public static void c(j jVar) {
        LocaleList.setDefault(LocaleList.forLanguageTags(jVar.f284a.a()));
    }

    public static void d(Configuration configuration, j jVar) {
        configuration.setLocales(LocaleList.forLanguageTags(jVar.f284a.a()));
    }
}
