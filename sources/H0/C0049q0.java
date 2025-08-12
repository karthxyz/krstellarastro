package H0;

import android.view.View;
import android.widget.AdapterView;
import com.guruvashishta.brahmaved.Tabs;

/* renamed from: H0.q0  reason: case insensitive filesystem */
public final class C0049q0 implements AdapterView.OnItemSelectedListener {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f1029c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Object f1030d;

    public /* synthetic */ C0049q0(Object obj, int i2) {
        this.f1029c = i2;
        this.f1030d = obj;
    }

    public final void onItemSelected(AdapterView adapterView, View view, int i2, long j2) {
        Object obj = this.f1030d;
        switch (this.f1029c) {
            case 0:
                C0057t0 t0Var = (C0057t0) obj;
                if (t0Var.f1101w.isChecked()) {
                    t0Var.f1095q.setAdapter(t0Var.g(t0Var.l()));
                    return;
                }
                return;
            case 1:
                ((E0) obj).i();
                return;
            default:
                int i3 = Tabs.f4505w;
                ((Tabs) obj).f();
                return;
        }
    }

    public final void onNothingSelected(AdapterView adapterView) {
        int i2 = this.f1029c;
    }

    private final void a(AdapterView adapterView) {
    }

    private final void b(AdapterView adapterView) {
    }

    private final void c(AdapterView adapterView) {
    }
}
