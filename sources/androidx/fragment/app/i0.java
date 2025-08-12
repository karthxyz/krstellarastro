package androidx.fragment.app;

import android.view.View;
import androidx.transition.C0273m;
import java.util.ArrayList;

public abstract class i0 {

    /* renamed from: a  reason: collision with root package name */
    public static final n0 f3313a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public static final p0 f3314b;

    /* JADX WARNING: type inference failed for: r0v0, types: [androidx.fragment.app.n0, java.lang.Object] */
    static {
        p0 p0Var = null;
        try {
            p0Var = C0273m.class.getDeclaredConstructor((Class[]) null).newInstance((Object[]) null);
        } catch (Exception unused) {
        }
        f3314b = p0Var;
    }

    public static void a(int i2, ArrayList arrayList) {
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((View) arrayList.get(size)).setVisibility(i2);
            }
        }
    }
}
