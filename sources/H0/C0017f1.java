package H0;

import A.a;
import android.widget.Button;
import java.util.Locale;

/* renamed from: H0.f1  reason: case insensitive filesystem */
public final class C0017f1 implements Z {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f846c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ C0023h1 f847d;

    public /* synthetic */ C0017f1(C0023h1 h1Var, int i2) {
        this.f846c = i2;
        this.f847d = h1Var;
    }

    public final void e(int i2, int i3, int i4) {
        C0023h1 h1Var = this.f847d;
        switch (this.f846c) {
            case 0:
                Button button = h1Var.f874o;
                StringBuilder sb = new StringBuilder();
                Locale locale = Locale.US;
                a.z(locale, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(i2)}, sb, ":");
                a.z(locale, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(i3)}, sb, ":");
                sb.append(String.format(locale, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(i4)}));
                button.setText(sb.toString());
                C0063v0 v0Var = h1Var.f871f;
                v0Var.f1133e = i2;
                v0Var.f1134f = i3;
                v0Var.g = i4;
                h1Var.f();
                return;
            default:
                Button button2 = h1Var.f876q;
                StringBuilder sb2 = new StringBuilder();
                Locale locale2 = Locale.US;
                a.z(locale2, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(i2)}, sb2, ":");
                a.z(locale2, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(i3)}, sb2, ":");
                sb2.append(String.format(locale2, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(i4)}));
                button2.setText(sb2.toString());
                C0020g1 g1Var = h1Var.f878s;
                g1Var.f863d = i2;
                g1Var.f864e = i3;
                g1Var.f865f = i4;
                h1Var.f();
                return;
        }
    }
}
