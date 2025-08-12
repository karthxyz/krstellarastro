package H0;

import A0.o;
import C0.m;
import I0.l;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.google.common.math.a;
import com.guruvashishta.brahmaved.R;
import java.lang.reflect.Array;
import java.util.Locale;
import s.f;

/* renamed from: H0.c0  reason: case insensitive filesystem */
public final class C0007c0 {

    /* renamed from: a  reason: collision with root package name */
    public final Context f787a;

    /* renamed from: b  reason: collision with root package name */
    public final m f788b;

    /* renamed from: c  reason: collision with root package name */
    public final C0003b f789c;

    /* renamed from: d  reason: collision with root package name */
    public final l f790d;

    /* renamed from: e  reason: collision with root package name */
    public String f791e;

    /* renamed from: f  reason: collision with root package name */
    public String f792f;
    public final double g;

    /* renamed from: h  reason: collision with root package name */
    public final double f793h;

    /* renamed from: i  reason: collision with root package name */
    public final double f794i;

    /* renamed from: j  reason: collision with root package name */
    public final double f795j;

    /* renamed from: k  reason: collision with root package name */
    public double f796k;

    /* renamed from: l  reason: collision with root package name */
    public int f797l = -1;

    /* renamed from: m  reason: collision with root package name */
    public boolean f798m = false;

    public C0007c0(Context context, int i2, int i3, int i4, double d2, double d3, double d4, double d5, double d6) {
        this.f787a = context;
        this.f788b = new m(context);
        this.f789c = new C0003b(context);
        this.f790d = new l(i4, i3, i2, d2);
        this.g = d3;
        this.f793h = d4;
        this.f794i = d5;
        this.f795j = d6;
    }

