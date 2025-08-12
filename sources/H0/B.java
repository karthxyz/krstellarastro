package H0;

import A.a;
import android.text.Editable;
import android.text.TextWatcher;
import com.guruvashishta.brahmaved.GetDetails;

public final class B implements TextWatcher {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f347c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ GetDetails f348d;

    public /* synthetic */ B(GetDetails getDetails, int i2) {
        this.f347c = i2;
        this.f348d = getDetails;
    }

    public final void afterTextChanged(Editable editable) {
        switch (this.f347c) {
            case 0:
                String obj = editable.toString();
                int i2 = GetDetails.f4358b0;
                this.f348d.j(obj);
                return;
            default:
                return;
        }
    }

    public final void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        int i5 = this.f347c;
    }

    public final void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        switch (this.f347c) {
            case 0:
                return;
            case 1:
                GetDetails getDetails = this.f348d;
                if (a.l(getDetails.f4385f) == 2 || (!a.A(getDetails.f4385f) && a.E(getDetails.f4385f) > 3)) {
                    getDetails.f4385f.clearFocus();
                    getDetails.g.requestFocus();
                    getDetails.g.selectAll();
                    return;
                }
                return;
            case 2:
                GetDetails getDetails2 = this.f348d;
                if (a.l(getDetails2.g) == 2 || (!a.A(getDetails2.g) && a.E(getDetails2.g) > 1)) {
                    getDetails2.g.clearFocus();
                    getDetails2.f4386i.requestFocus();
                    getDetails2.f4386i.selectAll();
                    return;
                }
                return;
            case 3:
                GetDetails getDetails3 = this.f348d;
                if (a.l(getDetails3.f4386i) == 4) {
                    getDetails3.f4386i.clearFocus();
                    getDetails3.f4387j.requestFocus();
                    getDetails3.f4387j.selectAll();
                    return;
                }
                return;
            case 4:
                GetDetails getDetails4 = this.f348d;
                if (a.l(getDetails4.f4387j) == 2 || (!a.A(getDetails4.f4387j) && a.E(getDetails4.f4387j) > 2)) {
                    getDetails4.f4387j.clearFocus();
                    getDetails4.f4388o.requestFocus();
                    getDetails4.f4388o.selectAll();
                    return;
                }
                return;
            default:
                GetDetails getDetails5 = this.f348d;
                if (a.l(getDetails5.f4388o) == 2 || (!a.A(getDetails5.f4388o) && a.E(getDetails5.f4388o) > 6)) {
                    getDetails5.f4388o.clearFocus();
                    getDetails5.f4389p.requestFocus();
                    getDetails5.f4389p.selectAll();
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

    private final void k(CharSequence charSequence, int i2, int i3, int i4) {
    }

    private final void l(CharSequence charSequence, int i2, int i3, int i4) {
    }
}
