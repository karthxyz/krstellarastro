package K;

import android.view.accessibility.AccessibilityManager;

public final class c implements AccessibilityManager.TouchExplorationStateChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final b f1669a;

    public c(b bVar) {
        this.f1669a = bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        return this.f1669a.equals(((c) obj).f1669a);
    }

    public final int hashCode() {
        return this.f1669a.hashCode();
    }

    public final void onTouchExplorationStateChanged(boolean z2) {
        this.f1669a.onTouchExplorationStateChanged(z2);
    }
}
