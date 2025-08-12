package androidx.appcompat.widget;

import android.view.View;
import android.view.Window;
import androidx.appcompat.view.menu.C0078a;

public final class u1 implements View.OnClickListener {

    /* renamed from: c  reason: collision with root package name */
    public final C0078a f2514c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ w1 f2515d;

    public u1(w1 w1Var) {
        this.f2515d = w1Var;
        this.f2514c = new C0078a(w1Var.f2529a.getContext(), w1Var.f2535h);
    }

    public final void onClick(View view) {
        w1 w1Var = this.f2515d;
        Window.Callback callback = w1Var.f2538k;
        if (callback != null && w1Var.f2539l) {
            callback.onMenuItemSelected(0, this.f2514c);
        }
    }
}
