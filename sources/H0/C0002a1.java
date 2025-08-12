package H0;

import A.a;
import A0.o;
import B.d;
import C.j;
import C0.m;
import I0.l;
import android.app.DatePickerDialog;
import android.content.ContentValues;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import com.guruvashishta.brahmaved.R;
import java.lang.reflect.Array;
import java.util.Locale;

/* renamed from: H0.a1  reason: case insensitive filesystem */
public class C0002a1 extends Fragment implements View.OnClickListener {

    /* renamed from: c  reason: collision with root package name */
    public m f699c;

    /* renamed from: d  reason: collision with root package name */
    public View f700d;

    /* renamed from: f  reason: collision with root package name */
    public int f701f;
    public int g;

    /* renamed from: i  reason: collision with root package name */
    public int f702i;

    /* renamed from: j  reason: collision with root package name */
    public X0 f703j;

    /* renamed from: o  reason: collision with root package name */
    public X0 f704o;

    /* renamed from: p  reason: collision with root package name */
    public String[] f705p;

    /* renamed from: q  reason: collision with root package name */
    public Button f706q;

    /* renamed from: r  reason: collision with root package name */
    public Button f707r;

    /* renamed from: s  reason: collision with root package name */
    public int f708s;

    public static double h(ContentValues contentValues, ContentValues contentValues2, String str, String str2) {
        if (contentValues.containsKey(str)) {
            return contentValues.getAsDouble(str).doubleValue();
        }
        if (str2.equals("gmt")) {
            return a.f(contentValues2, str2, -1.0d);
        }
        return contentValues2.getAsDouble(str2).doubleValue();
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x00c1  */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x00d0  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x00f0  */
    /* JADX WARNING: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void f() {
        /*
            r13 = this;
            C0.m r0 = r13.f699c
            android.content.ContentValues r0 = r0.S()
            H0.X0 r1 = r13.f703j
            java.lang.String r1 = r1.f668w
            r2 = -4616189618054758400(0xbff0000000000000, double:-1.0)
            r4 = 0
            java.lang.String r6 = "dst"
            java.lang.String r7 = "gmt"
            java.lang.String r8 = "latitude"
            java.lang.String r9 = "longitude"
            if (r1 == 0) goto L_0x0070
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L_0x0070
            C0.m r1 = r13.f699c
            H0.X0 r10 = r13.f703j
            java.lang.String r10 = r10.f668w
            android.content.ContentValues r1 = r1.j0(r10)
            H0.X0 r10 = r13.f703j
            C0.m r11 = r13.f699c
            java.lang.String r12 = r10.f668w
            double r11 = r11.P(r12)
            r10.f658l = r11
            if (r1 == 0) goto L_0x006d
            H0.X0 r2 = r13.f703j
            java.lang.String r3 = "RP"
            java.lang.Double r3 = r1.getAsDouble(r3)
            double r3 = r3.doubleValue()
            r2.f659m = r3
            H0.X0 r2 = r13.f703j
            java.lang.String r3 = "rplongitude"
            double r3 = h(r1, r0, r3, r9)
            r2.n = r3
            H0.X0 r2 = r13.f703j
            java.lang.String r3 = "rplatitude"
            double r3 = h(r1, r0, r3, r8)
            r2.f660o = r3
            H0.X0 r2 = r13.f703j
            java.lang.String r3 = "rptimezone"
            double r3 = h(r1, r0, r3, r7)
            r2.f661p = r3
            H0.X0 r2 = r13.f703j
            java.lang.String r3 = "rpdst"
            double r0 = h(r1, r0, r3, r6)
            r2.f662q = r0
            goto L_0x00a0
        L_0x006d:
            H0.X0 r1 = r13.f703j
            goto L_0x0074
        L_0x0070:
            H0.X0 r1 = r13.f703j
            r1.f658l = r4
        L_0x0074:
            r1.f659m = r4
            java.lang.Double r4 = r0.getAsDouble(r9)
            double r4 = r4.doubleValue()
            r1.n = r4
            H0.X0 r1 = r13.f703j
            java.lang.Double r4 = r0.getAsDouble(r8)
            double r4 = r4.doubleValue()
            r1.f660o = r4
            H0.X0 r1 = r13.f703j
            double r2 = A.a.f(r0, r7, r2)
            r1.f661p = r2
            H0.X0 r1 = r13.f703j
            java.lang.Double r0 = r0.getAsDouble(r6)
            double r2 = r0.doubleValue()
            r1.f662q = r2
        L_0x00a0:
            android.view.View r0 = r13.f700d
            r1 = 2131296548(0x7f090124, float:1.8211016E38)
            android.view.View r0 = r0.findViewById(r1)
            android.widget.Button r0 = (android.widget.Button) r0
            r13.f706q = r0
            android.view.View r0 = r13.f700d
            r1 = 2131296561(0x7f090131, float:1.8211042E38)
            android.view.View r0 = r0.findViewById(r1)
            android.widget.Button r0 = (android.widget.Button) r0
            r13.f707r = r0
            H0.X0 r0 = r13.f703j
            int r0 = r0.f651d
            r1 = -1
            if (r0 == r1) goto L_0x00d0
            android.view.View r0 = r13.f700d
            r1 = 2131296559(0x7f09012f, float:1.8211038E38)
            android.view.View r0 = r0.findViewById(r1)
            r1 = 8
            r0.setVisibility(r1)
            goto L_0x00e6
        L_0x00d0:
            android.widget.Button r0 = r13.f706q
            r0.setOnClickListener(r13)
            android.widget.Button r0 = r13.f707r
            r0.setOnClickListener(r13)
            android.view.View r0 = r13.f700d
            r1 = 2131297525(0x7f0904f5, float:1.8212997E38)
            android.view.View r0 = r0.findViewById(r1)
            r0.setOnClickListener(r13)
        L_0x00e6:
            H0.X0 r0 = r13.f703j
            double r0 = r0.f658l
            r2 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L_0x011d
            I0.l r0 = new I0.l
            r0.<init>()
            H0.X0 r1 = r13.f703j
            double r1 = r1.f658l
            r0.j(r1)
            H0.X0 r1 = r13.f703j
            int r2 = r0.f1314e
            r1.f648a = r2
            int r2 = r0.f1313d
            r1.f649b = r2
            int r2 = r0.f1312c
            r1.f650c = r2
            double r2 = r0.f1315f
            int r0 = (int) r2
            double r4 = (double) r0
            double r2 = r2 - r4
            r4 = 4633641066610819072(0x404e000000000000, double:60.0)
            double r2 = r2 * r4
            int r6 = (int) r2
            double r7 = (double) r6
            double r2 = r2 - r7
            double r2 = r2 * r4
            int r2 = (int) r2
            r1.f652e = r0
            r1.f653f = r6
            r1.g = r2
        L_0x011d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: H0.C0002a1.f():void");
    }

    public final int g(String str) {
        for (int i2 = 0; i2 < 9; i2++) {
            if (str.equals(getResources().getStringArray(R.array.planets_shortform)[i2])) {
                return i2;
            }
        }
        return -1;
    }

    public final int i(double d2, int i2) {
        double d3 = d2;
        J j2 = new J(8, 8, 0.04537037d);
        J j3 = new J(8, 5, 0.175d);
        J j4 = new J(8, 0, 0.213888889d);
        J j5 = new J(8, 1, 0.278703704d);
        J j6 = new J(8, 2, 0.324074074d);
        J j7 = j4;
        J j8 = new J(8, 7, 0.440740741d);
        J j9 = new J(8, 4, 0.544444444d);
        J j10 = new J(8, 6, 0.667592593d);
        J j11 = new J(8, 3, 0.777777778d);
        J j12 = j10;
        J j13 = new J(5, 5, 1.148148148d);
        J j14 = j9;
        J j15 = new J(5, 0, 1.259259259d);
        J j16 = j13;
        J j17 = new J(5, 1, 1.444444444d);
        J j18 = new J(5, 2, 1.574074074d);
        J j19 = new J(5, 7, 1.907407407d);
        J j20 = new J(5, 4, 2.203703704d);
        J j21 = new J(5, 3, 2.87037037d);
        J j22 = new J(5, 6, 2.555555556d);
        J j23 = new J(5, 8, 3.0d);
        J j24 = new J(0, 0, 3.033333333d);
        J j25 = new J(0, 1, 3.088888889d);
        J j26 = new J(0, 2, 3.127777778d);
        J j27 = new J(0, 7, 3.227777778d);
        J j28 = new J(0, 4, 3.316666667d);
        J j29 = new J(0, 6, 3.422222222d);
        J j30 = new J(0, 3, 3.516666667d);
        J j31 = new J(0, 8, 3.555555556d);
        J j32 = new J(0, 5, 3.666666667d);
        J j33 = new J(1, 1, 3.759259259d);
        J j34 = new J(1, 2, 3.824074074d);
        J j35 = new J(1, 7, 3.990740741d);
        J j36 = new J(1, 4, 4.138888889d);
        J j37 = new J(1, 6, 4.314814815d);
        J j38 = new J(1, 3, 4.472222222d);
        J j39 = new J(1, 8, 4.537037037d);
        J j40 = new J(1, 5, 4.722222222d);
        J j41 = j5;
        J j42 = new J(1, 0, 4.777777778d);
        J j43 = new J(2, 2, 4.823148148d);
        J j44 = j40;
        J j45 = new J(2, 7, 4.939814815d);
        J j46 = new J(2, 4, 5.043518519d);
        J j47 = new J(2, 6, 5.166666667d);
        J j48 = new J(2, 3, 5.276851852d);
        J j49 = new J(2, 8, 5.322222222d);
        J j50 = new J(2, 5, 5.451851852d);
        J j51 = new J(2, 0, 5.490740741d);
        J j52 = new J(2, 1, 5.555555556d);
        J j53 = new J(7, 7, 5.855555556d);
        J j54 = j52;
        J j55 = new J(7, 4, 6.122222222d);
        J j56 = new J(7, 6, 6.438888889d);
        J j57 = new J(7, 3, 6.722222222d);
        J j58 = new J(7, 8, 6.838888889d);
        J j59 = new J(7, 5, 7.172222222d);
        J j60 = new J(7, 0, 7.272222222d);
        J j61 = new J(7, 1, 7.438888889d);
        J j62 = new J(7, 2, 7.555555556d);
        J j63 = new J(4, 4, 7.792592593d);
        J j64 = j60;
        J j65 = new J(4, 6, 8.074074074d);
        J j66 = new J(4, 3, 8.325925926d);
        J j67 = new J(4, 8, 8.42962963d);
        J j68 = new J(4, 5, 8.725925926d);
        J j69 = new J(4, 0, 8.814814815d);
        J j70 = new J(4, 1, 8.962962963d);
        J j71 = new J(4, 2, 9.066666667d);
        J j72 = new J(4, 7, 9.333333333d);
        J j73 = new J(6, 6, 9.667592593d);
        J j74 = j70;
        J j75 = new J(6, 3, 9.966666667d);
        J j76 = new J(6, 8, 10.08981481d);
        J j77 = new J(6, 5, 10.44166667d);
        J j78 = new J(6, 0, 10.54722222d);
        J j79 = new J(6, 1, 10.72314815d);
        J j80 = new J(6, 2, 10.8462963d);
        J j81 = new J(6, 7, 11.16296296d);
        J j82 = new J(6, 4, 11.44444444d);
        J j83 = new J(3, 3, 11.71203704d);
        J j84 = new J(3, 8, 11.82222222d);
        J j85 = new J(3, 5, 12.13703704d);
        J j86 = new J(3, 0, 12.23148148d);
        J j87 = new J(3, 1, 12.38888889d);
        J j88 = new J(3, 2, 12.49907407d);
        J j89 = new J(3, 7, 12.78240741d);
        J j90 = new J(3, 4, 13.03425926d);
        J j91 = new J(3, 6, 13.33333333d);
        J j92 = new J(5, 5, 13.7037037d);
        J j93 = new J(5, 0, 13.81481481d);
        J j94 = new J(5, 1, 14.0d);
        J j95 = new J(5, 2, 14.12962963d);
        J j96 = new J(5, 7, 14.46296296d);
        J j97 = new J(5, 4, 14.75925926d);
        J j98 = new J(5, 6, 15.11111111d);
        J j99 = new J(5, 3, 15.42592593d);
        J j100 = new J(5, 8, 15.55555556d);
        J j101 = j93;
        J j102 = new J(0, 0, 15.58888889d);
        J j103 = new J(0, 1, 15.64444444d);
        J j104 = new J(0, 2, 15.68333333d);
        J j105 = new J(0, 7, 15.78333333d);
        J j106 = new J(0, 4, 15.87222222d);
        J j107 = new J(0, 6, 15.97777778d);
        J j108 = new J(0, 3, 16.07222222d);
        J j109 = new J(0, 8, 16.11111111d);
        J j110 = new J(0, 5, 16.22222222d);
        J j111 = new J(1, 1, 16.31481481d);
        J j112 = new J(1, 2, 16.37962963d);
        J j113 = new J(1, 7, 16.5462963d);
        J j114 = new J(1, 4, 16.69444444d);
        J j115 = new J(1, 6, 16.87037037d);
        J j116 = new J(1, 3, 17.02777778d);
        J j117 = new J(1, 8, 17.09259259d);
        J j118 = new J(1, 5, 17.27777778d);
        J j119 = j43;
        J j120 = new J(1, 0, 17.33333333d);
        J j121 = new J(2, 2, 17.3787037d);
        J j122 = j118;
        J j123 = new J(2, 7, 17.49537037d);
        J j124 = new J(2, 4, 17.59907407d);
        J j125 = new J(2, 6, 17.72222222d);
        J j126 = new J(2, 3, 17.83240741d);
        J j127 = new J(2, 8, 17.87777778d);
        J j128 = new J(2, 5, 18.00740741d);
        J j129 = new J(2, 0, 18.0462963d);
        J j130 = new J(2, 1, 18.11111111d);
        J j131 = new J(7, 7, 18.41111111d);
        J j132 = j130;
        J j133 = new J(7, 4, 18.67777778d);
        J j134 = new J(7, 6, 18.99444444d);
        J j135 = new J(7, 3, 19.27777778d);
        J j136 = new J(7, 8, 19.39444444d);
        J j137 = new J(7, 5, 19.72777778d);
        J j138 = new J(7, 0, 19.82777778d);
        J j139 = new J(7, 1, 19.99444444d);
        J j140 = new J(7, 2, 20.11111111d);
        J j141 = new J(4, 4, 20.34814815d);
        J j142 = j138;
        J j143 = new J(4, 6, 20.62962963d);
        J j144 = new J(4, 3, 20.88148148d);
        J j145 = new J(4, 8, 20.98518519d);
        J j146 = new J(4, 5, 21.28148148d);
        J j147 = new J(4, 0, 21.37037037d);
        J j148 = new J(4, 1, 21.51851852d);
        J j149 = new J(4, 2, 21.62222222d);
        J j150 = new J(4, 7, 21.88888889d);
        J j151 = new J(6, 6, 22.22314815d);
        J j152 = j148;
        J j153 = new J(6, 3, 22.52222222d);
        J j154 = new J(6, 8, 22.64537037d);
        J j155 = new J(6, 5, 22.99722222d);
        J j156 = new J(6, 0, 23.10277778d);
        J j157 = new J(6, 1, 23.2787037d);
        J j158 = new J(6, 2, 23.40185185d);
        J j159 = new J(6, 7, 23.71851852d);
        J j160 = new J(6, 4, 24.0d);
        J j161 = new J(3, 3, 24.26759259d);
        J j162 = new J(3, 8, 24.37777778d);
        J j163 = new J(3, 5, 24.69259259d);
        J j164 = j156;
        J j165 = new J(3, 0, 24.78703704d);
        J j166 = new J(3, 1, 24.94444444d);
        J j167 = new J(3, 2, 25.05462963d);
        J j168 = new J(3, 7, 25.33796296d);
        J j169 = new J(3, 4, 25.58981481d);
        J j170 = new J(3, 6, 25.88888889d);
        J j171 = new J(8, 8, 25.93425926d);
        J j172 = j166;
        J j173 = new J(8, 5, 26.06388889d);
        J j174 = new J(8, 0, 26.10277778d);
        J j175 = new J(8, 1, 26.16759259d);
        J j176 = new J(8, 2, 26.21296296d);
        J j177 = new J(8, 7, 26.32962963d);
        J j178 = new J(8, 4, 26.43333333d);
        J j179 = new J(8, 6, 26.55648148d);
        J j180 = new J(8, 3, 26.66666667d);
        J j181 = new J(0, 0, 26.7d);
        J j182 = new J(0, 1, 26.75555556d);
        J j183 = new J(0, 2, 26.79444444d);
        J j184 = new J(0, 7, 26.89444444d);
        J j185 = new J(0, 4, 26.98333333d);
        J j186 = new J(0, 6, 27.08888889d);
        J j187 = new J(0, 3, 27.18333333d);
        J j188 = new J(0, 8, 27.22222222d);
        J j189 = new J(0, 5, 27.33333333d);
        J j190 = new J(1, 1, 27.42592593d);
        J j191 = new J(1, 2, 27.49074074d);
        J j192 = new J(1, 7, 27.65740741d);
        J j193 = new J(1, 4, 27.80555556d);
        J j194 = new J(1, 6, 27.98148148d);
        J j195 = new J(1, 3, 28.13888889d);
        J j196 = new J(1, 8, 28.2037037d);
        J j197 = new J(1, 5, 28.38888889d);
        J j198 = new J(1, 0, 28.44444444d);
        J j199 = new J(2, 2, 28.48981481d);
        J j200 = j190;
        J j201 = new J(2, 7, 28.60648148d);
        J j202 = new J(2, 4, 28.71018519d);
        J j203 = new J(2, 6, 28.83333333d);
        J j204 = new J(2, 3, 28.94351852d);
        J j205 = new J(2, 8, 28.98888889d);
        J j206 = new J(2, 5, 29.11851852d);
        J j207 = new J(2, 0, 29.15740741d);
        J j208 = new J(2, 1, 29.22222222d);
        J j209 = j208;
        J[] jArr = {j2, j3, j7, j41, j6, j8, j14, j12, j11, j16, j15, j17, j18, j19, j20, j22, j21, j23, j24, j25, j26, j27, j28, j29, j30, j31, j32, j33, j34, j35, j36, j37, j38, j39, j44, j42, j119, j45, j46, j47, j48, j49, j50, j51, j54, j53, j55, j56, j57, j58, j59, j64, j61, j62, j63, j65, j66, j67, j68, j69, j74, j71, j72, j73, j75, j76, j77, j78, j79, j80, j81, j82, j83, j84, j85, j86, j87, j88, j89, j90, j91, j92, j101, j94, j95, j96, j97, j98, j99, j100, j102, j103, j104, j105, j106, j107, j108, j109, j110, j111, j112, j113, j114, j115, j116, j117, j122, j120, j121, j123, j124, j125, j126, j127, j128, j129, j132, j131, j133, j134, j135, j136, j137, j142, j139, j140, j141, j143, j144, j145, j146, j147, j152, j149, j150, j151, j153, j154, j155, j164, j157, j158, j159, j160, j161, j162, j163, j165, j172, j167, j168, j169, j170, j171, j173, j174, j175, j176, j177, j178, j179, j180, j181, j182, j183, j184, j185, j186, j187, j188, j189, j200, j191, j192, j193, j194, j195, j196, j197, j198, j199, j201, j202, j203, j204, j205, j206, j207, j209, new J(7, 7, 29.52222222d), new J(7, 4, 29.78888889d), new J(7, 6, 30.0d)};
        J j210 = new J(7, 6, 0.105555556d);
        J j211 = new J(7, 3, 0.388888889d);
        J j212 = new J(7, 8, 0.505555556d);
        J j213 = new J(7, 5, 0.838888889d);
        J j214 = new J(7, 0, 0.938888889d);
        J j215 = new J(7, 1, 1.105555556d);
        J j216 = new J(7, 2, 1.222222222d);
        J j217 = new J(4, 4, 1.459259259d);
        J[] jArr2 = jArr;
        J j218 = new J(4, 6, 1.740740741d);
        J j219 = j217;
        J j220 = new J(4, 3, 1.992592593d);
        J j221 = new J(4, 8, 2.096296296d);
        J j222 = new J(4, 5, 2.392592593d);
        J j223 = new J(4, 0, 2.481481481d);
        J j224 = new J(4, 1, 2.62962963d);
        J j225 = new J(4, 2, 2.733333333d);
        J j226 = j213;
        J j227 = new J(4, 7, 3.0d);
        J j228 = j225;
        J j229 = new J(6, 6, 3.334259259d);
        J j230 = new J(6, 3, 3.633333333d);
        J j231 = new J(6, 8, 3.756481481d);
        J j232 = new J(6, 5, 4.108333333d);
        J j233 = new J(6, 0, 4.213888889d);
        J j234 = new J(6, 1, 4.389814815d);
        J j235 = j227;
        J j236 = new J(6, 2, 4.512962963d);
        J[] jArr3 = jArr2;
        J j237 = new J(6, 7, 4.82962963d);
        J j238 = new J(6, 4, 5.111111111d);
        J j239 = new J(3, 3, 5.378703704d);
        J j240 = new J(3, 8, 5.488888889d);
        J j241 = new J(3, 5, 5.803703704d);
        J j242 = j236;
        J j243 = new J(3, 0, 5.898148148d);
        J j244 = j234;
        J j245 = new J(3, 1, 6.055555556d);
        J j246 = j241;
        J j247 = new J(3, 2, 6.165740741d);
        J j248 = new J(3, 7, 6.449074074d);
        J j249 = new J(3, 4, 6.700925926d);
        J j250 = new J(3, 6, 7.0d);
        J j251 = new J(8, 8, 7.04537037d);
        J j252 = j245;
        J j253 = new J(8, 5, 7.175d);
        J j254 = new J(8, 0, 7.213888889d);
        J j255 = j251;
        J j256 = new J(8, 1, 7.278703704d);
        J j257 = new J(8, 2, 7.324074074d);
        J j258 = new J(8, 7, 7.440740741d);
        J j259 = new J(8, 4, 7.544444444d);
        J j260 = new J(8, 6, 7.667592593d);
        J j261 = new J(8, 3, 7.777777778d);
        J j262 = new J(5, 5, 8.148148148d);
        J j263 = new J(5, 0, 8.259259259d);
        J j264 = new J(5, 1, 8.444444444d);
        J j265 = new J(5, 2, 8.574074074d);
        J j266 = new J(5, 7, 8.907407407d);
        J j267 = new J(5, 4, 9.203703704d);
        J j268 = new J(5, 6, 9.555555556d);
        J j269 = new J(5, 3, 9.87037037d);
        J j270 = new J(5, 8, 10.0d);
        J j271 = j254;
        J j272 = new J(1, 1, 10.09259259d);
        J j273 = new J(1, 2, 10.15740741d);
        J j274 = new J(1, 7, 10.32407407d);
        J j275 = new J(1, 4, 10.47222222d);
        J j276 = new J(1, 6, 10.64814815d);
        J j277 = new J(1, 3, 10.80555556d);
        J j278 = new J(1, 8, 10.87037037d);
        J j279 = new J(1, 5, 11.05555556d);
        J j280 = new J(1, 0, 11.11111111d);
        J j281 = new J(2, 2, 11.15648148d);
        J j282 = j270;
        J j283 = new J(2, 7, 11.27314815d);
        J j284 = new J(2, 4, 11.37685185d);
        J j285 = new J(2, 6, 11.5d);
        J j286 = new J(2, 3, 11.61018519d);
        J j287 = new J(2, 8, 11.65555556d);
        J j288 = j281;
        J j289 = new J(2, 5, 11.78518519d);
        J j290 = new J(2, 1, 11.88888889d);
        J j291 = new J(7, 7, 12.18888889d);
        J j292 = new J(7, 4, 12.45555556d);
        J j293 = new J(7, 6, 12.77222222d);
        J j294 = new J(7, 3, 13.05555556d);
        J j295 = new J(7, 8, 13.17222222d);
        J j296 = new J(7, 5, 13.50555556d);
        J j297 = new J(7, 0, 13.60555556d);
        J j298 = new J(2, 0, 11.82407407d);
        J j299 = new J(7, 1, 13.77222222d);
        J j300 = j297;
        J j301 = new J(7, 2, 13.88888889d);
        J j302 = new J(4, 4, 14.12592593d);
        J j303 = j299;
        J j304 = new J(4, 6, 14.40740741d);
        J j305 = new J(4, 3, 14.65925926d);
        J j306 = new J(4, 8, 14.76296296d);
        J j307 = new J(4, 5, 15.05925926d);
        J j308 = new J(4, 0, 15.14814815d);
        J j309 = new J(4, 1, 15.2962963d);
        J j310 = j302;
        J j311 = new J(4, 2, 15.4d);
        J j312 = new J(4, 7, 15.66666667d);
        J j313 = new J(6, 6, 16.00092593d);
        J j314 = j309;
        J j315 = new J(6, 3, 16.3d);
        J j316 = new J(6, 8, 16.42314815d);
        J j317 = new J(6, 5, 16.775d);
        J j318 = new J(6, 0, 16.88055556d);
        J j319 = j313;
        J j320 = new J(6, 1, 17.05648148d);
        J j321 = new J(6, 2, 17.17962963d);
        J j322 = new J(6, 7, 17.4962963d);
        J j323 = new J(6, 4, 17.77777778d);
        J j324 = new J(3, 3, 18.04537037d);
        J j325 = new J(3, 8, 18.15555556d);
        J j326 = new J(3, 5, 18.47037037d);
        J j327 = j318;
        J j328 = new J(3, 0, 18.56481481d);
        J j329 = new J(3, 1, 18.72222222d);
        J j330 = j326;
        J j331 = new J(3, 2, 18.83240741d);
        J j332 = new J(3, 7, 19.11574074d);
        J j333 = new J(3, 4, 19.36759259d);
        J j334 = new J(3, 6, 19.66666667d);
        J j335 = new J(8, 8, 19.71203704d);
        J j336 = j329;
        J j337 = new J(8, 5, 19.84166667d);
        J j338 = new J(8, 0, 19.88055556d);
        J j339 = j335;
        J j340 = new J(8, 1, 19.94537037d);
        J j341 = new J(8, 2, 19.99074074d);
        J j342 = new J(8, 7, 20.10740741d);
        J j343 = new J(8, 4, 20.21111111d);
        J j344 = new J(8, 6, 20.33425926d);
        J j345 = new J(8, 3, 20.44444444d);
        J j346 = new J(5, 5, 20.81481481d);
        J j347 = new J(5, 0, 20.92592593d);
        J j348 = new J(5, 1, 21.11111111d);
        J j349 = new J(5, 2, 21.24074074d);
        J j350 = new J(5, 7, 21.57407407d);
        J j351 = new J(5, 4, 21.87037037d);
        J j352 = new J(5, 6, 22.22222222d);
        J j353 = new J(5, 3, 22.53703704d);
        J j354 = new J(5, 8, 22.66666667d);
        J j355 = j338;
        J j356 = new J(0, 0, 22.7d);
        J j357 = new J(0, 1, 22.75555556d);
        J j358 = j354;
        J j359 = new J(0, 2, 22.79444444d);
        J j360 = new J(0, 7, 22.89444444d);
        J j361 = new J(0, 4, 22.98333333d);
        J j362 = new J(0, 6, 23.08888889d);
        J j363 = new J(0, 3, 23.18333333d);
        J j364 = new J(0, 8, 23.22222222d);
        J j365 = new J(0, 5, 23.33333333d);
        J j366 = new J(2, 2, 23.3787037d);
        J j367 = new J(2, 7, 23.49537037d);
        J j368 = new J(2, 4, 23.59907407d);
        J j369 = new J(2, 6, 23.72222222d);
        J j370 = new J(2, 3, 23.83240741d);
        J j371 = new J(2, 8, 23.87777778d);
        J j372 = j214;
        J j373 = new J(2, 5, 24.00740741d);
        J j374 = new J(2, 1, 24.11111111d);
        J j375 = new J(2, 0, 24.0462963d);
        J j376 = j374;
        J j377 = new J(7, 4, 24.67777778d);
        J j378 = new J(7, 6, 24.99444444d);
        J j379 = new J(7, 3, 25.27777778d);
        J j380 = new J(7, 8, 25.39444444d);
        J j381 = new J(7, 5, 25.72777778d);
        J j382 = new J(7, 0, 25.82777778d);
        J j383 = j381;
        J j384 = new J(7, 7, 24.41111111d);
        J j385 = new J(7, 2, 26.11111111d);
        J j386 = new J(4, 4, 26.34814815d);
        J j387 = new J(7, 1, 25.99444444d);
        J j388 = new J(4, 6, 26.62962963d);
        J j389 = new J(4, 3, 26.88148148d);
        J j390 = j382;
        J j391 = new J(4, 5, 27.28148148d);
        J j392 = new J(4, 0, 27.37037037d);
        J j393 = j387;
        J j394 = new J(4, 1, 27.51851852d);
        J j395 = j385;
        J j396 = new J(4, 2, 27.62222222d);
        J j397 = new J(4, 8, 26.98518519d);
        J j398 = new J(4, 7, 27.88888889d);
        J j399 = new J(6, 6, 28.22314815d);
        J j400 = new J(6, 3, 28.52222222d);
        J j401 = new J(6, 8, 28.64537037d);
        J j402 = new J(6, 5, 28.99722222d);
        J j403 = j396;
        J j404 = j402;
        J[] jArr4 = {j210, j211, j212, j226, j372, j215, j216, j219, j218, j220, j221, j222, j223, j224, j228, j235, j229, j230, j231, j232, j233, j244, j242, j237, j238, j239, j240, j246, j243, j252, j247, j248, j249, j250, j255, j253, j271, j256, j257, j258, j259, j260, j261, j262, j263, j264, j265, j266, j267, j268, j269, j282, j272, j273, j274, j275, j276, j277, j278, j279, j280, j288, j283, j284, j285, j286, j287, j289, j298, j290, j291, j292, j293, j294, j295, j296, j300, j303, j301, j310, j304, j305, j306, j307, j308, j314, j311, j312, j319, j315, j316, j317, j327, j320, j321, j322, j323, j324, j325, j330, j328, j336, j331, j332, j333, j334, j339, j337, j355, j340, j341, j342, j343, j344, j345, j346, j347, j348, j349, j350, j351, j352, j353, j358, j356, j357, j359, j360, j361, j362, j363, j364, j365, j366, j367, j368, j369, j370, j371, j373, j375, j376, j384, j377, j378, j379, j380, j383, j390, j393, j395, j386, j388, j389, j397, j391, j392, j394, j403, j398, j399, j400, j401, j404, new J(6, 0, 29.10277778d), new J(6, 1, 29.2787037d), new J(6, 2, 29.40185185d), new J(6, 7, 29.71851852d), new J(6, 4, 30.0d)};
        J j405 = new J(3, 3, 0.267592593d);
        J j406 = new J(3, 8, 0.377777778d);
        J j407 = new J(3, 5, 0.692592593d);
        J j408 = new J(3, 0, 0.787037037d);
        J j409 = new J(3, 1, 0.944444444d);
        J j410 = new J(3, 2, 1.05462963d);
        J j411 = new J(3, 7, 1.337962963d);
        J j412 = new J(3, 4, 1.589814815d);
        J j413 = new J(3, 6, 1.888888889d);
        J[] jArr5 = jArr4;
        J j414 = new J(8, 8, 1.934259259d);
        J j415 = new J(8, 5, 2.063888889d);
        J j416 = j414;
        J j417 = new J(8, 0, 2.102777778d);
        J[] jArr6 = jArr5;
        J j418 = j415;
        J j419 = new J(8, 1, 2.167592593d);
        J j420 = new J(8, 7, 2.32962963d);
        J j421 = new J(8, 4, 2.433333333d);
        J j422 = new J(8, 6, 2.556481481d);
        J j423 = new J(8, 3, 2.666666667d);
        J j424 = new J(5, 5, 3.037037037d);
        J j425 = new J(5, 0, 3.148148148d);
        J j426 = new J(5, 1, 3.333333333d);
        J j427 = new J(5, 2, 3.462962963d);
        J j428 = new J(5, 7, 3.796296296d);
        J j429 = new J(5, 4, 4.092592593d);
        J j430 = new J(5, 6, 4.444444444d);
        J j431 = new J(5, 3, 4.759259259d);
        J j432 = new J(5, 8, 4.888888889d);
        J j433 = new J(8, 2, 2.212962963d);
        J j434 = j423;
        J j435 = j432;
        J j436 = new J(0, 1, 4.977777778d);
        J j437 = new J(0, 2, 5.016666667d);
        J j438 = new J(0, 7, 5.116666667d);
        J j439 = new J(0, 4, 5.205555556d);
        J j440 = new J(0, 6, 5.311111111d);
        J j441 = new J(0, 3, 5.405555556d);
        J j442 = new J(0, 8, 5.444444444d);
        J j443 = new J(0, 5, 5.555555556d);
        J j444 = new J(1, 1, 5.648148148d);
        J j445 = j437;
        J j446 = new J(1, 2, 5.712962963d);
        J j447 = new J(1, 7, 5.87962963d);
        J j448 = new J(1, 4, 6.027777778d);
        J j449 = new J(1, 6, 6.203703704d);
        J j450 = new J(1, 3, 6.361111111d);
        J j451 = new J(1, 8, 6.425925926d);
        J j452 = new J(0, 0, 4.922222222d);
        J j453 = new J(1, 5, 6.611111111d);
        J j454 = new J(1, 0, 6.666666667d);
        J j455 = new J(7, 7, 6.966666667d);
        J j456 = new J(7, 4, 7.233333333d);
        J j457 = new J(7, 6, 7.55d);
        J j458 = new J(7, 3, 7.833333333d);
        J j459 = j444;
        J j460 = new J(7, 8, 7.95d);
        J j461 = new J(7, 5, 8.283333333d);
        J j462 = j455;
        J j463 = new J(7, 1, 8.55d);
        J j464 = new J(7, 0, 8.383333333d);
        J j465 = j460;
        J j466 = new J(7, 2, 8.666666667d);
        J j467 = new J(4, 4, 8.903703704d);
        J j468 = new J(4, 6, 9.185185185d);
        J j469 = new J(4, 3, 9.437037037d);
        J j470 = new J(4, 8, 9.540740741d);
        J j471 = new J(4, 5, 9.837037037d);
        J j472 = j463;
        J j473 = new J(4, 0, 9.925925926d);
        J j474 = j471;
        J j475 = j466;
        J j476 = new J(4, 2, 10.17777778d);
        J j477 = new J(4, 7, 10.44444444d);
        J j478 = new J(6, 6, 10.7787037d);
        J j479 = new J(4, 1, 10.07407407d);
        J j480 = j473;
        J j481 = new J(6, 3, 11.07777778d);
        J j482 = new J(6, 5, 11.55277778d);
        J j483 = new J(6, 0, 11.65833333d);
        J j484 = new J(6, 1, 11.83425926d);
        J j485 = j479;
        J j486 = new J(6, 2, 11.95740741d);
        J j487 = new J(6, 7, 12.27407407d);
        J j488 = new J(6, 4, 12.55555556d);
        J j489 = new J(3, 3, 12.82314815d);
        J j490 = new J(6, 8, 11.20092593d);
        J j491 = new J(3, 8, 12.93333333d);
        J j492 = new J(3, 5, 13.24814815d);
        J j493 = new J(3, 0, 13.34259259d);
        J j494 = new J(3, 1, 13.5d);
        J j495 = j489;
        J j496 = new J(3, 2, 13.61018519d);
        J j497 = new J(3, 7, 13.89351852d);
        J j498 = new J(3, 4, 14.14537037d);
        J j499 = new J(3, 6, 14.44444444d);
        J j500 = new J(8, 8, 14.48981481d);
        J j501 = new J(8, 5, 14.61944444d);
        J j502 = j486;
        J j503 = new J(8, 1, 14.72314815d);
        J j504 = new J(8, 2, 14.76851852d);
        J j505 = j500;
        J j506 = new J(8, 7, 14.88518519d);
        J j507 = new J(8, 4, 14.98888889d);
        J j508 = new J(8, 6, 15.11203704d);
        J j509 = new J(8, 3, 15.22222222d);
        J j510 = new J(5, 5, 15.59259259d);
        J j511 = new J(5, 0, 15.7037037d);
        J j512 = j509;
        J j513 = new J(5, 1, 15.88888889d);
        J j514 = j511;
        J j515 = new J(5, 2, 16.01851852d);
        J j516 = new J(5, 7, 16.35185185d);
        J j517 = new J(5, 4, 16.64814815d);
        J j518 = new J(5, 6, 17.0d);
        J j519 = new J(5, 3, 17.31481481d);
        J j520 = new J(5, 8, 17.44444444d);
        J j521 = j513;
        J j522 = new J(0, 1, 17.53333333d);
        J j523 = new J(0, 2, 17.57222222d);
        J j524 = new J(0, 7, 17.67222222d);
        J j525 = new J(0, 4, 17.76111111d);
        J j526 = new J(0, 6, 17.86666667d);
        J j527 = new J(0, 3, 17.96111111d);
        J j528 = new J(0, 8, 18.0d);
        J j529 = new J(0, 5, 18.11111111d);
        J j530 = new J(1, 1, 18.2037037d);
        J j531 = j523;
        J j532 = new J(1, 2, 18.26851852d);
        J j533 = new J(1, 7, 18.43518519d);
        J j534 = new J(1, 4, 18.58333333d);
        J j535 = new J(1, 6, 18.75925926d);
        J j536 = new J(1, 3, 18.91666667d);
        J j537 = new J(1, 8, 18.98148148d);
        J j538 = new J(0, 0, 17.47777778d);
        J j539 = new J(1, 5, 19.16666667d);
        J j540 = new J(1, 0, 19.22222222d);
        J j541 = new J(2, 2, 19.26759259d);
        J j542 = j537;
        J j543 = new J(2, 7, 19.38425926d);
        J j544 = new J(2, 4, 19.48796296d);
        J j545 = new J(2, 6, 19.61111111d);
        J j546 = new J(2, 3, 19.7212963d);
        J j547 = new J(2, 8, 19.76666667d);
        J j548 = new J(2, 5, 19.8962963d);
        J j549 = new J(2, 0, 19.93518519d);
        J j550 = j548;
        J j551 = new J(2, 1, 20.0d);
        J j552 = j547;
        J j553 = new J(4, 4, 20.23703704d);
        J j554 = j551;
        J j555 = new J(4, 6, 20.51851852d);
        J j556 = new J(4, 3, 20.77037037d);
        J j557 = j549;
        J j558 = new J(4, 5, 21.17037037d);
        J j559 = new J(4, 0, 21.25925926d);
        J j560 = j553;
        J j561 = new J(4, 1, 21.40740741d);
        J j562 = new J(4, 8, 20.87407407d);
        J j563 = new J(4, 2, 21.77777778d);
        J j564 = new J(6, 6, 22.11203704d);
        J j565 = new J(6, 3, 22.41111111d);
        J j566 = new J(6, 8, 22.53425926d);
        J j567 = new J(6, 5, 22.88611111d);
        J j568 = new J(6, 0, 22.99166667d);
        J j569 = j562;
        J j570 = new J(6, 1, 23.16759259d);
        J j571 = new J(4, 7, 21.51111111d);
        J j572 = new J(6, 7, 23.29074074d);
        J j573 = new J(6, 2, 23.60740741d);
        J j574 = new J(6, 4, 23.88888889d);
        J j575 = new J(3, 3, 24.15648148d);
        J j576 = new J(3, 8, 24.26666667d);
        J j577 = new J(3, 5, 24.58148148d);
        J j578 = new J(3, 0, 24.67592593d);
        J j579 = j570;
        J j580 = new J(3, 1, 24.83333333d);
        J j581 = new J(3, 2, 25.22685185d);
        J j582 = new J(3, 4, 25.4787037d);
        J j583 = new J(3, 7, 24.94351852d);
        J j584 = new J(3, 6, 25.77777778d);
        J j585 = new J(8, 5, 25.95277778d);
        J j586 = j568;
        J j587 = new J(8, 0, 25.99166667d);
        J j588 = j583;
        J j589 = j588;
        J j590 = new J(8, 7, 26.10185185d);
        J j591 = new J(8, 2, 26.21851852d);
        J j592 = new J(8, 4, 26.32222222d);
        J j593 = new J(8, 6, 26.44537037d);
        J j594 = new J(8, 3, 26.55555556d);
        J j595 = new J(5, 5, 26.92592593d);
        J j596 = new J(5, 0, 27.03703704d);
        J j597 = j595;
        J j598 = new J(5, 1, 27.22222222d);
        J j599 = j596;
        J j600 = new J(5, 7, 27.35185185d);
        J j601 = new J(5, 2, 27.68518519d);
        J j602 = new J(5, 4, 27.98148148d);
        J j603 = new J(5, 6, 28.33333333d);
        J j604 = new J(5, 3, 28.64814815d);
        J j605 = new J(5, 8, 28.77777778d);
        J j606 = j598;
        J j607 = new J(0, 1, 28.86666667d);
        J j608 = new J(0, 7, 28.90555556d);
        J j609 = j608;
        J[] jArr7 = {j405, j406, j407, j408, j409, j410, j411, j412, j413, j416, j418, j417, j419, j433, j420, j421, j422, j434, j424, j425, j426, j427, j428, j429, j430, j431, j435, j452, j436, j445, j438, j439, j440, j441, j442, j443, j459, j446, j447, j448, j449, j450, j451, j453, j454, j462, j456, j457, j458, j465, j461, j464, j472, j475, j467, j468, j469, j470, j474, j480, j485, j476, j477, j478, j481, j490, j482, j483, j484, j502, j487, j488, j495, j491, j492, j493, j494, j496, j497, j498, j499, j505, j501, new J(8, 0, 14.65833333d), j503, j504, j506, j507, j508, j512, j510, j514, j521, j515, j516, j517, j518, j519, j520, j538, j522, j531, j524, j525, j526, j527, j528, j529, j530, j532, j533, j534, j535, j536, j542, j539, j540, j541, j543, j544, j545, j546, j552, j550, j557, j554, j560, j555, j556, j569, j558, j559, j561, j571, j563, j564, j565, j566, j567, j586, j579, j572, j573, j574, j575, j576, j577, j578, j580, j589, j581, j582, j584, new J(8, 8, 25.82314815d), j585, j587, new J(8, 1, 26.05648148d), j590, j591, j592, j593, j594, j597, j599, j606, j600, j601, j602, j603, j604, j605, new J(0, 0, 28.81111111d), j607, j609, new J(0, 2, 29.00555556d), new J(0, 4, 29.09444444d), new J(0, 6, 29.2d), new J(0, 3, 29.29444444d), new J(0, 8, 29.33333333d), new J(0, 5, 29.44444444d), new J(1, 1, 29.53703704d), new J(1, 7, 29.60185185d), new J(1, 2, 29.76851852d), new J(1, 4, 29.91666667d), new J(1, 6, 30.0d)};
        J j610 = new J(1, 6, 0.092592593d);
        J j611 = new J(1, 3, 0.25d);
        J j612 = new J(1, 8, 0.314814815d);
        J j613 = new J(1, 5, 0.5d);
        J j614 = new J(1, 0, 0.555555556d);
        J j615 = new J(2, 2, 0.600925926d);
        J j616 = new J(2, 7, 0.717592593d);
        J j617 = new J(2, 4, 0.821296296d);
        J j618 = j613;
        J j619 = new J(2, 6, 0.944444444d);
        J j620 = new J(2, 3, 1.05462963d);
        J[] jArr8 = jArr7;
        J j621 = new J(2, 8, 1.1d);
        J j622 = new J(2, 5, 1.22962963d);
        J j623 = new J(2, 0, 1.268518519d);
        J j624 = j620;
        J j625 = new J(2, 1, 1.333333333d);
        J j626 = j623;
        J j627 = new J(7, 7, 1.633333333d);
        J j628 = j625;
        J j629 = new J(7, 4, 1.9d);
        J j630 = new J(7, 6, 2.216666667d);
        J j631 = new J(7, 3, 2.5d);
        J j632 = new J(7, 8, 2.616666667d);
        J j633 = new J(7, 5, 2.95d);
        J j634 = new J(7, 0, 3.05d);
        J j635 = j627;
        J j636 = new J(7, 1, 3.216666667d);
        J j637 = new J(7, 2, 3.333333333d);
        J j638 = new J(6, 6, 3.667592593d);
        J j639 = j634;
        J j640 = new J(6, 3, 3.966666667d);
        J j641 = new J(6, 8, 4.089814815d);
        J j642 = new J(6, 5, 4.441666667d);
        J j643 = new J(6, 0, 4.547222222d);
        J j644 = new J(6, 1, 4.723148148d);
        J j645 = j638;
        J j646 = new J(6, 2, 4.846296296d);
        J j647 = new J(6, 7, 5.162962963d);
        J j648 = new J(6, 4, 5.444444444d);
        J j649 = new J(3, 3, 5.712037037d);
        J j650 = new J(3, 8, 5.822222222d);
        J j651 = new J(3, 5, 6.137037037d);
        J j652 = new J(3, 0, 6.231481481d);
        J j653 = new J(3, 1, 6.388888889d);
        J j654 = new J(3, 2, 6.499074074d);
        J j655 = j644;
        J j656 = new J(3, 7, 6.782407407d);
        J j657 = new J(3, 4, 7.034259259d);
        J j658 = new J(3, 6, 7.333333333d);
        J j659 = new J(8, 8, 7.378703704d);
        J j660 = j654;
        J j661 = new J(8, 5, 7.508333333d);
        J j662 = new J(8, 1, 7.612037037d);
        J j663 = new J(8, 0, 7.547222222d);
        J j664 = j662;
        J j665 = new J(8, 7, 7.774074074d);
        J j666 = new J(8, 4, 7.877777778d);
        J j667 = new J(8, 6, 8.000925926d);
        J j668 = new J(8, 3, 8.111111111d);
        J j669 = new J(5, 5, 8.481481481d);
        J j670 = new J(5, 0, 8.592592593d);
        J j671 = new J(5, 1, 8.777777778d);
        J j672 = new J(5, 2, 8.907407407d);
        J j673 = new J(5, 7, 9.240740741d);
        J j674 = new J(5, 4, 9.537037037d);
        J j675 = new J(5, 6, 9.888888889d);
        J j676 = new J(5, 3, 10.2037037d);
        J j677 = new J(5, 8, 10.33333333d);
        J j678 = new J(8, 2, 7.657407407d);
        J j679 = j668;
        J j680 = j677;
        J j681 = new J(0, 1, 10.42222222d);
        J j682 = new J(0, 2, 10.46111111d);
        J j683 = new J(0, 7, 10.56111111d);
        J j684 = new J(0, 4, 10.65d);
        J j685 = new J(0, 6, 10.75555556d);
        J j686 = new J(0, 3, 10.85d);
        J j687 = new J(0, 8, 10.88888889d);
        J j688 = new J(0, 5, 11.0d);
        J j689 = new J(1, 1, 11.09259259d);
        J j690 = j682;
        J j691 = new J(1, 2, 11.15740741d);
        J j692 = new J(1, 7, 11.32407407d);
        J j693 = new J(1, 4, 11.47222222d);
        J j694 = new J(1, 6, 11.64814815d);
        J j695 = new J(1, 3, 11.80555556d);
        J j696 = new J(1, 8, 11.87037037d);
        J j697 = new J(0, 0, 10.36666667d);
        J j698 = new J(1, 5, 12.05555556d);
        J j699 = new J(1, 0, 12.11111111d);
        J j700 = new J(2, 2, 12.15648148d);
        J j701 = j696;
        J j702 = new J(2, 7, 12.27314815d);
        J j703 = new J(2, 4, 12.37685185d);
        J j704 = new J(2, 6, 12.5d);
        J j705 = new J(2, 3, 12.61018519d);
        J j706 = new J(2, 8, 12.65555556d);
        J j707 = new J(2, 5, 12.78518519d);
        J j708 = new J(2, 0, 12.82407407d);
        J j709 = j707;
        J j710 = new J(2, 1, 12.88888889d);
        J j711 = new J(7, 7, 13.18888889d);
        J j712 = new J(7, 4, 13.45555556d);
        J j713 = new J(7, 6, 13.77222222d);
        J j714 = j708;
        J j715 = new J(7, 3, 14.05555556d);
        J j716 = new J(7, 5, 14.50555556d);
        J j717 = new J(7, 0, 14.60555556d);
        J j718 = new J(7, 1, 14.77222222d);
        J j719 = j717;
        J j720 = new J(7, 2, 14.88888889d);
        J j721 = j718;
        J j722 = new J(4, 4, 15.12592593d);
        J j723 = new J(7, 8, 14.17222222d);
        J j724 = new J(4, 6, 15.40740741d);
        J j725 = new J(4, 3, 15.65925926d);
        J j726 = new J(4, 8, 15.76296296d);
        J j727 = new J(4, 5, 16.05925926d);
        J j728 = new J(4, 0, 16.14814815d);
        J j729 = new J(4, 1, 16.2962963d);
        J j730 = new J(4, 2, 16.4d);
        J j731 = j728;
        J j732 = new J(4, 7, 16.66666667d);
        J j733 = new J(3, 3, 16.93425926d);
        J j734 = new J(3, 8, 17.04444444d);
        J j735 = new J(3, 5, 17.35925926d);
        J j736 = new J(3, 0, 17.4537037d);
        J j737 = j730;
        J j738 = new J(3, 1, 17.61111111d);
        J j739 = new J(3, 2, 17.7212963d);
        J j740 = new J(3, 7, 18.00462963d);
        J j741 = new J(3, 4, 18.25648148d);
        J j742 = new J(3, 6, 18.55555556d);
        J j743 = new J(8, 8, 18.60092593d);
        J j744 = new J(8, 5, 18.73055556d);
        J j745 = new J(8, 0, 18.76944444d);
        J j746 = j736;
        J j747 = new J(8, 1, 18.83425926d);
        J j748 = new J(8, 2, 18.87962963d);
        J j749 = new J(8, 7, 18.9962963d);
        J j750 = new J(8, 4, 19.1d);
        J j751 = new J(8, 6, 19.22314815d);
        J j752 = new J(8, 3, 19.33333333d);
        J j753 = new J(5, 5, 19.7037037d);
        J j754 = new J(5, 0, 19.81481481d);
        J j755 = new J(5, 1, 20.0d);
        J j756 = j753;
        J j757 = new J(5, 2, 20.12962963d);
        J j758 = new J(5, 7, 20.46296296d);
        J j759 = new J(5, 4, 20.75925926d);
        J j760 = new J(5, 6, 21.11111111d);
        J j761 = new J(5, 3, 21.42592593d);
        J j762 = new J(5, 8, 21.55555556d);
        J j763 = j755;
        J j764 = new J(0, 1, 21.64444444d);
        J j765 = new J(0, 2, 21.68333333d);
        J j766 = new J(0, 7, 21.78333333d);
        J j767 = new J(0, 4, 21.87222222d);
        J j768 = new J(0, 6, 21.97777778d);
        J j769 = new J(0, 3, 22.07222222d);
        J j770 = new J(0, 8, 22.11111111d);
        J j771 = new J(0, 5, 22.22222222d);
        J j772 = new J(1, 1, 22.31481481d);
        J j773 = j765;
        J j774 = new J(1, 2, 22.37962963d);
        J j775 = new J(1, 7, 22.5462963d);
        J j776 = new J(1, 4, 22.69444444d);
        J j777 = new J(1, 6, 22.87037037d);
        J j778 = new J(1, 3, 23.02777778d);
        J j779 = new J(1, 8, 23.09259259d);
        J j780 = new J(0, 0, 21.58888889d);
        J j781 = new J(1, 5, 23.27777778d);
        J j782 = new J(1, 0, 23.33333333d);
        J j783 = new J(2, 2, 23.3787037d);
        J j784 = j779;
        J j785 = new J(2, 7, 23.49537037d);
        J j786 = new J(2, 4, 23.59907407d);
        J j787 = new J(2, 6, 23.72222222d);
        J j788 = new J(2, 3, 23.83240741d);
        J j789 = new J(2, 8, 23.87777778d);
        J j790 = new J(2, 5, 24.00740741d);
        J j791 = new J(2, 0, 24.0462963d);
        J j792 = j790;
        J j793 = new J(2, 1, 24.11111111d);
        J j794 = new J(7, 7, 24.41111111d);
        J j795 = new J(7, 4, 24.67777778d);
        J j796 = new J(7, 6, 24.99444444d);
        J j797 = j791;
        J j798 = new J(7, 3, 25.27777778d);
        J j799 = new J(7, 5, 25.72777778d);
        J j800 = new J(7, 0, 25.82777778d);
        J j801 = new J(7, 1, 25.99444444d);
        J j802 = j800;
        J j803 = new J(7, 2, 26.11111111d);
        J j804 = j801;
        J j805 = new J(4, 4, 26.34814815d);
        J j806 = new J(7, 8, 25.39444444d);
        J j807 = new J(4, 6, 26.62962963d);
        J j808 = new J(4, 3, 26.88148148d);
        J j809 = new J(4, 8, 26.98518519d);
        J j810 = new J(4, 5, 27.28148148d);
        J j811 = new J(4, 0, 27.37037037d);
        J j812 = new J(4, 1, 27.51851852d);
        J j813 = new J(4, 2, 27.62222222d);
        J j814 = j811;
        J j815 = new J(4, 7, 27.88888889d);
        J j816 = new J(6, 6, 28.22314815d);
        J j817 = new J(6, 3, 28.52222222d);
        J j818 = new J(6, 8, 28.64537037d);
        J j819 = j812;
        J j820 = j819;
        J j821 = new J(6, 5, 28.99722222d);
        J j822 = new J(6, 0, 29.10277778d);
        J j823 = j822;
        J[] jArr9 = {j610, j611, j612, j618, j614, j615, j616, j617, j619, j624, j621, j622, j626, j628, j635, j629, j630, j631, j632, j633, j639, j636, j637, j645, j640, j641, j642, j643, j655, j646, j647, j648, j649, j650, j651, j652, j653, j660, j656, j657, j658, j659, j661, j663, j664, j678, j665, j666, j667, j679, j669, j670, j671, j672, j673, j674, j675, j676, j680, j697, j681, j690, j683, j684, j685, j686, j687, j688, j689, j691, j692, j693, j694, j695, j701, j698, j699, j700, j702, j703, j704, j705, j706, j709, j714, j710, j711, j712, j713, j715, j723, j716, j719, j721, j720, j722, j724, j725, j726, j727, j731, j729, j737, j732, j733, j734, j735, j746, j738, j739, j740, j741, j742, j743, j744, j745, j747, j748, j749, j750, j751, j752, j756, j754, j763, j757, j758, j759, j760, j761, j762, j780, j764, j773, j766, j767, j768, j769, j770, j771, j772, j774, j775, j776, j777, j778, j784, j781, j782, j783, j785, j786, j787, j788, j789, j792, j797, j793, j794, j795, j796, j798, j806, j799, j802, j804, j803, j805, j807, j808, j809, j810, j814, j819, j813, j815, j816, j817, j818, j821, j823, new J(6, 1, 29.2787037d), new J(6, 2, 29.40185185d), new J(6, 7, 29.71851852d), new J(6, 4, 30.0d)};
        this.f699c.getClass();
        double d4 = d2;
        double I02 = m.I0(d4, 30);
        int i3 = (int) (d4 / 30.0d);
        if (i3 == 0 || i3 == 4 || i3 == 8) {
            if (i2 == 0) {
                J[] jArr10 = jArr3;
                return jArr10[K.a(I02, jArr10)].f484b;
            }
            J[] jArr11 = jArr3;
            return jArr11[K.a(I02, jArr11)].f485c;
        } else if (i3 == 1 || i3 == 5 || i3 == 9) {
            if (i2 == 0) {
                J[] jArr12 = jArr6;
                return jArr12[K.a(I02, jArr12)].f484b;
            }
            J[] jArr13 = jArr6;
            return jArr13[K.a(I02, jArr13)].f485c;
        } else if (i3 == 2 || i3 == 6 || i3 == 10) {
            if (i2 == 0) {
                J[] jArr14 = jArr8;
                return jArr14[K.a(I02, jArr14)].f484b;
            }
            J[] jArr15 = jArr8;
            return jArr15[K.a(I02, jArr15)].f485c;
        } else if (i2 == 0) {
            return jArr9[K.a(I02, jArr9)].f484b;
        } else {
            return jArr9[K.a(I02, jArr9)].f485c;
        }
    }

    public final View j() {
        o oVar;
        String str;
        String str2;
        String str3;
        String str4;
        int i2;
        this.f705p = new String[]{"", "", "", "", "", "", "", "", ""};
        this.f700d.findViewById(R.id.save).setOnClickListener(this);
        Button button = this.f706q;
        StringBuilder sb = new StringBuilder();
        Locale locale = Locale.US;
        a.z(locale, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(this.f703j.f648a)}, sb, "-");
        a.z(locale, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(this.f703j.f649b)}, sb, "-");
        sb.append(this.f703j.f650c);
        button.setText(sb.toString());
        Button button2 = this.f707r;
        StringBuilder sb2 = new StringBuilder();
        a.z(locale, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(this.f703j.f652e)}, sb2, ":");
        a.z(locale, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(this.f703j.f653f)}, sb2, ":");
        sb2.append(String.format(locale, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(this.f703j.g)}));
        button2.setText(sb2.toString());
        C0003b bVar = new C0003b(getContext());
        Context context = getContext();
        X0 x02 = this.f703j;
        int i3 = x02.f648a;
        int i4 = x02.f649b;
        TextView textView = (TextView) this.f700d.findViewById(R.id.btrmsssl);
        int i5 = x02.f650c;
        TextView textView2 = (TextView) this.f700d.findViewById(R.id.btrmssl);
        int i6 = x02.f652e;
        TextView textView3 = (TextView) this.f700d.findViewById(R.id.btrmsbl);
        int i7 = x02.f653f;
        TextView textView4 = (TextView) this.f700d.findViewById(R.id.btrmstl);
        int i8 = x02.g;
        TextView textView5 = (TextView) this.f700d.findViewById(R.id.btrlsssl);
        TextView textView6 = (TextView) this.f700d.findViewById(R.id.btrmrl);
        double d2 = x02.f654h;
        TextView textView7 = (TextView) this.f700d.findViewById(R.id.btrlsbl);
        double d3 = x02.f655i;
        TextView textView8 = (TextView) this.f700d.findViewById(R.id.btrlrl);
        o oVar2 = new o(context, i3, i4, i5, i6, i7, i8, d2, d3, x02.f656j, x02.f657k);
        ((M1) oVar2.f26d).f516d = 80;
        oVar2.b();
        oVar2.k();
        String[] stringArray = getResources().getStringArray(R.array.planets_shortform);
        int[] iArr = bVar.f719c;
        textView8.setText(stringArray[iArr[(int) (((N1) oVar2.f27e).f537b / 30.0d)]]);
        ((TextView) this.f700d.findViewById(R.id.btrlstl)).setText(getResources().getStringArray(R.array.planets_shortform)[this.f699c.n0(((N1) oVar2.f27e).f537b, 0)]);
        textView7.setText(getResources().getStringArray(R.array.planets_shortform)[i(((N1) oVar2.f27e).f537b, 0)]);
        ((TextView) this.f700d.findViewById(R.id.btrlssl)).setText(getResources().getStringArray(R.array.planets_shortform)[i(((N1) oVar2.f27e).f537b, 1)]);
        textView5.setText(getResources().getStringArray(R.array.planets_shortform)[this.f699c.n0(((N1) oVar2.f27e).f537b, 3)]);
        textView6.setText(getResources().getStringArray(R.array.planets_shortform)[iArr[(int) (((N1) oVar2.f27e).f538c[1] / 30.0d)]]);
        textView4.setText(getResources().getStringArray(R.array.planets_shortform)[this.f699c.n0(((N1) oVar2.f27e).f538c[1], 0)]);
        textView3.setText(getResources().getStringArray(R.array.planets_shortform)[i(((N1) oVar2.f27e).f538c[1], 0)]);
        textView2.setText(getResources().getStringArray(R.array.planets_shortform)[i(((N1) oVar2.f27e).f538c[1], 1)]);
        textView.setText(getResources().getStringArray(R.array.planets_shortform)[this.f699c.n0(((N1) oVar2.f27e).f538c[1], 3)]);
        X0 x03 = this.f703j;
        double d4 = (((double) x03.g) / 3600.0d) + (((double) x03.f653f) / 60.0d) + ((double) x03.f652e);
        X0 x04 = this.f703j;
        x03.f663r = new l(x04.f650c, x04.f649b, x04.f648a, d4);
        X0 x05 = this.f704o;
        double d5 = (((double) x05.g) / 3600.0d) + (((double) x05.f653f) / 60.0d) + ((double) x05.f652e);
        X0 x06 = this.f704o;
        l lVar = new l(x06.f650c, x06.f649b, x06.f648a, d5);
        Context context2 = getContext();
        X0 x07 = this.f703j;
        l lVar2 = lVar;
        o oVar3 = new o(context2, x07.f648a, x07.f649b, x07.f650c, x07.f652e, x07.f653f, x07.g, x07.f654h, x07.f655i, x07.f656j, x07.f657k);
        ((M1) oVar3.f26d).f516d = 80;
        oVar3.b();
        oVar3.k();
        if (this.f703j.f651d != -1) {
            K k2 = new K(0);
            double d6 = k2.f491a[this.f703j.f651d - 1];
            X0 x08 = this.f703j;
            double d7 = new l(x08.f650c, x08.f649b, x08.f648a, 5.5d).f1310a;
            m mVar = this.f699c;
            X0 x09 = this.f703j;
            double Z02 = mVar.Z0(d6, 80, false, d7, x09.f654h, x09.f655i);
            X0 x010 = this.f703j;
            double d8 = Z02 - (x010.f656j / 24.0d);
            oVar = this.f699c.c0(d6, x010.f651d, k2, oVar3, d8);
        } else {
            oVar = oVar3;
        }
        C0018g[] a3 = new d(getContext()).a(3, this.f699c.b0("daysInYear"), ((N1) oVar3.f27e).f538c[1], this.f703j.f663r.f1310a, getResources().getStringArray(R.array.planets_shortform));
        l lVar3 = lVar2;
        this.f701f = g(d.f(0, lVar3.f1310a, a3));
        this.g = g(d.f(1, lVar3.f1310a, a3));
        double d9 = lVar3.f1310a;
        char c3 = 2;
        int g2 = g(d.f(2, d9, a3));
        this.f702i = g2;
        m mVar2 = this.f699c;
        int i9 = this.f703j.f651d;
        this.f705p = mVar2.H(oVar, oVar3, this.f701f, this.g, g2, this.f708s);
        TextView textView9 = (TextView) this.f700d.findViewById(R.id.firstTV);
        textView9.setVisibility(0);
        textView9.setText("+  Do not have any planets in their star, sub and subsub; #  Sub sub lord; $  Located in House; =  Star lord; ^  Planet in own star/sub/subsub; *  Based on Current Dasha/Bhukti");
        TextView textView10 = (TextView) this.f700d.findViewById(R.id.secondTV);
        textView10.setVisibility(0);
        textView10.setText("Planet Significators");
        TextView textView11 = (TextView) this.f700d.findViewById(R.id.notebelow);
        textView11.setVisibility(0);
        textView11.setText("Bhava Significators");
        C0003b bVar2 = new C0003b(getContext());
        C0041n1 n1Var = new C0041n1(getContext());
        int[] iArr2 = new int[2];
        iArr2[1] = 4;
        iArr2[0] = 10;
        Class<String> cls = String.class;
        n1Var.f1000o = (String[][]) Array.newInstance(cls, iArr2);
        n1Var.n = new int[]{bVar2.f735u, 0, getResources().getColor(R.color.BABYPINK, (Resources.Theme) null), 0, 0, 0, 0, 0, 0, 0};
        n1Var.f1000o[0][0] = getResources().getString(R.string.planets);
        n1Var.f1000o[0][1] = getResources().getString(R.string.sl);
        n1Var.f1000o[0][2] = getResources().getString(R.string.subl);
        n1Var.f1000o[0][3] = "Effective Links";
        n1Var.f1004s = new boolean[]{true, true, true, true};
        int i10 = 0;
        while (true) {
            str = "MOON_PRG_CUS";
            str2 = "\n";
            if (i10 >= 9) {
                break;
            }
            if (i10 != 1 || !this.f699c.Q(str)) {
                int i11 = i10 + 1;
                String[] strArr = n1Var.f1000o[i11];
                strArr[0] = getResources().getStringArray(R.array.planets)[i10] + str2 + this.f705p[i10];
                o oVar4 = oVar3;
                int f02 = this.f699c.f0(((N1) oVar3.f27e).f538c[i10]);
                String[] strArr2 = n1Var.f1000o[i11];
                strArr2[1] = getResources().getStringArray(R.array.planets)[f02] + str2 + this.f705p[f02];
                oVar3 = oVar4;
                N1 n12 = (N1) oVar3.f27e;
                int i12 = i(n12.f538c[i10], 0);
                String[] strArr3 = n1Var.f1000o[i11];
                strArr3[2] = getResources().getStringArray(R.array.planets)[i12] + str2 + this.f705p[i12];
                if (f02 == i12) {
                    String[] strArr4 = n1Var.f1000o[i11];
                    m mVar3 = this.f699c;
                    String[] strArr5 = this.f705p;
                    double d10 = n12.f538c[i10];
                    i2 = 1;
                    strArr4[3] = mVar3.u(strArr5, i10, i12, i(d10, 1));
                } else {
                    i2 = 1;
                    n1Var.f1000o[i11][3] = this.f699c.u(this.f705p, i10, f02, i12);
                }
            } else {
                int i13 = i10 + 1;
                String[] strArr6 = n1Var.f1000o[i13];
                strArr6[0] = getResources().getStringArray(R.array.planets)[i10] + str2 + this.f705p[i10];
                String[] strArr7 = n1Var.f1000o[i13];
                strArr7[1] = getResources().getStringArray(R.array.planets)[this.f701f] + str2 + this.f705p[this.f701f];
                String[] strArr8 = n1Var.f1000o[i13];
                strArr8[c3] = getResources().getStringArray(R.array.planets)[this.g] + str2 + this.f705p[this.g];
                int i14 = this.f701f;
                int i15 = this.g;
                if (i14 == i15) {
                    n1Var.f1000o[i13][3] = this.f699c.u(this.f705p, i10, i15, this.f702i);
                } else {
                    n1Var.f1000o[i13][3] = this.f699c.u(this.f705p, i10, i14, i15);
                }
                i2 = 1;
            }
            i10 += i2;
            c3 = 2;
        }
        n1Var.f989b = new int[]{(int) getResources().getDimension(R.dimen.dp50)};
        int k02 = this.f699c.k0();
        m mVar4 = this.f699c;
        int i16 = bVar2.n;
        mVar4.getClass();
        int dimension = ((k02 - (i16 * 2)) - ((int) getResources().getDimension(R.dimen.dp90))) / 3;
        n1Var.f988a = new int[]{dimension, dimension, dimension, (int) getResources().getDimension(R.dimen.dp90)};
        n1Var.f1011z = R.id.table;
        n1Var.f1010y = R.id.freeze;
        this.f700d = this.f699c.r(this.f700d, n1Var);
        C0003b bVar3 = new C0003b(getContext());
        C0041n1 n1Var2 = new C0041n1(getContext());
        int[] iArr3 = new int[2];
        iArr3[1] = 5;
        iArr3[0] = 13;
        String[][] strArr9 = (String[][]) Array.newInstance(cls, iArr3);
        n1Var2.f1000o = strArr9;
        n1Var2.n = new int[]{bVar3.f735u, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        strArr9[0][0] = "Cs";
        String[] strArr10 = strArr9[0];
        strArr10[1] = "(A) Cusp Sub.L";
        strArr10[2] = "St.L of (A)";
        strArr10[3] = "Su.L of (A)";
        strArr10[4] = "Effective Links";
        n1Var2.f1004s = new boolean[]{false, true, true, true, true};
        m mVar5 = this.f699c;
        int i17 = this.f708s;
        double[] d11 = oVar.d();
        mVar5.getClass();
        double[] O02 = m.O0(d11, i17);
        int i18 = 0;
        while (i18 < 12) {
            int i19 = i(O02[i18], 0);
            i18++;
            n1Var2.f1000o[i18][0] = String.valueOf(i18);
            if (i19 != 1 || !this.f699c.Q(str)) {
                String[] strArr11 = n1Var2.f1000o[i18];
                strArr11[1] = getResources().getStringArray(R.array.planets)[i19] + str2 + this.f705p[i19];
                int f03 = this.f699c.f0(((N1) oVar3.f27e).f538c[i19]);
                String[] strArr12 = n1Var2.f1000o[i18];
                strArr12[2] = getResources().getStringArray(R.array.planets)[f03] + str2 + this.f705p[f03];
                N1 n13 = (N1) oVar3.f27e;
                String str5 = str;
                int i20 = i(n13.f538c[i19], 0);
                String[] strArr13 = n1Var2.f1000o[i18];
                strArr13[3] = getResources().getStringArray(R.array.planets)[i20] + str2 + this.f705p[i20];
                if (f03 == i20) {
                    str3 = str5;
                    str4 = str2;
                    n1Var2.f1000o[i18][4] = this.f699c.u(this.f705p, i19, i20, i(n13.f538c[i19], 1));
                } else {
                    str3 = str5;
                    str4 = str2;
                    n1Var2.f1000o[i18][4] = this.f699c.u(this.f705p, i19, f03, i20);
                }
            } else {
                n1Var2.n[i18] = getResources().getColor(R.color.BABYPINK, (Resources.Theme) null);
                String[] strArr14 = n1Var2.f1000o[i18];
                strArr14[1] = getResources().getStringArray(R.array.planets)[i19] + "*\n" + this.f705p[i19];
                String[] strArr15 = n1Var2.f1000o[i18];
                strArr15[2] = getResources().getStringArray(R.array.planets)[this.f701f] + str2 + this.f705p[this.f701f];
                String[] strArr16 = n1Var2.f1000o[i18];
                strArr16[3] = getResources().getStringArray(R.array.planets)[this.g] + str2 + this.f705p[this.g];
                int i21 = this.f701f;
                int i22 = this.g;
                if (i21 == i22) {
                    n1Var2.f1000o[i18][4] = this.f699c.u(this.f705p, i19, i22, this.f702i);
                } else {
                    n1Var2.f1000o[i18][4] = this.f699c.u(this.f705p, i19, i21, i22);
                }
                str3 = str;
                str4 = str2;
            }
            str2 = str4;
            str = str3;
        }
        n1Var2.f989b = new int[]{(int) getResources().getDimension(R.dimen.dp50)};
        int k03 = this.f699c.k0();
        m mVar6 = this.f699c;
        int i23 = bVar3.n;
        mVar6.getClass();
        int dimension2 = ((k03 - (i23 * 2)) - ((int) getResources().getDimension(R.dimen.dp40))) / 4;
        n1Var2.f988a = new int[]{(int) getResources().getDimension(R.dimen.dp40), dimension2, dimension2, dimension2, dimension2};
        n1Var2.f1011z = R.id.table2;
        n1Var2.f1010y = R.id.freeze2;
        View r2 = this.f699c.r(this.f700d, n1Var2);
        this.f700d = r2;
        return r2;
    }

    public final void onClick(View view) {
        int intValue = Integer.valueOf(a.C(this.f706q, "-")[2]).intValue();
        int intValue2 = Integer.valueOf(a.C(this.f706q, "-")[1]).intValue();
        int intValue3 = Integer.valueOf(a.C(this.f706q, "-")[0]).intValue();
        int intValue4 = Integer.valueOf(a.C(this.f707r, ":")[0]).intValue();
        int intValue5 = Integer.valueOf(a.C(this.f707r, ":")[1]).intValue();
        int intValue6 = Integer.valueOf(a.C(this.f707r, ":")[2]).intValue();
        int id = view.getId();
        if (id == R.id.btrdate) {
            new DatePickerDialog(getContext(), new A(this, 7), intValue, intValue2 - 1, intValue3).show();
        } else if (id == R.id.btrtime) {
            new C0001a0(getContext(), new j((Object) this, 6), intValue4, intValue5, intValue6).show();
        } else if (id == R.id.save) {
            X0 x02 = this.f703j;
            double d2 = ((double) x02.f653f) / 60.0d;
            double d3 = ((double) x02.g) / 3600.0d;
            X0 x03 = this.f703j;
            l lVar = new l(x03.f650c, x03.f649b, x03.f648a, d3 + d2 + ((double) x02.f652e) + 2.777777777777778E-6d);
            Bundle bundle = new Bundle();
            bundle.putString("name", this.f703j.f664s);
            bundle.putInt("day", this.f703j.f648a);
            bundle.putInt("month", this.f703j.f649b);
            bundle.putInt("year", this.f703j.f650c);
            bundle.putInt("hour", this.f703j.f652e);
            bundle.putInt("minute", this.f703j.f653f);
            bundle.putInt("second", this.f703j.g);
            bundle.putString("placeofbirth", this.f703j.f665t);
            bundle.putDouble("longitude", this.f703j.f654h);
            bundle.putDouble("latitude", this.f703j.f655i);
            bundle.putDouble("timezone", this.f703j.f656j);
            bundle.putDouble("dst", this.f703j.f657k);
            bundle.putDouble("rplongitude", this.f703j.n);
            bundle.putDouble("rplatitude", this.f703j.f660o);
            bundle.putDouble("rptimezone", this.f703j.f661p);
            bundle.putDouble("rpdst", this.f703j.f662q);
            bundle.putDouble("BTR", lVar.f1310a);
            bundle.putDouble("RP", this.f703j.f659m);
            bundle.putString("gender", this.f703j.f669x);
            bundle.putString("events", this.f703j.f666u);
            bundle.putString("notes", this.f703j.f667v);
            bundle.putInt("prashna", this.f703j.f651d);
            this.f699c.y(bundle, this.f703j.f668w);
            Toast.makeText(getContext(), "Saving complete !!!", 0).show();
        }
    }

    /* JADX WARNING: type inference failed for: r1v2, types: [H0.X0, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r1v21, types: [H0.X0, java.lang.Object] */
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f699c = new m(getContext());
        this.f700d = layoutInflater.inflate(R.layout.chart_table_holder, (ViewGroup) null);
        ? obj = new Object();
        this.f703j = obj;
        obj.f648a = getArguments().getInt("day");
        this.f703j.f649b = getArguments().getInt("month");
        this.f703j.f650c = getArguments().getInt("year");
        this.f703j.f652e = getArguments().getInt("hour");
        this.f703j.f653f = getArguments().getInt("minute");
        this.f703j.g = getArguments().getInt("second");
        this.f703j.f654h = getArguments().getDouble("placeLongitude");
        this.f703j.f655i = getArguments().getDouble("placeLatitude");
        this.f703j.f656j = getArguments().getDouble("timezone");
        this.f703j.f657k = getArguments().getDouble("dst");
        this.f703j.f651d = getArguments().getInt("prashna");
        this.f703j.f668w = getArguments().getString("filename");
        this.f703j.f665t = getArguments().getString("placeofbirth");
        this.f703j.f666u = getArguments().getString("events");
        this.f708s = getArguments().getInt("rotation");
        this.f703j.f664s = getArguments().getString("name");
        this.f703j.f667v = getArguments().getString("notes");
        this.f703j.f669x = getArguments().getString("gender");
        ? obj2 = new Object();
        this.f704o = obj2;
        obj2.f648a = getArguments().getInt("transit_day");
        this.f704o.f649b = getArguments().getInt("transit_month");
        this.f704o.f650c = getArguments().getInt("transit_year");
        this.f704o.f652e = getArguments().getInt("transit_hour");
        this.f704o.f653f = getArguments().getInt("transit_minute");
        this.f704o.g = getArguments().getInt("transit_second");
        this.f704o.f654h = getArguments().getDouble("transit_placeLongitude");
        this.f704o.f655i = getArguments().getDouble("transit_placeLatitude");
        this.f704o.f656j = getArguments().getDouble("transit_timezone");
        this.f704o.f657k = getArguments().getDouble("transit_dst");
        if (this.f703j.f651d == -1) {
            this.f700d.findViewById(R.id.btrsection).setVisibility(0);
        }
        f();
        return j();
    }

    public final void onResume() {
        super.onResume();
        f();
        j();
    }
}
