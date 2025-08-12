package com.guruvashishta.brahmaved;

import B1.C0492a;
import H0.C0055s1;
import H0.C0058t1;
import H0.C0061u1;
import H0.L;
import H0.w1;
import android.content.Context;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.NumberPicker;
import java.text.DateFormatSymbols;
import java.util.Calendar;

public class TimePicker extends FrameLayout {

    /* renamed from: u  reason: collision with root package name */
    public static final C0492a f4518u = new C0492a(2, false);

    /* renamed from: v  reason: collision with root package name */
    public static final C0055s1 f4519v = new Object();

    /* renamed from: c  reason: collision with root package name */
    public int f4520c = 0;

    /* renamed from: d  reason: collision with root package name */
    public int f4521d = 0;

    /* renamed from: f  reason: collision with root package name */
    public int f4522f = 0;
    public Boolean g = Boolean.FALSE;

    /* renamed from: i  reason: collision with root package name */
    public boolean f4523i;

    /* renamed from: j  reason: collision with root package name */
    public final NumberPicker f4524j;

    /* renamed from: o  reason: collision with root package name */
    public final NumberPicker f4525o;

    /* renamed from: p  reason: collision with root package name */
    public final NumberPicker f4526p;

    /* renamed from: q  reason: collision with root package name */
    public final Button f4527q;

    /* renamed from: r  reason: collision with root package name */
    public final String f4528r;

    /* renamed from: s  reason: collision with root package name */
    public final String f4529s;

    /* renamed from: t  reason: collision with root package name */
    public C0061u1 f4530t;

    public TimePicker(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        boolean z2;
        ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(R.layout.time_picker_widget, this, true);
        NumberPicker numberPicker = (NumberPicker) findViewById(R.id.hour);
        this.f4524j = numberPicker;
        numberPicker.setOnValueChangedListener(new C0058t1(this, 0));
        NumberPicker numberPicker2 = (NumberPicker) findViewById(R.id.minute);
        this.f4525o = numberPicker2;
        numberPicker2.setMinValue(0);
        numberPicker2.setMaxValue(59);
        C0055s1 s1Var = f4519v;
        numberPicker2.setFormatter(s1Var);
        numberPicker2.setOnValueChangedListener(new C0058t1(this, 1));
        NumberPicker numberPicker3 = (NumberPicker) findViewById(R.id.seconds);
        this.f4526p = numberPicker3;
        numberPicker3.setMinValue(0);
        numberPicker3.setMaxValue(59);
        numberPicker3.setFormatter(s1Var);
        numberPicker3.setOnValueChangedListener(new C0058t1(this, 2));
        Button button = (Button) findViewById(R.id.amPm);
        this.f4527q = button;
        a();
        Calendar instance = Calendar.getInstance();
        setOnTimeChangedListener(f4518u);
        setCurrentHour(Integer.valueOf(instance.get(11)));
        setCurrentMinute(Integer.valueOf(instance.get(12)));
        setCurrentSecond(Integer.valueOf(instance.get(13)));
        if (this.f4520c < 12) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.f4523i = z2;
        String[] amPmStrings = new DateFormatSymbols().getAmPmStrings();
        String str = amPmStrings[0];
        this.f4528r = str;
        String str2 = amPmStrings[1];
        this.f4529s = str2;
        button.setText(!this.f4523i ? str2 : str);
        button.setOnClickListener(new L(this, 2));
        if (!isEnabled()) {
            setEnabled(false);
        }
    }

    public final void a() {
        boolean booleanValue = this.g.booleanValue();
        Button button = this.f4527q;
        NumberPicker numberPicker = this.f4524j;
        if (booleanValue) {
            numberPicker.setMinValue(0);
            numberPicker.setMaxValue(23);
            numberPicker.setFormatter(f4519v);
            button.setVisibility(8);
            return;
        }
        numberPicker.setMinValue(1);
        numberPicker.setMaxValue(12);
        numberPicker.setFormatter((NumberPicker.Formatter) null);
        button.setVisibility(0);
    }

    public final void b() {
        this.f4530t.b(getCurrentHour().intValue(), getCurrentMinute().intValue(), getCurrentSeconds().intValue());
    }

    public final void c() {
        int i2 = this.f4520c;
        if (!this.g.booleanValue()) {
            if (i2 > 12) {
                i2 -= 12;
            } else if (i2 == 0) {
                i2 = 12;
            }
        }
        this.f4524j.setValue(i2);
        boolean z2 = this.f4520c < 12;
        this.f4523i = z2;
        this.f4527q.setText(z2 ? this.f4528r : this.f4529s);
        b();
    }

    public int getBaseline() {
        return this.f4524j.getBaseline();
    }

    public Integer getCurrentHour() {
        return Integer.valueOf(this.f4520c);
    }

    public Integer getCurrentMinute() {
        return Integer.valueOf(this.f4521d);
    }

    public Integer getCurrentSeconds() {
        return Integer.valueOf(this.f4522f);
    }

    public final void onRestoreInstanceState(Parcelable parcelable) {
        w1 w1Var = (w1) parcelable;
        super.onRestoreInstanceState(w1Var.getSuperState());
        setCurrentHour(Integer.valueOf(w1Var.f1164c));
        setCurrentMinute(Integer.valueOf(w1Var.f1165d));
    }

    public final Parcelable onSaveInstanceState() {
        return new w1(super.onSaveInstanceState(), this.f4520c, this.f4521d);
    }

    public void setCurrentHour(Integer num) {
        this.f4520c = num.intValue();
        c();
    }

    public void setCurrentMinute(Integer num) {
        int intValue = num.intValue();
        this.f4521d = intValue;
        this.f4525o.setValue(intValue);
        this.f4530t.b(getCurrentHour().intValue(), getCurrentMinute().intValue(), getCurrentSeconds().intValue());
    }

    public void setCurrentSecond(Integer num) {
        int intValue = num.intValue();
        this.f4522f = intValue;
        this.f4526p.setValue(intValue);
        this.f4530t.b(getCurrentHour().intValue(), getCurrentMinute().intValue(), getCurrentSeconds().intValue());
    }

    public void setEnabled(boolean z2) {
        super.setEnabled(z2);
        this.f4525o.setEnabled(z2);
        this.f4524j.setEnabled(z2);
        this.f4527q.setEnabled(z2);
    }

    public void setIs24HourView(Boolean bool) {
        if (this.g != bool) {
            this.g = bool;
            a();
            c();
        }
    }

    public void setOnTimeChangedListener(C0061u1 u1Var) {
        this.f4530t = u1Var;
    }
}
