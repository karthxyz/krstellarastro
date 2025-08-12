package H0;

import android.widget.NumberPicker;

/* renamed from: H0.s1  reason: case insensitive filesystem */
public final class C0055s1 implements NumberPicker.Formatter {
    public final String format(int i2) {
        return String.format(TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(i2)});
    }
}
