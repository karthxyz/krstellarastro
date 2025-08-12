package androidx.core.view;

import android.view.DisplayCutout;
import android.view.View;
import android.view.WindowInsets;
import java.util.Objects;

public class F0 extends E0 {
    public F0(L0 l02, WindowInsets windowInsets) {
        super(l02, windowInsets);
    }

    public L0 a() {
        return L0.h((View) null, this.f2877c.consumeDisplayCutout());
    }

    public C0159j e() {
        DisplayCutout k2 = this.f2877c.getDisplayCutout();
        if (k2 == null) {
            return null;
        }
        return new C0159j(k2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof F0)) {
            return false;
        }
        F0 f02 = (F0) obj;
        return Objects.equals(this.f2877c, f02.f2877c) && Objects.equals(this.g, f02.g);
    }

    public int hashCode() {
        return this.f2877c.hashCode();
    }
}
