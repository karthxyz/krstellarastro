package H0;

import A0.o;
import B.d;
import C0.i;
import C0.m;
import C0.s;
import I0.l;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.common.math.a;
import com.guruvashishta.brahmaved.R;
import java.util.Objects;
import s.f;

public final class O {

    /* renamed from: a  reason: collision with root package name */
    public m f544a;

    /* renamed from: b  reason: collision with root package name */
    public C0003b f545b;

    /* renamed from: c  reason: collision with root package name */
    public N f546c;

    /* renamed from: d  reason: collision with root package name */
    public N f547d;

    /* renamed from: e  reason: collision with root package name */
    public o f548e;

    /* renamed from: f  reason: collision with root package name */
    public o f549f;
    public Context g;

    /* renamed from: h  reason: collision with root package name */
    public View f550h;

    public final View a(double d2, double[] dArr) {
        Context context = this.g;
        View inflate = ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(R.layout.textview_only2, (ViewGroup) null);
        TextView textView = (TextView) inflate.findViewById(R.id.username);
        StringBuilder b3 = f.b(context.getResources().getString(R.string.lagna) + ": ");
        String[] stringArray = context.getResources().getStringArray(R.array.stars);
        this.f544a.getClass();
        b3.append(stringArray[m.e0(d2)]);
        b3.append("-");
        String[] stringArray2 = context.getResources().getStringArray(R.array.padas);
        this.f544a.getClass();
        b3.append(stringArray2[m.g0(d2)]);
        String sb = b3.toString();
        for (int i2 = 0; i2 < 9; i2++) {
            StringBuilder b4 = f.b(a.j(f.c(sb, "; "), context.getResources().getStringArray(R.array.planets)[i2], ": "));
            String[] stringArray3 = context.getResources().getStringArray(R.array.stars);
            m mVar = this.f544a;
            double d3 = dArr[i2];
            mVar.getClass();
            b4.append(stringArray3[m.e0(d3)]);
            b4.append("-");
            String[] stringArray4 = context.getResources().getStringArray(R.array.padas);
            m mVar2 = this.f544a;
            double d4 = dArr[i2];
            mVar2.getClass();
            b4.append(stringArray4[m.g0(d4)]);
            sb = b4.toString();
        }
        textView.setPadding((int) context.getResources().getDimension(R.dimen.dp5), 0, 0, 0);
        textView.setAllCaps(false);
        textView.setText(sb);
        return inflate;
    }

    public final void b(int i2, int i3, int i4, N n, o oVar) {
        int i5;
        N n2 = n;
        o oVar2 = oVar;
        double[] dArr = new double[11];
        N1 n12 = (N1) oVar2.f27e;
        dArr[0] = n12.f537b;
        double[] dArr2 = n12.f538c;
        System.arraycopy(dArr2, 0, dArr, 1, dArr2.length);
        oVar.k();
        N1 n13 = (N1) oVar2.f27e;
        dArr[10] = n13.f536a;
        int d02 = this.f544a.d0("CHART_STYLE");
        if (d02 == 1 || d02 == 2) {
            m mVar = this.f544a;
            int i6 = this.f545b.f732r;
            mVar.getClass();
            i5 = (int) (((float) i6) * 2.5f);
        } else {
            i5 = 0;
        }
        Context context = this.g;
        s sVar = new s(context);
        Canvas canvas = new Canvas(Bitmap.createBitmap(10, 10, Bitmap.Config.ARGB_8888));
        C0019g0 g0Var = new C0019g0(context);
        g0Var.f857d = true;
        C0065w wVar = new C0065w(context);
        Objects.requireNonNull(this.f545b);
        C0065w wVar2 = wVar;
        String[] g2 = g0Var.g(0, n13.g, n13.f541f, dArr[10], n13.f538c);
        StringBuilder sb = new StringBuilder();
        int i7 = (int) (n13.f537b / 30.0d);
        sb.append(g2[i7]);
        sb.append(" Lg");
        sb.append(e(n13.f537b));
        g2[i7] = sb.toString();
        Objects.requireNonNull(this.f545b);
        s sVar2 = sVar;
        int[] iArr = this.f545b.f739y[n2.g];
        String[] stringArray = context.getResources().getStringArray(R.array.divisions);
        Objects.requireNonNull(this.f545b);
        String str = stringArray[0];
        boolean z2 = R.array.divisions;
        wVar2.q(g2, (int) (sVar2.z(n13.f537b, 0) / 30.0d), iArr, 0, str);
        C0065w wVar3 = wVar2;
        wVar3.draw(canvas);
        View view = this.f550h;
        LinearLayout linearLayout = (LinearLayout) view.findViewById(i2);
        linearLayout.removeAllViews();
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(this.f544a.k0(), this.f544a.k0() + i5);
        String str2 = " Lg";
        s sVar3 = sVar2;
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(this.f544a.k0(), (int) context.getResources().getDimension(R.dimen.dp80));
        linearLayout.addView(wVar3, 0, layoutParams);
        linearLayout.addView(a(n13.f537b, n13.f538c), 1, layoutParams2);
        int[] iArr2 = {-1, -1, -1, -1, -1, -1, -1, -1, -1};
        int i8 = 0;
        for (int i9 = 9; i8 < i9; i9 = 9) {
            m mVar2 = this.f544a;
            int i10 = i5;
            int i11 = oVar2.i(n13.f538c[i8]);
            mVar2.getClass();
            iArr2[i8] = m.J0(i11 + ((int) (n13.f537b / 30.0d)), 12);
            i8++;
            i5 = i10;
            g0Var = g0Var;
            view = view;
        }
        int i12 = i5;
        View view2 = view;
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        Canvas canvas2 = new Canvas(Bitmap.createBitmap(10, 10, config));
        C0065w wVar4 = new C0065w(context);
        Objects.requireNonNull(this.f545b);
        C0019g0 g0Var2 = g0Var;
        wVar4.q(g0Var2.f(n13.g, n13.f541f, iArr2, n13.f538c), (int) (n13.f537b / 30.0d), this.f545b.f739y[n2.g], 0, context.getResources().getString(R.string.bhavaChart));
        wVar4.draw(canvas2);
        View view3 = view2;
        LinearLayout linearLayout2 = (LinearLayout) view3.findViewById(i4);
        linearLayout2.removeAllViews();
        linearLayout2.addView(wVar4, this.f544a.k0(), this.f544a.k0() + i12);
        Canvas canvas3 = new Canvas(Bitmap.createBitmap(10, 10, config));
        C0065w wVar5 = new C0065w(context);
        Objects.requireNonNull(this.f545b);
        String[] g3 = g0Var2.g(5, n13.g, n13.f541f, dArr[10], n13.f538c);
        StringBuilder sb2 = new StringBuilder();
        Objects.requireNonNull(this.f545b);
        s sVar4 = sVar3;
        int z3 = (int) (sVar4.z(n13.f537b, 5) / 30.0d);
        sb2.append(g3[z3]);
        sb2.append(str2);
        Objects.requireNonNull(this.f545b);
        sb2.append(e(sVar4.z(n13.f537b, 5)));
        g3[z3] = sb2.toString();
        Objects.requireNonNull(this.f545b);
        int z4 = (int) (sVar4.z(n13.f537b, 5) / 30.0d);
        int[] iArr3 = this.f545b.f739y[n2.g];
        String[] stringArray2 = context.getResources().getStringArray(R.array.divisions);
        Objects.requireNonNull(this.f545b);
        wVar5.q(g3, z4, iArr3, 0, stringArray2[5]);
        wVar5.draw(canvas3);
        LinearLayout linearLayout3 = (LinearLayout) view3.findViewById(i3);
        linearLayout3.removeAllViews();
        linearLayout3.addView(wVar5, 0, layoutParams);
        Objects.requireNonNull(this.f545b);
        double z5 = sVar4.z(n13.f537b, 5);
        Objects.requireNonNull(this.f545b);
        linearLayout3.addView(a(z5, sVar4.A(n13.f538c, 5)), 1, layoutParams2);
    }

