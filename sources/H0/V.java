package H0;

import A.a;
import android.app.TimePickerDialog;
import android.widget.Button;
import android.widget.TimePicker;
import com.guruvashishta.brahmaved.MuhurthaTab;
import com.guruvashishta.brahmaved.R;
import java.util.Locale;

public final class V implements TimePickerDialog.OnTimeSetListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MuhurthaTab f631a;

    public V(MuhurthaTab muhurthaTab) {
        this.f631a = muhurthaTab;
    }

    public final void onTimeSet(TimePicker timePicker, int i2, int i3) {
        MuhurthaTab muhurthaTab = this.f631a;
        StringBuilder sb = new StringBuilder();
        Locale locale = Locale.US;
        a.z(locale, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(i2)}, sb, ":");
        sb.append(String.format(locale, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(i3)}));
        ((Button) muhurthaTab.findViewById(R.id.transittime)).setText(sb.toString());
        muhurthaTab.f();
    }
}
