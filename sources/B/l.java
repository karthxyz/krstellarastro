package B;

import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;

public final class l {

    /* renamed from: a  reason: collision with root package name */
    public final ColorStateList f56a;

    /* renamed from: b  reason: collision with root package name */
    public final Configuration f57b;

    /* renamed from: c  reason: collision with root package name */
    public final int f58c;

    public l(ColorStateList colorStateList, Configuration configuration, Resources.Theme theme) {
        int i2;
        this.f56a = colorStateList;
        this.f57b = configuration;
        if (theme == null) {
            i2 = 0;
        } else {
            i2 = theme.hashCode();
        }
        this.f58c = i2;
    }
}
