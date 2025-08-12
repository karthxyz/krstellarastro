package X;

import android.util.Log;
import androidx.fragment.app.Fragment;
import f1.g;

public abstract class d {

    /* renamed from: a  reason: collision with root package name */
    public static final c f1856a = c.f1855a;

    public static c a(Fragment fragment) {
        while (fragment != null) {
            if (fragment.isAdded()) {
                g.d(fragment.getParentFragmentManager(), "declaringFragment.parentFragmentManager");
            }
            fragment = fragment.getParentFragment();
        }
        return f1856a;
    }

    public static void b(h hVar) {
        if (Log.isLoggable("FragmentManager", 3)) {
            Log.d("FragmentManager", "StrictMode violation in ".concat(hVar.f1857c.getClass().getName()), hVar);
        }
    }

    public static final void c(Fragment fragment, String str) {
        g.e(fragment, "fragment");
        g.e(str, "previousFragmentId");
        b(new h(fragment, "Attempting to reuse fragment " + fragment + " with previous ID " + str));
        a(fragment).getClass();
        b bVar = b.f1849c;
        if (bVar instanceof Void) {
            Void voidR = (Void) bVar;
        }
    }
}
