package androidx.appcompat.widget;

import android.os.LocaleList;
import android.widget.TextView;

/* renamed from: androidx.appcompat.widget.f0  reason: case insensitive filesystem */
public abstract class C0101f0 {
    public static LocaleList a(String str) {
        return LocaleList.forLanguageTags(str);
    }

    public static void b(TextView textView, LocaleList localeList) {
        textView.setTextLocales(localeList);
    }
}
