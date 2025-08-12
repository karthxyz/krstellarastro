package H0;

import A0.o;
import C0.m;
import C0.s;
import I0.l;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.guruvashishta.brahmaved.R;
import java.lang.reflect.Array;
import java.util.Locale;
import java.util.Objects;

public class C0 extends Fragment {

    /* renamed from: c  reason: collision with root package name */
    public m f366c;

    /* renamed from: d  reason: collision with root package name */
    public View f367d;

    /* renamed from: f  reason: collision with root package name */
    public C0003b f368f;

    public final View f() {
        Resources resources;
        int i2;
        String str;
        R1 r12;
        Context context;
        String str2;
        s sVar;
        T1 t12;
        String str3;
        U1 u12;
        U1 u13;
        String str4;
        int i3;
        int i4;
        Resources resources2;
        int i5;
        C0 c02 = this;
        int i6 = getArguments().getInt("day");
        int i7 = getArguments().getInt("month");
        int i8 = getArguments().getInt("year");
        int i9 = getArguments().getInt("hour");
        int i10 = getArguments().getInt("minute");
        int i11 = getArguments().getInt("second");
        double d2 = getArguments().getDouble("placeLongitude");
        double d3 = getArguments().getDouble("placeLatitude");
        double d4 = getArguments().getDouble("timezone");
        double d5 = getArguments().getDouble("dst");
        getArguments().getInt("prashna");
        String string = getArguments().getString("filename");
        double P2 = (string == null || string.isEmpty()) ? 0.0d : c02.f366c.P(string);
        if (P2 > 1.0d) {
            l lVar = new l();
            lVar.j(P2);
            i6 = lVar.f1314e;
            i7 = lVar.f1313d;
            i8 = lVar.f1312c;
            double d6 = lVar.f1315f;
            int i12 = (int) d6;
            double d7 = (d6 - ((double) i12)) * 60.0d;
            int i13 = (int) d7;
            i10 = i13;
            int i14 = i12;
            i11 = (int) ((d7 - ((double) i13)) * 60.0d);
            i9 = i14;
        }
        o oVar = new o(getContext(), i6, i7, i8, i9, i10, i11, d2, d3, d4, d5);
        oVar.b();
        oVar.k();
        l lVar2 = new l(i8, i7, i6, (((double) i11) / 3600.0d) + (((double) i10) / 60.0d) + ((double) i9));
        C0041n1 n1Var = new C0041n1(getContext());
        int[] iArr = new int[2];
        iArr[1] = 1;
        iArr[0] = 23;
        Class<String> cls = String.class;
        n1Var.f1000o = (String[][]) Array.newInstance(cls, iArr);
        int i15 = 0;
        while (true) {
            String[][] strArr = n1Var.f1000o;
            if (i15 >= strArr.length) {
                break;
            }
            strArr[i15][0] = getResources().getStringArray(R.array.planetDetails)[i15];
            i15++;
        }
        n1Var.f988a = new int[]{(int) getResources().getDimension(R.dimen.dp140)};
        int[] iArr2 = new int[2];
        iArr2[1] = 10;
        iArr2[0] = 23;
        n1Var.f1001p = (String[][]) Array.newInstance(cls, iArr2);
        s sVar2 = new s(getContext());
        Context context2 = getContext();
        C0003b bVar = new C0003b(context2);
        double[] d8 = oVar.d();
        Context context3 = getContext();
        N1 n12 = (N1) oVar.f27e;
        U1 u14 = new U1(context3, lVar2, d2, d3, d4, d5, n12.f538c, n12.f539d, d8);
        R1 r13 = u14.f627d;
        T1 t13 = u14.g;
        String[] strArr2 = n1Var.f1001p[0];
        String[] stringArray = getResources().getStringArray(R.array.planets);
        Objects.requireNonNull(c02.f368f);
        strArr2[0] = stringArray[9];
        String[][] strArr3 = n1Var.f1001p;
        strArr3[1][0] = "-";
        strArr3[2][0] = "-";
        String[] strArr4 = strArr3[3];
        m mVar = c02.f366c;
        Context context4 = context2;
        double d9 = n12.f537b;
        mVar.getClass();
        strArr4[0] = m.w0(d9);
        String[][] strArr5 = n1Var.f1001p;
        strArr5[4][0] = "-";
        strArr5[5][0] = "-";
        N1 n13 = n12;
        strArr5[6][0] = getResources().getStringArray(R.array.sign)[(int) (n13.f537b / 30.0d)];
        n1Var.f1001p[7][0] = getResources().getStringArray(R.array.planets)[c02.f368f.f719c[(int) (n13.f537b / 30.0d)]];
        n1Var.f1001p[8][0] = getResources().getStringArray(R.array.bhavaDetails)[oVar.i(n13.f537b)];
        String[] strArr6 = n1Var.f1001p[9];
        String[] stringArray2 = getResources().getStringArray(R.array.stars);
        m mVar2 = c02.f366c;
        T1 t14 = t13;
        double d10 = n13.f537b;
        mVar2.getClass();
        strArr6[0] = stringArray2[m.e0(d10)];
        String[] strArr7 = n1Var.f1001p[10];
        String[] stringArray3 = getResources().getStringArray(R.array.padas);
        m mVar3 = c02.f366c;
        double d11 = n13.f537b;
        mVar3.getClass();
        strArr7[0] = stringArray3[m.g0(d11)];
        String[] strArr8 = n1Var.f1001p[11];
        String[] stringArray4 = getResources().getStringArray(R.array.planets);
        m mVar4 = c02.f366c;
        double d12 = n13.f537b;
        mVar4.getClass();
        strArr8[0] = stringArray4[m.L(d12)];
        String[] strArr9 = n1Var.f1001p[12];
        String[] stringArray5 = getResources().getStringArray(R.array.planets);
        m mVar5 = c02.f366c;
        double d13 = n13.f537b;
        mVar5.getClass();
        strArr9[0] = stringArray5[m.M(d13)];
        String[] strArr10 = n1Var.f1001p[13];
        String[] stringArray6 = getResources().getStringArray(R.array.shashtiamsa_deity);
        Objects.requireNonNull((C0003b) sVar2.f189a);
        char c3 = 0;
        strArr10[0] = stringArray6[sVar2.y(n13.f537b, 15)];
        n1Var.f1001p[14][0] = String.valueOf(sVar2.B(n13.f537b));
        n1Var.f1001p[15][0] = String.valueOf(6 - sVar2.B(n13.f537b));
        String[][] strArr11 = n1Var.f1001p;
        strArr11[16][0] = "-";
        strArr11[17][0] = "-";
        strArr11[18][0] = "-";
        strArr11[19][0] = getResources().getStringArray(R.array.planets)[c02.f366c.n0(n13.f537b, 0)];
        n1Var.f1001p[20][0] = getResources().getStringArray(R.array.planets)[c02.f366c.n0(n13.f537b, 1)];
        n1Var.f1001p[21][0] = getResources().getStringArray(R.array.planets)[c02.f366c.n0(n13.f537b, 2)];
        n1Var.f1001p[22][0] = "-";
        int[] iArr3 = null;
        int i16 = -1;
        int i17 = 1;
        while (true) {
            String[] strArr12 = n1Var.f1001p[c3];
            if (i17 < strArr12.length) {
                int i18 = i17 - 1;
                strArr12[i17] = getResources().getStringArray(R.array.planets)[i18];
                String[] strArr13 = n1Var.f1001p[1];
                if (n13.g[i18]) {
                    resources = getResources();
                    i2 = R.string.retro;
                } else {
                    resources = getResources();
                    i2 = R.string.direct;
                }
                strArr13[i17] = resources.getString(i2);
                String[] strArr14 = n1Var.f1001p[2];
                if (i18 < 7) {
                    if (n13.f541f[i18]) {
                        resources2 = getResources();
                        i5 = R.string.yes;
                    } else {
                        resources2 = getResources();
                        i5 = R.string.no;
                    }
                    str = resources2.getString(i5);
                } else {
                    str = "-";
                }
                strArr14[i17] = str;
                String[] strArr15 = n1Var.f1001p[3];
                m mVar6 = c02.f366c;
                double d14 = n13.f538c[i18];
                mVar6.getClass();
                strArr15[i17] = m.w0(d14);
                String[] strArr16 = n1Var.f1001p[4];
                m mVar7 = c02.f366c;
                double d15 = n13.f539d[i18];
                mVar7.getClass();
                strArr16[i17] = m.w0(d15);
                String[] strArr17 = n1Var.f1001p[5];
                m mVar8 = c02.f366c;
                double d16 = n13.f540e[i18];
                mVar8.getClass();
                strArr17[i17] = m.u0(d16);
                int i19 = i16;
                n1Var.f1001p[6][i17] = getResources().getStringArray(R.array.sign)[(int) (n13.f538c[i18] / 30.0d)];
                C0003b bVar2 = bVar;
                U1 u15 = u14;
                n1Var.f1001p[7][i17] = getResources().getStringArray(R.array.planets)[c02.f368f.f719c[(int) (n13.f538c[i18] / 30.0d)]];
                String[] strArr18 = n1Var.f1001p[8];
                String[] stringArray7 = getResources().getStringArray(R.array.bhavaDetails);
                double d17 = n13.f538c[i18];
                double d18 = n13.f539d[i18];
                strArr18[i17] = stringArray7[oVar.i(d17)];
                String[] strArr19 = n1Var.f1001p[9];
                String[] stringArray8 = getResources().getStringArray(R.array.stars);
                m mVar9 = c02.f366c;
                double d19 = n13.f538c[i18];
                mVar9.getClass();
                strArr19[i17] = stringArray8[m.e0(d19)];
                String[] strArr20 = n1Var.f1001p[10];
                String[] stringArray9 = getResources().getStringArray(R.array.padas);
                m mVar10 = c02.f366c;
                double d20 = n13.f538c[i18];
                mVar10.getClass();
                strArr20[i17] = stringArray9[m.g0(d20)];
                String[] strArr21 = n1Var.f1001p[11];
                String[] stringArray10 = getResources().getStringArray(R.array.planets);
                m mVar11 = c02.f366c;
                double d21 = n13.f538c[i18];
                mVar11.getClass();
                strArr21[i17] = stringArray10[m.L(d21)];
                String[] strArr22 = n1Var.f1001p[12];
                String[] stringArray11 = getResources().getStringArray(R.array.planets);
                m mVar12 = c02.f366c;
                double d22 = n13.f538c[i18];
                mVar12.getClass();
                strArr22[i17] = stringArray11[m.M(d22)];
                String[] strArr23 = n1Var.f1001p[13];
                String[] stringArray12 = getResources().getStringArray(R.array.shashtiamsa_deity);
                Objects.requireNonNull((C0003b) sVar2.f189a);
                strArr23[i17] = stringArray12[sVar2.y(n13.f538c[i18], 15)];
                n1Var.f1001p[14][i17] = String.valueOf(sVar2.B(n13.f538c[i18]));
                n1Var.f1001p[15][i17] = String.valueOf(6 - sVar2.B(n13.f538c[i18]));
                String[] strArr24 = n1Var.f1001p[16];
                if (i18 < 7) {
                    double d23 = n13.f538c[i18];
                    if (iArr3 == null || i19 != i18) {
                        context = context4;
                        int[] iArr4 = new int[16];
                        double[] x2 = new s(context).x(d23);
                        int i20 = 0;
                        int i21 = 0;
                        while (true) {
                            if (i20 >= 23) {
                                r12 = r13;
                                break;
                            }
                            int i22 = i21 + 1;
                            r12 = r13;
                            iArr4[i21] = (int) (x2[i20] / 30.0d);
                            if (i22 == 16) {
                                break;
                            }
                            i20++;
                            i21 = i22;
                            r13 = r12;
                        }
                        iArr3 = iArr4;
                        i19 = i18;
                    } else {
                        r12 = r13;
                        context = context4;
                    }
                    int[] iArr5 = {0, 1, 2, 5, 7, 12, 4, 6, 8, 15};
                    int i23 = 0;
                    int i24 = 0;
                    for (int i25 = 10; i23 < i25; i25 = 10) {
                        int i26 = iArr5[i23];
                        int i27 = bVar2.f720d[i18];
                        int i28 = iArr3[i26];
                        if (i27 == i28 || bVar2.f719c[i28] == i18 || bVar2.f721e[i18] == i28) {
                            i4 = 1;
                            i24++;
                        } else {
                            i4 = 1;
                        }
                        i23 += i4;
                    }
                    str2 = String.valueOf(i24);
                } else {
                    r12 = r13;
                    int[] iArr6 = iArr3;
                    context = context4;
                    str2 = "-";
                }
                strArr24[i17] = str2;
                String[] strArr25 = n1Var.f1001p[17];
                if (i18 < 7) {
                    Locale locale = Locale.US;
                    u12 = u15;
                    double e2 = u12.e(i18);
                    t12 = t14;
                    if (t12.f597b == null) {
                        u12.b(i18);
                    }
                    double[] dArr = t12.f597b[i18];
                    Objects.requireNonNull(r12);
                    if (dArr[0] == 0.0d) {
                        t12.f597b[i18][0] = u12.b(i18)[0];
                    }
                    sVar = sVar2;
                    str3 = String.format(locale, "%2.3f", new Object[]{Double.valueOf(Math.sqrt(t12.f597b[i18][0] * e2))});
                } else {
                    sVar = sVar2;
                    t12 = t14;
                    u12 = u15;
                    str3 = "-";
                }
                strArr25[i17] = str3;
                String[] strArr26 = n1Var.f1001p[18];
                if (i18 < 7) {
                    Locale locale2 = Locale.US;
                    double e3 = u12.e(i18);
                    if (t12.f597b == null) {
                        u12.b(i18);
                    }
                    double[] dArr2 = t12.f597b[i18];
                    Objects.requireNonNull(r12);
                    if (dArr2[0] == 0.0d) {
                        t12.f597b[i18][0] = u12.b(i18)[0];
                    }
                    u13 = u12;
                    str4 = String.format(locale2, "%2.3f", new Object[]{Double.valueOf(Math.sqrt((60.0d - e3) * (60.0d - t12.f597b[i18][0])))});
                } else {
                    u13 = u12;
                    str4 = "-";
                }
                strArr26[i17] = str4;
                C0003b bVar3 = bVar2;
                n1Var.f1001p[19][i17] = getResources().getStringArray(R.array.planets)[this.f366c.n0(n13.f538c[i18], 0)];
                int i29 = i19;
                n1Var.f1001p[20][i17] = getResources().getStringArray(R.array.planets)[this.f366c.n0(n13.f538c[i18], 1)];
                n1Var.f1001p[21][i17] = getResources().getStringArray(R.array.planets)[this.f366c.n0(n13.f538c[i18], 2)];
                String[] strArr27 = n1Var.f1001p[22];
                String[] stringArray13 = getResources().getStringArray(R.array.grahaSamaya);
                m mVar13 = this.f366c;
                int i30 = (int) (n13.f538c[i18] / 30.0d);
                Context context5 = context;
                int i31 = (int) (n13.f537b / 30.0d);
                if (i18 < 9) {
                    i3 = m.J0(((C0003b) mVar13.f145b).F[i18] * (i30 + 1 + i31) * 2, 27);
                } else {
                    mVar13.getClass();
                    i3 = -1;
                }
                strArr27[i17] = stringArray13[i3];
                i17++;
                c02 = this;
                context4 = context5;
                sVar2 = sVar;
                i16 = i29;
                bVar = bVar3;
                u14 = u13;
                c3 = 0;
                t14 = t12;
                r13 = r12;
            } else {
                C0 c03 = c02;
                n1Var.g = new int[]{(int) getResources().getDimension(R.dimen.dp140)};
                n1Var.f1011z = R.id.table;
                n1Var.f1010y = R.id.freeze;
                View r2 = c03.f366c.r(c03.f367d, n1Var);
                c03.f367d = r2;
                return r2;
            }
        }
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f366c = new m(getContext());
        this.f368f = new C0003b(getContext());
        this.f367d = layoutInflater.inflate(R.layout.chart_table_holder, (ViewGroup) null);
        return f();
    }

    public final void onResume() {
        super.onResume();
        f();
    }
}
