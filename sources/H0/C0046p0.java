package H0;

import android.widget.ArrayAdapter;
import android.widget.CompoundButton;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import com.google.android.material.chip.Chip;
import com.guruvashishta.brahmaved.R;

/* renamed from: H0.p0  reason: case insensitive filesystem */
public final /* synthetic */ class C0046p0 implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1021a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f1022b;

    public /* synthetic */ C0046p0(Object obj, int i2) {
        this.f1021a = i2;
        this.f1022b = obj;
    }

    public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
        Spinner spinner;
        ArrayAdapter g;
        switch (this.f1021a) {
            case 0:
                C0057t0 t0Var = (C0057t0) this.f1022b;
                if (z2) {
                    t0Var.g.setEnabled(true);
                    t0Var.g.setAdapter(t0Var.g(t0Var.getResources().getStringArray(R.array.thithi)));
                    return;
                }
                t0Var.g.setEnabled(false);
                t0Var.g.setAdapter((SpinnerAdapter) null);
                return;
            case 1:
                C0057t0 t0Var2 = (C0057t0) this.f1022b;
                if (z2) {
                    t0Var2.f1093o.setEnabled(true);
                    t0Var2.f1093o.setAdapter(t0Var2.g(t0Var2.getResources().getStringArray(R.array.dailyyoga)));
                    return;
                }
                t0Var2.f1093o.setEnabled(false);
                t0Var2.f1093o.setAdapter((SpinnerAdapter) null);
                return;
            case 2:
                C0057t0 t0Var3 = (C0057t0) this.f1022b;
                if (z2) {
                    t0Var3.f1091i.setEnabled(true);
                    t0Var3.f1091i.setAdapter(t0Var3.g(t0Var3.getResources().getStringArray(R.array.stars)));
                    t0Var3.f1100v.setChecked(false);
                    t0Var3.f1101w.setChecked(false);
                    return;
                }
                t0Var3.f1091i.setEnabled(false);
                t0Var3.f1091i.setAdapter((SpinnerAdapter) null);
                return;
            case 3:
                C0057t0 t0Var4 = (C0057t0) this.f1022b;
                if (z2) {
                    t0Var4.f1092j.setEnabled(true);
                    t0Var4.f1092j.setAdapter(t0Var4.g(t0Var4.getResources().getStringArray(R.array.day)));
                    return;
                }
                t0Var4.f1092j.setEnabled(false);
                t0Var4.f1092j.setAdapter((SpinnerAdapter) null);
                return;
            case 4:
                C0057t0 t0Var5 = (C0057t0) this.f1022b;
                if (z2) {
                    t0Var5.f1094p.setEnabled(true);
                    t0Var5.f1094p.setAdapter(t0Var5.g(t0Var5.getResources().getStringArray(R.array.stars)));
                    t0Var5.f1097s.setChecked(false);
                    return;
                }
                t0Var5.f1094p.setEnabled(false);
                t0Var5.f1094p.setAdapter((SpinnerAdapter) null);
                return;
            case 5:
                C0057t0 t0Var6 = (C0057t0) this.f1022b;
                if (z2) {
                    t0Var6.f1095q.setEnabled(true);
                    if (t0Var6.f1100v.isChecked()) {
                        spinner = t0Var6.f1095q;
                        g = t0Var6.g(t0Var6.l());
                    } else {
                        spinner = t0Var6.f1095q;
                        g = t0Var6.g(t0Var6.getResources().getStringArray(R.array.sign));
                    }
                    spinner.setAdapter(g);
                    t0Var6.f1097s.setChecked(false);
                    return;
                }
                t0Var6.f1095q.setEnabled(false);
                t0Var6.f1095q.setAdapter((SpinnerAdapter) null);
                return;
            default:
                ((Chip) this.f1022b).lambda$new$0(compoundButton, z2);
                return;
        }
    }
}
