package V;

import android.widget.EditText;
import java.lang.ref.WeakReference;

public final class h extends androidx.emoji2.text.h {

    /* renamed from: a  reason: collision with root package name */
    public final WeakReference f1807a;

    public h(EditText editText) {
        this.f1807a = new WeakReference(editText);
    }

    public final void b() {
        i.a((EditText) this.f1807a.get(), 1);
    }
}
