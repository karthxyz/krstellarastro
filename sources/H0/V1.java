package H0;

import A.a;
import android.text.Editable;
import android.text.TextWatcher;
import com.guruvashishta.brahmaved.updateUserDetails;

public final class V1 implements TextWatcher {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f635c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ updateUserDetails f636d;

    public /* synthetic */ V1(updateUserDetails updateuserdetails, int i2) {
        this.f635c = i2;
        this.f636d = updateuserdetails;
    }

    public final void afterTextChanged(Editable editable) {
        int i2 = this.f635c;
    }

    public final void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        int i5 = this.f635c;
    }

    public final void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        switch (this.f635c) {
            case 0:
                updateUserDetails updateuserdetails = this.f636d;
                if (a.l(updateuserdetails.f4580f) == 2 || (!a.A(updateuserdetails.f4580f) && a.E(updateuserdetails.f4580f) > 3)) {
                    updateuserdetails.f4580f.clearFocus();
                    updateuserdetails.g.requestFocus();
                    updateuserdetails.g.selectAll();
                    return;
                }
                return;
            case 1:
                updateUserDetails updateuserdetails2 = this.f636d;
                if (a.l(updateuserdetails2.g) == 2 || (!a.A(updateuserdetails2.g) && a.E(updateuserdetails2.g) > 1)) {
                    updateuserdetails2.g.clearFocus();
                    updateuserdetails2.f4581i.requestFocus();
                    updateuserdetails2.f4581i.selectAll();
                    return;
                }
                return;
            case 2:
                updateUserDetails updateuserdetails3 = this.f636d;
                if (a.l(updateuserdetails3.f4581i) == 4) {
                    updateuserdetails3.f4581i.clearFocus();
                    updateuserdetails3.f4582j.requestFocus();
                    updateuserdetails3.f4582j.selectAll();
                    return;
                }
                return;
            case 3:
                updateUserDetails updateuserdetails4 = this.f636d;
                if (a.l(updateuserdetails4.f4582j) == 2 || (!a.A(updateuserdetails4.f4582j) && a.E(updateuserdetails4.f4582j) > 2)) {
                    updateuserdetails4.f4582j.clearFocus();
                    updateuserdetails4.f4583o.requestFocus();
                    updateuserdetails4.f4583o.selectAll();
                    return;
                }
                return;
            default:
                updateUserDetails updateuserdetails5 = this.f636d;
                if (a.l(updateuserdetails5.f4583o) == 2 || (!a.A(updateuserdetails5.f4583o) && a.E(updateuserdetails5.f4583o) > 6)) {
                    updateuserdetails5.f4583o.clearFocus();
                    updateuserdetails5.f4584p.requestFocus();
                    updateuserdetails5.f4584p.selectAll();
                    return;
                }
                return;
        }
    }

    private final void a(Editable editable) {
    }

    private final void b(Editable editable) {
    }

    private final void c(Editable editable) {
    }

    private final void d(Editable editable) {
    }

    private final void e(Editable editable) {
    }

    private final void f(CharSequence charSequence, int i2, int i3, int i4) {
    }

    private final void g(CharSequence charSequence, int i2, int i3, int i4) {
    }

    private final void h(CharSequence charSequence, int i2, int i3, int i4) {
    }

    private final void i(CharSequence charSequence, int i2, int i3, int i4) {
    }

    private final void j(CharSequence charSequence, int i2, int i3, int i4) {
    }
}
