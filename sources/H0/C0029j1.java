package H0;

import A0.o;
import C0.c;
import C0.e;
import C0.m;
import C0.s;
import I0.l;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Point;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import com.guruvashishta.brahmaved.R;
import java.lang.reflect.Array;
import java.util.Locale;
import java.util.Objects;

/* renamed from: H0.j1  reason: case insensitive filesystem */
public class C0029j1 extends Fragment {

    /* renamed from: c  reason: collision with root package name */
    public m f914c;

    /* renamed from: d  reason: collision with root package name */
    public C0003b f915d;

    /* renamed from: f  reason: collision with root package name */
    public C0026i1 f916f;
    public Context g;

    /* renamed from: i  reason: collision with root package name */
    public double f917i;

    /* JADX WARNING: type inference failed for: r13v2, types: [H0.i1, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r7v3, types: [java.lang.Object, C0.c] */
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        String str;
        int i2;
        int i3;
        Point point;
        C0012e eVar;
        int i4;
        char c3;
        int[] iArr;
        C0009d dVar;
        Resources resources;
        int i5;
        int i6;
        String str2;
        int[] iArr2;
        View view;
        int i7;
        boolean z2;
        int i8;
        s sVar;
        C0029j1 j1Var = this;
        j1Var.f914c = new m(getContext());
        j1Var.f915d = new C0003b(getContext());
        ? obj = new Object();
        j1Var.f916f = obj;
        obj.f887a = getArguments().getInt("day");
        j1Var.f916f.f888b = getArguments().getInt("month");
        j1Var.f916f.f889c = getArguments().getInt("year");
        j1Var.f916f.f891e = getArguments().getInt("hour");
        j1Var.f916f.f892f = getArguments().getInt("minute");
        j1Var.f916f.g = getArguments().getInt("second");
        j1Var.f916f.f893h = getArguments().getDouble("placeLongitude");
        j1Var.f916f.f894i = getArguments().getDouble("placeLatitude");
        j1Var.f916f.f895j = getArguments().getDouble("timezone");
        j1Var.f916f.f896k = getArguments().getDouble("dst");
        j1Var.f916f.f899o = getArguments().getString("filename");
        j1Var.f916f.f890d = getArguments().getInt("prashna");
        String str3 = j1Var.f916f.f899o;
        if (str3 == null || str3.isEmpty()) {
            j1Var.f916f.f897l = 0.0d;
        } else {
            C0026i1 i1Var = j1Var.f916f;
            i1Var.f897l = j1Var.f914c.P(i1Var.f899o);
        }
        if (j1Var.f916f.f897l > 1.0d) {
            l lVar = new l();
            lVar.j(j1Var.f916f.f897l);
            C0026i1 i1Var2 = j1Var.f916f;
            i1Var2.f887a = lVar.f1314e;
            i1Var2.f888b = lVar.f1313d;
            i1Var2.f889c = lVar.f1312c;
            double d2 = lVar.f1315f;
            int i9 = (int) d2;
            double d3 = (d2 - ((double) i9)) * 60.0d;
            int i10 = (int) d3;
            i1Var2.f891e = i9;
            i1Var2.f892f = i10;
            i1Var2.g = (int) ((d3 - ((double) i10)) * 60.0d);
        }
        if (j1Var.f916f.f890d != -1) {
            j1Var.f917i = new double[]{0.0d, 0.777777778d, 3.0d, 3.666666667d, 4.777777778d, 5.555555556d, 7.555555556d, 9.333333333d, 11.44444445d, 13.33333335d, 15.55555556d, 16.22222225d, 17.33333335d, 18.11111115d, 20.11111115d, 21.88888889d, 24.0d, 25.88888889d, 26.66666667d, 27.33333335d, 28.44444445d, 29.22222225d, 30.0d, 31.22222225d, 33.0d, 35.11111115d, 37.00000001d, 37.77777778d, 40.0d, 41.11111115d, 41.88888889d, 43.88888889d, 45.66666667d, 47.77777778d, 49.66666667d, 50.44444445d, 52.66666667d, 53.33333335d, 54.11111115d, 56.11111115d, 57.88888889d, 60.0d, 61.88888889d, 62.66666667d, 64.88888889d, 65.55555556d, 66.66666667d, 68.66666667d, 70.44444445d, 72.55555556d, 74.44444445d, 75.22222225d, 77.44444445d, 78.11111115d, 79.22222225d, 80.0d, 81.77777778d, 83.88888889d, 85.77777778d, 86.55555556d, 88.7778d, 89.44444445d, 90.0d, 90.55555556d, 91.33333335d, 93.33333335d, 95.44444445d, 97.33333335d, 98.11111115d, 100.3333335d, 101.0d, 102.1111115d, 102.8888889d, 104.8888889d, 106.6666667d, 108.5558335d, 109.3333335d, 111.5555556d, 112.2222225d, 113.3333335d, 114.1111115d, 116.1111115d, 117.8888889d, 120.0d, 120.7777778d, 123.0d, 123.6666667d, 124.7777778d, 125.5555556d, 127.5555556d, 129.3333335d, 131.4444445d, 133.3333335d, 135.5555556d, 136.2222225d, 137.3333335d, 138.1111115d, 140.1111115d, 141.8888889d, 144.0d, 145.8888889d, 146.6666667d, 147.3333335d, 148.4444445d, 149.2222225d, 150.0d, 151.2222225d, 153.0d, 155.1111115d, 157.0d, 157.7777778d, 160.0d, 161.1111115d, 161.8888889d, 163.8888889d, 165.6666667d, 167.7777778d, 169.6666667d, 170.4444445d, 172.6666667d, 173.3333335d, 174.1111115d, 176.1111115d, 177.8888889d, 180.0d, 181.8888889d, 182.6666667d, 184.8888889d, 185.5555556d, 186.6666667d, 188.6666667d, 190.4444445d, 192.5555556d, 194.4444445d, 195.2222225d, 197.4444445d, 198.1111115d, 199.2222225d, 200.0d, 201.7777778d, 203.8888889d, 205.7777778d, 206.5555556d, 208.7777778d, 209.4444445d, 210.0d, 210.5555556d, 211.3333335d, 213.3333335d, 215.4444445d, 217.3333335d, 218.1111115d, 220.3333335d, 221.0d, 222.1111115d, 222.8888889d, 224.8888889d, 226.6666667d, 228.5555556d, 229.3333335d, 231.5555556d, 232.2222225d, 233.3333335d, 234.1111115d, 236.1111115d, 237.8888889d, 240.0d, 240.7777778d, 243.0d, 243.6666667d, 244.7777778d, 245.8888889d, 247.5555556d, 249.3333335d, 251.4444445d, 253.3333335d, 255.5555556d, 256.2222225d, 257.3333335d, 258.1111115d, 260.1111115d, 261.8888889d, 264.0d, 265.8888889d, 266.6666667d, 267.3333335d, 268.4444445d, 269.2222225d, 270.0d, 271.2222225d, 273.0d, 275.1111115d, 277.0d, 277.7777778d, 280.0d, 281.1111115d, 281.8888889d, 283.8888889d, 285.6666667d, 287.7777778d, 289.6666667d, 290.7777778d, 292.6666667d, 293.3333335d, 294.1111115d, 296.1111115d, 297.8888889d, 300.0d, 301.8888889d, 302.6666667d, 304.8888889d, 305.5555556d, 306.6722225d, 308.6666667d, 310.4444445d, 312.5555556d, 314.4444445d, 315.2222225d, 317.4444445d, 318.1111115d, 319.2222225d, 320.0d, 321.7777778d, 323.8888889d, 325.7777778d, 326.5555556d, 328.7777778d, 329.4444445d, 330.0d, 330.5555556d, 331.3333335d, 333.3333335d, 335.4444445d, 337.3333335d, 338.1111115d, 340.3333335d, 341.0d, 342.1111115d, 342.8888889d, 344.8888889d, 346.6666667d, 348.5555556d, 349.3333335d, 351.5555556d, 352.2222225d, 353.3333335d, 354.1111115d, 356.1111115d, 357.8888889d}[j1Var.f916f.f890d - 1];
        }
        j1Var.g = getContext();
        C0026i1 i1Var3 = j1Var.f916f;
        double d4 = (((double) i1Var3.g) / 3600.0d) + (((double) i1Var3.f892f) / 60.0d) + ((double) i1Var3.f891e);
        C0026i1 i1Var4 = j1Var.f916f;
        i1Var3.n = new l(i1Var4.f889c, i1Var4.f888b, i1Var4.f887a, d4);
        C0026i1 i1Var5 = j1Var.f916f;
        Context context = j1Var.g;
        int i11 = i1Var5.f887a;
        int i12 = i1Var5.f888b;
        int i13 = i1Var5.f889c;
        int i14 = i1Var5.f891e;
        int i15 = i1Var5.f892f;
        i1Var5.f898m = new o(context, i11, i12, i13, i14, i15, i1Var5.g, i1Var5.f893h, i1Var5.f894i, i1Var5.f895j, i1Var5.f896k);
        j1Var.f916f.f898m.b();
        C0026i1 i1Var6 = j1Var.f916f;
        int i16 = 9;
        if (i1Var6.f890d != -1) {
            N1 n12 = (N1) i1Var6.f898m.f27e;
            n12.f537b = j1Var.f917i;
            double[] dArr = n12.f538c;
            Objects.requireNonNull(j1Var.f915d);
            dArr[9] = j1Var.f917i;
        }
        View inflate = layoutInflater.inflate(R.layout.chart_table_holder, (ViewGroup) null);
        Context context2 = getContext();
        double[] dArr2 = ((N1) j1Var.f916f.f898m.f27e).f538c;
        o oVar = new o();
        oVar.f25c = new C0003b(context2);
        ? obj2 = new Object();
        oVar.f26d = obj2;
        oVar.f27e = new e();
        oVar.f28f = new m(context2);
        oVar.f24b = context2;
        double[] dArr3 = new double[dArr2.length];
        obj2.f122c = dArr3;
        System.arraycopy(dArr2, 0, dArr3, 0, dArr2.length);
        obj2.f123d = new int[dArr2.length];
        for (int i17 = 0; i17 < dArr2.length; i17++) {
            ((int[]) ((c) oVar.f26d).f123d)[i17] = (int) (dArr2[i17] / 30.0d);
        }
        Point point2 = new Point();
        C0012e eVar2 = new C0012e(getContext(), 9);
        C0009d[] dVarArr = eVar2.f828d;
        getActivity().getWindowManager().getDefaultDisplay().getSize(point2);
        int i18 = 0;
        int i19 = 0;
        while (true) {
            str = "%";
            if (i18 >= i16) {
                break;
            }
            e eVar3 = (e) oVar.f27e;
            eVar3.f128f = new int[16];
            s sVar2 = new s((Context) oVar.f24b);
            c cVar = (c) oVar.f26d;
            double[] x2 = sVar2.x(((double[]) cVar.f122c)[i18]);
            String str4 = "%2.2f";
            int i20 = 0;
            int i21 = 0;
            while (true) {
                if (i20 >= 23) {
                    point = point2;
                    eVar = eVar2;
                    i4 = 16;
                    c3 = 1;
                    break;
                }
                double d5 = x2[i20];
                double[] dArr4 = x2;
                c3 = 1;
                int i22 = i21 + 1;
                point = point2;
                eVar = eVar2;
                ((int[]) eVar3.f128f)[i21] = (int) (d5 / 30.0d);
                i4 = 16;
                if (i22 == 16) {
                    break;
                }
                i20++;
                i21 = i22;
                x2 = dArr4;
                point2 = point;
                eVar2 = eVar;
            }
            m mVar = (m) oVar.f28f;
            boolean Q2 = mVar.Q("VIMSHOPAKA_PLANET_REL_SPECIFIC_TO_DIV");
            int[] iArr3 = new int[2];
            iArr3[c3] = 9;
            iArr3[0] = i4;
            eVar3.f127d = (int[][]) Array.newInstance(Integer.TYPE, iArr3);
            int i23 = 0;
            while (i23 < i4) {
                e eVar4 = eVar3;
                if (Q2) {
                    double[] A2 = sVar2.A((double[]) cVar.f122c, i23);
                    int[] iArr4 = new int[A2.length];
                    z2 = Q2;
                    int i24 = 0;
                    while (i24 < A2.length) {
                        iArr4[i24] = (int) (A2[i24] / 30.0d);
                        i24++;
                        i19 = i19;
                        sVar2 = sVar2;
                    }
                    i8 = i19;
                    sVar = sVar2;
                    System.arraycopy(mVar.O(i18, iArr4), 0, ((int[][]) eVar4.f127d)[i23], 0, 9);
                } else {
                    z2 = Q2;
                    i8 = i19;
                    sVar = sVar2;
                    if (i23 == 0) {
                        System.arraycopy(mVar.O(i18, (int[]) cVar.f123d), 0, ((int[][]) eVar4.f127d)[i23], 0, 9);
                    } else {
                        int[][] iArr5 = (int[][]) eVar4.f127d;
                        int[] iArr6 = iArr5[0];
                        System.arraycopy(iArr6, 0, iArr5[i23], 0, iArr6.length);
                    }
                }
                i23++;
                i19 = i8;
                eVar3 = eVar4;
                Q2 = z2;
                sVar2 = sVar;
                i4 = 16;
            }
            int i25 = i19;
            e eVar5 = eVar3;
            int i26 = 6;
            float[] fArr = {6.0f, 2.0f, 4.0f, 5.0f, 2.0f, 1.0f};
            C0003b bVar = (C0003b) oVar.f25c;
            Objects.requireNonNull(bVar);
            int[] iArr7 = {0, 1, 2, 5, 7, 12};
            int i27 = 0;
            int i28 = 0;
            double d6 = 0.0d;
            while (true) {
                iArr = bVar.f719c;
                if (i27 >= i26) {
                    break;
                }
                int i29 = iArr7[i27];
                int i30 = iArr[((int[]) eVar5.f128f)[i29]];
                if (i18 == i30) {
                    i7 = i27;
                    d6 += (double) fArr[i28];
                    i28++;
                } else {
                    i7 = i27;
                    i28++;
                    d6 = oVar.h(((int[][]) eVar5.f127d)[i29][i30], fArr[i28]) + d6;
                }
                i27 = i7 + 1;
                i26 = 6;
            }
            float[] fArr2 = {5.0f, 2.0f, 3.0f, 2.5f, 4.5f, 2.0f, 1.0f};
            int[] iArr8 = {0, 1, 2, 5, 7, 12, 4};
            int i31 = 0;
            int i32 = 0;
            double d7 = 0.0d;
            for (int i33 = 7; i31 < i33; i33 = 7) {
                int i34 = iArr8[i31];
                int[] iArr9 = iArr8;
                int i35 = iArr[((int[]) eVar5.f128f)[i34]];
                if (i18 == i35) {
                    d7 += (double) fArr2[i32];
                    i32++;
                    view = inflate;
                } else {
                    view = inflate;
                    i32++;
                    d7 = oVar.h(((int[][]) eVar5.f127d)[i34][i35], fArr2[i32]) + d7;
                }
                i31++;
                iArr8 = iArr9;
                inflate = view;
            }
            View view2 = inflate;
            float[] fArr3 = {3.0f, 1.5f, 1.5f, 1.5f, 1.5f, 1.5f, 1.5f, 1.5f, 1.5f, 5.0f};
            int[] iArr10 = {0, 1, 2, 5, 7, 12, 4, 6, 8, 15};
            int i36 = 0;
            int i37 = 0;
            double d8 = 0.0d;
            for (int i38 = 10; i36 < i38; i38 = 10) {
                String str5 = str4;
                int i39 = iArr10[i36];
                int i40 = iArr[((int[]) eVar5.f128f)[i39]];
                if (i18 == i40) {
                    str2 = str5;
                    iArr2 = iArr10;
                    d8 += (double) fArr3[i37];
                    i37++;
                } else {
                    str2 = str5;
                    iArr2 = iArr10;
                    i37++;
                    d8 = oVar.h(((int[][]) eVar5.f127d)[i39][i40], fArr3[i37]) + d8;
                }
                i36++;
                iArr10 = iArr2;
                str4 = str2;
            }
            String str6 = str4;
            float[] fArr4 = {3.5f, 1.0f, 1.0f, 3.0f, 0.5f, 1.0f, 0.5f, 0.5f, 2.0f, 4.0f, 0.5f, 0.5f, 0.5f, 0.5f, 0.5f, 0.5f};
            int[] iArr11 = {0, 1, 2, 5, 7, 12, 4, 6, 8, 15, 3, 9, 10, 11, 13, 14};
            int i41 = 0;
            int i42 = 0;
            double d9 = 0.0d;
            for (int i43 = 16; i41 < i43; i43 = 16) {
                int i44 = iArr11[i41];
                int i45 = iArr[((int[]) eVar5.f128f)[i44]];
                int[] iArr12 = iArr11;
                if (i18 == i45) {
                    i6 = 1;
                    d9 += (double) fArr4[i42];
                    i42++;
                } else {
                    i6 = 1;
                    i42++;
                    d9 = oVar.h(((int[][]) eVar5.f127d)[i44][i45], fArr4[i42]) + d9;
                }
                i41 += i6;
                iArr11 = iArr12;
            }
            double d10 = new double[]{d6, d7, d8, d9}[0];
            m mVar2 = j1Var.f914c;
            double d11 = ((double) 1) * d10;
            int i46 = (int) (((double) j1Var.f915d.f725j) * d11);
            mVar2.getClass();
            if (i25 < i46) {
                m mVar3 = j1Var.f914c;
                i25 = (int) (((double) j1Var.f915d.f725j) * d11);
                mVar3.getClass();
            }
            C0009d dVar2 = dVarArr[i18];
            int i47 = j1Var.f915d.f725j;
            j1Var.f914c.getClass();
            dVar2.f815e = (double) ((i47 * 5) + ((int) (d11 * ((double) i47))));
            dVarArr[i18].f813c = String.format(Locale.US, str6, new Object[]{Double.valueOf(d10)}).concat(str);
            dVarArr[i18].f812b = getResources().getStringArray(R.array.planets_shortform)[i18];
            dVarArr[i18].g = getResources().getColor(R.color.BLACK, (Resources.Theme) null);
            dVarArr[i18].f816f = getResources().getColor(R.color.WHITE, (Resources.Theme) null);
            if (d10 >= 15.0d) {
                dVarArr[i18].f817h = getResources().getColor(R.color.DarkGreen, (Resources.Theme) null);
            } else {
                if (d10 >= 10.0d) {
                    dVar = dVarArr[i18];
                    resources = getResources();
                    i5 = R.color.GREEN;
                } else if (d10 >= 5.0d) {
                    dVar = dVarArr[i18];
                    resources = getResources();
                    i5 = R.color.RED;
                } else {
                    dVar = dVarArr[i18];
                    resources = getResources();
                    i5 = R.color.DARKRED;
                }
                dVar.f817h = resources.getColor(i5, (Resources.Theme) null);
            }
            i18++;
            i19 = i25;
            point2 = point;
            eVar2 = eVar;
            inflate = view2;
            i16 = 9;
        }
        int i48 = i19;
        Point point3 = point2;
        C0012e eVar6 = eVar2;
        eVar6.e(getResources().getString(R.string.vimshopakabala), (double) point3.x, (int) getResources().getDimension(R.dimen.dp10));
        eVar6.draw(new Canvas(Bitmap.createBitmap(10, 10, Bitmap.Config.ARGB_8888)));
        View view3 = inflate;
        LinearLayout linearLayout = (LinearLayout) view3.findViewById(R.id.chart);
        linearLayout.setVisibility(0);
        linearLayout.removeAllViews();
        C0003b bVar2 = j1Var.f915d;
        m mVar4 = j1Var.f914c;
        int i49 = (bVar2.f724i * 3) + (bVar2.f729o * 2) + bVar2.f732r;
        mVar4.getClass();
        linearLayout.addView(eVar6, point3.x, i49 + (bVar2.f725j * 5) + i48);
        double[] d12 = j1Var.f916f.f898m.d();
        Context context3 = j1Var.g;
        C0026i1 i1Var7 = j1Var.f916f;
        l lVar2 = i1Var7.n;
        double d13 = i1Var7.f893h;
        double d14 = i1Var7.f894i;
        double d15 = i1Var7.f895j;
        String str7 = "%2.2f";
        double d16 = i1Var7.f896k;
        N1 n13 = (N1) i1Var7.f898m.f27e;
        View view4 = view3;
        U1 u12 = new U1(context3, lVar2, d13, d14, d15, d16, n13.f538c, n13.f539d, d12);
        C0003b bVar3 = u12.f626c;
        C0012e eVar7 = new C0012e(j1Var.g, 7);
        C0009d[] dVarArr2 = eVar7.f828d;
        int i50 = 0;
        int i51 = 0;
        for (int i52 = 7; i51 < i52; i52 = 7) {
            double a3 = u12.a(i51) / bVar3.f714G[i51];
            m mVar5 = j1Var.f914c;
            double d17 = ((double) 10) * a3;
            int i53 = i51;
            int i54 = (int) (((double) j1Var.f915d.f725j) * d17);
            mVar5.getClass();
            if (i50 < i54) {
                m mVar6 = j1Var.f914c;
                i50 = (int) (((double) j1Var.f915d.f725j) * d17);
                mVar6.getClass();
            }
            C0009d dVar3 = dVarArr2[i53];
            int i55 = j1Var.f915d.f725j;
            int i56 = i50;
            j1Var.f914c.getClass();
            dVar3.f815e = (double) ((i55 * 5) + ((int) (d17 * ((double) i55))));
            C0009d dVar4 = dVarArr2[i53];
            Locale locale = Locale.US;
            int i57 = i53;
            String str8 = str7;
            dVar4.f814d = String.format(locale, str8, new Object[]{Double.valueOf(u12.a(i57))});
            dVarArr2[i57].f813c = String.format(locale, str8, new Object[]{Double.valueOf(a3)}).concat(str);
            C0009d dVar5 = dVarArr2[i57];
            String[] stringArray = getResources().getStringArray(R.array.Rank);
            double a4 = u12.a(i57) / bVar3.f714G[i57];
            String str9 = str;
            int i58 = 0;
            int i59 = 1;
            while (i58 < 7) {
                if (a4 < u12.a(i58) / bVar3.f714G[i58]) {
                    i3 = 1;
                    i59++;
                } else {
                    i3 = 1;
                }
                i58 += i3;
            }
            dVar5.f811a = stringArray[i59 - 1];
            dVarArr2[i57].f812b = getResources().getStringArray(R.array.planets)[i57];
            dVarArr2[i57].g = getResources().getColor(R.color.BLACK);
            dVarArr2[i57].f816f = getResources().getColor(R.color.WHITE);
            if (a3 >= 1.0d) {
                dVarArr2[i57].f817h = getResources().getColor(R.color.DarkGreen);
            } else {
                dVarArr2[i57].f817h = getResources().getColor(R.color.RED);
            }
            j1Var = this;
            i50 = i56;
            str7 = str8;
            str = str9;
            i51 = i57 + 1;
        }
        String str10 = str7;
        eVar7.e(getResources().getString(R.string.shadbala), (double) point3.x, -1);
        eVar7.draw(new Canvas(Bitmap.createBitmap(10, 10, Bitmap.Config.ARGB_8888)));
        C0003b bVar4 = this.f915d;
        m mVar7 = this.f914c;
        int i60 = (bVar4.f724i * 3) + (bVar4.f729o * 2) + bVar4.f732r;
        mVar7.getClass();
        int i61 = i60 + (bVar4.f725j * 5) + i50;
        View view5 = view4;
        LinearLayout linearLayout2 = (LinearLayout) view5.findViewById(R.id.chartAfterTable);
        linearLayout2.removeAllViews();
        linearLayout2.addView(eVar7, point3.x, i61);
        int i62 = 12;
        C0012e eVar8 = new C0012e(this.g, 12);
        C0009d[] dVarArr3 = eVar8.f828d;
        int i63 = 0;
        int i64 = 0;
        while (i63 < i62) {
            double c4 = u12.c(i63);
            m mVar8 = this.f914c;
            C0012e eVar9 = eVar8;
            double d18 = ((double) 2) * c4;
            int i65 = (int) (((double) this.f915d.f725j) * d18);
            mVar8.getClass();
            if (i64 < i65) {
                m mVar9 = this.f914c;
                i64 = (int) (((double) this.f915d.f725j) * d18);
                mVar9.getClass();
            }
            C0009d dVar6 = dVarArr3[i63];
            int i66 = this.f915d.f725j;
            int i67 = i64;
            LinearLayout linearLayout3 = linearLayout2;
            View view6 = view5;
            this.f914c.getClass();
            dVar6.f815e = (double) ((i66 * 5) + ((int) (d18 * ((double) i66))));
            dVarArr3[i63].f813c = String.format(Locale.US, str10, new Object[]{Double.valueOf(c4)});
            C0009d dVar7 = dVarArr3[i63];
            String[] stringArray2 = getResources().getStringArray(R.array.Rank);
            double c5 = u12.c(i63);
            int i68 = 0;
            int i69 = 1;
            while (i68 < 12) {
                if (c5 < u12.c(i68)) {
                    i2 = 1;
                    i69++;
                } else {
                    i2 = 1;
                }
                i68 += i2;
            }
            dVar7.f811a = stringArray2[i69 - 1];
            int i70 = i63 + 1;
            dVarArr3[i63].f812b = String.valueOf(i70);
            dVarArr3[i63].g = getResources().getColor(R.color.BLACK);
            dVarArr3[i63].f816f = getResources().getColor(R.color.BLACK);
            dVarArr3[i63].f817h = getResources().getColor(R.color.cream);
            i63 = i70;
            i62 = 12;
            i64 = i67;
            linearLayout2 = linearLayout3;
            view5 = view6;
            eVar8 = eVar9;
        }
        View view7 = view5;
        this.f914c.getClass();
        C0012e eVar10 = eVar8;
        eVar10.e(getResources().getString(R.string.bhavabala), (double) point3.x, this.f915d.f724i - 2);
        eVar10.draw(new Canvas(Bitmap.createBitmap(10, 10, Bitmap.Config.ARGB_8888)));
        C0003b bVar5 = this.f915d;
        m mVar10 = this.f914c;
        int i71 = (bVar5.f724i * 2) + (bVar5.f729o * 2) + bVar5.f732r;
        mVar10.getClass();
        linearLayout2.addView(eVar10, point3.x, i71 + (bVar5.f725j * 5) + i64);
        return view7;
    }
}
