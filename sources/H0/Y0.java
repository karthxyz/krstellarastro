package H0;

import A.a;
import C.j;
import C0.m;
import I0.l;
import android.app.DatePickerDialog;
import android.content.ContentValues;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import com.guruvashishta.brahmaved.R;

public class Y0 extends Fragment implements View.OnClickListener {

    /* renamed from: c  reason: collision with root package name */
    public m f678c;

    /* renamed from: d  reason: collision with root package name */
    public View f679d;

    /* renamed from: f  reason: collision with root package name */
    public X0 f680f;
    public X0 g;

    /* renamed from: i  reason: collision with root package name */
    public Button f681i;

    /* renamed from: j  reason: collision with root package name */
    public Button f682j;

    /* renamed from: o  reason: collision with root package name */
    public int f683o;

    /* renamed from: p  reason: collision with root package name */
    public Button f684p;

    /* renamed from: q  reason: collision with root package name */
    public Button f685q;

    public static double h(ContentValues contentValues, ContentValues contentValues2, String str, String str2) {
        if (contentValues.containsKey(str)) {
            return contentValues.getAsDouble(str).doubleValue();
        }
        if (str2.equals("gmt")) {
            return a.f(contentValues2, str2, -1.0d);
        }
        return contentValues2.getAsDouble(str2).doubleValue();
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x00e6  */
    /* JADX WARNING: Removed duplicated region for block: B:14:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void f() {
        /*
            r13 = this;
            C0.m r0 = r13.f678c
            android.content.ContentValues r0 = r0.S()
            H0.X0 r1 = r13.f680f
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
            C0.m r1 = r13.f678c
            H0.X0 r10 = r13.f680f
            java.lang.String r10 = r10.f668w
            android.content.ContentValues r1 = r1.j0(r10)
            H0.X0 r10 = r13.f680f
            C0.m r11 = r13.f678c
            java.lang.String r12 = r10.f668w
            double r11 = r11.P(r12)
            r10.f658l = r11
            if (r1 == 0) goto L_0x006d
            H0.X0 r2 = r13.f680f
            java.lang.String r3 = "RP"
            java.lang.Double r3 = r1.getAsDouble(r3)
            double r3 = r3.doubleValue()
            r2.f659m = r3
            H0.X0 r2 = r13.f680f
            java.lang.String r3 = "rplongitude"
            double r3 = h(r1, r0, r3, r9)
            r2.n = r3
            H0.X0 r2 = r13.f680f
            java.lang.String r3 = "rplatitude"
            double r3 = h(r1, r0, r3, r8)
            r2.f660o = r3
            H0.X0 r2 = r13.f680f
            java.lang.String r3 = "rptimezone"
            double r3 = h(r1, r0, r3, r7)
            r2.f661p = r3
            H0.X0 r2 = r13.f680f
            java.lang.String r3 = "rpdst"
            double r0 = h(r1, r0, r3, r6)
            r2.f662q = r0
            goto L_0x00a0
        L_0x006d:
            H0.X0 r1 = r13.f680f
            goto L_0x0074
        L_0x0070:
            H0.X0 r1 = r13.f680f
            r1.f658l = r4
        L_0x0074:
            r1.f659m = r4
            java.lang.Double r4 = r0.getAsDouble(r9)
            double r4 = r4.doubleValue()
            r1.n = r4
            H0.X0 r1 = r13.f680f
            java.lang.Double r4 = r0.getAsDouble(r8)
            double r4 = r4.doubleValue()
            r1.f660o = r4
            H0.X0 r1 = r13.f680f
            double r2 = A.a.f(r0, r7, r2)
            r1.f661p = r2
            H0.X0 r1 = r13.f680f
            java.lang.Double r0 = r0.getAsDouble(r6)
            double r2 = r0.doubleValue()
            r1.f662q = r2
        L_0x00a0:
            android.view.View r0 = r13.f679d
            r1 = 2131296548(0x7f090124, float:1.8211016E38)
            android.view.View r0 = r0.findViewById(r1)
            android.widget.Button r0 = (android.widget.Button) r0
            r13.f684p = r0
            android.view.View r0 = r13.f679d
            r1 = 2131296561(0x7f090131, float:1.8211042E38)
            android.view.View r0 = r0.findViewById(r1)
            android.widget.Button r0 = (android.widget.Button) r0
            r13.f685q = r0
            android.widget.Button r0 = r13.f684p
            r0.setOnClickListener(r13)
            android.widget.Button r0 = r13.f685q
            r0.setOnClickListener(r13)
            android.view.View r0 = r13.f679d
            r1 = 2131297525(0x7f0904f5, float:1.8212997E38)
            android.view.View r0 = r0.findViewById(r1)
            r0.setOnClickListener(r13)
            android.view.View r0 = r13.f679d
            r1 = 2131297285(0x7f090405, float:1.821251E38)
            android.view.View r0 = r0.findViewById(r1)
            r0.setOnClickListener(r13)
            H0.X0 r0 = r13.f680f
            double r0 = r0.f658l
            r2 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L_0x0113
            I0.l r0 = new I0.l
            r0.<init>()
            H0.X0 r1 = r13.f680f
            double r1 = r1.f658l
            r0.j(r1)
            H0.X0 r1 = r13.f680f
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
        L_0x0113:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: H0.Y0.f():void");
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
        this.f678c.getClass();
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

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v32, resolved type: H0.W0[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v21, resolved type: H0.W0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v27, resolved type: H0.W0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v29, resolved type: H0.W0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v31, resolved type: H0.W0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v27, resolved type: H0.W0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v62, resolved type: H0.W0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v100, resolved type: H0.W0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v68, resolved type: H0.W0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v65, resolved type: H0.W0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v72, resolved type: H0.W0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v100, resolved type: H0.W0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v102, resolved type: H0.W0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v105, resolved type: H0.W0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v108, resolved type: H0.W0} */
    /* JADX WARNING: type inference failed for: r10v20, types: [H0.W0, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r7v26, types: [H0.W0, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r7v28, types: [H0.W0, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r7v30, types: [H0.W0, java.lang.Object] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.view.View j() {
        /*
            r53 = this;
            r0 = r53
            r3 = 0
            r4 = 1
            android.view.View r5 = r0.f679d
            r6 = 2131297249(0x7f0903e1, float:1.8212438E38)
            android.view.View r5 = r5.findViewById(r6)
            android.widget.TextView r5 = (android.widget.TextView) r5
            android.view.View r6 = r0.f679d
            r7 = 2131296508(0x7f0900fc, float:1.8210935E38)
            android.view.View r6 = r6.findViewById(r7)
            android.widget.TextView r6 = (android.widget.TextView) r6
            android.view.View r7 = r0.f679d
            r8 = 2131296510(0x7f0900fe, float:1.8210939E38)
            android.view.View r7 = r7.findViewById(r8)
            android.widget.TextView r7 = (android.widget.TextView) r7
            android.view.View r8 = r0.f679d
            r9 = 2131297379(0x7f090463, float:1.8212701E38)
            android.view.View r8 = r8.findViewById(r9)
            android.widget.TextView r8 = (android.widget.TextView) r8
            android.os.Bundle r9 = r53.getArguments()
            java.lang.String r10 = "name"
            java.lang.String r11 = ""
            java.lang.String r9 = r9.getString(r10, r11)
            r5.setText(r9)
            android.os.Bundle r5 = r53.getArguments()
            java.lang.String r9 = "placeofbirth"
            java.lang.String r5 = r5.getString(r9, r11)
            r8.setText(r5)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            H0.X0 r8 = r0.f680f
            int r8 = r8.f648a
            r5.append(r8)
            java.lang.String r8 = "-"
            r5.append(r8)
            H0.X0 r9 = r0.f680f
            int r9 = r9.f649b
            r5.append(r9)
            r5.append(r8)
            H0.X0 r9 = r0.f680f
            int r9 = r9.f650c
            r5.append(r9)
            java.lang.String r5 = r5.toString()
            r6.setText(r5)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            H0.X0 r6 = r0.f680f
            int r6 = r6.f652e
            r5.append(r6)
            java.lang.String r6 = ":"
            r5.append(r6)
            H0.X0 r9 = r0.f680f
            int r9 = r9.f653f
            r5.append(r9)
            r5.append(r6)
            H0.X0 r9 = r0.f680f
            int r9 = r9.g
            r5.append(r9)
            java.lang.String r5 = r5.toString()
            r7.setText(r5)
            android.widget.Button r5 = r0.f684p
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.util.Locale r9 = java.util.Locale.US
            H0.X0 r10 = r0.f680f
            int r10 = r10.f648a
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            java.lang.Object[] r12 = new java.lang.Object[r4]
            r12[r3] = r10
            java.lang.String r10 = "%02d"
            A.a.z(r9, r10, r12, r7, r8)
            H0.X0 r12 = r0.f680f
            int r12 = r12.f649b
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            java.lang.Object[] r13 = new java.lang.Object[r4]
            r13[r3] = r12
            A.a.z(r9, r10, r13, r7, r8)
            H0.X0 r8 = r0.f680f
            int r8 = r8.f650c
            r7.append(r8)
            java.lang.String r7 = r7.toString()
            r5.setText(r7)
            android.widget.Button r5 = r0.f685q
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            H0.X0 r8 = r0.f680f
            int r8 = r8.f652e
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            java.lang.Object[] r12 = new java.lang.Object[r4]
            r12[r3] = r8
            A.a.z(r9, r10, r12, r7, r6)
            H0.X0 r8 = r0.f680f
            int r8 = r8.f653f
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            java.lang.Object[] r12 = new java.lang.Object[r4]
            r12[r3] = r8
            A.a.z(r9, r10, r12, r7, r6)
            H0.X0 r6 = r0.f680f
            int r6 = r6.g
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            java.lang.Object[] r8 = new java.lang.Object[r4]
            r8[r3] = r6
            java.lang.String r6 = java.lang.String.format(r9, r10, r8)
            r7.append(r6)
            java.lang.String r6 = r7.toString()
            r5.setText(r6)
            H0.b r5 = new H0.b
            android.content.Context r6 = r53.getContext()
            r5.<init>(r6)
            android.view.View r6 = r0.f679d
            r7 = 2131296549(0x7f090125, float:1.8211018E38)
            android.view.View r6 = r6.findViewById(r7)
            android.widget.TextView r6 = (android.widget.TextView) r6
            android.view.View r7 = r0.f679d
            r8 = 2131296553(0x7f090129, float:1.8211026E38)
            android.view.View r7 = r7.findViewById(r8)
            android.widget.TextView r7 = (android.widget.TextView) r7
            android.view.View r8 = r0.f679d
            r9 = 2131296550(0x7f090126, float:1.821102E38)
            android.view.View r8 = r8.findViewById(r9)
            android.widget.TextView r8 = (android.widget.TextView) r8
            android.view.View r9 = r0.f679d
            r10 = 2131296551(0x7f090127, float:1.8211022E38)
            android.view.View r9 = r9.findViewById(r10)
            android.widget.TextView r9 = (android.widget.TextView) r9
            android.view.View r10 = r0.f679d
            r12 = 2131296552(0x7f090128, float:1.8211024E38)
            android.view.View r10 = r10.findViewById(r12)
            android.widget.TextView r10 = (android.widget.TextView) r10
            android.view.View r12 = r0.f679d
            r13 = 2131296554(0x7f09012a, float:1.8211028E38)
            android.view.View r12 = r12.findViewById(r13)
            android.widget.TextView r12 = (android.widget.TextView) r12
            android.view.View r13 = r0.f679d
            r14 = 2131296558(0x7f09012e, float:1.8211036E38)
            android.view.View r13 = r13.findViewById(r14)
            android.widget.TextView r13 = (android.widget.TextView) r13
            android.view.View r14 = r0.f679d
            r15 = 2131296555(0x7f09012b, float:1.821103E38)
            android.view.View r14 = r14.findViewById(r15)
            android.widget.TextView r14 = (android.widget.TextView) r14
            android.view.View r15 = r0.f679d
            r1 = 2131296556(0x7f09012c, float:1.8211032E38)
            android.view.View r1 = r15.findViewById(r1)
            android.widget.TextView r1 = (android.widget.TextView) r1
            android.view.View r15 = r0.f679d
            r2 = 2131296557(0x7f09012d, float:1.8211034E38)
            android.view.View r2 = r15.findViewById(r2)
            android.widget.TextView r2 = (android.widget.TextView) r2
            A0.o r15 = new A0.o
            android.content.Context r18 = r53.getContext()
            H0.X0 r4 = r0.f680f
            int r3 = r4.f648a
            r33 = r11
            int r11 = r4.f649b
            r34 = r2
            int r2 = r4.f650c
            r35 = r1
            int r1 = r4.f652e
            r36 = r14
            int r14 = r4.f653f
            r37 = r13
            int r13 = r4.g
            r38 = r9
            r39 = r10
            double r9 = r4.f654h
            r40 = r7
            r41 = r8
            double r7 = r4.f655i
            r42 = r5
            r43 = r6
            double r5 = r4.f656j
            r29 = r5
            double r4 = r4.f657k
            r17 = r15
            r19 = r3
            r20 = r11
            r21 = r2
            r22 = r1
            r23 = r14
            r24 = r13
            r25 = r9
            r27 = r7
            r31 = r4
            r17.<init>(r18, r19, r20, r21, r22, r23, r24, r25, r27, r29, r31)
            java.lang.Object r1 = r15.f26d
            H0.M1 r1 = (H0.M1) r1
            r2 = 80
            r1.f516d = r2
            r15.b()
            r15.k()
            android.content.res.Resources r1 = r53.getResources()
            r3 = 2130903153(0x7f030071, float:1.7413116E38)
            java.lang.String[] r1 = r1.getStringArray(r3)
            java.lang.Object r4 = r15.f27e
            H0.N1 r4 = (H0.N1) r4
            double r4 = r4.f537b
            r6 = 4629137466983448576(0x403e000000000000, double:30.0)
            double r4 = r4 / r6
            int r4 = (int) r4
            r5 = r42
            int[] r5 = r5.f719c
            r4 = r5[r4]
            r1 = r1[r4]
            r4 = r43
            r4.setText(r1)
            android.content.res.Resources r1 = r53.getResources()
            java.lang.String[] r1 = r1.getStringArray(r3)
            C0.m r4 = r0.f678c
            java.lang.Object r8 = r15.f27e
            H0.N1 r8 = (H0.N1) r8
            double r8 = r8.f537b
            r10 = 0
            int r4 = r4.n0(r8, r10)
            r1 = r1[r4]
            r4 = r40
            r4.setText(r1)
            android.content.res.Resources r1 = r53.getResources()
            java.lang.String[] r1 = r1.getStringArray(r3)
            java.lang.Object r4 = r15.f27e
            H0.N1 r4 = (H0.N1) r4
            double r8 = r4.f537b
            int r4 = r0.i(r8, r10)
            r1 = r1[r4]
            r8 = r41
            r8.setText(r1)
            android.content.res.Resources r1 = r53.getResources()
            java.lang.String[] r1 = r1.getStringArray(r3)
            java.lang.Object r4 = r15.f27e
            H0.N1 r4 = (H0.N1) r4
            double r8 = r4.f537b
            r4 = 1
            int r8 = r0.i(r8, r4)
            r1 = r1[r8]
            r9 = r38
            r9.setText(r1)
            android.content.res.Resources r1 = r53.getResources()
            java.lang.String[] r1 = r1.getStringArray(r3)
            C0.m r4 = r0.f678c
            java.lang.Object r8 = r15.f27e
            H0.N1 r8 = (H0.N1) r8
            double r8 = r8.f537b
            r10 = 3
            int r4 = r4.n0(r8, r10)
            r1 = r1[r4]
            r10 = r39
            r10.setText(r1)
            android.content.res.Resources r1 = r53.getResources()
            java.lang.String[] r1 = r1.getStringArray(r3)
            java.lang.Object r4 = r15.f27e
            H0.N1 r4 = (H0.N1) r4
            double[] r4 = r4.f538c
            r8 = 1
            r9 = r4[r8]
            double r9 = r9 / r6
            int r4 = (int) r9
            r4 = r5[r4]
            r1 = r1[r4]
            r12.setText(r1)
            android.content.res.Resources r1 = r53.getResources()
            java.lang.String[] r1 = r1.getStringArray(r3)
            C0.m r4 = r0.f678c
            java.lang.Object r5 = r15.f27e
            H0.N1 r5 = (H0.N1) r5
            double[] r5 = r5.f538c
            r6 = 1
            r7 = r5[r6]
            r5 = 0
            int r4 = r4.n0(r7, r5)
            r1 = r1[r4]
            r13 = r37
            r13.setText(r1)
            android.content.res.Resources r1 = r53.getResources()
            java.lang.String[] r1 = r1.getStringArray(r3)
            java.lang.Object r4 = r15.f27e
            H0.N1 r4 = (H0.N1) r4
            double[] r4 = r4.f538c
            r7 = r4[r6]
            int r4 = r0.i(r7, r5)
            r1 = r1[r4]
            r14 = r36
            r14.setText(r1)
            android.content.res.Resources r1 = r53.getResources()
            java.lang.String[] r1 = r1.getStringArray(r3)
            java.lang.Object r4 = r15.f27e
            H0.N1 r4 = (H0.N1) r4
            double[] r4 = r4.f538c
            r7 = r4[r6]
            int r4 = r0.i(r7, r6)
            r1 = r1[r4]
            r4 = r35
            r4.setText(r1)
            android.content.res.Resources r1 = r53.getResources()
            java.lang.String[] r1 = r1.getStringArray(r3)
            C0.m r4 = r0.f678c
            java.lang.Object r5 = r15.f27e
            H0.N1 r5 = (H0.N1) r5
            double[] r5 = r5.f538c
            r7 = r5[r6]
            r5 = 3
            int r4 = r4.n0(r7, r5)
            r1 = r1[r4]
            r4 = r34
            r4.setText(r1)
            H0.X0 r1 = r0.f680f
            int r4 = r1.f652e
            double r4 = (double) r4
            int r6 = r1.f653f
            double r6 = (double) r6
            r8 = 4633641066610819072(0x404e000000000000, double:60.0)
            double r6 = r6 / r8
            double r6 = r6 + r4
            int r4 = r1.g
            double r4 = (double) r4
            r10 = 4660134898793709568(0x40ac200000000000, double:3600.0)
            double r4 = r4 / r10
            double r21 = r4 + r6
            I0.l r4 = new I0.l
            H0.X0 r5 = r0.f680f
            int r6 = r5.f650c
            int r7 = r5.f649b
            int r5 = r5.f648a
            r17 = r4
            r18 = r6
            r19 = r7
            r20 = r5
            r17.<init>(r18, r19, r20, r21)
            r1.f663r = r4
            android.widget.Button r1 = r0.f681i
            C0.m r4 = r0.f678c
            H0.X0 r5 = r0.g
            int r6 = r5.f648a
            int r7 = r5.f649b
            int r5 = r5.f650c
            r4.getClass()
            java.lang.String r4 = C0.m.G(r6, r7, r5)
            r1.setText(r4)
            android.widget.Button r1 = r0.f682j
            C0.m r4 = r0.f678c
            H0.X0 r5 = r0.g
            int r6 = r5.f652e
            int r7 = r5.f653f
            int r5 = r5.g
            r4.getClass()
            java.lang.String r4 = C0.m.I(r6, r7, r5)
            r1.setText(r4)
            H0.X0 r1 = r0.g
            int r4 = r1.f652e
            double r4 = (double) r4
            int r6 = r1.f653f
            double r6 = (double) r6
            double r6 = r6 / r8
            double r6 = r6 + r4
            int r4 = r1.g
            double r4 = (double) r4
            double r4 = r4 / r10
            double r14 = r4 + r6
            I0.l r4 = new I0.l
            H0.X0 r5 = r0.g
            int r11 = r5.f650c
            int r12 = r5.f649b
            int r13 = r5.f648a
            r10 = r4
            r10.<init>(r11, r12, r13, r14)
            r1.f663r = r4
            A0.o r1 = new A0.o
            android.content.Context r18 = r53.getContext()
            H0.X0 r4 = r0.f680f
            int r5 = r4.f648a
            int r6 = r4.f649b
            int r7 = r4.f650c
            int r10 = r4.f652e
            int r11 = r4.f653f
            int r12 = r4.g
            double r13 = r4.f654h
            double r8 = r4.f655i
            double r2 = r4.f656j
            r29 = r2
            double r2 = r4.f657k
            r17 = r1
            r19 = r5
            r20 = r6
            r21 = r7
            r22 = r10
            r23 = r11
            r24 = r12
            r25 = r13
            r27 = r8
            r31 = r2
            r17.<init>(r18, r19, r20, r21, r22, r23, r24, r25, r27, r29, r31)
            A0.o r2 = new A0.o
            android.content.Context r38 = r53.getContext()
            H0.X0 r3 = r0.g
            int r4 = r3.f648a
            int r5 = r3.f649b
            int r6 = r3.f650c
            int r7 = r3.f652e
            int r8 = r3.f653f
            int r9 = r3.g
            double r10 = r3.f654h
            double r12 = r3.f655i
            double r14 = r3.f656j
            r24 = r1
            double r0 = r3.f657k
            r37 = r2
            r39 = r4
            r40 = r5
            r41 = r6
            r42 = r7
            r43 = r8
            r44 = r9
            r45 = r10
            r47 = r12
            r49 = r14
            r51 = r0
            r37.<init>(r38, r39, r40, r41, r42, r43, r44, r45, r47, r49, r51)
            r0 = r24
            java.lang.Object r1 = r0.f26d
            H0.M1 r1 = (H0.M1) r1
            r3 = 80
            r1.f516d = r3
            r0.b()
            java.lang.Object r1 = r2.f26d
            H0.M1 r1 = (H0.M1) r1
            r1.f516d = r3
            r2.k()
            r2.b()
            r2.k()
            B.d r4 = new B.d
            android.content.Context r1 = r53.getContext()
            r4.<init>(r1)
            r1 = r53
            C0.m r3 = r1.f678c
            java.lang.String r12 = "daysInYear"
            float r6 = r3.b0(r12)
            java.lang.Object r3 = r0.f27e
            H0.N1 r3 = (H0.N1) r3
            double[] r3 = r3.f538c
            r5 = 1
            r7 = r3[r5]
            H0.X0 r3 = r1.f680f
            I0.l r3 = r3.f663r
            double r9 = r3.f1310a
            android.content.res.Resources r3 = r53.getResources()
            r5 = 2130903153(0x7f030071, float:1.7413116E38)
            java.lang.String[] r11 = r3.getStringArray(r5)
            r5 = 4
            H0.g[] r3 = r4.a(r5, r6, r7, r9, r11)
            C0.m r4 = r1.f678c
            H0.X0 r5 = r1.f680f
            int r5 = r5.f651d
            int r5 = r1.f683o
            r21 = -1
            r22 = -1
            r20 = -1
            r17 = r4
            r18 = r0
            r19 = r0
            r23 = r5
            java.lang.String[] r4 = r17.H(r18, r19, r20, r21, r22, r23)
            r5 = 4
            H0.W0[] r6 = new H0.W0[r5]
            H0.X0 r7 = r1.g
            I0.l r7 = r7.f663r
            double r7 = r7.f1310a
            r9 = 0
            H0.g r7 = B.d.e(r9, r7, r3)
            H0.X0 r8 = r1.g
            I0.l r8 = r8.f663r
            double r8 = r8.f1310a
            r10 = 1
            H0.g r8 = B.d.e(r10, r8, r3)
            H0.X0 r9 = r1.g
            I0.l r9 = r9.f663r
            double r9 = r9.f1310a
            r11 = 2
            H0.g r9 = B.d.e(r11, r9, r3)
            H0.X0 r10 = r1.g
            I0.l r10 = r10.f663r
            double r13 = r10.f1310a
            r10 = 3
            H0.g r3 = B.d.e(r10, r13, r3)
            H0.W0 r10 = new H0.W0
            r10.<init>()
            r13 = 0
            r6[r13] = r10
            java.lang.String r14 = r7.f850c
            int r14 = r1.g(r14)
            r10.f638a = r14
            r10 = r6[r13]
            double r13 = r7.f851d
            r10.f639b = r13
            double r13 = r7.f852e
            r10.f640c = r13
            H0.W0 r7 = new H0.W0
            r7.<init>()
            r10 = 1
            r6[r10] = r7
            java.lang.String r13 = r8.f850c
            int r13 = r1.g(r13)
            r7.f638a = r13
            r7 = r6[r10]
            double r13 = r8.f851d
            r7.f639b = r13
            double r13 = r8.f852e
            r7.f640c = r13
            H0.W0 r7 = new H0.W0
            r7.<init>()
            r6[r11] = r7
            java.lang.String r8 = r9.f850c
            int r8 = r1.g(r8)
            r7.f638a = r8
            r7 = r6[r11]
            double r13 = r9.f851d
            r7.f639b = r13
            double r8 = r9.f852e
            r7.f640c = r8
            H0.W0 r7 = new H0.W0
            r7.<init>()
            r8 = 3
            r6[r8] = r7
            java.lang.String r9 = r3.f850c
            int r9 = r1.g(r9)
            r7.f638a = r9
            r7 = r6[r8]
            double r8 = r3.f851d
            r7.f639b = r8
            double r8 = r3.f852e
            r7.f640c = r8
            android.view.View r3 = r1.f679d
            r7 = 2131297558(0x7f090516, float:1.8213064E38)
            android.view.View r3 = r3.findViewById(r7)
            android.widget.TextView r3 = (android.widget.TextView) r3
            r7 = 0
            r3.setVisibility(r7)
            java.lang.String r8 = "Current Dasha Bhukti Significators"
            r3.setText(r8)
            android.view.View r3 = r1.f679d
            r8 = 2131297275(0x7f0903fb, float:1.821249E38)
            android.view.View r3 = r3.findViewById(r8)
            android.widget.TextView r3 = (android.widget.TextView) r3
            r3.setVisibility(r7)
            java.lang.String r8 = "+  Do not have any planets in their star, sub and subsub; #  Sub sub lord; $  Located in House; =  Star lord; ^  Planet in own star/sub/subsub; *  Based on Current Dasha/Bhukti"
            r3.setText(r8)
            android.view.View r3 = r1.f679d
            r8 = 2131297279(0x7f0903ff, float:1.8212498E38)
            android.view.View r3 = r3.findViewById(r8)
            android.widget.TextView r3 = (android.widget.TextView) r3
            r3.setVisibility(r7)
            java.lang.String r8 = "Current Transit Significators"
            r3.setText(r8)
            H0.n1 r3 = new H0.n1
            android.content.Context r8 = r53.getContext()
            r3.<init>(r8)
            int[] r8 = new int[r11]
            r9 = 1
            r8[r9] = r9
            r10 = 5
            r8[r7] = r10
            java.lang.Class<java.lang.String> r13 = java.lang.String.class
            java.lang.Object r8 = java.lang.reflect.Array.newInstance(r13, r8)
            java.lang.String[][] r8 = (java.lang.String[][]) r8
            r3.f1000o = r8
            int[] r8 = new int[r11]
            r14 = 3
            r8[r9] = r14
            r8[r7] = r10
            java.lang.Object r8 = java.lang.reflect.Array.newInstance(r13, r8)
            java.lang.String[][] r8 = (java.lang.String[][]) r8
            r3.f1001p = r8
            java.lang.String[][] r14 = r3.f1000o
            r15 = r14[r7]
            r15[r7] = r33
            r15 = r14[r9]
            java.lang.String r9 = "Dasha"
            r15[r7] = r9
            r15 = r14[r11]
            java.lang.String r17 = "Bhukti"
            r15[r7] = r17
            r15 = 3
            r18 = r14[r15]
            java.lang.String r15 = "Antara"
            r18[r7] = r15
            r14 = r14[r5]
            java.lang.String r18 = "Shookshma"
            r14[r7] = r18
            r8 = r8[r7]
            android.content.res.Resources r14 = r53.getResources()
            r10 = 2131886724(0x7f120284, float:1.9408035E38)
            java.lang.String r14 = r14.getString(r10)
            r8[r7] = r14
            java.lang.String[][] r8 = r3.f1001p
            r8 = r8[r7]
            java.lang.String r7 = "Effective Links"
            r14 = 1
            r8[r14] = r7
            java.lang.String r20 = "Dasha Timeline"
            r8[r11] = r20
            r8 = 3
            boolean[] r10 = new boolean[r8]
            r10 = {0, 1, 0} // fill-array
            r3.f1005t = r10
            r8 = 0
        L_0x058a:
            r10 = 2130903151(0x7f03006f, float:1.7413112E38)
            if (r8 >= r5) goto L_0x06dd
            java.lang.String[][] r5 = r3.f1001p
            int r22 = r8 + 1
            r5 = r5[r22]
            android.content.res.Resources r14 = r53.getResources()
            java.lang.String[] r10 = r14.getStringArray(r10)
            r14 = r6[r8]
            int r14 = r14.f638a
            r10 = r10[r14]
            r14 = 0
            r5[r14] = r10
            java.lang.String[][] r5 = r3.f1001p
            r5 = r5[r22]
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            C0.m r14 = r1.f678c
            r11 = r6[r8]
            r25 = r3
            r24 = r4
            double r3 = r11.f639b
            java.lang.String r11 = " to "
            A.a.v(r14, r3, r10, r11)
            C0.m r3 = r1.f678c
            r4 = r6[r8]
            r11 = r15
            double r14 = r4.f640c
            java.lang.String r3 = r3.k(r14)
            r10.append(r3)
            java.lang.String r3 = r10.toString()
            r4 = 2
            r5[r4] = r3
            C0.m r3 = r1.f678c
            java.lang.Object r4 = r0.f27e
            H0.N1 r4 = (H0.N1) r4
            double[] r4 = r4.f538c
            r5 = r6[r8]
            int r5 = r5.f638a
            r14 = r4[r5]
            int r3 = r3.f0(r14)
            java.lang.Object r4 = r0.f27e
            H0.N1 r4 = (H0.N1) r4
            double[] r5 = r4.f538c
            r10 = r6[r8]
            int r10 = r10.f638a
            r14 = r5[r10]
            r5 = 0
            int r10 = r1.i(r14, r5)
            r5 = r6[r8]
            int r5 = r5.f638a
            r14 = 1
            if (r5 != r14) goto L_0x0697
            C0.m r5 = r1.f678c
            java.lang.String r15 = "MOON_PRG_CUS"
            boolean r5 = r5.Q(r15)
            if (r5 == 0) goto L_0x0697
            B.d r3 = new B.d
            android.content.Context r5 = r53.getContext()
            r3.<init>(r5)
            C0.m r5 = r1.f678c
            float r39 = r5.b0(r12)
            double[] r4 = r4.f538c
            r40 = r4[r14]
            H0.X0 r4 = r1.f680f
            I0.l r4 = r4.f663r
            double r4 = r4.f1310a
            android.content.res.Resources r10 = r53.getResources()
            r14 = 2130903153(0x7f030071, float:1.7413116E38)
            java.lang.String[] r44 = r10.getStringArray(r14)
            r38 = 3
            r37 = r3
            r42 = r4
            H0.g[] r3 = r37.a(r38, r39, r40, r42, r44)
            java.lang.Object r4 = r2.f27e
            H0.N1 r4 = (H0.N1) r4
            I0.l r4 = r4.f542h
            double r4 = r4.f1310a
            r10 = 0
            java.lang.String r4 = B.d.f(r10, r4, r3)
            int r4 = r1.g(r4)
            java.lang.Object r5 = r2.f27e
            H0.N1 r5 = (H0.N1) r5
            I0.l r10 = r5.f542h
            double r14 = r10.f1310a
            r10 = 1
            java.lang.String r14 = B.d.f(r10, r14, r3)
            int r10 = r1.g(r14)
            I0.l r5 = r5.f542h
            double r14 = r5.f1310a
            r5 = 2
            java.lang.String r3 = B.d.f(r5, r14, r3)
            int r3 = r1.g(r3)
            if (r4 != r10) goto L_0x067c
            r5 = r25
            java.lang.String[][] r4 = r5.f1001p
            r4 = r4[r22]
            C0.m r14 = r1.f678c
            r8 = r6[r8]
            int r8 = r8.f638a
            r15 = r24
            java.lang.String r3 = r14.u(r15, r8, r10, r3)
            r14 = 1
            r4[r14] = r3
            goto L_0x0692
        L_0x067c:
            r15 = r24
            r5 = r25
            r14 = 1
            java.lang.String[][] r3 = r5.f1001p
            r3 = r3[r22]
            C0.m r14 = r1.f678c
            r8 = r6[r8]
            int r8 = r8.f638a
            java.lang.String r4 = r14.u(r15, r8, r4, r10)
            r8 = 1
            r3[r8] = r4
        L_0x0692:
            r25 = r11
            r24 = r12
            goto L_0x06d0
        L_0x0697:
            r15 = r24
            r5 = r25
            if (r3 != r10) goto L_0x06bb
            java.lang.String[][] r3 = r5.f1001p
            r3 = r3[r22]
            C0.m r14 = r1.f678c
            r8 = r6[r8]
            int r8 = r8.f638a
            double[] r4 = r4.f538c
            r25 = r11
            r24 = r12
            r11 = r4[r8]
            r4 = 1
            int r11 = r1.i(r11, r4)
            java.lang.String r8 = r14.u(r15, r8, r10, r11)
            r3[r4] = r8
            goto L_0x06d0
        L_0x06bb:
            r25 = r11
            r24 = r12
            r4 = 1
            java.lang.String[][] r11 = r5.f1001p
            r11 = r11[r22]
            C0.m r12 = r1.f678c
            r8 = r6[r8]
            int r8 = r8.f638a
            java.lang.String r3 = r12.u(r15, r8, r3, r10)
            r11[r4] = r3
        L_0x06d0:
            r3 = r5
            r4 = r15
            r8 = r22
            r12 = r24
            r15 = r25
            r5 = 4
            r11 = 2
            r14 = 1
            goto L_0x058a
        L_0x06dd:
            r5 = r3
            r25 = r15
            r15 = r4
            android.content.res.Resources r3 = r53.getResources()
            r4 = 2131165357(0x7f0700ad, float:1.7944929E38)
            float r3 = r3.getDimension(r4)
            int r3 = (int) r3
            int[] r3 = new int[]{r3}
            r5.f989b = r3
            android.content.res.Resources r3 = r53.getResources()
            float r3 = r3.getDimension(r4)
            int r3 = (int) r3
            int[] r3 = new int[]{r3}
            r5.f994h = r3
            android.content.res.Resources r3 = r53.getResources()
            r8 = 2131165362(0x7f0700b2, float:1.7944939E38)
            float r3 = r3.getDimension(r8)
            int r3 = (int) r3
            int[] r3 = new int[]{r3}
            r5.f988a = r3
            android.content.res.Resources r3 = r53.getResources()
            r11 = 2131165360(0x7f0700b0, float:1.7944935E38)
            float r3 = r3.getDimension(r11)
            int r3 = (int) r3
            android.content.res.Resources r12 = r53.getResources()
            r14 = 2131166031(0x7f07034f, float:1.7946296E38)
            float r12 = r12.getDimension(r14)
            int r12 = (int) r12
            android.content.res.Resources r14 = r53.getResources()
            r11 = 2131165344(0x7f0700a0, float:1.7944902E38)
            float r11 = r14.getDimension(r11)
            int r11 = (int) r11
            int[] r3 = new int[]{r3, r12, r11}
            r5.g = r3
            r3 = 2131297660(0x7f09057c, float:1.8213271E38)
            r5.f1011z = r3
            r3 = 2131296884(0x7f090274, float:1.8211697E38)
            r5.f1010y = r3
            C0.m r3 = r1.f678c
            android.view.View r11 = r1.f679d
            android.view.View r3 = r3.r(r11, r5)
            r1.f679d = r3
            H0.n1 r3 = new H0.n1
            android.content.Context r5 = r53.getContext()
            r3.<init>(r5)
            r5 = 2
            int[] r11 = new int[r5]
            r12 = 1
            r11[r12] = r12
            r14 = 9
            r26 = 0
            r11[r26] = r14
            java.lang.Object r11 = java.lang.reflect.Array.newInstance(r13, r11)
            java.lang.String[][] r11 = (java.lang.String[][]) r11
            r3.f1000o = r11
            int[] r11 = new int[r5]
            r5 = 6
            r11[r12] = r5
            r11[r26] = r14
            java.lang.Object r5 = java.lang.reflect.Array.newInstance(r13, r11)
            java.lang.String[][] r5 = (java.lang.String[][]) r5
            r3.f1001p = r5
            java.lang.String[][] r11 = r3.f1000o
            r11 = r11[r26]
            r11[r26] = r33
            r5 = r5[r26]
            android.content.res.Resources r11 = r53.getResources()
            r12 = 2131886724(0x7f120284, float:1.9408035E38)
            java.lang.String r11 = r11.getString(r12)
            r5[r26] = r11
            java.lang.String[][] r5 = r3.f1001p
            r5 = r5[r26]
            android.content.res.Resources r11 = r53.getResources()
            r12 = 2131886860(0x7f12030c, float:1.940831E38)
            java.lang.String r11 = r11.getString(r12)
            r12 = 1
            r5[r12] = r11
            java.lang.String[][] r5 = r3.f1001p
            r5 = r5[r26]
            android.content.res.Resources r11 = r53.getResources()
            r12 = 2131886896(0x7f120330, float:1.9408384E38)
            java.lang.String r11 = r11.getString(r12)
            r12 = 2
            r5[r12] = r11
            java.lang.String[][] r5 = r3.f1001p
            r5 = r5[r26]
            r11 = 3
            r5[r11] = r7
            java.lang.String r7 = "StarLord End"
            r11 = 4
            r5[r11] = r7
            java.lang.String r7 = "SubLord End"
            r11 = 5
            r5[r11] = r7
            r5 = 6
            boolean[] r7 = new boolean[r5]
            r7 = {1, 1, 1, 1, 0, 0} // fill-array
            r3.f1005t = r7
            java.lang.String[][] r5 = r3.f1000o
            r7 = r5[r26]
            r7[r26] = r33
            r7 = 1
            r11 = r5[r7]
            r11[r26] = r9
            r7 = 2
            r9 = r5[r7]
            r9[r26] = r17
            r7 = 3
            r9 = r5[r7]
            r9[r26] = r25
            r7 = 4
            r9 = r5[r7]
            r9[r26] = r18
            r7 = 5
            r9 = r5[r7]
            java.lang.String r7 = "Lagna"
            r9[r26] = r7
            r7 = 6
            r9 = r5[r7]
            java.lang.String r7 = "Bhava 2"
            r9[r26] = r7
            r7 = 7
            r7 = r5[r7]
            java.lang.String r9 = "Bhava 7"
            r7[r26] = r9
            r7 = 8
            r5 = r5[r7]
            java.lang.String r7 = "Moon"
            r5[r26] = r7
            r5 = 1
            r7 = 0
        L_0x0809:
            java.lang.String r13 = "\n"
            r14 = 4
            if (r7 >= r14) goto L_0x0950
            r14 = r6[r7]
            java.lang.String[][] r8 = r3.f1001p
            r8 = r8[r5]
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            android.content.res.Resources r11 = r53.getResources()
            java.lang.String[] r11 = r11.getStringArray(r10)
            int r12 = r14.f638a
            r11 = r11[r12]
            r4.append(r11)
            r4.append(r13)
            int r11 = r14.f638a
            r11 = r15[r11]
            r4.append(r11)
            java.lang.String r4 = r4.toString()
            r11 = 0
            r8[r11] = r4
            C0.m r4 = r1.f678c
            java.lang.Object r8 = r2.f27e
            H0.N1 r8 = (H0.N1) r8
            double[] r8 = r8.f538c
            int r11 = r14.f638a
            r11 = r8[r11]
            int r4 = r4.f0(r11)
            java.lang.String[][] r8 = r3.f1001p
            r8 = r8[r5]
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            android.content.res.Resources r12 = r53.getResources()
            java.lang.String[] r12 = r12.getStringArray(r10)
            r12 = r12[r4]
            r11.append(r12)
            r11.append(r13)
            r12 = r15[r4]
            r11.append(r12)
            java.lang.String r11 = r11.toString()
            r12 = 1
            r8[r12] = r11
            java.lang.Object r8 = r2.f27e
            H0.N1 r8 = (H0.N1) r8
            double[] r11 = r8.f538c
            int r12 = r14.f638a
            r9 = r11[r12]
            r11 = 0
            int r9 = r1.i(r9, r11)
            java.lang.String[][] r10 = r3.f1001p
            r10 = r10[r5]
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            android.content.res.Resources r12 = r53.getResources()
            r28 = r6
            r6 = 2130903151(0x7f03006f, float:1.7413112E38)
            java.lang.String[] r12 = r12.getStringArray(r6)
            r6 = r12[r9]
            r11.append(r6)
            r11.append(r13)
            r6 = r15[r9]
            r11.append(r6)
            java.lang.String r6 = r11.toString()
            r11 = 2
            r10[r11] = r6
            if (r4 != r9) goto L_0x08c2
            java.lang.String[][] r4 = r3.f1001p
            r4 = r4[r5]
            C0.m r6 = r1.f678c
            int r10 = r14.f638a
            double[] r11 = r8.f538c
            r12 = r11[r10]
            r11 = 1
            int r12 = r1.i(r12, r11)
            java.lang.String r6 = r6.u(r15, r10, r9, r12)
            r10 = 3
            r4[r10] = r6
            goto L_0x08d1
        L_0x08c2:
            r10 = 3
            java.lang.String[][] r6 = r3.f1001p
            r6 = r6[r5]
            C0.m r11 = r1.f678c
            int r12 = r14.f638a
            java.lang.String r4 = r11.u(r15, r12, r4, r9)
            r6[r10] = r4
        L_0x08d1:
            C0.m r4 = r1.f678c
            double[] r6 = r8.f538c
            int r9 = r14.f638a
            r9 = r6[r9]
            r4.getClass()
            int r4 = C0.m.e0(r9)
            C0.m r6 = r1.f678c
            r9 = 1
            int r4 = r4 + r9
            int r4 = r4 * 800
            double r9 = (double) r4
            r11 = 4633641066610819072(0x404e000000000000, double:60.0)
            double r9 = r9 / r11
            r6.getClass()
            r4 = 360(0x168, float:5.04E-43)
            double r9 = C0.m.I0(r9, r4)
            r11 = 4549666047238943330(0x3f23a92a30553262, double:1.5000000000000001E-4)
            double r38 = r9 + r11
            java.lang.String[][] r4 = r3.f1001p
            r4 = r4[r5]
            C0.m r6 = r1.f678c
            int r9 = r14.f638a
            H0.X0 r10 = r1.g
            I0.l r10 = r10.f663r
            double r10 = r10.f1310a
            H0.X0 r12 = r1.f680f
            double r12 = r12.f656j
            r36 = r6
            r37 = r9
            r40 = r10
            r42 = r12
            java.lang.String r6 = r36.l0(r37, r38, r40, r42)
            r9 = 4
            r4[r9] = r6
            java.lang.String[][] r4 = r3.f1001p
            r4 = r4[r5]
            C0.m r6 = r1.f678c
            int r9 = r14.f638a
            double[] r8 = r8.f538c
            r38 = r8[r9]
            H0.X0 r8 = r1.g
            I0.l r8 = r8.f663r
            double r10 = r8.f1310a
            H0.X0 r8 = r1.f680f
            double r12 = r8.f656j
            r36 = r6
            r37 = r9
            r40 = r10
            r42 = r12
            java.lang.String r6 = r36.p0(r37, r38, r40, r42)
            r8 = 5
            r4[r8] = r6
            r4 = 1
            int r5 = r5 + r4
            int r7 = r7 + r4
            r6 = r28
            r4 = 2131165357(0x7f0700ad, float:1.7944929E38)
            r8 = 2131165362(0x7f0700b2, float:1.7944939E38)
            r10 = 2130903151(0x7f03006f, float:1.7413112E38)
            goto L_0x0809
        L_0x0950:
            r4 = 1
            C0.m r6 = r1.f678c
            int r7 = r1.f683o
            double[] r0 = r0.d()
            r6.getClass()
            double[] r0 = C0.m.O0(r0, r7)
            r6 = 0
            r7 = 6
            int[] r7 = new int[]{r6, r4, r7}
            r4 = r6
        L_0x0967:
            r8 = 3
            if (r4 >= r8) goto L_0x0aa3
            r8 = r7[r4]
            r8 = r0[r8]
            int r8 = r1.i(r8, r6)
            java.lang.String[][] r6 = r3.f1001p
            r6 = r6[r5]
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            android.content.res.Resources r10 = r53.getResources()
            r11 = 2130903151(0x7f03006f, float:1.7413112E38)
            java.lang.String[] r10 = r10.getStringArray(r11)
            r10 = r10[r8]
            r9.append(r10)
            r9.append(r13)
            r10 = r15[r8]
            r9.append(r10)
            java.lang.String r9 = r9.toString()
            r10 = 0
            r6[r10] = r9
            C0.m r6 = r1.f678c
            java.lang.Object r9 = r2.f27e
            H0.N1 r9 = (H0.N1) r9
            double[] r9 = r9.f538c
            r10 = r9[r8]
            int r6 = r6.f0(r10)
            java.lang.String[][] r9 = r3.f1001p
            r9 = r9[r5]
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            android.content.res.Resources r11 = r53.getResources()
            r12 = 2130903151(0x7f03006f, float:1.7413112E38)
            java.lang.String[] r11 = r11.getStringArray(r12)
            r11 = r11[r6]
            r10.append(r11)
            r10.append(r13)
            r11 = r15[r6]
            r10.append(r11)
            java.lang.String r10 = r10.toString()
            r11 = 1
            r9[r11] = r10
            java.lang.Object r9 = r2.f27e
            H0.N1 r9 = (H0.N1) r9
            double[] r10 = r9.f538c
            r11 = r10[r8]
            r10 = 0
            int r11 = r1.i(r11, r10)
            java.lang.String[][] r10 = r3.f1001p
            r10 = r10[r5]
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            android.content.res.Resources r14 = r53.getResources()
            r16 = r0
            r0 = 2130903151(0x7f03006f, float:1.7413112E38)
            java.lang.String[] r14 = r14.getStringArray(r0)
            r0 = r14[r11]
            r12.append(r0)
            r12.append(r13)
            r0 = r15[r11]
            r12.append(r0)
            java.lang.String r0 = r12.toString()
            r12 = 2
            r10[r12] = r0
            if (r6 != r11) goto L_0x0a21
            java.lang.String[][] r0 = r3.f1001p
            r0 = r0[r5]
            C0.m r6 = r1.f678c
            double[] r10 = r9.f538c
            r14 = r13
            r12 = r10[r8]
            r10 = 1
            int r12 = r1.i(r12, r10)
            java.lang.String r6 = r6.u(r15, r8, r11, r12)
            r10 = 3
            r0[r10] = r6
            goto L_0x0a2f
        L_0x0a21:
            r14 = r13
            r10 = 3
            java.lang.String[][] r0 = r3.f1001p
            r0 = r0[r5]
            C0.m r12 = r1.f678c
            java.lang.String r6 = r12.u(r15, r8, r6, r11)
            r0[r10] = r6
        L_0x0a2f:
            C0.m r0 = r1.f678c
            double[] r6 = r9.f538c
            r10 = r6[r8]
            r0.getClass()
            int r0 = C0.m.e0(r10)
            java.lang.String[][] r6 = r3.f1001p
            r6 = r6[r5]
            C0.m r10 = r1.f678c
            r11 = 1
            int r0 = r0 + r11
            int r0 = r0 * 800
            double r11 = (double) r0
            r28 = 4633641066610819072(0x404e000000000000, double:60.0)
            double r11 = r11 / r28
            r10.getClass()
            r0 = 360(0x168, float:5.04E-43)
            double r11 = C0.m.I0(r11, r0)
            r25 = 4549666047238943330(0x3f23a92a30553262, double:1.5000000000000001E-4)
            double r38 = r11 + r25
            H0.X0 r0 = r1.g
            I0.l r0 = r0.f663r
            double r11 = r0.f1310a
            H0.X0 r0 = r1.f680f
            r28 = r14
            double r13 = r0.f656j
            r36 = r10
            r37 = r8
            r40 = r11
            r42 = r13
            java.lang.String r0 = r36.l0(r37, r38, r40, r42)
            r10 = 4
            r6[r10] = r0
            java.lang.String[][] r0 = r3.f1001p
            r0 = r0[r5]
            C0.m r6 = r1.f678c
            double[] r9 = r9.f538c
            r38 = r9[r8]
            H0.X0 r9 = r1.g
            I0.l r9 = r9.f663r
            double r9 = r9.f1310a
            H0.X0 r11 = r1.f680f
            double r11 = r11.f656j
            r36 = r6
            r37 = r8
            r40 = r9
            r42 = r11
            java.lang.String r6 = r36.p0(r37, r38, r40, r42)
            r8 = 5
            r0[r8] = r6
            r0 = 1
            int r5 = r5 + r0
            int r4 = r4 + r0
            r0 = r16
            r13 = r28
            r6 = 0
            goto L_0x0967
        L_0x0aa3:
            r28 = r13
            r0 = 1
            java.lang.String[][] r4 = r3.f1001p
            r4 = r4[r5]
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            android.content.res.Resources r7 = r53.getResources()
            r8 = 2130903151(0x7f03006f, float:1.7413112E38)
            java.lang.String[] r7 = r7.getStringArray(r8)
            r7 = r7[r0]
            r6.append(r7)
            r7 = r28
            r6.append(r7)
            r8 = r15[r0]
            r6.append(r8)
            java.lang.String r6 = r6.toString()
            r8 = 0
            r4[r8] = r6
            C0.m r4 = r1.f678c
            java.lang.Object r6 = r2.f27e
            H0.N1 r6 = (H0.N1) r6
            double[] r6 = r6.f538c
            r8 = r6[r0]
            int r0 = r4.f0(r8)
            java.lang.String[][] r4 = r3.f1001p
            r4 = r4[r5]
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            android.content.res.Resources r8 = r53.getResources()
            r9 = 2130903151(0x7f03006f, float:1.7413112E38)
            java.lang.String[] r8 = r8.getStringArray(r9)
            r8 = r8[r0]
            r6.append(r8)
            r6.append(r7)
            r8 = r15[r0]
            r6.append(r8)
            java.lang.String r6 = r6.toString()
            r8 = 1
            r4[r8] = r6
            java.lang.Object r2 = r2.f27e
            H0.N1 r2 = (H0.N1) r2
            double[] r4 = r2.f538c
            r9 = r4[r8]
            r4 = 0
            int r4 = r1.i(r9, r4)
            java.lang.String[][] r6 = r3.f1001p
            r6 = r6[r5]
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            android.content.res.Resources r9 = r53.getResources()
            r10 = 2130903151(0x7f03006f, float:1.7413112E38)
            java.lang.String[] r9 = r9.getStringArray(r10)
            r9 = r9[r4]
            r8.append(r9)
            r8.append(r7)
            r7 = r15[r4]
            r8.append(r7)
            java.lang.String r7 = r8.toString()
            r8 = 2
            r6[r8] = r7
            if (r0 != r4) goto L_0x0b54
            java.lang.String[][] r0 = r3.f1001p
            r0 = r0[r5]
            C0.m r6 = r1.f678c
            double[] r7 = r2.f538c
            r8 = 1
            r9 = r7[r8]
            int r7 = r1.i(r9, r8)
            java.lang.String r4 = r6.u(r15, r8, r4, r7)
            r6 = 3
            r0[r6] = r4
            goto L_0x0b62
        L_0x0b54:
            r6 = 3
            r8 = 1
            java.lang.String[][] r7 = r3.f1001p
            r7 = r7[r5]
            C0.m r9 = r1.f678c
            java.lang.String r0 = r9.u(r15, r8, r0, r4)
            r7[r6] = r0
        L_0x0b62:
            C0.m r0 = r1.f678c
            double[] r4 = r2.f538c
            r6 = r4[r8]
            r0.getClass()
            int r0 = C0.m.e0(r6)
            java.lang.String[][] r4 = r3.f1001p
            r4 = r4[r5]
            C0.m r9 = r1.f678c
            int r0 = r0 + r8
            int r0 = r0 * 800
            double r6 = (double) r0
            r10 = 4633641066610819072(0x404e000000000000, double:60.0)
            double r6 = r6 / r10
            r9.getClass()
            r0 = 360(0x168, float:5.04E-43)
            double r6 = C0.m.I0(r6, r0)
            r10 = 4549666047238943330(0x3f23a92a30553262, double:1.5000000000000001E-4)
            double r11 = r6 + r10
            H0.X0 r0 = r1.g
            I0.l r0 = r0.f663r
            double r13 = r0.f1310a
            H0.X0 r0 = r1.f680f
            double r6 = r0.f656j
            r10 = 1
            r15 = r6
            java.lang.String r0 = r9.l0(r10, r11, r13, r15)
            r6 = 4
            r4[r6] = r0
            java.lang.String[][] r0 = r3.f1001p
            r0 = r0[r5]
            C0.m r4 = r1.f678c
            double[] r2 = r2.f538c
            r5 = 1
            r6 = r2[r5]
            H0.X0 r2 = r1.g
            I0.l r2 = r2.f663r
            double r8 = r2.f1310a
            H0.X0 r2 = r1.f680f
            double r10 = r2.f656j
            r5 = 1
            java.lang.String r2 = r4.p0(r5, r6, r8, r10)
            r4 = 5
            r0[r4] = r2
            android.content.res.Resources r0 = r53.getResources()
            r2 = 2131165357(0x7f0700ad, float:1.7944929E38)
            float r0 = r0.getDimension(r2)
            int r0 = (int) r0
            int[] r0 = new int[]{r0}
            r3.f989b = r0
            android.content.res.Resources r0 = r53.getResources()
            float r0 = r0.getDimension(r2)
            int r0 = (int) r0
            int[] r0 = new int[]{r0}
            r3.f994h = r0
            android.content.res.Resources r0 = r53.getResources()
            r2 = 2131165362(0x7f0700b2, float:1.7944939E38)
            float r0 = r0.getDimension(r2)
            int r0 = (int) r0
            int[] r0 = new int[]{r0}
            r3.f988a = r0
            android.content.res.Resources r0 = r53.getResources()
            r2 = 2131165360(0x7f0700b0, float:1.7944935E38)
            float r0 = r0.getDimension(r2)
            int r4 = (int) r0
            android.content.res.Resources r0 = r53.getResources()
            float r0 = r0.getDimension(r2)
            int r5 = (int) r0
            android.content.res.Resources r0 = r53.getResources()
            float r0 = r0.getDimension(r2)
            int r6 = (int) r0
            android.content.res.Resources r0 = r53.getResources()
            r2 = 2131166031(0x7f07034f, float:1.7946296E38)
            float r0 = r0.getDimension(r2)
            int r7 = (int) r0
            android.content.res.Resources r0 = r53.getResources()
            r2 = 2131165339(0x7f07009b, float:1.7944892E38)
            float r0 = r0.getDimension(r2)
            int r8 = (int) r0
            android.content.res.Resources r0 = r53.getResources()
            float r0 = r0.getDimension(r2)
            int r9 = (int) r0
            int[] r0 = new int[]{r4, r5, r6, r7, r8, r9}
            r3.g = r0
            r0 = 2131297661(0x7f09057d, float:1.8213273E38)
            r3.f1011z = r0
            r0 = 2131296885(0x7f090275, float:1.82117E38)
            r3.f1010y = r0
            C0.m r0 = r1.f678c
            android.view.View r2 = r1.f679d
            android.view.View r0 = r0.r(r2, r3)
            r1.f679d = r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: H0.Y0.j():android.view.View");
    }

    public final void onClick(View view) {
        int parseInt = Integer.parseInt(a.C(this.f684p, "-")[2]);
        int parseInt2 = Integer.parseInt(a.C(this.f684p, "-")[1]);
        int parseInt3 = Integer.parseInt(a.C(this.f684p, "-")[0]);
        int parseInt4 = Integer.parseInt(a.C(this.f685q, ":")[0]);
        int parseInt5 = Integer.parseInt(a.C(this.f685q, ":")[1]);
        int parseInt6 = Integer.parseInt(a.C(this.f685q, ":")[2]);
        int id = view.getId();
        if (id == R.id.btrdate) {
            new DatePickerDialog(getContext(), new A(this, 5), parseInt, parseInt2 - 1, parseInt3).show();
        } else if (id == R.id.btrtime) {
            new C0001a0(getContext(), new j((Object) this, 4), parseInt4, parseInt5, parseInt6).show();
        } else if (id == R.id.save) {
            X0 x02 = this.f680f;
            double d2 = ((double) x02.f653f) / 60.0d;
            double d3 = ((double) x02.g) / 3600.0d;
            X0 x03 = this.f680f;
            l lVar = new l(x03.f650c, x03.f649b, x03.f648a, d3 + d2 + ((double) x02.f652e) + 2.777777777777778E-6d);
            Bundle bundle = new Bundle();
            bundle.putString("name", this.f680f.f664s);
            bundle.putInt("day", this.f680f.f648a);
            bundle.putInt("month", this.f680f.f649b);
            bundle.putInt("year", this.f680f.f650c);
            bundle.putInt("hour", this.f680f.f652e);
            bundle.putInt("minute", this.f680f.f653f);
            bundle.putInt("second", this.f680f.g);
            bundle.putString("placeofbirth", this.f680f.f665t);
            bundle.putDouble("longitude", this.f680f.f654h);
            bundle.putDouble("latitude", this.f680f.f655i);
            bundle.putDouble("timezone", this.f680f.f656j);
            bundle.putDouble("dst", this.f680f.f657k);
            bundle.putDouble("rplongitude", this.f680f.n);
            bundle.putDouble("rplatitude", this.f680f.f660o);
            bundle.putDouble("rptimezone", this.f680f.f661p);
            bundle.putDouble("rpdst", this.f680f.f662q);
            bundle.putDouble("BTR", lVar.f1310a);
            bundle.putDouble("RP", this.f680f.f659m);
            bundle.putString("gender", this.f680f.f669x);
            bundle.putString("events", this.f680f.f666u);
            bundle.putString("notes", this.f680f.f667v);
            bundle.putInt("prashna", this.f680f.f651d);
            this.f678c.y(bundle, this.f680f.f668w);
            Toast.makeText(getContext(), "Saving complete !!!", 0).show();
        }
    }

    /* JADX WARNING: type inference failed for: r4v2, types: [H0.X0, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r4v21, types: [H0.X0, java.lang.Object] */
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f678c = new m(getContext());
        ? obj = new Object();
        this.f680f = obj;
        obj.f648a = getArguments().getInt("day");
        this.f680f.f649b = getArguments().getInt("month");
        this.f680f.f650c = getArguments().getInt("year");
        this.f680f.f652e = getArguments().getInt("hour");
        this.f680f.f653f = getArguments().getInt("minute");
        this.f680f.g = getArguments().getInt("second");
        this.f680f.f654h = getArguments().getDouble("placeLongitude");
        this.f680f.f655i = getArguments().getDouble("placeLatitude");
        this.f680f.f656j = getArguments().getDouble("timezone");
        this.f680f.f657k = getArguments().getDouble("dst");
        this.f680f.f651d = getArguments().getInt("prashna");
        this.f680f.f665t = getArguments().getString("placeofbirth");
        this.f680f.f668w = getArguments().getString("filename");
        this.f680f.f666u = getArguments().getString("events");
        this.f683o = getArguments().getInt("rotation");
        this.f680f.f664s = getArguments().getString("name");
        this.f680f.f667v = getArguments().getString("notes");
        this.f680f.f669x = getArguments().getString("gender");
        ? obj2 = new Object();
        this.g = obj2;
        obj2.f648a = getArguments().getInt("transit_day");
        this.g.f649b = getArguments().getInt("transit_month");
        this.g.f650c = getArguments().getInt("transit_year");
        this.g.f652e = getArguments().getInt("transit_hour");
        this.g.f653f = getArguments().getInt("transit_minute");
        this.g.g = getArguments().getInt("transit_second");
        this.g.f654h = getArguments().getDouble("transit_placeLongitude");
        this.g.f655i = getArguments().getDouble("transit_placeLatitude");
        this.g.f656j = getArguments().getDouble("transit_timezone");
        this.g.f657k = getArguments().getDouble("transit_dst");
        View inflate = layoutInflater.inflate(R.layout.chart_table_holder, (ViewGroup) null);
        this.f679d = inflate;
        this.f681i = (Button) inflate.findViewById(R.id.transitdate);
        this.f682j = (Button) this.f679d.findViewById(R.id.transittime);
        f();
        if (this.f680f.f651d == -1) {
            this.f679d.findViewById(R.id.btrsection).setVisibility(0);
        }
        return j();
    }

    public final void onResume() {
        super.onResume();
        f();
        j();
    }
}
