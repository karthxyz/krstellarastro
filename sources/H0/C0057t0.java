package H0;

import A.a;
import C0.m;
import I0.l;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import com.guruvashishta.brahmaved.R;
import com.guruvashishta.brahmaved.SearchedMuhurtha;

/* renamed from: H0.t0  reason: case insensitive filesystem */
public class C0057t0 extends Fragment implements View.OnClickListener {

    /* renamed from: A  reason: collision with root package name */
    public int f1085A = -1;

    /* renamed from: B  reason: collision with root package name */
    public int f1086B = -1;

    /* renamed from: C  reason: collision with root package name */
    public int f1087C = 0;

    /* renamed from: c  reason: collision with root package name */
    public m f1088c;

    /* renamed from: d  reason: collision with root package name */
    public C0054s0 f1089d;

    /* renamed from: f  reason: collision with root package name */
    public TextView f1090f;
    public Spinner g;

    /* renamed from: i  reason: collision with root package name */
    public Spinner f1091i;

    /* renamed from: j  reason: collision with root package name */
    public Spinner f1092j;

    /* renamed from: o  reason: collision with root package name */
    public Spinner f1093o;

    /* renamed from: p  reason: collision with root package name */
    public Spinner f1094p;

    /* renamed from: q  reason: collision with root package name */
    public Spinner f1095q;

    /* renamed from: r  reason: collision with root package name */
    public CheckBox f1096r;

    /* renamed from: s  reason: collision with root package name */
    public CheckBox f1097s;

    /* renamed from: t  reason: collision with root package name */
    public CheckBox f1098t;

    /* renamed from: u  reason: collision with root package name */
    public CheckBox f1099u;

    /* renamed from: v  reason: collision with root package name */
    public CheckBox f1100v;

    /* renamed from: w  reason: collision with root package name */
    public CheckBox f1101w;

    /* renamed from: x  reason: collision with root package name */
    public View f1102x;

    /* renamed from: y  reason: collision with root package name */
    public double f1103y;

    /* renamed from: z  reason: collision with root package name */
    public int f1104z = -1;

