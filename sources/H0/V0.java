package H0;

import A0.o;
import B.d;
import C0.m;
import I0.l;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.Spinner;
import androidx.fragment.app.Fragment;
import com.guruvashishta.brahmaved.R;
import java.util.Objects;

public class V0 extends Fragment {

    /* renamed from: c  reason: collision with root package name */
    public m f632c;

    /* renamed from: d  reason: collision with root package name */
    public View f633d;

    /* renamed from: f  reason: collision with root package name */
    public C0003b f634f;

    /* JADX WARNING: type inference failed for: r5v0, types: [java.lang.Object, H0.U0] */
    public final View f() {
        double d2;
        double d3 = 0.0d;
        ? obj = new Object();
        obj.f612a = getArguments().getInt("day");
        obj.f613b = getArguments().getInt("month");
        obj.f614c = getArguments().getInt("year");
        obj.f616e = getArguments().getInt("hour");
        obj.f617f = getArguments().getInt("minute");
        obj.g = getArguments().getInt("second");
        obj.f618h = getArguments().getDouble("placeLongitude");
        obj.f619i = getArguments().getDouble("placeLatitude");
        obj.f620j = getArguments().getDouble("timezone");
        obj.f621k = getArguments().getDouble("dst");
        obj.f615d = getArguments().getInt("prashna");
        obj.n = getArguments().getString("filename");
        int i2 = getArguments().getInt("transit_day");
        int i3 = getArguments().getInt("transit_month");
        int i4 = getArguments().getInt("transit_year");
        int i5 = getArguments().getInt("transit_hour");
        int i6 = getArguments().getInt("transit_minute");
        int i7 = getArguments().getInt("transit_second");
        getArguments().getDouble("transit_placeLongitude");
        getArguments().getDouble("transit_placeLatitude");
        getArguments().getDouble("transit_timezone");
        getArguments().getDouble("transit_dst");
        String str = obj.n;
        if (str != null && !str.isEmpty()) {
            d3 = this.f632c.P(obj.n);
        }
        obj.f622l = d3;
        if (obj.f622l > 1.0d) {
            l lVar = new l();
            lVar.j(obj.f622l);
            obj.f612a = lVar.f1314e;
            obj.f613b = lVar.f1313d;
            obj.f614c = lVar.f1312c;
            double d4 = lVar.f1315f;
            int i8 = (int) d4;
            double d5 = (d4 - ((double) i8)) * 60.0d;
            int i9 = (int) d5;
            obj.f616e = i8;
            obj.f617f = i9;
            obj.g = (int) ((d5 - ((double) i9)) * 60.0d);
        }
        Context context = getContext();
        int i10 = obj.f612a;
        int i11 = obj.f613b;
        int i12 = obj.f614c;
        int i13 = obj.f616e;
        int i14 = obj.f617f;
        int i15 = obj.g;
        int i16 = i3;
        int i17 = i2;
        double d6 = obj.f618h;
        int i18 = i7;
        int i19 = i4;
        int i20 = i5;
        int i21 = i6;
        int i22 = i10;
        int i23 = i11;
        int i24 = i12;
        o oVar = new o(context, i22, i23, i24, i13, i14, i15, d6, obj.f619i, obj.f620j, obj.f621k);
        oVar.b();
        oVar.k();
        double d7 = (((double) obj.f617f) / 60.0d) + ((double) obj.f616e);
        obj.f623m = new l(obj.f614c, obj.f613b, obj.f612a, (((double) obj.g) / 3600.0d) + d7);
        d dVar = new d(getContext());
        Spinner spinner = (Spinner) this.f633d.findViewById(R.id.vimSpinner);
        Objects.requireNonNull(this.f634f);
        Objects.requireNonNull(this.f634f);
        String[] strArr = new String[9];
        System.arraycopy(getResources().getStringArray(R.array.planets), 0, strArr, 0, 9);
        Objects.requireNonNull(this.f634f);
        Objects.requireNonNull(this.f634f);
        double d8 = ((N1) oVar.f27e).f538c[new int[]{1, 9}[spinner.getSelectedItemPosition()]];
        double[] dArr = {0.0d, 0.777777778d, 3.0d, 3.666666667d, 4.777777778d, 5.555555556d, 7.555555556d, 9.333333333d, 11.44444445d, 13.33333335d, 15.55555556d, 16.22222225d, 17.33333335d, 18.11111115d, 20.11111115d, 21.88888889d, 24.0d, 25.88888889d, 26.66666667d, 27.33333335d, 28.44444445d, 29.22222225d, 30.0d, 31.22222225d, 33.0d, 35.11111115d, 37.00000001d, 37.77777778d, 40.0d, 41.11111115d, 41.88888889d, 43.88888889d, 45.66666667d, 47.77777778d, 49.66666667d, 50.44444445d, 52.66666667d, 53.33333335d, 54.11111115d, 56.11111115d, 57.88888889d, 60.0d, 61.88888889d, 62.66666667d, 64.88888889d, 65.55555556d, 66.66666667d, 68.66666667d, 70.44444445d, 72.55555556d, 74.44444445d, 75.22222225d, 77.44444445d, 78.11111115d, 79.22222225d, 80.0d, 81.77777778d, 83.88888889d, 85.77777778d, 86.55555556d, 88.7778d, 89.44444445d, 90.0d, 90.55555556d, 91.33333335d, 93.33333335d, 95.44444445d, 97.33333335d, 98.11111115d, 100.3333335d, 101.0d, 102.1111115d, 102.8888889d, 104.8888889d, 106.6666667d, 108.5558335d, 109.3333335d, 111.5555556d, 112.2222225d, 113.3333335d, 114.1111115d, 116.1111115d, 117.8888889d, 120.0d, 120.7777778d, 123.0d, 123.6666667d, 124.7777778d, 125.5555556d, 127.5555556d, 129.3333335d, 131.4444445d, 133.3333335d, 135.5555556d, 136.2222225d, 137.3333335d, 138.1111115d, 140.1111115d, 141.8888889d, 144.0d, 145.8888889d, 146.6666667d, 147.3333335d, 148.4444445d, 149.2222225d, 150.0d, 151.2222225d, 153.0d, 155.1111115d, 157.0d, 157.7777778d, 160.0d, 161.1111115d, 161.8888889d, 163.8888889d, 165.6666667d, 167.7777778d, 169.6666667d, 170.4444445d, 172.6666667d, 173.3333335d, 174.1111115d, 176.1111115d, 177.8888889d, 180.0d, 181.8888889d, 182.6666667d, 184.8888889d, 185.5555556d, 186.6666667d, 188.6666667d, 190.4444445d, 192.5555556d, 194.4444445d, 195.2222225d, 197.4444445d, 198.1111115d, 199.2222225d, 200.0d, 201.7777778d, 203.8888889d, 205.7777778d, 206.5555556d, 208.7777778d, 209.4444445d, 210.0d, 210.5555556d, 211.3333335d, 213.3333335d, 215.4444445d, 217.3333335d, 218.1111115d, 220.3333335d, 221.0d, 222.1111115d, 222.8888889d, 224.8888889d, 226.6666667d, 228.5555556d, 229.3333335d, 231.5555556d, 232.2222225d, 233.3333335d, 234.1111115d, 236.1111115d, 237.8888889d, 240.0d, 240.7777778d, 243.0d, 243.6666667d, 244.7777778d, 245.8888889d, 247.5555556d, 249.3333335d, 251.4444445d, 253.3333335d, 255.5555556d, 256.2222225d, 257.3333335d, 258.1111115d, 260.1111115d, 261.8888889d, 264.0d, 265.8888889d, 266.6666667d, 267.3333335d, 268.4444445d, 269.2222225d, 270.0d, 271.2222225d, 273.0d, 275.1111115d, 277.0d, 277.7777778d, 280.0d, 281.1111115d, 281.8888889d, 283.8888889d, 285.6666667d, 287.7777778d, 289.6666667d, 290.7777778d, 292.6666667d, 293.3333335d, 294.1111115d, 296.1111115d, 297.8888889d, 300.0d, 301.8888889d, 302.6666667d, 304.8888889d, 305.5555556d, 306.6722225d, 308.6666667d, 310.4444445d, 312.5555556d, 314.4444445d, 315.2222225d, 317.4444445d, 318.1111115d, 319.2222225d, 320.0d, 321.7777778d, 323.8888889d, 325.7777778d, 326.5555556d, 328.7777778d, 329.4444445d, 330.0d, 330.5555556d, 331.3333335d, 333.3333335d, 335.4444445d, 337.3333335d, 338.1111115d, 340.3333335d, 341.0d, 342.1111115d, 342.8888889d, 344.8888889d, 346.6666667d, 348.5555556d, 349.3333335d, 351.5555556d, 352.2222225d, 353.3333335d, 354.1111115d, 356.1111115d, 357.8888889d};
        if (obj.f615d == -1 || spinner.getSelectedItemPosition() != 1) {
            d2 = d8;
        } else {
            d2 = dArr[obj.f615d - 1];
        }
        C0018g[] a3 = dVar.a(5, this.f632c.b0("daysInYear"), d2, ((l) obj.f623m).f1310a, strArr);
        r rVar = new r(getContext());
        l lVar2 = new l(i19, i16, i17, (((double) i18) / 3600.0d) + (((double) i21) / 60.0d) + ((double) i20));
        rVar.f1047c = lVar2.f1310a;
        spinner.setOnItemSelectedListener(new T0(this, obj, oVar, lVar2));
        LinearLayout linearLayout = (LinearLayout) this.f633d.findViewById(R.id.vimshottari);
        linearLayout.removeAllViews();
        linearLayout.addView(rVar.b(a3));
        return this.f633d;
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f632c = new m(getContext());
        this.f634f = new C0003b(getContext());
        this.f633d = layoutInflater.inflate(R.layout.vimshottari_holder, (ViewGroup) null);
        return f();
    }

    public final void onResume() {
        super.onResume();
        f();
    }
}
