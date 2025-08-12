package androidx.transition;

import android.view.View;
import com.google.common.math.a;
import java.util.ArrayList;
import java.util.HashMap;
import s.f;

public final class J {

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f3795a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    public View f3796b;

    /* renamed from: c  reason: collision with root package name */
    public final ArrayList f3797c = new ArrayList();

    public J(View view) {
        this.f3796b = view;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof J)) {
            return false;
        }
        J j2 = (J) obj;
        return this.f3796b == j2.f3796b && this.f3795a.equals(j2.f3795a);
    }

    public final int hashCode() {
        return this.f3795a.hashCode() + (this.f3796b.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder c3 = f.c("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n", "    view = ");
        c3.append(this.f3796b);
        c3.append("\n");
        String g = a.g(c3.toString(), "    values:");
        HashMap hashMap = this.f3795a;
        for (String str : hashMap.keySet()) {
            g = g + "    " + str + ": " + hashMap.get(str) + "\n";
        }
        return g;
    }
}
