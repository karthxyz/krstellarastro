package H0;

import C0.m;
import I0.l;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;

/* renamed from: H0.d1  reason: case insensitive filesystem */
public class C0011d1 extends Fragment {

    /* renamed from: c  reason: collision with root package name */
    public m f824c;

    /* renamed from: d  reason: collision with root package name */
    public C0008c1 f825d;

    /* renamed from: f  reason: collision with root package name */
    public C0008c1 f826f;

    /* JADX WARNING: type inference failed for: r1v0, types: [H0.c1, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r1v12, types: [H0.c1, java.lang.Object] */
    public final View f() {
        C0008c1 c1Var;
        double d2;
        ? obj = new Object();
        this.f825d = obj;
        obj.f799a = getArguments().getInt("day");
        this.f825d.f800b = getArguments().getInt("month");
        this.f825d.f801c = getArguments().getInt("year");
        this.f825d.f802d = getArguments().getInt("hour");
        this.f825d.f803e = getArguments().getInt("minute");
        this.f825d.f804f = getArguments().getInt("second");
        this.f825d.f805h = getArguments().getDouble("placeLongitude");
        this.f825d.f806i = getArguments().getDouble("placeLatitude");
        this.f825d.f807j = getArguments().getDouble("timezone");
        this.f825d.f808k = getArguments().getDouble("dst");
        this.f825d.f810m = getArguments().getString("filename");
        this.f825d.g = getArguments().getInt("prashna");
        ? obj2 = new Object();
        this.f826f = obj2;
        obj2.f799a = getArguments().getInt("transit_day");
        this.f826f.f800b = getArguments().getInt("transit_month");
        this.f826f.f801c = getArguments().getInt("transit_year");
        this.f826f.f802d = getArguments().getInt("transit_hour");
        this.f826f.f803e = getArguments().getInt("transit_minute");
        this.f826f.f804f = getArguments().getInt("transit_second");
        this.f826f.f805h = getArguments().getDouble("transit_placeLongitude");
        this.f826f.f806i = getArguments().getDouble("transit_placeLatitude");
        this.f826f.f807j = getArguments().getDouble("transit_timezone");
        this.f826f.f808k = getArguments().getDouble("transit_dst");
        String str = this.f825d.f810m;
        if (str == null || str.isEmpty()) {
            c1Var = this.f825d;
            d2 = 0.0d;
        } else {
            c1Var = this.f825d;
            d2 = this.f824c.P(c1Var.f810m);
        }
        c1Var.f809l = d2;
        if (this.f825d.f809l > 1.0d) {
            l lVar = new l();
            lVar.j(this.f825d.f809l);
            C0008c1 c1Var2 = this.f825d;
            c1Var2.f799a = lVar.f1314e;
            c1Var2.f800b = lVar.f1313d;
            c1Var2.f801c = lVar.f1312c;
            double d3 = lVar.f1315f;
            int i2 = (int) d3;
            double d4 = (d3 - ((double) i2)) * 60.0d;
            int i3 = (int) d4;
            c1Var2.f802d = i2;
            c1Var2.f803e = i3;
            c1Var2.f804f = (int) ((d4 - ((double) i3)) * 60.0d);
        }
        C0008c1 c1Var3 = this.f825d;
        double d5 = ((((double) c1Var3.f804f) + 0.01d) / 3600.0d) + (((double) c1Var3.f803e) / 60.0d) + ((double) c1Var3.f802d);
        C0008c1 c1Var4 = this.f826f;
        double d6 = ((double) c1Var4.f803e) / 60.0d;
        double d7 = (((double) c1Var4.f804f) / 3600.0d) + d6 + ((double) c1Var4.f802d);
        C0008c1 c1Var5 = this.f825d;
        l lVar2 = new l(c1Var5.f801c, c1Var5.f800b, c1Var5.f799a, d5);
        C0008c1 c1Var6 = this.f826f;
        double b02 = (new l(c1Var6.f801c, c1Var6.f800b, c1Var6.f799a, d7).f1310a - lVar2.f1310a) / ((double) this.f824c.b0("daysInYear"));
        Context context = getContext();
        C0008c1 c1Var7 = this.f825d;
        int i4 = c1Var7.f799a;
        int i5 = c1Var7.f800b;
        int i6 = c1Var7.f801c;
        double d8 = c1Var7.f805h;
        double d9 = b02;
        double d10 = d5;
        double d11 = d8;
        C0007c0 c0Var = new C0007c0(context, i4, i5, i6, d10, d11, c1Var7.f806i, c1Var7.f807j, c1Var7.f808k);
        String string = getArguments().getString("name", "");
        String string2 = getArguments().getString("placeofbirth", "");
        c0Var.f798m = true;
        c0Var.f791e = string;
        c0Var.f792f = string2;
        c0Var.f796k = d9;
        int i7 = this.f825d.g;
        if (i7 != -1) {
            c0Var.f797l = i7;
        }
        return c0Var.a();
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f824c = new m(getContext());
        new C0003b(getContext());
        return f();
    }

    public final void onResume() {
        super.onResume();
        f();
    }
}
