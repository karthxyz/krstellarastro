package H0;

import A.i;
import C0.m;
import I0.l;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ExpandableListView;
import android.widget.TextView;
import com.guruvashishta.brahmaved.R;
import com.guruvashishta.brahmaved.StaticDeclaration;
import java.util.Calendar;

public final class r {

    /* renamed from: a  reason: collision with root package name */
    public final m f1045a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f1046b = false;

    /* renamed from: c  reason: collision with root package name */
    public double f1047c;

    /* renamed from: d  reason: collision with root package name */
    public final Context f1048d;

    /* renamed from: e  reason: collision with root package name */
    public final C0018g[] f1049e;

    public r(Context context) {
        this.f1045a = new m(context);
        this.f1048d = context;
        Calendar instance = Calendar.getInstance();
        this.f1047c = new l(instance.get(1), instance.get(2) + 1, instance.get(5), (((double) instance.get(13)) / 60.0d) + (((double) instance.get(12)) / 60.0d) + ((double) instance.get(11))).f1310a;
        i.getDrawable(context, R.drawable.expand_collapse);
        this.f1049e = new C0018g[5];
    }

    public static void a(r rVar, int i2) {
        while (i2 < 5) {
            C0018g gVar = rVar.f1049e[i2];
            if (gVar != null) {
                gVar.f848a = -1;
            }
            i2++;
        }
        rVar.getClass();
    }

    public final View b(C0018g[] gVarArr) {
        View inflate = ((LayoutInflater) this.f1048d.getSystemService("layout_inflater")).inflate(R.layout.explistview, (ViewGroup) null);
        TextView textView = (TextView) inflate.findViewById(R.id.dashaNote);
        if (textView != null) {
            textView.setVisibility(8);
        }
        c(0, gVarArr);
        ExpandableListView expandableListView = (ExpandableListView) inflate.findViewById(R.id.expandableListView);
        expandableListView.setGroupIndicator((Drawable) null);
        expandableListView.setOnGroupExpandListener(new C0033l(new int[]{-1}, expandableListView, 3));
        expandableListView.setOnGroupCollapseListener(new C0021h(0));
        expandableListView.setAdapter(new C0045p(this, gVarArr));
        expandableListView.setOnItemLongClickListener(new C0024i(this, expandableListView, gVarArr));
        int i2 = StaticDeclaration.f4497d[0];
        if (i2 != -1) {
            expandableListView.expandGroup(i2);
        }
        return inflate;
    }

    public final void c(int i2, C0018g[] gVarArr) {
        int i3 = i2 + 1;
        if (!this.f1046b) {
            if (i3 > 3) {
                this.f1046b = true;
            }
            C0018g[] gVarArr2 = gVarArr[0].f853f;
            if (gVarArr2 != null && gVarArr2[0] != null) {
                c(i3, gVarArr2);
            }
        }
    }
}
