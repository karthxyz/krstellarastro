package H0;

import android.widget.NumberPicker;
import com.guruvashishta.brahmaved.TimePicker;

/* renamed from: H0.t1  reason: case insensitive filesystem */
public final class C0058t1 implements NumberPicker.OnValueChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1105a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TimePicker f1106b;

    public /* synthetic */ C0058t1(TimePicker timePicker, int i2) {
        this.f1105a = i2;
        this.f1106b = timePicker;
    }

    public final void onValueChange(NumberPicker numberPicker, int i2, int i3) {
        switch (this.f1105a) {
            case 0:
                TimePicker timePicker = this.f1106b;
                timePicker.f4520c = i3;
                if (!timePicker.g.booleanValue()) {
                    if (timePicker.f4520c == 12) {
                        timePicker.f4520c = 0;
                    }
                    if (!timePicker.f4523i) {
                        timePicker.f4520c += 12;
                    }
                }
                timePicker.b();
                return;
            case 1:
                TimePicker timePicker2 = this.f1106b;
                timePicker2.f4521d = i3;
                timePicker2.b();
                return;
            default:
                TimePicker timePicker3 = this.f1106b;
                timePicker3.f4522f = i3;
                timePicker3.b();
                return;
        }
    }
}
