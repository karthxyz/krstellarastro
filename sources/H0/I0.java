package H0;

import A0.o;
import C0.m;
import I0.l;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.guruvashishta.brahmaved.R;
import java.util.Objects;

public class I0 extends Fragment {

    /* renamed from: c  reason: collision with root package name */
    public m f475c;

    /* renamed from: d  reason: collision with root package name */
    public C0003b f476d;

    /* renamed from: f  reason: collision with root package name */
    public H0 f477f;
    public H0 g;

    /* renamed from: i  reason: collision with root package name */
    public TextView f478i;

    /* renamed from: j  reason: collision with root package name */
    public View f479j;

    /* JADX WARNING: type inference failed for: r1v2, types: [H0.H0, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r1v13, types: [H0.H0, java.lang.Object] */
    public final View f() {
        H0 h02;
        double d2;
        this.f475c = new m(getContext());
        this.f476d = new C0003b(getContext());
        ? obj = new Object();
        this.f477f = obj;
        obj.f443a = getArguments().getInt("day");
        this.f477f.f444b = getArguments().getInt("month");
        this.f477f.f445c = getArguments().getInt("year");
        this.f477f.f446d = getArguments().getInt("hour");
        this.f477f.f447e = getArguments().getInt("minute");
        this.f477f.f448f = getArguments().getInt("second");
        this.f477f.g = getArguments().getDouble("placeLongitude");
        this.f477f.f449h = getArguments().getDouble("placeLatitude");
        this.f477f.f450i = getArguments().getDouble("timezone");
        this.f477f.f451j = getArguments().getDouble("dst");
        this.f477f.f453l = getArguments().getString("filename");
        ? obj2 = new Object();
        this.g = obj2;
        obj2.f443a = getArguments().getInt("transit_day");
        this.g.f444b = getArguments().getInt("transit_month");
        this.g.f445c = getArguments().getInt("transit_year");
        this.g.f446d = getArguments().getInt("transit_hour");
        this.g.f447e = getArguments().getInt("transit_minute");
        this.g.f448f = getArguments().getInt("transit_second");
        this.g.g = getArguments().getDouble("transit_placeLongitude");
        this.g.f449h = getArguments().getDouble("transit_placeLatitude");
        this.g.f450i = getArguments().getDouble("transit_timezone");
        this.g.f451j = getArguments().getDouble("transit_dst");
        String str = this.f477f.f453l;
        if (str == null || str.isEmpty()) {
            h02 = this.f477f;
            d2 = 0.0d;
        } else {
            h02 = this.f477f;
            d2 = this.f475c.P(h02.f453l);
        }
        h02.f452k = d2;
        if (this.f477f.f452k > 1.0d) {
            l lVar = new l();
            lVar.j(this.f477f.f452k);
            H0 h03 = this.f477f;
            h03.f443a = lVar.f1314e;
            h03.f444b = lVar.f1313d;
            h03.f445c = lVar.f1312c;
            double d3 = lVar.f1315f;
            int i2 = (int) d3;
            double d4 = (d3 - ((double) i2)) * 60.0d;
            int i3 = (int) d4;
            h03.f446d = i2;
            h03.f447e = i3;
            h03.f448f = (int) ((d4 - ((double) i3)) * 60.0d);
        }
        TextView textView = (TextView) this.f479j.findViewById(R.id.firstTV);
        this.f478i = textView;
        textView.setVisibility(0);
        Context context = getContext();
        H0 h04 = this.f477f;
        o oVar = new o(context, h04.f443a, h04.f444b, h04.f445c, h04.f446d, h04.f447e, h04.f448f, h04.g, h04.f449h, h04.f450i, h04.f451j);
        oVar.b();
        oVar.k();
        Context context2 = getContext();
        H0 h05 = this.g;
        o oVar2 = oVar;
        o oVar3 = new o(context2, h05.f443a, h05.f444b, h05.f445c, h05.f446d, h05.f447e, h05.f448f, h05.g, h05.f449h, h05.f450i, h05.f451j);
        oVar3.b();
        H0 h06 = this.g;
        double d5 = (((double) h06.f447e) / 60.0d) + ((double) h06.f446d);
        H0 h07 = this.g;
        new l(h07.f445c, h07.f444b, h07.f443a, (((double) h06.f448f) / 3600.0d) + d5);
        m mVar = this.f475c;
        double[] dArr = ((N1) oVar3.f27e).f538c;
        Objects.requireNonNull(this.f476d);
        double d6 = dArr[1];
        mVar.getClass();
        int e02 = m.e0(d6);
        m mVar2 = this.f475c;
        double[] dArr2 = ((N1) oVar2.f27e).f538c;
        Objects.requireNonNull(this.f476d);
        double d7 = dArr2[1];
        mVar2.getClass();
        int J02 = m.J0(e02 - m.e0(d7), 9);
        TextView textView2 = this.f478i;
        StringBuilder sb = new StringBuilder("Tarabalam for ");
        String[] stringArray = getResources().getStringArray(R.array.stars);
        m mVar3 = this.f475c;
        double[] dArr3 = ((N1) oVar3.f27e).f538c;
        Objects.requireNonNull(this.f476d);
        double d8 = dArr3[1];
        mVar3.getClass();
        sb.append(stringArray[m.e0(d8)]);
        sb.append(": ");
        sb.append(getResources().getStringArray(R.array.tarabala)[J02]);
        textView2.setText(sb.toString());
        return this.f479j;
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f479j = layoutInflater.inflate(R.layout.alp_chart_table_holder, (ViewGroup) null);
        return f();
    }

    public final void onResume() {
        super.onResume();
        f();
    }
}
