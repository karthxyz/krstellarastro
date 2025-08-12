package androidx.fragment.app;

import T1.g;
import android.util.Log;
import androidx.lifecycle.U;
import androidx.lifecycle.Y;
import java.util.HashMap;
import java.util.Iterator;

public final class a0 extends U {

    /* renamed from: j  reason: collision with root package name */
    public static final g f3231j = new g(14);

    /* renamed from: d  reason: collision with root package name */
    public final HashMap f3232d = new HashMap();

    /* renamed from: e  reason: collision with root package name */
    public final HashMap f3233e = new HashMap();

    /* renamed from: f  reason: collision with root package name */
    public final HashMap f3234f = new HashMap();
    public final boolean g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f3235h = false;

    /* renamed from: i  reason: collision with root package name */
    public boolean f3236i = false;

    public a0(boolean z2) {
        this.g = z2;
    }

    public final void b() {
        if (Log.isLoggable("FragmentManager", 3)) {
            Log.d("FragmentManager", "onCleared called for " + this);
        }
        this.f3235h = true;
    }

    public final void c(Fragment fragment) {
        if (!this.f3236i) {
            HashMap hashMap = this.f3232d;
            if (!hashMap.containsKey(fragment.mWho)) {
                hashMap.put(fragment.mWho, fragment);
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "Updating retained Fragments: Added " + fragment);
                }
            }
        } else if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "Ignoring addRetainedFragment as the state is already saved");
        }
    }

    public final void d(Fragment fragment) {
        if (Log.isLoggable("FragmentManager", 3)) {
            Log.d("FragmentManager", "Clearing non-config state for " + fragment);
        }
        e(fragment.mWho);
    }

    public final void e(String str) {
        HashMap hashMap = this.f3233e;
        a0 a0Var = (a0) hashMap.get(str);
        if (a0Var != null) {
            a0Var.b();
            hashMap.remove(str);
        }
        HashMap hashMap2 = this.f3234f;
        Y y2 = (Y) hashMap2.get(str);
        if (y2 != null) {
            y2.a();
            hashMap2.remove(str);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a0.class != obj.getClass()) {
            return false;
        }
        a0 a0Var = (a0) obj;
        return this.f3232d.equals(a0Var.f3232d) && this.f3233e.equals(a0Var.f3233e) && this.f3234f.equals(a0Var.f3234f);
    }

    public final void f(Fragment fragment) {
        if (this.f3236i) {
            if (Log.isLoggable("FragmentManager", 2)) {
                Log.v("FragmentManager", "Ignoring removeRetainedFragment as the state is already saved");
            }
        } else if (this.f3232d.remove(fragment.mWho) != null && Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "Updating retained Fragments: Removed " + fragment);
        }
    }

    public final int hashCode() {
        int hashCode = this.f3233e.hashCode();
        return this.f3234f.hashCode() + ((hashCode + (this.f3232d.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FragmentManagerViewModel{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} Fragments (");
        Iterator it = this.f3232d.values().iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") Child Non Config (");
        Iterator it2 = this.f3233e.keySet().iterator();
        while (it2.hasNext()) {
            sb.append((String) it2.next());
            if (it2.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") ViewModelStores (");
        Iterator it3 = this.f3234f.keySet().iterator();
        while (it3.hasNext()) {
            sb.append((String) it3.next());
            if (it3.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(')');
        return sb.toString();
    }
}