    public final View a() {
        String str;
        TextView textView;
        TextView textView2;
        Object obj;
        Object obj2;
        m mVar;
        l lVar;
        H h2;
        View view;
        String str2;
        TextView textView3;
        String str3;
        int i2;
        String str4;
        String str5;
        double d2;
        Context context = this.f787a;
        LayoutInflater layoutInflater = (LayoutInflater) context.getSystemService("layout_inflater");
        View inflate = layoutInflater.inflate(R.layout.panchangadetails, (ViewGroup) null);
        if (this.f798m) {
            inflate = layoutInflater.inflate(R.layout.birthpanchanga, (ViewGroup) null);
        }
        TextView textView4 = (TextView) inflate.findViewById(R.id.PDpakshi);
        TextView textView5 = (TextView) inflate.findViewById(R.id.PDact);
        TextView textView6 = (TextView) inflate.findViewById(R.id.PDay);
        TextView textView7 = (TextView) inflate.findViewById(R.id.PDjg);
        TextView textView8 = (TextView) inflate.findViewById(R.id.PDsr);
        TextView textView9 = (TextView) inflate.findViewById(R.id.PDss);
        TextView textView10 = (TextView) inflate.findViewById(R.id.dagdha);
        TextView textView11 = (TextView) inflate.findViewById(R.id.tatvaguna);
        TextView textView12 = (TextView) inflate.findViewById(R.id.ptatva);
        TextView textView13 = (TextView) inflate.findViewById(R.id.psubtatva);
        TextView textView14 = (TextView) inflate.findViewById(R.id.rahukaala);
        TextView textView15 = (TextView) inflate.findViewById(R.id.gulikakaala);
        TextView textView16 = (TextView) inflate.findViewById(R.id.yamagandakaala);
        TextView textView17 = (TextView) inflate.findViewById(R.id.PDruthu);
        TextView textView18 = (TextView) inflate.findViewById(R.id.PDmaasa);
        TextView textView19 = (TextView) inflate.findViewById(R.id.thithiLord);
        TextView textView20 = (TextView) inflate.findViewById(R.id.PDcmaasa);
        TextView textView21 = (TextView) inflate.findViewById(R.id.PDvarsha);
        TextView textView22 = (TextView) inflate.findViewById(R.id.yogaLord);
        TextView textView23 = (TextView) inflate.findViewById(R.id.PDhora);
        TextView textView24 = (TextView) inflate.findViewById(R.id.PDswara);
        TextView textView25 = (TextView) inflate.findViewById(R.id.PDvaara);
        TextView textView26 = (TextView) inflate.findViewById(R.id.PDyoga);
        TextView textView27 = (TextView) inflate.findViewById(R.id.brahmi);
        TextView textView28 = (TextView) inflate.findViewById(R.id.PDkarna);
        TextView textView29 = (TextView) inflate.findViewById(R.id.karnaLord);
        double d3 = this.f794i;
        TextView textView30 = (TextView) inflate.findViewById(R.id.karnaDeity);
        TextView textView31 = (TextView) inflate.findViewById(R.id.nakshatraDeity);
        double d4 = this.f795j;
        TextView textView32 = (TextView) inflate.findViewById(R.id.PDthithi);
        Context context2 = this.f787a;
        TextView textView33 = (TextView) inflate.findViewById(R.id.nakshatraLord);
        l lVar2 = this.f790d;
        TextView textView34 = (TextView) inflate.findViewById(R.id.yogaDeity);
        TextView textView35 = (TextView) inflate.findViewById(R.id.thithiDeity);
        double d5 = this.g;
        TextView textView36 = (TextView) inflate.findViewById(R.id.PDstar);
        View view2 = inflate;
        H h3 = new H(context2, lVar2, d5, this.f793h, d3, d4);
        Object obj3 = h3.f439c;
        Object obj4 = h3.f437a;
        TextView textView37 = textView36;
        textView37.setText(context.getResources().getStringArray(R.array.stars)[h3.k()]);
        boolean z2 = this.f798m;
        l lVar3 = this.f790d;
        m mVar2 = this.f788b;
        if (z2) {
            View view3 = view2;
            view3.findViewById(R.id.birthdetails).setVisibility(0);
            obj2 = obj4;
            obj = obj3;
            textView2 = textView22;
            textView = textView19;
            TextView textView38 = textView37;
            TextView textView39 = (TextView) view3.findViewById(R.id.PDtz);
            H h4 = h3;
            String str6 = ", ";
            View view4 = view3;
            ((TextView) view3.findViewById(R.id.PDname)).setText(this.f791e);
            StringBuilder sb = new StringBuilder();
            TextView textView40 = (TextView) view3.findViewById(R.id.age);
            TextView textView41 = (TextView) view3.findViewById(R.id.PDdst);
            sb.append(this.f792f.substring(0, 1).toUpperCase());
            sb.append(this.f792f.substring(1).toLowerCase());
            ((TextView) view3.findViewById(R.id.PDplace)).setText(sb.toString());
            ((TextView) view3.findViewById(R.id.PDdate)).setText(lVar3.f1314e + "-" + context.getResources().getStringArray(R.array.month)[lVar3.f1313d - 1] + "-" + lVar3.f1312c);
            double d6 = lVar3.f1315f + 2.7777777777777776E-7d;
            int i3 = (int) d6;
            TextView textView42 = (TextView) view3.findViewById(R.id.PDlnglat);
            double d7 = (d6 - ((double) i3)) * 60.0d;
            int i4 = (int) d7;
            str = "-";
            String str7 = " ";
            mVar2.getClass();
            ((TextView) view3.findViewById(R.id.PDtob)).setText(m.I(i3, i4, (int) ((d7 - ((double) i4)) * 60.0d)));
            ((TextView) view3.findViewById(R.id.PDwkday)).setText(context.getResources().getStringArray(R.array.day)[((int) (lVar3.f1310a - 5.5d)) % 7]);
            StringBuilder sb2 = new StringBuilder();
            double d8 = this.g;
            int i5 = (int) d8;
            String valueOf = String.valueOf(i5);
            if (d8 > 0.0d) {
                str4 = " E";
            } else {
                str4 = " W";
            }
            str2 = str7;
            StringBuilder c3 = f.c(a.g(valueOf, str4), str2);
            c3.append((int) (((d8 + 2.7777777777777776E-7d) - ((double) i5)) * 60.0d));
            sb2.append(c3.toString());
            sb2.append("/");
            double d9 = this.f793h;
            int i6 = (int) d9;
            String valueOf2 = String.valueOf(i6);
            if (d9 > 0.0d) {
                str5 = " N";
            } else {
                str5 = " S";
            }
            StringBuilder c4 = f.c(a.g(valueOf2, str5), str2);
            c4.append((int) (((d9 + 2.7777777777777776E-7d) - ((double) i6)) * 60.0d));
            sb2.append(c4.toString());
            textView42.setText(sb2.toString());
            textView39.setText(m.v0(this.f794i * -1.0d));
            textView41.setText(m.v0(this.f795j));
            double d10 = this.f796k;
            int i7 = (int) d10;
            double d11 = (d10 - ((double) i7)) * 12.0d;
            int i8 = (int) d11;
            textView40.setText(String.valueOf(i7) + "y " + String.valueOf(i8) + "m " + String.valueOf((int) ((d11 - ((double) i8)) * 30.0d)) + "d");
            view = view4;
            TextView textView43 = (TextView) view.findViewById(R.id.PDlagna);
            TextView textView44 = (TextView) view.findViewById(R.id.PDlagnalord);
            TextView textView45 = (TextView) view.findViewById(R.id.rashi);
            TextView textView46 = (TextView) view.findViewById(R.id.rashilord);
            int i9 = this.f797l;
            C0003b bVar = this.f789c;
            if (i9 != -1) {
                double d12 = new double[]{0.0d, 0.777777778d, 3.0d, 3.666666667d, 4.777777778d, 5.555555556d, 7.555555556d, 9.333333333d, 11.44444445d, 13.33333335d, 15.55555556d, 16.22222225d, 17.33333335d, 18.11111115d, 20.11111115d, 21.88888889d, 24.0d, 25.88888889d, 26.66666667d, 27.33333335d, 28.44444445d, 29.22222225d, 30.0d, 31.22222225d, 33.0d, 35.11111115d, 37.00000001d, 37.77777778d, 40.0d, 41.11111115d, 41.88888889d, 43.88888889d, 45.66666667d, 47.77777778d, 49.66666667d, 50.44444445d, 52.66666667d, 53.33333335d, 54.11111115d, 56.11111115d, 57.88888889d, 60.0d, 61.88888889d, 62.66666667d, 64.88888889d, 65.55555556d, 66.66666667d, 68.66666667d, 70.44444445d, 72.55555556d, 74.44444445d, 75.22222225d, 77.44444445d, 78.11111115d, 79.22222225d, 80.0d, 81.77777778d, 83.88888889d, 85.77777778d, 86.55555556d, 88.7778d, 89.44444445d, 90.0d, 90.55555556d, 91.33333335d, 93.33333335d, 95.44444445d, 97.33333335d, 98.11111115d, 100.3333335d, 101.0d, 102.1111115d, 102.8888889d, 104.8888889d, 106.6666667d, 108.5558335d, 109.3333335d, 111.5555556d, 112.2222225d, 113.3333335d, 114.1111115d, 116.1111115d, 117.8888889d, 120.0d, 120.7777778d, 123.0d, 123.6666667d, 124.7777778d, 125.5555556d, 127.5555556d, 129.3333335d, 131.4444445d, 133.3333335d, 135.5555556d, 136.2222225d, 137.3333335d, 138.1111115d, 140.1111115d, 141.8888889d, 144.0d, 145.8888889d, 146.6666667d, 147.3333335d, 148.4444445d, 149.2222225d, 150.0d, 151.2222225d, 153.0d, 155.1111115d, 157.0d, 157.7777778d, 160.0d, 161.1111115d, 161.8888889d, 163.8888889d, 165.6666667d, 167.7777778d, 169.6666667d, 170.4444445d, 172.6666667d, 173.3333335d, 174.1111115d, 176.1111115d, 177.8888889d, 180.0d, 181.8888889d, 182.6666667d, 184.8888889d, 185.5555556d, 186.6666667d, 188.6666667d, 190.4444445d, 192.5555556d, 194.4444445d, 195.2222225d, 197.4444445d, 198.1111115d, 199.2222225d, 200.0d, 201.7777778d, 203.8888889d, 205.7777778d, 206.5555556d, 208.7777778d, 209.4444445d, 210.0d, 210.5555556d, 211.3333335d, 213.3333335d, 215.4444445d, 217.3333335d, 218.1111115d, 220.3333335d, 221.0d, 222.1111115d, 222.8888889d, 224.8888889d, 226.6666667d, 228.5555556d, 229.3333335d, 231.5555556d, 232.2222225d, 233.3333335d, 234.1111115d, 236.1111115d, 237.8888889d, 240.0d, 240.7777778d, 243.0d, 243.6666667d, 244.7777778d, 245.8888889d, 247.5555556d, 249.3333335d, 251.4444445d, 253.3333335d, 255.5555556d, 256.2222225d, 257.3333335d, 258.1111115d, 260.1111115d, 261.8888889d, 264.0d, 265.8888889d, 266.6666667d, 267.3333335d, 268.4444445d, 269.2222225d, 270.0d, 271.2222225d, 273.0d, 275.1111115d, 277.0d, 277.7777778d, 280.0d, 281.1111115d, 281.8888889d, 283.8888889d, 285.6666667d, 287.7777778d, 289.6666667d, 290.7777778d, 292.6666667d, 293.3333335d, 294.1111115d, 296.1111115d, 297.8888889d, 300.0d, 301.8888889d, 302.6666667d, 304.8888889d, 305.5555556d, 306.6722225d, 308.6666667d, 310.4444445d, 312.5555556d, 314.4444445d, 315.2222225d, 317.4444445d, 318.1111115d, 319.2222225d, 320.0d, 321.7777778d, 323.8888889d, 325.7777778d, 326.5555556d, 328.7777778d, 329.4444445d, 330.0d, 330.5555556d, 331.3333335d, 333.3333335d, 335.4444445d, 337.3333335d, 338.1111115d, 340.3333335d, 341.0d, 342.1111115d, 342.8888889d, 344.8888889d, 346.6666667d, 348.5555556d, 349.3333335d, 351.5555556d, 352.2222225d, 353.3333335d, 354.1111115d, 356.1111115d, 357.8888889d}[this.f797l - 1] + 5.555555555555556E-4d;
                lVar = lVar3;
                mVar = mVar2;
                int i10 = (int) (d12 / 30.0d);
                textView44.setText(A.a.D(textView43, context.getResources().getStringArray(R.array.sign_san)[i10] + str6 + m.u0(m.I0(d12, 30)), context, R.array.planets)[bVar.f719c[i10]]);
                h2 = h4;
                d2 = 30.0d;
            } else {
                lVar = lVar3;
                mVar = mVar2;
                StringBuilder sb3 = new StringBuilder();
                sb3.append(context.getResources().getStringArray(R.array.sign_san)[h4.j()]);
                sb3.append(str6);
                h2 = h4;
                if (((C0013e0) h2.f440d).f834a == -1.0d) {
                    h2.a();
                }
                sb3.append(m.u0(m.I0(((N1) ((o) h2.f442f).f27e).f537b, 30)));
                textView43.setText(sb3.toString());
                String[] stringArray = context.getResources().getStringArray(R.array.planets);
                int[] iArr = bVar.f719c;
                if (((C0013e0) h2.f440d).f834a == -1.0d) {
                    h2.a();
                }
                d2 = 30.0d;
                textView44.setText(stringArray[iArr[(int) (((N1) ((o) h2.f442f).f27e).f537b / 30.0d)]]);
            }
            textView46.setText(A.a.D(textView45, context.getResources().getStringArray(R.array.sign_san)[(int) (h2.v(1) / d2)], context, R.array.planets)[bVar.f719c[(int) (h2.v(1) / d2)]]);
            textView38.setText(context.getResources().getStringArray(R.array.stars)[h2.k()] + "," + String.valueOf(m.g0(h2.v(1)) + 1));
        } else {
            textView2 = textView22;
            obj = obj3;
            obj2 = obj4;
            str = "-";
            mVar = mVar2;
            textView = textView19;
            str2 = " ";
            view = view2;
            lVar = lVar3;
            h2 = h3;
        }
        StringBuilder sb4 = new StringBuilder("Ends:   ");
        m mVar3 = mVar;
        sb4.append(mVar3.k(h2.v0(1)));
        ((TextView) view.findViewById(R.id.PDStarEnd)).setText(sb4.toString());
        ((TextView) view.findViewById(R.id.PDthithiEnd)).setText("Ends:   " + mVar3.k(h2.x0(1)));
        ((TextView) view.findViewById(R.id.PDkarnaEnd)).setText("Ends:   " + mVar3.k(h2.t0(1)));
        ((TextView) view.findViewById(R.id.PDyogaEnd)).setText("Ends:   " + mVar3.k(h2.z0(1)));
        if (mVar3.Q("ThithLordBySanjaRath")) {
            str3 = context.getResources().getStringArray(R.array.thithiLordSanjayRath)[h2.T()];
            textView3 = textView;
        } else {
            textView3 = textView;
            str3 = context.getResources().getStringArray(R.array.thithiLord)[h2.T()];
        }
        textView3.setText(str3);
        TextView textView47 = textView25;
        TextView textView48 = textView23;
        String[] D2 = A.a.D(textView48, A.a.D(textView24, A.a.D(textView47, A.a.D(textView26, A.a.D(textView28, A.a.D(textView32, A.a.D(textView30, A.a.D(textView29, A.a.D(textView33, A.a.D(textView31, A.a.D(textView34, A.a.D(textView2, A.a.D(textView35, context.getResources().getStringArray(R.array.thithiDeity)[h2.T()], context, R.array.yogaLord)[h2.e0()], context, R.array.yogaDeity)[h2.e0()], context, R.array.nakshatraDeity)[h2.k()], context, R.array.nakshatraLord)[h2.k()], context, R.array.karnaLord)[h2.p()], context, R.array.karnaDeity)[h2.p()], context, R.array.thithi)[h2.T()], context, R.array.karna)[h2.p()], context, R.array.dailyyoga)[h2.e0()], context, R.array.day)[h2.c0()], context, R.array.swara)[h2.k()], context, R.array.planets)[h2.n()], context, R.array.samvathsara);
        C0010d0 d0Var = (C0010d0) obj;
        int i11 = d0Var.g.f1312c;
        if (d0Var.g.f1313d - h2.w() < 0) {
            i11--;
        }
        ((m) obj2).getClass();
        textView17.setText(A.a.D(textView18, A.a.D(textView20, A.a.D(textView21, D2[m.J0(i11 - 1987, 60)], context, R.array.lunarmonth)[h2.w()], context, R.array.sign_san)[(int) (h2.v(0) / 30.0d)], context, R.array.ruthu)[h2.w() / 2]);
        int k2 = h2.k();
        int T2 = h2.T();
        int i12 = k2 < 5 ? 0 : k2 < 11 ? 1 : k2 < 16 ? 2 : k2 < 21 ? 3 : 4;
        if (T2 >= 15) {
            i12 = 4 - i12;
        }
        String[] D3 = A.a.D(textView4, context.getResources().getStringArray(R.array.pakshi)[i12], context, R.array.activity);
        double d13 = lVar.f1315f;
        int c02 = h2.c0();
        String str8 = "Ends:   ";
        m mVar4 = mVar3;
        int[] iArr2 = {0, 4, 2, 3, 1};
        String str9 = str2;
        int[] iArr3 = {0, 3, 4, 1, 2};
        int[] iArr4 = new int[2];
        iArr4[1] = 5;
        iArr4[0] = 7;
        Class cls = Integer.TYPE;
        int[][] iArr5 = (int[][]) Array.newInstance(cls, iArr4);
        View view5 = view;
        int[] iArr6 = new int[2];
        iArr6[1] = 5;
        iArr6[0] = 7;
        int[][] iArr7 = (int[][]) Array.newInstance(cls, iArr6);
        Context context3 = context;
        l lVar4 = lVar;
        int[][] iArr8 = {new int[]{3, 4, 0, 1, 2}, new int[]{2, 3, 4, 0, 1}, new int[]{3, 4, 0, 1, 2}, new int[]{2, 3, 4, 0, 1}, new int[]{1, 2, 3, 4, 0}, new int[]{0, 1, 2, 3, 4}, new int[]{4, 0, 1, 2, 3}};
        int i13 = i12;
        String[] strArr = D3;
        int[][] iArr9 = {new int[]{1, 0, 4, 3, 2}, new int[]{2, 1, 0, 4, 3}, new int[]{1, 0, 4, 3, 2}, new int[]{2, 1, 0, 4, 3}, new int[]{3, 2, 1, 0, 4}, new int[]{4, 3, 2, 1, 0}, new int[]{0, 4, 3, 2, 1}};
        int i14 = c02;
        int[][] iArr10 = {new int[]{1, 3, 0, 2, 4}, new int[]{4, 1, 3, 0, 2}, new int[]{1, 3, 0, 2, 4}, new int[]{3, 0, 2, 4, 1}, new int[]{0, 2, 4, 1, 3}, new int[]{2, 4, 1, 3, 0}, new int[]{4, 1, 3, 0, 2}};
        double d14 = d13;
        int[][] iArr11 = {new int[]{1, 0, 4, 3, 2}, new int[]{4, 3, 2, 1, 0}, new int[]{1, 0, 4, 3, 2}, new int[]{2, 1, 0, 4, 3}, new int[]{3, 2, 1, 0, 4}, new int[]{0, 4, 3, 2, 1}, new int[]{4, 3, 2, 1, 0}};
        double R2 = h2.R();
        double S = h2.S();
        double K2 = h2.K();
        if (h2.T() >= 15) {
            System.arraycopy(iArr10, 0, iArr5, 0, 7);
            System.arraycopy(iArr11, 0, iArr7, 0, 7);
            System.arraycopy(new int[]{0, 2, 1, 4, 3}, 0, iArr3, 0, 5);
            System.arraycopy(new int[]{0, 1, 3, 2, 4}, 0, iArr2, 0, 5);
        } else {
            System.arraycopy(iArr8, 0, iArr5, 0, 7);
            System.arraycopy(iArr9, 0, iArr7, 0, 7);
        }
        m mVar5 = (m) obj2;
        if (d14 <= R2 || d14 >= S) {
            mVar5.getClass();
            i2 = iArr2[m.J0(iArr7[i14][i13] + ((int) (m.I0(d14 - S, 12) / (((K2 + 24.0d) - S) / 5.0d))), 5)];
        } else {
            i2 = iArr3[A.a.j(iArr5[i14][i13], (int) ((d14 - R2) / ((S - R2) / 5.0d)), mVar5, 5)];
        }
        textView5.setText(strArr[i2]);
        textView6.setText(m.u0(h2.g()));
        textView7.setText(String.format(Locale.US, "%.2f", new Object[]{Double.valueOf(h2.o())}));
        textView8.setText(m.v0(h2.R()));
        textView9.setText(m.v0(h2.S()));
        textView10.setText(context3.getResources().getStringArray(R.array.dagdha)[h2.T()]);
        double[] O2 = h2.O();
        textView14.setText(m.v0(O2[0]) + " to " + m.v0(O2[1]));
        double[] l2 = h2.l();
        textView15.setText(m.v0(l2[0]) + " to " + m.v0(l2[1]));
        double[] d02 = h2.d0();
        textView16.setText(m.v0(d02[0]) + " to " + m.v0(d02[1]));
        double S2 = ((24.0d - (h2.S() - h2.R())) * 48.0d) / 12.0d;
        double R3 = h2.R() - ((2.0d * S2) / 60.0d);
        double[] dArr = {R3, (S2 / 60.0d) + R3};
        textView27.setText(m.v0(dArr[0]) + " to " + m.v0(dArr[1]));
        String[] stringArray2 = context3.getResources().getStringArray(R.array.gunatatva);
        int[] iArr12 = {0, 0, 2, 1, 0, 1, 2};
        double d15 = ((C0010d0) obj).g.f1315f;
        int c03 = h2.c0();
        double K3 = ((h2.K() + 24.0d) - h2.R()) / 16.0d;
        if (d15 < h2.R()) {
            d15 += 24.0d;
        }
        ((m) obj2).getClass();
        textView11.setText(stringArray2[m.J0(((int) ((d15 - h2.R()) / K3)) + iArr12[c03], 3)]);
        double[] i15 = h2.i(lVar4.f1315f);
        String string = context3.getResources().getString(R.string.arohana);
        if (((int) i15[0]) < 0) {
            string = context3.getResources().getString(R.string.avarohana);
        }
        String string2 = context3.getResources().getString(R.string.arohana);
        if (((int) i15[2]) < 0) {
            string = context3.getResources().getString(R.string.avarohana);
        }
        String str10 = str;
        StringBuilder c5 = f.c(string, str10);
        c5.append(context3.getResources().getStringArray(R.array.tatva)[Math.abs((int) i15[0])]);
        textView12.setText(c5.toString());
        textView13.setText(string2 + str10 + context3.getResources().getStringArray(R.array.tatva)[Math.abs((int) i15[2])]);
        View view6 = view5;
        int k3 = h2.k();
        double v2 = h2.v(1);
        Context context4 = context3;
        int i16 = new C0003b(context4).f713E[m.J0(k3, 9)];
        double I02 = ((800.0d - m.I0(v2 * 60.0d, 800)) * ((double) new int[]{6, 10, 7, 17, 16, 20, 19, 18, 7}[i16])) / 800.0d;
        int i17 = (int) I02;
        double d16 = (I02 - ((double) i17)) * 12.0d;
        int i18 = (int) d16;
        StringBuilder sb5 = new StringBuilder();
        sb5.append(context4.getResources().getStringArray(R.array.planets)[i16]);
        String str11 = str9;
        sb5.append(str11);
        sb5.append(String.valueOf(i17));
        sb5.append(context4.getResources().getString(R.string.years));
        sb5.append(str11);
        sb5.append(String.valueOf(i18));
        sb5.append(context4.getResources().getString(R.string.months));
        sb5.append(str11);
        sb5.append(String.valueOf((int) ((d16 - ((double) i18)) * 30.0d)));
        sb5.append(context4.getResources().getString(R.string.days));
        ((TextView) view6.findViewById(R.id.dashapending)).setText(sb5.toString());
        if (!this.f798m) {
            TextView textView49 = (TextView) view6.findViewById(R.id.PDNextyoga);
            TextView textView50 = (TextView) view6.findViewById(R.id.PDNextyogaEnd);
            TextView textView51 = (TextView) view6.findViewById(R.id.PDNextkarna);
            TextView textView52 = (TextView) view6.findViewById(R.id.PDNextkarnaEnd);
            String[] stringArray3 = context4.getResources().getStringArray(R.array.stars);
            ((m) obj2).getClass();
            ((TextView) view6.findViewById(R.id.PDNextStar)).setText(stringArray3[m.J0(h2.k() + 1, 27)]);
            String str12 = str8;
            StringBuilder sb6 = new StringBuilder(str12);
            m mVar6 = mVar4;
            sb6.append(mVar6.k(h2.v0(2)));
            ((TextView) view6.findViewById(R.id.PDNextStarEnd)).setText(sb6.toString());
            String[] stringArray4 = context4.getResources().getStringArray(R.array.thithi);
            ((m) obj2).getClass();
            ((TextView) view6.findViewById(R.id.PDNextthithi)).setText(stringArray4[(int) (m.I0(((double) (h2.T() + 1)) * 12.0d, 360) / 12.0d)]);
            ((TextView) view6.findViewById(R.id.PDNextthithiEnd)).setText(str12 + mVar6.k(h2.x0(2)));
            String[] stringArray5 = context4.getResources().getStringArray(R.array.karna);
            double v3 = h2.v(1) - h2.v(0);
            ((m) obj2).getClass();
            int J02 = m.J0(((int) (m.I0(v3, 360) / 6.0d)) + 1, 60);
            textView51.setText(stringArray5[J02 == 0 ? 10 : J02 >= 57 ? J02 - 50 : m.J0(J02 - 1, 7)]);
            textView52.setText(str12 + mVar6.k(h2.t0(2)));
            String[] stringArray6 = context4.getResources().getStringArray(R.array.dailyyoga);
            ((m) obj2).getClass();
            textView49.setText(stringArray6[m.J0(h2.e0() + 1, 27)]);
            textView50.setText(str12 + mVar6.k(h2.z0(2)));
        }
        return view6;
    }
}
