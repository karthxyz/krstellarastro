package B;

import android.content.res.Resources;
import java.util.Objects;

public final class m {

    /* renamed from: a  reason: collision with root package name */
    public final Resources f59a;

    /* renamed from: b  reason: collision with root package name */
    public final Resources.Theme f60b;

    public m(Resources resources, Resources.Theme theme) {
        this.f59a = resources;
        this.f60b = theme;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || m.class != obj.getClass()) {
            return false;
        }
        m mVar = (m) obj;
        if (!this.f59a.equals(mVar.f59a) || !Objects.equals(this.f60b, mVar.f60b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{this.f59a, this.f60b});
    }
}
