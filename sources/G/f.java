package G;

import android.content.res.Configuration;
import android.os.LocaleList;

public abstract class f {
    public static LocaleList a(Configuration configuration) {
        return configuration.getLocales();
    }

    public static void b(Configuration configuration, j jVar) {
        configuration.setLocales((LocaleList) jVar.f284a.b());
    }
}
