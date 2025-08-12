package H0;

import A.a;
import android.app.DatePickerDialog;
import android.widget.Button;
import android.widget.DatePicker;
import com.guruvashishta.brahmaved.GeneralRPM;
import com.guruvashishta.brahmaved.MainPanchangaHolder;
import com.guruvashishta.brahmaved.MuhurthaTab;
import com.guruvashishta.brahmaved.R;
import com.guruvashishta.brahmaved.Tabs;
import com.guruvashishta.brahmaved.choice;
import java.util.Locale;

public final class A implements DatePickerDialog.OnDateSetListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f330a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f331b;

    public /* synthetic */ A(Object obj, int i2) {
        this.f330a = i2;
        this.f331b = obj;
    }

    public final void onDateSet(DatePicker datePicker, int i2, int i3, int i4) {
        Object obj = this.f331b;
        switch (this.f330a) {
            case 0:
                GeneralRPM generalRPM = (GeneralRPM) obj;
                StringBuilder sb = new StringBuilder();
                Locale locale = Locale.US;
                sb.append(String.format(locale, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(i4)}));
                sb.append("-");
                a.z(locale, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(i3 + 1)}, sb, "-");
                sb.append(i2);
                ((Button) generalRPM.findViewById(R.id.transitdate)).setText(sb.toString());
                generalRPM.f();
                return;
            case 1:
                MainPanchangaHolder mainPanchangaHolder = (MainPanchangaHolder) obj;
                Button button = mainPanchangaHolder.f4465d;
                button.setText(i4 + "-" + (i3 + 1) + "-" + i2);
                mainPanchangaHolder.f();
                return;
            case 2:
                MuhurthaTab muhurthaTab = (MuhurthaTab) obj;
                StringBuilder sb2 = new StringBuilder();
                Locale locale2 = Locale.US;
                sb2.append(String.format(locale2, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(i4)}));
                sb2.append("-");
                a.z(locale2, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(i3 + 1)}, sb2, "-");
                sb2.append(i2);
                ((Button) muhurthaTab.findViewById(R.id.transitdate)).setText(sb2.toString());
                muhurthaTab.f();
                return;
            case 3:
                C0066w0 w0Var = (C0066w0) obj;
                Button button2 = w0Var.f1161j;
                StringBuilder sb3 = new StringBuilder();
                Locale locale3 = Locale.US;
                sb3.append(String.format(locale3, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(i4)}));
                sb3.append("-");
                int i5 = i3 + 1;
                a.z(locale3, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(i5)}, sb3, "-");
                sb3.append(i2);
                button2.setText(sb3.toString());
                C0063v0 v0Var = w0Var.f1159f;
                v0Var.f1129a = i4;
                v0Var.f1130b = i5;
                v0Var.f1131c = i2;
                w0Var.k();
                return;
            case 4:
                C0072z0 z0Var = (C0072z0) obj;
                Button button3 = z0Var.f1215i;
                StringBuilder sb4 = new StringBuilder();
                Locale locale4 = Locale.US;
                sb4.append(String.format(locale4, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(i4)}));
                sb4.append("-");
                int i6 = i3 + 1;
                a.z(locale4, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(i6)}, sb4, "-");
                sb4.append(i2);
                button3.setText(sb4.toString());
                C0070y0 y0Var = z0Var.f1214f;
                y0Var.f1188a = i4;
                y0Var.f1189b = i6;
                y0Var.f1190c = i2;
                z0Var.j();
                return;
            case 5:
                Y0 y02 = (Y0) obj;
                Button button4 = y02.f684p;
                StringBuilder sb5 = new StringBuilder();
                Locale locale5 = Locale.US;
                sb5.append(String.format(locale5, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(i4)}));
                sb5.append("-");
                int i7 = i3 + 1;
                a.z(locale5, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(i7)}, sb5, "-");
                sb5.append(i2);
                button4.setText(sb5.toString());
                X0 x02 = y02.f680f;
                x02.f648a = i4;
                x02.f649b = i7;
                x02.f650c = i2;
                y02.j();
                return;
            case 6:
                Z0 z02 = (Z0) obj;
                Button button5 = z02.f693q;
                StringBuilder sb6 = new StringBuilder();
                Locale locale6 = Locale.US;
                sb6.append(String.format(locale6, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(i4)}));
                sb6.append("-");
                int i8 = i3 + 1;
                a.z(locale6, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(i8)}, sb6, "-");
                sb6.append(i2);
                button5.setText(sb6.toString());
                X0 x03 = z02.f690j;
                x03.f648a = i4;
                x03.f649b = i8;
                x03.f650c = i2;
                z02.j();
                return;
            case 7:
                C0002a1 a1Var = (C0002a1) obj;
                Button button6 = a1Var.f706q;
                StringBuilder sb7 = new StringBuilder();
                Locale locale7 = Locale.US;
                sb7.append(String.format(locale7, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(i4)}));
                sb7.append("-");
                int i9 = i3 + 1;
                a.z(locale7, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(i9)}, sb7, "-");
                sb7.append(i2);
                button6.setText(sb7.toString());
                X0 x04 = a1Var.f703j;
                x04.f648a = i4;
                x04.f649b = i9;
                x04.f650c = i2;
                a1Var.j();
                return;
            case 8:
                Tabs tabs = (Tabs) obj;
                StringBuilder sb8 = new StringBuilder();
                Locale locale8 = Locale.US;
                sb8.append(String.format(locale8, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(i4)}));
                sb8.append("-");
                a.z(locale8, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(i3 + 1)}, sb8, "-");
                sb8.append(i2);
                ((Button) tabs.findViewById(R.id.transitdate)).setText(sb8.toString());
                tabs.f();
                return;
            default:
                choice choice = (choice) obj;
                Button button7 = choice.f4546j;
                StringBuilder sb9 = new StringBuilder();
                Locale locale9 = Locale.US;
                sb9.append(String.format(locale9, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(i4)}));
                sb9.append("-");
                int i10 = i3 + 1;
                a.z(locale9, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(i10)}, sb9, "-");
                sb9.append(i2);
                button7.setText(sb9.toString());
                C0020g1 g1Var = choice.f4548p;
                g1Var.f860a = i4;
                g1Var.f861b = i10;
                g1Var.f862c = i2;
                choice.g();
                return;
        }
    }
}
