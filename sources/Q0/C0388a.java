package q0;

import android.database.DataSetObservable;
import android.os.Parcelable;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;

/* renamed from: q0.a  reason: case insensitive filesystem */
public abstract class C0388a {

    /* renamed from: a  reason: collision with root package name */
    public final DataSetObservable f5299a = new DataSetObservable();

    public abstract void a(Fragment fragment, int i2);

    public abstract void b();

    public abstract void c(Parcelable parcelable, ClassLoader classLoader);

    public final void d() {
        synchronized (this) {
        }
    }

    public abstract void e(ViewGroup viewGroup);
}
