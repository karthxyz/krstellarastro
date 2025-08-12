package H0;

import A.a;
import android.app.DatePickerDialog;
import android.widget.Button;
import android.widget.DatePicker;
import java.util.Locale;

/* renamed from: H0.e1  reason: case insensitive filesystem */
public final class C0014e1 implements DatePickerDialog.OnDateSetListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f840a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C0023h1 f841b;

    public /* synthetic */ C0014e1(C0023h1 h1Var, int i2) {
        this.f840a = i2;
        this.f841b = h1Var;
    }

    public final void onDateSet(DatePicker datePicker, int i2, int i3, int i4) {
        C0023h1 h1Var = this.f841b;
        switch (this.f840a) {
            case 0:
                Button button = h1Var.f873j;
                StringBuilder sb = new StringBuilder();
                Locale locale = Locale.US;
                sb.append(String.format(locale, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(i4)}));
                sb.append("-");
                int i5 = i3 + 1;
                a.z(locale, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(i5)}, sb, "-");
                sb.append(i2);
                button.setText(sb.toString());
                C0063v0 v0Var = h1Var.f871f;
                v0Var.f1129a = i4;
                v0Var.f1130b = i5;
                v0Var.f1131c = i2;
                h1Var.f();
                return;
            default:
                Button button2 = h1Var.f875p;
                StringBuilder sb2 = new StringBuilder();
                Locale locale2 = Locale.US;
                sb2.append(String.format(locale2, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(i4)}));
                sb2.append("-");
                int i6 = i3 + 1;
                a.z(locale2, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(i6)}, sb2, "-");
                sb2.append(i2);
                button2.setText(sb2.toString());
                C0020g1 g1Var = h1Var.f878s;
                g1Var.f860a = i4;
                g1Var.f861b = i6;
                g1Var.f862c = i2;
                h1Var.f();
                return;
        }
    }
}
