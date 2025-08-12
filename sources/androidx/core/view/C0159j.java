package androidx.core.view;

import android.view.DisplayCutout;
import java.util.Objects;

/* renamed from: androidx.core.view.j  reason: case insensitive filesystem */
public final class C0159j {

    /* renamed from: a  reason: collision with root package name */
    public final DisplayCutout f2944a;

    public C0159j(DisplayCutout displayCutout) {
        this.f2944a = displayCutout;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0159j.class != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.f2944a, ((C0159j) obj).f2944a);
    }

    public final int hashCode() {
        DisplayCutout displayCutout = this.f2944a;
        if (displayCutout == null) {
            return 0;
        }
        return displayCutout.hashCode();
    }

    public final String toString() {
        return "DisplayCutoutCompat{" + this.f2944a + "}";
    }
}
