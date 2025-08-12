package H0;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.format.DateFormat;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.guruvashishta.brahmaved.R;
import com.guruvashishta.brahmaved.TimePicker;
import java.util.Calendar;

/* renamed from: H0.a0  reason: case insensitive filesystem */
public final class C0001a0 extends AlertDialog implements DialogInterface.OnClickListener, C0061u1 {

    /* renamed from: c  reason: collision with root package name */
    public final TimePicker f697c;

    /* renamed from: d  reason: collision with root package name */
    public final Z f698d;

    public C0001a0(Context context, Z z2, int i2, int i3, int i4) {
        super(context, 0);
        requestWindowFeature(1);
        this.f698d = z2;
        DateFormat.getTimeFormat(context);
        Calendar.getInstance();
        a(i2, i3, i4);
        setButton("Set Time", this);
        setButton2("Cancel", (DialogInterface.OnClickListener) null);
        View inflate = ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(R.layout.time_picker_dialog, (ViewGroup) null);
        setView(inflate);
        TimePicker timePicker = (TimePicker) inflate.findViewById(R.id.timePicker);
        this.f697c = timePicker;
        timePicker.setCurrentHour(Integer.valueOf(i2));
        timePicker.setCurrentMinute(Integer.valueOf(i3));
        timePicker.setCurrentSecond(Integer.valueOf(i4));
        timePicker.setIs24HourView(Boolean.TRUE);
        timePicker.setOnTimeChangedListener(this);
    }

    public final void a(int i2, int i3, int i4) {
        String format = String.format(TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(i2)});
        String format2 = String.format(TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(i3)});
        String format3 = String.format(TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(i4)});
        setTitle(format + ":" + format2 + ":" + format3);
    }

    public final void b(int i2, int i3, int i4) {
        a(i2, i3, i4);
    }

    public final void onClick(DialogInterface dialogInterface, int i2) {
        Z z2 = this.f698d;
        if (z2 != null) {
            TimePicker timePicker = this.f697c;
            timePicker.clearFocus();
            z2.e(timePicker.getCurrentHour().intValue(), timePicker.getCurrentMinute().intValue(), timePicker.getCurrentSeconds().intValue());
        }
    }

    public final void onRestoreInstanceState(Bundle bundle) {
        super.onRestoreInstanceState(bundle);
        int i2 = bundle.getInt("hour");
        int i3 = bundle.getInt("minute");
        int i4 = bundle.getInt("seconds");
        Integer valueOf = Integer.valueOf(i2);
        TimePicker timePicker = this.f697c;
        timePicker.setCurrentHour(valueOf);
        timePicker.setCurrentMinute(Integer.valueOf(i3));
        timePicker.setCurrentSecond(Integer.valueOf(i4));
        timePicker.setIs24HourView(Boolean.valueOf(bundle.getBoolean("is24hour")));
        timePicker.setOnTimeChangedListener(this);
        a(i2, i3, i4);
    }

    public final Bundle onSaveInstanceState() {
        Bundle onSaveInstanceState = super.onSaveInstanceState();
        TimePicker timePicker = this.f697c;
        onSaveInstanceState.putInt("hour", timePicker.getCurrentHour().intValue());
        onSaveInstanceState.putInt("minute", timePicker.getCurrentMinute().intValue());
        onSaveInstanceState.putInt("seconds", timePicker.getCurrentSeconds().intValue());
        onSaveInstanceState.putBoolean("is24hour", timePicker.g.booleanValue());
        return onSaveInstanceState;
    }
}