    public static int f(double d2, double[] dArr) {
        for (int i2 = 0; i2 < dArr.length; i2++) {
            if (d2 < dArr[i2]) {
                return i2;
            }
        }
        return 0;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [H0.r0, java.lang.Object] */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0054, code lost:
        if (r1 < r3) goto L_0x0021;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static H0.C0051r0 k(H0.C0051r0 r8, H0.C0051r0 r9) {
        /*
            H0.r0 r0 = new H0.r0
            r0.<init>()
            double r1 = r8.f1051b
            double r3 = r9.f1051b
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 <= 0) goto L_0x0031
            double r5 = r9.f1052c
            int r7 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r7 >= 0) goto L_0x0031
            r0.f1051b = r1
            double r1 = r8.f1052c
            double r3 = r9.f1051b
            int r9 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r9 <= 0) goto L_0x0024
            int r9 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r9 >= 0) goto L_0x0024
        L_0x0021:
            r0.f1052c = r1
            goto L_0x0057
        L_0x0024:
            double r8 = r8.f1051b
            int r8 = (r5 > r8 ? 1 : (r5 == r8 ? 0 : -1))
            if (r8 <= 0) goto L_0x0057
            int r8 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r8 >= 0) goto L_0x0057
            r0.f1052c = r5
            goto L_0x0057
        L_0x0031:
            int r1 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r1 <= 0) goto L_0x0057
            double r1 = r8.f1052c
            int r5 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r5 >= 0) goto L_0x0057
            r0.f1051b = r3
            double r3 = r9.f1052c
            double r5 = r8.f1051b
            int r8 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r8 <= 0) goto L_0x004c
            int r8 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r8 >= 0) goto L_0x004c
            r0.f1052c = r3
            goto L_0x0057
        L_0x004c:
            double r8 = r9.f1051b
            int r8 = (r1 > r8 ? 1 : (r1 == r8 ? 0 : -1))
            if (r8 <= 0) goto L_0x0057
            int r8 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r8 >= 0) goto L_0x0057
            goto L_0x0021
        L_0x0057:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: H0.C0057t0.k(H0.r0, H0.r0):H0.r0");
    }

    public final ArrayAdapter g(String[] strArr) {
        return new ArrayAdapter(getContext(), R.layout.support_simple_spinner_dropdown_item, strArr);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:36:0x0113, code lost:
        if (r6 != null) goto L_0x00ed;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void h() {
        /*
            r20 = this;
            r0 = r20
            r3 = 12
            r4 = 1
            double r5 = r0.f1103y
            r7 = 0
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r5 != 0) goto L_0x0040
            I0.l r5 = new I0.l
            H0.s0 r6 = r0.f1089d
            int r10 = r6.f1077c
            int r11 = r6.f1076b
            int r12 = r6.f1075a
            r13 = 4622945017495814144(0x4028000000000000, double:12.0)
            r9 = r5
            r9.<init>(r10, r11, r12, r13)
            double r9 = r5.f1310a
            r0.f1103y = r9
            H0.H r6 = new H0.H
            android.content.Context r10 = r20.getContext()
            H0.s0 r9 = r0.f1089d
            double r12 = r9.f1078d
            double r14 = r9.f1079e
            double r7 = r9.f1080f
            double r1 = r9.g
            r9 = r6
            r11 = r5
            r16 = r7
            r18 = r1
            r9.<init>(r10, r11, r12, r14, r16, r18)
            int r1 = r6.k()
            r0.f1087C = r1
        L_0x0040:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            android.widget.CheckBox r5 = r0.f1096r
            boolean r5 = r5.isChecked()
            if (r5 == 0) goto L_0x0061
            android.widget.Spinner r5 = r0.g
            int r5 = r5.getSelectedItemPosition()
            double r6 = r0.f1103y
            H0.r0 r5 = r0.n(r6, r5)
            r2.add(r5)
        L_0x0061:
            android.widget.CheckBox r5 = r0.f1098t
            boolean r5 = r5.isChecked()
            if (r5 == 0) goto L_0x0078
            android.widget.Spinner r5 = r0.f1093o
            int r5 = r5.getSelectedItemPosition()
            double r6 = r0.f1103y
            H0.r0 r5 = r0.o(r6, r5)
            r2.add(r5)
        L_0x0078:
            android.widget.CheckBox r5 = r0.f1097s
            boolean r5 = r5.isChecked()
            if (r5 == 0) goto L_0x008f
            android.widget.Spinner r5 = r0.f1091i
            int r5 = r5.getSelectedItemPosition()
            double r6 = r0.f1103y
            H0.r0 r5 = r0.m(r6, r5)
            r2.add(r5)
        L_0x008f:
            android.widget.CheckBox r5 = r0.f1101w
            boolean r5 = r5.isChecked()
            if (r5 != 0) goto L_0x009f
            android.widget.CheckBox r5 = r0.f1100v
            boolean r5 = r5.isChecked()
            if (r5 == 0) goto L_0x00a8
        L_0x009f:
            double r5 = r0.f1103y
            H0.r0 r5 = r0.i(r5)
            r2.add(r5)
        L_0x00a8:
            int r5 = r2.size()
            if (r5 >= r4) goto L_0x00b7
            android.widget.CheckBox r5 = r0.f1099u
            boolean r5 = r5.isChecked()
            if (r5 != 0) goto L_0x00b7
            return
        L_0x00b7:
            int r5 = r1.size()
            r6 = 4645163948469911552(0x4076f00000000000, double:367.0)
            if (r5 >= r3) goto L_0x01ff
            int r5 = r2.size()
            if (r5 <= 0) goto L_0x01ff
            r5 = 0
            java.lang.Object r8 = r2.get(r5)
            H0.r0 r8 = (H0.C0051r0) r8
            double r8 = r8.f1052c
            double r10 = r0.f1103y
            double r10 = r10 + r6
            int r5 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r5 >= 0) goto L_0x01ff
            int r5 = r2.size()
            if (r5 != r4) goto L_0x0116
            android.widget.CheckBox r5 = r0.f1099u
            boolean r5 = r5.isChecked()
            if (r5 != 0) goto L_0x0108
            r5 = 0
            java.lang.Object r6 = r2.get(r5)
            H0.r0 r6 = (H0.C0051r0) r6
        L_0x00ed:
            r1.add(r6)
        L_0x00f0:
            java.lang.Object r6 = r2.get(r5)
            H0.r0 r6 = (H0.C0051r0) r6
            java.lang.String r6 = r6.f1050a
            java.lang.Object r7 = r2.get(r5)
            H0.r0 r7 = (H0.C0051r0) r7
            double r7 = r7.f1052c
            H0.r0 r6 = r0.j(r6, r7)
            r2.set(r5, r6)
            goto L_0x00b7
        L_0x0108:
            r5 = 0
            java.lang.Object r6 = r2.get(r5)
            H0.r0 r6 = (H0.C0051r0) r6
            H0.r0 r6 = r0.p(r6)
            if (r6 == 0) goto L_0x00f0
            goto L_0x00ed
        L_0x0116:
            r5 = 0
            java.lang.Object r6 = r2.get(r5)
            H0.r0 r6 = (H0.C0051r0) r6
            java.lang.Object r5 = r2.get(r4)
            H0.r0 r5 = (H0.C0051r0) r5
            H0.r0 r5 = k(r6, r5)
            r6 = r4
        L_0x0128:
            int r7 = r2.size()
            int r7 = r7 - r4
            if (r6 >= r7) goto L_0x014a
            double r7 = r5.f1052c
            r9 = 0
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 == 0) goto L_0x014c
            double r7 = r5.f1051b
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 != 0) goto L_0x013e
            goto L_0x014c
        L_0x013e:
            int r6 = r6 + r4
            java.lang.Object r7 = r2.get(r6)
            H0.r0 r7 = (H0.C0051r0) r7
            H0.r0 r5 = k(r5, r7)
            goto L_0x0128
        L_0x014a:
            r9 = 0
        L_0x014c:
            double r6 = r5.f1052c
            int r6 = (r6 > r9 ? 1 : (r6 == r9 ? 0 : -1))
            if (r6 == 0) goto L_0x01ac
            double r6 = r5.f1051b
            int r6 = (r6 > r9 ? 1 : (r6 == r9 ? 0 : -1))
            if (r6 == 0) goto L_0x01ac
            android.widget.CheckBox r6 = r0.f1099u
            boolean r6 = r6.isChecked()
            if (r6 != 0) goto L_0x0183
            r1.add(r5)
            r5 = 0
        L_0x0164:
            int r6 = r2.size()
            if (r5 >= r6) goto L_0x00b7
            java.lang.Object r6 = r2.get(r5)
            H0.r0 r6 = (H0.C0051r0) r6
            java.lang.String r6 = r6.f1050a
            java.lang.Object r7 = r2.get(r5)
            H0.r0 r7 = (H0.C0051r0) r7
            double r7 = r7.f1052c
            H0.r0 r6 = r0.j(r6, r7)
            r2.set(r5, r6)
            int r5 = r5 + r4
            goto L_0x0164
        L_0x0183:
            H0.r0 r6 = r0.p(r5)
            if (r6 == 0) goto L_0x01ac
            r1.add(r5)
            r5 = 0
        L_0x018d:
            int r6 = r2.size()
            if (r5 >= r6) goto L_0x00b7
            java.lang.Object r6 = r2.get(r5)
            H0.r0 r6 = (H0.C0051r0) r6
            java.lang.String r6 = r6.f1050a
            java.lang.Object r7 = r2.get(r5)
            H0.r0 r7 = (H0.C0051r0) r7
            double r7 = r7.f1052c
            H0.r0 r6 = r0.j(r6, r7)
            r2.set(r5, r6)
            int r5 = r5 + r4
            goto L_0x018d
        L_0x01ac:
            r5 = 2
            java.lang.String[] r6 = new java.lang.String[r5]
            java.lang.String r5 = "0"
            r7 = 0
            r6[r7] = r5
            java.lang.Object r5 = r2.get(r7)
            H0.r0 r5 = (H0.C0051r0) r5
            java.lang.String r5 = r5.f1050a
            r6[r4] = r5
            java.lang.Object r5 = r2.get(r7)
            H0.r0 r5 = (H0.C0051r0) r5
            double r7 = r5.f1052c
            r5 = r4
        L_0x01c7:
            int r11 = r2.size()
            if (r5 >= r11) goto L_0x01f6
            java.lang.Object r11 = r2.get(r5)
            H0.r0 r11 = (H0.C0051r0) r11
            double r11 = r11.f1052c
            int r11 = (r7 > r11 ? 1 : (r7 == r11 ? 0 : -1))
            if (r11 <= 0) goto L_0x01f3
            java.lang.Object r7 = r2.get(r5)
            H0.r0 r7 = (H0.C0051r0) r7
            double r7 = r7.f1052c
            java.lang.String r11 = java.lang.String.valueOf(r5)
            r12 = 0
            r6[r12] = r11
            java.lang.Object r11 = r2.get(r5)
            H0.r0 r11 = (H0.C0051r0) r11
            java.lang.String r11 = r11.f1050a
            r6[r4] = r11
            goto L_0x01f4
        L_0x01f3:
            r12 = 0
        L_0x01f4:
            int r5 = r5 + r4
            goto L_0x01c7
        L_0x01f6:
            r12 = 0
            r5 = r6[r12]
            int r5 = java.lang.Integer.parseInt(r5)
            goto L_0x00f0
        L_0x01ff:
            int r2 = r1.size()
            java.lang.String r5 = " to "
            if (r2 <= 0) goto L_0x024f
            android.widget.TextView r2 = r0.f1090f
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            C0.m r7 = r0.f1088c
            double r8 = r0.f1103y
            r7.getClass()
            java.lang.String r7 = C0.m.l(r8)
            r6.append(r7)
            r6.append(r5)
            C0.m r5 = r0.f1088c
            int r7 = r1.size()
            int r7 = r7 - r4
            java.lang.Object r7 = r1.get(r7)
            H0.r0 r7 = (H0.C0051r0) r7
            double r7 = r7.f1052c
            r5.getClass()
            java.lang.String r5 = C0.m.l(r7)
            r6.append(r5)
            java.lang.String r5 = r6.toString()
            r2.setText(r5)
            int r2 = r1.size()
            int r2 = r2 - r4
            java.lang.Object r2 = r1.get(r2)
            H0.r0 r2 = (H0.C0051r0) r2
            double r5 = r2.f1052c
            r0.f1103y = r5
            goto L_0x0282
        L_0x024f:
            android.widget.TextView r2 = r0.f1090f
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            C0.m r9 = r0.f1088c
            double r10 = r0.f1103y
            r9.getClass()
            java.lang.String r9 = C0.m.l(r10)
            r8.append(r9)
            r8.append(r5)
            C0.m r5 = r0.f1088c
            double r9 = r0.f1103y
            double r9 = r9 + r6
            r5.getClass()
            java.lang.String r5 = C0.m.l(r9)
            r8.append(r5)
            java.lang.String r5 = r8.toString()
            r2.setText(r5)
            double r8 = r0.f1103y
            double r8 = r8 + r6
            r0.f1103y = r8
        L_0x0282:
            android.view.View r2 = r0.f1102x
            r5 = 2131297489(0x7f0904d1, float:1.8212924E38)
            android.view.View r2 = r2.findViewById(r5)
            android.widget.Button r2 = (android.widget.Button) r2
            android.view.View r5 = r0.f1102x
            r6 = 2131297490(0x7f0904d2, float:1.8212926E38)
            android.view.View r5 = r5.findViewById(r6)
            android.widget.Button r5 = (android.widget.Button) r5
            android.view.View r6 = r0.f1102x
            r7 = 2131297491(0x7f0904d3, float:1.8212928E38)
            android.view.View r6 = r6.findViewById(r7)
            android.widget.Button r6 = (android.widget.Button) r6
            android.view.View r7 = r0.f1102x
            r8 = 2131297492(0x7f0904d4, float:1.821293E38)
            android.view.View r7 = r7.findViewById(r8)
            android.widget.Button r7 = (android.widget.Button) r7
            android.view.View r8 = r0.f1102x
            r9 = 2131297493(0x7f0904d5, float:1.8212932E38)
            android.view.View r8 = r8.findViewById(r9)
            android.widget.Button r8 = (android.widget.Button) r8
            android.view.View r9 = r0.f1102x
            r10 = 2131297494(0x7f0904d6, float:1.8212935E38)
            android.view.View r9 = r9.findViewById(r10)
            android.widget.Button r9 = (android.widget.Button) r9
            android.view.View r10 = r0.f1102x
            r11 = 2131297495(0x7f0904d7, float:1.8212937E38)
            android.view.View r10 = r10.findViewById(r11)
            android.widget.Button r10 = (android.widget.Button) r10
            android.view.View r11 = r0.f1102x
            r12 = 2131297496(0x7f0904d8, float:1.8212939E38)
            android.view.View r11 = r11.findViewById(r12)
            android.widget.Button r11 = (android.widget.Button) r11
            android.view.View r12 = r0.f1102x
            r13 = 2131297497(0x7f0904d9, float:1.821294E38)
            android.view.View r12 = r12.findViewById(r13)
            android.widget.Button r12 = (android.widget.Button) r12
            android.view.View r13 = r0.f1102x
            r14 = 2131297498(0x7f0904da, float:1.8212943E38)
            android.view.View r13 = r13.findViewById(r14)
            android.widget.Button r13 = (android.widget.Button) r13
            android.view.View r14 = r0.f1102x
            r15 = 2131297499(0x7f0904db, float:1.8212945E38)
            android.view.View r14 = r14.findViewById(r15)
            android.widget.Button r14 = (android.widget.Button) r14
            android.view.View r15 = r0.f1102x
            r4 = 2131297500(0x7f0904dc, float:1.8212947E38)
            android.view.View r4 = r15.findViewById(r4)
            android.widget.Button r4 = (android.widget.Button) r4
            android.widget.Button[] r15 = new android.widget.Button[r3]
            r17 = 0
            r15[r17] = r2
            r2 = 1
            r15[r2] = r5
            r2 = 2
            r15[r2] = r6
            r2 = 3
            r15[r2] = r7
            r2 = 4
            r15[r2] = r8
            r2 = 5
            r15[r2] = r9
            r2 = 6
            r15[r2] = r10
            r2 = 7
            r15[r2] = r11
            r2 = 8
            r15[r2] = r12
            r2 = 9
            r15[r2] = r13
            r2 = 10
            r15[r2] = r14
            r2 = 11
            r15[r2] = r4
            r5 = 0
        L_0x0332:
            if (r5 >= r3) goto L_0x036e
            int r2 = r1.size()
            if (r2 <= r5) goto L_0x035e
            java.lang.Object r2 = r1.get(r5)
            if (r2 == 0) goto L_0x035e
            r2 = r15[r5]
            r2.setOnClickListener(r0)
            r2 = r15[r5]
            C0.m r4 = r0.f1088c
            java.lang.Object r6 = r1.get(r5)
            H0.r0 r6 = (H0.C0051r0) r6
            double r6 = r6.f1051b
            r4.getClass()
            java.lang.String r4 = C0.m.l(r6)
            r2.setText(r4)
            r2 = 1
            r4 = 0
            goto L_0x036c
        L_0x035e:
            r2 = r15[r5]
            r4 = 0
            r2.setEnabled(r4)
            r2 = r15[r5]
            java.lang.String r6 = ""
            r2.setText(r6)
            r2 = 1
        L_0x036c:
            int r5 = r5 + r2
            goto L_0x0332
        L_0x036e:
            r2 = 1
            android.content.Context r1 = r20.getContext()
            java.lang.String r3 = "Calculation Complete..."
            android.widget.Toast r1 = android.widget.Toast.makeText(r1, r3, r2)
            r1.show()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: H0.C0057t0.h():void");
    }

    /* JADX WARNING: type inference failed for: r1v18, types: [H0.r0, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r1v33, types: [H0.r0, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r4v40, types: [H0.r0, java.lang.Object] */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0154, code lost:
        if (r12 == C0.m.J0(r14, 12)) goto L_0x0159;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final H0.C0051r0 i(double r60) {
        /*
            r59 = this;
            r0 = r59
            r6 = 16
            r8 = 14
            r11 = 12
            r12 = 9
            r13 = 8
            r14 = 7
            r7 = 10
            r10 = 5
            r15 = 3
            android.widget.CheckBox r9 = r0.f1101w
            boolean r9 = r9.isChecked()
            r21 = 4655631299166339072(0x409c200000000000, double:1800.0)
            r23 = 4629137466983448576(0x403e000000000000, double:30.0)
            r27 = 4559544342741609495(0x3f46c16c16c16c17, double:6.944444444444445E-4)
            r29 = 4552672183310214516(0x3f2e573ac901e574, double:2.314814814814815E-4)
            r31 = 4627448617123184640(0x4038000000000000, double:24.0)
            java.lang.String r1 = "chandraTara"
            r2 = 1
            if (r9 == 0) goto L_0x021e
            android.widget.CheckBox r9 = r0.f1100v
            boolean r9 = r9.isChecked()
            if (r9 == 0) goto L_0x021e
            r9 = 36
            int[] r9 = new int[r9]
            r9 = {0, 1, 2, 2, 3, 4, 4, 5, 6, 6, 7, 8, 9, 10, 11, 11, 12, 13, 13, 14, 15, 15, 16, 17, 18, 19, 20, 20, 21, 22, 22, 23, 24, 24, 25, 26} // fill-array
            int[] r3 = new int[r12]
            r3 = {1, 1, 2, 1, 2, 1, 2, 1, 1} // fill-array
            android.widget.Spinner r12 = r0.f1095q
            int r12 = r12.getSelectedItemPosition()
            r9 = r9[r12]
            android.widget.Spinner r12 = r0.f1095q
            int r12 = r12.getSelectedItemPosition()
            C0.m r4 = r0.f1088c
            r5 = 27
            int r35 = A.a.j(r9, r2, r4, r5)
            C0.m r4 = r0.f1088c
            int r36 = A.a.j(r9, r15, r4, r5)
            C0.m r4 = r0.f1088c
            int r37 = A.a.j(r9, r10, r4, r5)
            C0.m r4 = r0.f1088c
            int r38 = A.a.j(r9, r14, r4, r5)
            C0.m r4 = r0.f1088c
            int r39 = A.a.j(r9, r13, r4, r5)
            C0.m r4 = r0.f1088c
            int r40 = A.a.j(r9, r7, r4, r5)
            C0.m r4 = r0.f1088c
            int r41 = A.a.j(r9, r11, r4, r5)
            C0.m r4 = r0.f1088c
            int r42 = A.a.j(r9, r8, r4, r5)
            C0.m r4 = r0.f1088c
            int r43 = A.a.j(r9, r6, r4, r5)
            C0.m r4 = r0.f1088c
            r6 = 17
            int r44 = A.a.j(r9, r6, r4, r5)
            C0.m r4 = r0.f1088c
            r6 = 19
            int r45 = A.a.j(r9, r6, r4, r5)
            C0.m r4 = r0.f1088c
            r6 = 21
            int r46 = A.a.j(r9, r6, r4, r5)
            C0.m r4 = r0.f1088c
            r6 = 23
            int r47 = A.a.j(r9, r6, r4, r5)
            C0.m r4 = r0.f1088c
            r6 = 25
            int r48 = A.a.j(r9, r6, r4, r5)
            C0.m r4 = r0.f1088c
            r6 = 26
            int r49 = A.a.j(r9, r6, r4, r5)
            int[] r4 = new int[]{r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49}
            java.util.Arrays.sort(r4)
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            r6 = 0
        L_0x00c6:
            r10 = 15
            if (r6 >= r10) goto L_0x0173
            r10 = r4[r6]
            C0.m r8 = r0.f1088c
            r8.getClass()
            r8 = 9
            int r9 = C0.m.J0(r10, r8)
            r8 = r3[r9]
            int r10 = r10 * 800
            double r9 = (double) r10
            r16 = r3
            double r2 = r9 / r21
            int r2 = (int) r2
            if (r12 == r2) goto L_0x0117
            C0.m r3 = r0.f1088c
            int r3 = A.a.j(r2, r7, r3, r11)
            if (r12 == r3) goto L_0x0117
            C0.m r3 = r0.f1088c
            int r7 = r2 + 7
            r3.getClass()
            int r3 = C0.m.J0(r7, r11)
            if (r12 == r3) goto L_0x0117
            C0.m r3 = r0.f1088c
            r14 = 6
            int r3 = A.a.j(r2, r14, r3, r11)
            if (r12 == r3) goto L_0x0117
            C0.m r3 = r0.f1088c
            int r14 = r2 + 3
            r3.getClass()
            int r3 = C0.m.J0(r14, r11)
            if (r12 == r3) goto L_0x0117
            C0.m r3 = r0.f1088c
            r15 = 2
            int r3 = A.a.j(r2, r15, r3, r11)
            if (r12 != r3) goto L_0x011a
        L_0x0117:
            r2 = 4633641066610819072(0x404e000000000000, double:60.0)
            goto L_0x0164
        L_0x011a:
            if (r8 != r15) goto L_0x0157
            C0.m r3 = r0.f1088c
            r8 = 1
            int r3 = A.a.j(r2, r8, r3, r11)
            if (r12 == r3) goto L_0x0159
            C0.m r3 = r0.f1088c
            r8 = 11
            int r3 = A.a.j(r2, r8, r3, r11)
            if (r12 == r3) goto L_0x0159
            C0.m r3 = r0.f1088c
            int r3 = A.a.j(r2, r13, r3, r11)
            if (r12 == r3) goto L_0x0159
            C0.m r3 = r0.f1088c
            r3.getClass()
            int r3 = C0.m.J0(r7, r11)
            if (r12 == r3) goto L_0x0159
            C0.m r3 = r0.f1088c
            r7 = 4
            int r3 = A.a.j(r2, r7, r3, r11)
            if (r12 == r3) goto L_0x0159
            C0.m r3 = r0.f1088c
            r3.getClass()
            int r3 = C0.m.J0(r14, r11)
            if (r12 != r3) goto L_0x0157
            goto L_0x0159
        L_0x0157:
            r2 = 1
            goto L_0x016a
        L_0x0159:
            double r2 = (double) r2
            double r2 = r2 * r23
            java.lang.Double r2 = java.lang.Double.valueOf(r2)
        L_0x0160:
            r5.add(r2)
            goto L_0x0157
        L_0x0164:
            double r9 = r9 / r2
            java.lang.Double r2 = java.lang.Double.valueOf(r9)
            goto L_0x0160
        L_0x016a:
            int r6 = r6 + r2
            r3 = r16
            r7 = 10
            r14 = 7
            r15 = 3
            goto L_0x00c6
        L_0x0173:
            int r2 = r5.size()
            double[] r3 = new double[r2]
            java.util.Iterator r4 = r5.iterator()
            r10 = 0
        L_0x017e:
            boolean r6 = r4.hasNext()
            if (r6 == 0) goto L_0x019c
            java.lang.Object r6 = r4.next()
            java.lang.Double r6 = (java.lang.Double) r6
            r6.getClass()
            java.lang.Object r6 = r5.get(r10)
            java.lang.Double r6 = (java.lang.Double) r6
            double r6 = r6.doubleValue()
            r3[r10] = r6
            r6 = 1
            int r10 = r10 + r6
            goto L_0x017e
        L_0x019c:
            java.util.Arrays.sort(r3)
            int r4 = r0.f1086B
            r5 = -1
            if (r4 != r5) goto L_0x01b4
            int r2 = r0.f1087C
            int r2 = r2 * 800
            double r4 = (double) r2
            r6 = 4633641066610819072(0x404e000000000000, double:60.0)
            double r4 = r4 / r6
            int r2 = f(r4, r3)
            r0.f1086B = r2
            r6 = 1
            goto L_0x01bd
        L_0x01b4:
            C0.m r5 = r0.f1088c
            r6 = 1
            int r2 = A.a.j(r4, r6, r5, r2)
            r0.f1086B = r2
        L_0x01bd:
            int r2 = r0.f1086B
            r8 = r3[r2]
            double r2 = r8 / r23
            int r2 = (int) r2
            r3 = 4633641066610819072(0x404e000000000000, double:60.0)
            double r10 = r8 * r3
            r12 = 4650248090236747776(0x4089000000000000, double:800.0)
            double r10 = r10 / r12
            int r5 = (int) r10
            int r2 = r2 + r6
            int r2 = r2 * 30
            double r10 = (double) r2
            int r5 = r5 + r6
            int r5 = r5 * 800
            double r5 = (double) r5
            double r5 = r5 / r3
            int r2 = (r10 > r5 ? 1 : (r10 == r5 ? 0 : -1))
            r3 = 4553759719220231391(0x3f323456789abcdf, double:2.777777777777778E-4)
            if (r2 >= 0) goto L_0x01e1
            double r10 = r10 - r3
        L_0x01df:
            r2 = r10
            goto L_0x01e4
        L_0x01e1:
            double r10 = r5 - r3
            goto L_0x01df
        L_0x01e4:
            H0.r0 r4 = new H0.r0
            r4.<init>()
            r4.f1050a = r1
            H0.s0 r1 = r0.f1089d
            double r5 = r1.f1080f
            double r5 = r5 / r31
            double r10 = r5 + r60
            C0.m r7 = r0.f1088c
            r12 = 1
            r13 = 0
            double r5 = r7.a1(r8, r10, r12, r13)
            H0.s0 r1 = r0.f1089d
            double r7 = r1.f1080f
            double r7 = r7 / r31
            double r7 = r5 - r7
            double r7 = r7 + r29
            r4.f1051b = r7
            double r15 = r5 + r27
            C0.m r12 = r0.f1088c
            r17 = 1
            r18 = 0
            r13 = r2
            double r1 = r12.a1(r13, r15, r17, r18)
            H0.s0 r3 = r0.f1089d
            double r5 = r3.f1080f
            double r5 = r5 / r31
            double r1 = r1 - r5
            r4.f1052c = r1
            return r4
        L_0x021e:
            android.widget.CheckBox r2 = r0.f1100v
            boolean r2 = r2.isChecked()
            if (r2 == 0) goto L_0x03c9
            android.widget.Spinner r2 = r0.f1094p
            int r2 = r2.getSelectedItemPosition()
            C0.m r3 = r0.f1088c
            r4 = 1
            int r5 = r2 + 1
            double r4 = (double) r5
            r14 = 4623695617433709227(0x402aaaaaaaaaaaab, double:13.333333333333334)
            double r4 = r4 * r14
            r3.getClass()
            r3 = 360(0x168, float:5.04E-43)
            double r4 = C0.m.I0(r4, r3)
            C0.m r7 = r0.f1088c
            r9 = 3
            int r12 = r2 + 3
            double r8 = (double) r12
            double r8 = r8 * r14
            r7.getClass()
            double r7 = C0.m.I0(r8, r3)
            C0.m r9 = r0.f1088c
            int r12 = r2 + 5
            r21 = r7
            double r6 = (double) r12
            double r6 = r6 * r14
            r9.getClass()
            double r6 = C0.m.I0(r6, r3)
            C0.m r8 = r0.f1088c
            r9 = 7
            int r12 = r2 + 7
            double r10 = (double) r12
            double r10 = r10 * r14
            r8.getClass()
            double r10 = C0.m.I0(r10, r3)
            C0.m r8 = r0.f1088c
            int r12 = r2 + 8
            r42 = r10
            double r9 = (double) r12
            double r9 = r9 * r14
            r8.getClass()
            double r8 = C0.m.I0(r9, r3)
            C0.m r10 = r0.f1088c
            r11 = 10
            int r12 = r2 + 10
            double r11 = (double) r12
            double r11 = r11 * r14
            r10.getClass()
            double r10 = C0.m.I0(r11, r3)
            C0.m r12 = r0.f1088c
            r24 = 12
            int r13 = r2 + 12
            r45 = r4
            double r3 = (double) r13
            double r3 = r3 * r14
            r12.getClass()
            r5 = 360(0x168, float:5.04E-43)
            double r3 = C0.m.I0(r3, r5)
            C0.m r12 = r0.f1088c
            r13 = 14
            int r5 = r2 + 14
            r47 = r3
            double r3 = (double) r5
            double r3 = r3 * r14
            r12.getClass()
            r5 = 360(0x168, float:5.04E-43)
            double r3 = C0.m.I0(r3, r5)
            C0.m r12 = r0.f1088c
            r13 = 16
            int r13 = r13 + r2
            r49 = r6
            double r5 = (double) r13
            double r5 = r5 * r14
            r12.getClass()
            r7 = 360(0x168, float:5.04E-43)
            double r5 = C0.m.I0(r5, r7)
            C0.m r12 = r0.f1088c
            r13 = 17
            int r13 = r13 + r2
            r51 = r8
            double r7 = (double) r13
            double r7 = r7 * r14
            r12.getClass()
            r9 = 360(0x168, float:5.04E-43)
            double r7 = C0.m.I0(r7, r9)
            C0.m r12 = r0.f1088c
            r13 = 19
            int r13 = r13 + r2
            r33 = r10
            double r9 = (double) r13
            double r9 = r9 * r14
            r12.getClass()
            r11 = 360(0x168, float:5.04E-43)
            double r9 = C0.m.I0(r9, r11)
            C0.m r12 = r0.f1088c
            r13 = 21
            int r13 = r13 + r2
            r53 = r9
            double r9 = (double) r13
            double r9 = r9 * r14
            r12.getClass()
            double r9 = C0.m.I0(r9, r11)
            C0.m r12 = r0.f1088c
            r13 = 23
            int r13 = r13 + r2
            r55 = r9
            double r9 = (double) r13
            double r9 = r9 * r14
            r12.getClass()
            double r9 = C0.m.I0(r9, r11)
            C0.m r12 = r0.f1088c
            r13 = 25
            int r13 = r13 + r2
            r57 = r9
            double r9 = (double) r13
            double r9 = r9 * r14
            r12.getClass()
            double r9 = C0.m.I0(r9, r11)
            C0.m r12 = r0.f1088c
            r13 = 26
            int r2 = r2 + r13
            r13 = r1
            double r1 = (double) r2
            double r1 = r1 * r14
            r12.getClass()
            double r1 = C0.m.I0(r1, r11)
            r11 = 15
            double[] r12 = new double[r11]
            r11 = 0
            r12[r11] = r45
            r11 = 1
            r12[r11] = r21
            r11 = 2
            r12[r11] = r49
            r11 = 3
            r12[r11] = r42
            r11 = 4
            r12[r11] = r51
            r11 = 5
            r12[r11] = r33
            r11 = 6
            r12[r11] = r47
            r11 = 7
            r12[r11] = r3
            r3 = 8
            r12[r3] = r5
            r3 = 9
            r12[r3] = r7
            r3 = 10
            r12[r3] = r53
            r3 = 11
            r12[r3] = r55
            r3 = 12
            r12[r3] = r57
            r3 = 13
            r12[r3] = r9
            r3 = 14
            r12[r3] = r1
            java.util.Arrays.sort(r12)
            int r1 = r0.f1085A
            r2 = -1
            if (r1 != r2) goto L_0x0370
            int r1 = r0.f1087C
            double r1 = (double) r1
            double r1 = r1 * r14
            int r1 = f(r1, r12)
        L_0x036d:
            r0.f1085A = r1
            goto L_0x037a
        L_0x0370:
            C0.m r2 = r0.f1088c
            r3 = 15
            r4 = 1
            int r1 = A.a.j(r1, r4, r2, r3)
            goto L_0x036d
        L_0x037a:
            int r1 = r0.f1085A
            r3 = r12[r1]
            C0.m r1 = r0.f1088c
            r5 = 4623695461058722165(0x402aaa8641fdb975, double:13.333055555555555)
            double r5 = r5 + r3
            r1.getClass()
            r1 = 360(0x168, float:5.04E-43)
            double r15 = C0.m.I0(r5, r1)
            H0.r0 r1 = new H0.r0
            r1.<init>()
            r2 = r13
            r1.f1050a = r2
            H0.s0 r2 = r0.f1089d
            double r5 = r2.f1080f
            double r5 = r5 / r31
            double r5 = r5 + r60
            C0.m r2 = r0.f1088c
            r7 = 1
            r8 = 0
            double r2 = r2.a1(r3, r5, r7, r8)
            H0.s0 r4 = r0.f1089d
            double r4 = r4.f1080f
            double r4 = r4 / r31
            double r4 = r2 - r4
            double r4 = r4 + r29
            r1.f1051b = r4
            double r17 = r2 + r27
            C0.m r14 = r0.f1088c
            r19 = 1
            r20 = 0
            double r2 = r14.a1(r15, r17, r19, r20)
            H0.s0 r4 = r0.f1089d
            double r4 = r4.f1080f
            double r4 = r4 / r31
            double r2 = r2 - r4
            r1.f1052c = r2
            return r1
        L_0x03c9:
            r2 = r1
            android.widget.Spinner r1 = r0.f1095q
            int r1 = r1.getSelectedItemPosition()
            double r3 = (double) r1
            double r3 = r3 * r23
            C0.m r5 = r0.f1088c
            r6 = 2
            int r7 = r1 + 2
            int r7 = r7 * 30
            r5.getClass()
            r5 = 360(0x168, float:5.04E-43)
            int r6 = C0.m.J0(r7, r5)
            double r6 = (double) r6
            C0.m r8 = r0.f1088c
            r9 = 5
            int r10 = r1 + 5
            int r10 = r10 * 30
            r8.getClass()
            int r8 = C0.m.J0(r10, r5)
            double r10 = (double) r8
            C0.m r8 = r0.f1088c
            r12 = 6
            int r13 = r1 + 6
            int r13 = r13 * 30
            r8.getClass()
            int r8 = C0.m.J0(r13, r5)
            double r12 = (double) r8
            C0.m r8 = r0.f1088c
            r14 = 9
            int r14 = r14 + r1
            int r14 = r14 * 30
            r8.getClass()
            int r8 = C0.m.J0(r14, r5)
            double r14 = (double) r8
            C0.m r8 = r0.f1088c
            r16 = 10
            int r1 = r1 + 10
            int r1 = r1 * 30
            r8.getClass()
            int r1 = C0.m.J0(r1, r5)
            r25 = r10
            double r9 = (double) r1
            r1 = 6
            double[] r11 = new double[r1]
            r1 = 0
            r11[r1] = r3
            r1 = 1
            r11[r1] = r6
            r1 = 2
            r11[r1] = r25
            r1 = 3
            r11[r1] = r12
            r1 = 4
            r11[r1] = r14
            r1 = 5
            r11[r1] = r9
            java.util.Arrays.sort(r11)
            int r1 = r0.f1104z
            r3 = -1
            if (r1 != r3) goto L_0x0452
            int r1 = r0.f1087C
            int r1 = r1 * 800
            double r3 = (double) r1
            double r3 = r3 / r21
            int r1 = (int) r3
            int r1 = r1 * 30
            double r3 = (double) r1
            int r1 = f(r3, r11)
        L_0x044f:
            r0.f1104z = r1
            goto L_0x045b
        L_0x0452:
            C0.m r3 = r0.f1088c
            r4 = 1
            r6 = 6
            int r1 = A.a.j(r1, r4, r3, r6)
            goto L_0x044f
        L_0x045b:
            int r1 = r0.f1104z
            r13 = r11[r1]
            C0.m r1 = r0.f1088c
            double r3 = r13 + r23
            r1.getClass()
            double r7 = C0.m.I0(r3, r5)
            H0.r0 r1 = new H0.r0
            r1.<init>()
            r1.f1050a = r2
            H0.s0 r2 = r0.f1089d
            double r2 = r2.f1080f
            double r2 = r2 / r31
            double r15 = r2 + r60
            C0.m r12 = r0.f1088c
            r17 = 1
            r18 = 0
            double r2 = r12.a1(r13, r15, r17, r18)
            H0.s0 r4 = r0.f1089d
            double r4 = r4.f1080f
            double r4 = r4 / r31
            double r4 = r2 - r4
            double r4 = r4 + r29
            r1.f1051b = r4
            double r9 = r2 + r27
            C0.m r6 = r0.f1088c
            r11 = 1
            r12 = 0
            double r2 = r6.a1(r7, r9, r11, r12)
            H0.s0 r4 = r0.f1089d
            double r4 = r4.f1080f
            double r4 = r4 / r31
            double r2 = r2 - r4
            r1.f1052c = r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: H0.C0057t0.i(double):H0.r0");
    }

    public final C0051r0 j(String str, double d2) {
        str.getClass();
        char c3 = 65535;
        switch (str.hashCode()) {
            case -874696736:
                if (str.equals("thithi")) {
                    c3 = 0;
                    break;
                }
                break;
            case 3540562:
                if (str.equals("star")) {
                    c3 = 1;
                    break;
                }
                break;
            case 3714672:
                if (str.equals("yoga")) {
                    c3 = 2;
                    break;
                }
                break;
        }
        switch (c3) {
            case 0:
                return n(d2, this.g.getSelectedItemPosition());
            case 1:
                return m(d2, this.f1091i.getSelectedItemPosition());
            case 2:
                return o(d2, this.f1093o.getSelectedItemPosition());
            default:
                return i(d2);
        }
    }

    public final String[] l() {
        int selectedItemPosition = (int) (((double) (this.f1094p.getSelectedItemPosition() * 800)) / 1800.0d);
        int selectedItemPosition2 = (int) (((double) (((this.f1094p.getSelectedItemPosition() + 1) * 800) - 1)) / 1800.0d);
        if (selectedItemPosition == selectedItemPosition2) {
            return new String[]{getResources().getStringArray(R.array.sign)[selectedItemPosition]};
        }
        return new String[]{getResources().getStringArray(R.array.sign)[selectedItemPosition], getResources().getStringArray(R.array.sign)[selectedItemPosition2]};
    }

    /* JADX WARNING: type inference failed for: r3v0, types: [H0.r0, java.lang.Object] */
    public final C0051r0 m(double d2, int i2) {
        int i3 = i2;
        this.f1088c.getClass();
        ? obj = new Object();
        obj.f1050a = "star";
        m mVar = this.f1088c;
        double a12 = mVar.a1((((double) (i3 * 800)) / 60.0d) + 2.777777777777778E-4d, (this.f1089d.f1080f / 24.0d) + d2, 1, false);
        obj.f1051b = (a12 - (this.f1089d.f1080f / 24.0d)) + 2.314814814814815E-4d;
        obj.f1052c = this.f1088c.a1(((double) (m.J0(i3 + 1, 27) * 800)) / 60.0d, a12 + 6.944444444444445E-4d, 1, false) - (this.f1089d.f1080f / 24.0d);
        return obj;
    }

    /* JADX WARNING: type inference failed for: r1v3, types: [H0.r0, java.lang.Object] */
    public final C0051r0 n(double d2, int i2) {
        int i3 = i2;
        double d3 = (((double) i3) * 12.0d) + 2.777777777777778E-4d;
        double j2 = ((double) a.j(i3, 1, this.f1088c, 30)) * 12.0d;
        ? obj = new Object();
        obj.f1050a = "thithi";
        double b12 = this.f1088c.b1(false, d3, (this.f1089d.f1080f / 24.0d) + d2);
        obj.f1051b = (b12 - (this.f1089d.f1080f / 24.0d)) + 2.314814814814815E-4d;
        obj.f1052c = this.f1088c.b1(false, j2, b12 + 6.944444444444445E-4d) - (this.f1089d.f1080f / 24.0d);
        return obj;
    }

    /* JADX WARNING: type inference failed for: r12v4, types: [H0.r0, java.lang.Object] */
    public final C0051r0 o(double d2, int i2) {
        this.f1088c.getClass();
        double I02 = m.I0((((double) (i2 * 800)) / 60.0d) + 2.777777777777778E-4d, 360);
        this.f1088c.getClass();
        double I03 = m.I0(((double) (m.J0(i2 + 1, 27) * 800)) / 60.0d, 360);
        ? obj = new Object();
        obj.f1050a = "yoga";
        double e12 = this.f1088c.e1(I02, (this.f1089d.f1080f / 24.0d) + d2);
        obj.f1051b = (e12 - (this.f1089d.f1080f / 24.0d)) + 2.314814814814815E-4d;
        obj.f1052c = this.f1088c.e1(I03, e12 + 6.944444444444445E-4d) - (this.f1089d.f1080f / 24.0d);
        return obj;
    }

    public final void onClick(View view) {
        int id = view.getId();
        if (id == R.id.next) {
            Toast.makeText(getContext(), "Calculation Started, it is going to take time, Please Wait, Thank you .....", 1).show();
        } else if (id != R.id.searchMuhurtha) {
            Button button = (Button) this.f1102x.findViewById(view.getId());
            Toast.makeText(getContext(), "Opening the page Please Wait .....", 1).show();
            if (!button.getText().toString().isEmpty()) {
                String[] C2 = a.C(button, "-|\\s+|:");
                Intent intent = new Intent(getContext(), SearchedMuhurtha.class);
                intent.putExtra("day", Integer.parseInt(C2[0]));
                intent.putExtra("month", Integer.parseInt(C2[1]));
                intent.putExtra("year", Integer.parseInt(C2[2]));
                intent.putExtra("hour", Integer.parseInt(C2[3]));
                intent.putExtra("minute", Integer.parseInt(C2[4]));
                intent.putExtra("second", Integer.parseInt(C2[5]));
                intent.putExtra("longitude", this.f1089d.f1078d);
                intent.putExtra("latitude", this.f1089d.f1079e);
                intent.putExtra("timezone", this.f1089d.f1080f);
                intent.putExtra("dst", this.f1089d.g);
                startActivity(intent);
                return;
            }
            return;
        } else {
            Toast.makeText(getContext(), "Calculation Started, it is going to take time, Please Wait, Thank you .....", 1).show();
            this.f1103y = 0.0d;
        }
        h();
    }

    /* JADX WARNING: type inference failed for: r4v3, types: [java.lang.Object, H0.s0] */
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f1088c = new m(getContext());
        new C0003b(getContext());
        ? obj = new Object();
        this.f1089d = obj;
        obj.f1075a = getArguments().getInt("day");
        this.f1089d.f1076b = getArguments().getInt("month");
        this.f1089d.f1077c = getArguments().getInt("year");
        C0054s0 s0Var = this.f1089d;
        getArguments().getInt("hour");
        s0Var.getClass();
        C0054s0 s0Var2 = this.f1089d;
        getArguments().getInt("minute");
        s0Var2.getClass();
        C0054s0 s0Var3 = this.f1089d;
        getArguments().getInt("second");
        s0Var3.getClass();
        this.f1089d.f1078d = getArguments().getDouble("placeLongitude");
        this.f1089d.f1079e = getArguments().getDouble("placeLatitude");
        this.f1089d.f1080f = getArguments().getDouble("timezone");
        this.f1089d.g = getArguments().getDouble("dst");
        this.f1103y = 0.0d;
        View inflate = layoutInflater.inflate(R.layout.search_muhurtha, (ViewGroup) null);
        this.f1102x = inflate;
        this.f1096r = (CheckBox) inflate.findViewById(R.id.cbThithi);
        this.f1097s = (CheckBox) inflate.findViewById(R.id.cbStar);
        this.f1098t = (CheckBox) inflate.findViewById(R.id.cbYoga);
        this.f1099u = (CheckBox) inflate.findViewById(R.id.cbDay);
        this.g = (Spinner) inflate.findViewById(R.id.thithi);
        this.f1091i = (Spinner) inflate.findViewById(R.id.star);
        this.f1093o = (Spinner) inflate.findViewById(R.id.yoga);
        this.f1092j = (Spinner) inflate.findViewById(R.id.day);
        this.f1094p = (Spinner) inflate.findViewById(R.id.tarabalaSpin);
        this.f1095q = (Spinner) inflate.findViewById(R.id.chandrabalaSpin);
        this.f1100v = (CheckBox) inflate.findViewById(R.id.tarabala);
        this.f1101w = (CheckBox) inflate.findViewById(R.id.chandrabala);
        this.f1090f = (TextView) inflate.findViewById(R.id.period);
        ((Button) inflate.findViewById(R.id.searchMuhurtha)).setOnClickListener(this);
        ((Button) inflate.findViewById(R.id.next)).setOnClickListener(this);
        this.g.setEnabled(false);
        this.g.setAdapter((SpinnerAdapter) null);
        this.f1093o.setEnabled(false);
        this.f1093o.setAdapter((SpinnerAdapter) null);
        this.f1091i.setEnabled(false);
        this.f1091i.setAdapter((SpinnerAdapter) null);
        this.f1092j.setEnabled(false);
        this.f1092j.setAdapter((SpinnerAdapter) null);
        this.f1094p.setEnabled(false);
        this.f1094p.setAdapter((SpinnerAdapter) null);
        this.f1095q.setEnabled(false);
        this.f1095q.setAdapter((SpinnerAdapter) null);
        this.f1096r.setOnCheckedChangeListener(new C0046p0(this, 0));
        this.f1098t.setOnCheckedChangeListener(new C0046p0(this, 1));
        this.f1097s.setOnCheckedChangeListener(new C0046p0(this, 2));
        this.f1099u.setOnCheckedChangeListener(new C0046p0(this, 3));
        this.f1100v.setOnCheckedChangeListener(new C0046p0(this, 4));
        this.f1101w.setOnCheckedChangeListener(new C0046p0(this, 5));
        this.f1094p.setOnItemSelectedListener(new C0049q0(this, 0));
        return inflate;
    }

    public final C0051r0 p(C0051r0 r0Var) {
        C0051r0 r0Var2 = r0Var;
        l lVar = new l(r0Var2.f1051b);
        l lVar2 = new l(r0Var2.f1052c);
        Context context = getContext();
        C0054s0 s0Var = this.f1089d;
        H h2 = new H(context, lVar, s0Var.f1078d, s0Var.f1079e, s0Var.f1080f, s0Var.g);
        h2.R();
        Context context2 = getContext();
        C0054s0 s0Var2 = this.f1089d;
        double d2 = s0Var2.f1078d;
        double d3 = s0Var2.f1079e;
        double d4 = s0Var2.f1080f;
        double d5 = s0Var2.g;
        l lVar3 = lVar2;
        H h3 = new H(context2, lVar3, d2, d3, d4, d5);
        if (h2.c0() == this.f1092j.getSelectedItemPosition() && h3.c0() == this.f1092j.getSelectedItemPosition()) {
            return r0Var2;
        }
        if (h2.c0() == this.f1092j.getSelectedItemPosition()) {
            lVar3.i(h3.K());
            r0Var2.f1052c = lVar3.f1310a;
            return r0Var2;
        } else if (h3.c0() != this.f1092j.getSelectedItemPosition()) {
            return null;
        } else {
            lVar.i(h2.R());
            r0Var2.f1051b = lVar.f1310a;
            return r0Var2;
        }
    }
}