    public final int c(int i2, N n, o oVar) {
        m mVar = this.f544a;
        double[] dArr = ((N1) oVar.f27e).f538c;
        mVar.getClass();
        int[] i02 = m.i0(dArr);
        N1 n12 = (N1) oVar.f27e;
        boolean[] zArr = n12.g;
        Context context = this.g;
        i iVar = new i(context, zArr, i02, context.getResources().getStringArray(R.array.planets), n12.f538c);
        n.f533o = new int[12];
        Objects.requireNonNull(this.f545b);
        String str = iVar.j(1)[i2];
        String[] stringArray = this.g.getResources().getStringArray(R.array.planets);
        Objects.requireNonNull(this.f545b);
        n.f534p = str.contains(stringArray[1]);
        System.arraycopy(iVar.k(), 0, n.f533o, 0, 12);
        Objects.requireNonNull(this.f545b);
        return iVar.h(1)[i2];
    }

    public final String[] d(double d2, N n) {
        Context context = this.g;
        d dVar = new d(context);
        double d3 = (((double) n.f525e) / 60.0d) + ((double) n.f524d);
        l lVar = new l(n.f523c, n.f522b, n.f521a, (((double) n.f526f) / 3600.0d) + d3);
        C0018g[] a3 = dVar.a(1, this.f544a.b0("daysInYear"), d2, lVar.f1310a, context.getResources().getStringArray(R.array.planets));
        String[] strArr = new String[9];
        for (int i2 = 0; i2 < 9; i2++) {
            strArr[i2] = a3[i2].f850c + "\n" + this.f544a.k(a3[i2].f852e);
        }
        return strArr;
    }

    public final String e(double d2) {
        StringBuilder sb = new StringBuilder();
        this.f544a.getClass();
        sb.append(String.valueOf((int) m.I0(d2, 30)));
        sb.append("°");
        sb.append(String.valueOf((int) ((d2 - ((double) ((int) d2))) * 60.0d)));
        sb.append("'");
        return sb.toString();
    }

    public final void f(N n) {
        N n2 = n;
        double d2 = ((double) n2.f525e) / 60.0d;
        H h2 = new H(this.g, new l(n2.f523c, n2.f522b, n2.f521a, d2 + ((double) n2.f524d) + ((double) (n2.f526f / 3600))), n2.f527h, n2.f528i, n2.f529j, n2.f530k);
        n2.g = h2.T();
        n2.f532m = h2.o();
        double R2 = h2.R();
        int i2 = (int) R2;
        double d3 = (R2 - ((double) i2)) * 60.0d;
        int i3 = (int) d3;
        int i4 = n2.f521a;
        int i5 = n2.f522b;
        int i6 = n2.f523c;
        double d4 = n2.f527h;
        double d5 = n2.f528i;
        double d6 = n2.f529j;
        double d7 = d5;
        double d8 = n2.f530k;
        o oVar = new o(this.g, i4, i5, i6, i2, i3, ((int) (d3 - ((double) i3))) * 60, d4, d7, d6, d8);
        oVar.b();
        double[] dArr = ((N1) oVar.f27e).f538c;
        Objects.requireNonNull(this.f545b);
        n2.f531l = dArr[0];
    }
}
