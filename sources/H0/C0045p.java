package H0;

import A.a;
import A.i;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseExpandableListAdapter;
import android.widget.TextView;
import com.guruvashishta.brahmaved.R;
import com.guruvashishta.brahmaved.StaticDeclaration;

/* renamed from: H0.p  reason: case insensitive filesystem */
public final class C0045p extends BaseExpandableListAdapter {

    /* renamed from: a  reason: collision with root package name */
    public C0030k f1018a;

    /* renamed from: b  reason: collision with root package name */
    public final C0018g[] f1019b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ r f1020c;

    public C0045p(r rVar, C0018g[] gVarArr) {
        this.f1020c = rVar;
        C0018g[] gVarArr2 = new C0018g[gVarArr.length];
        this.f1019b = gVarArr2;
        System.arraycopy(gVarArr, 0, gVarArr2, 0, gVarArr.length);
    }

    public final Object getChild(int i2, int i3) {
        return Integer.valueOf(i3);
    }

    public final long getChildId(int i2, int i3) {
        return (long) i3;
    }

    public final View getChildView(int i2, int i3, boolean z2, View view, ViewGroup viewGroup) {
        r rVar = this.f1020c;
        C0027j jVar = new C0027j(rVar, rVar.f1048d);
        C0018g[] gVarArr = this.f1019b;
        C0018g gVar = gVarArr[i2];
        C0018g[] gVarArr2 = gVar.f853f;
        if (gVarArr2 == null || gVarArr2[0] == null) {
            return view;
        }
        jVar.setAdapter(new C0039n(rVar, gVar.f850c, gVarArr2, 0));
        C0018g[] gVarArr3 = gVarArr[i2].f853f[0].f853f;
        jVar.setGroupIndicator((Drawable) null);
        C0018g[] gVarArr4 = rVar.f1049e;
        C0018g gVar2 = new C0018g();
        gVarArr4[0] = gVar2;
        C0018g gVar3 = gVarArr[i2];
        gVar2.f848a = gVar3.f848a;
        gVar2.f851d = gVar3.f851d;
        gVar2.f852e = gVar3.f852e;
        jVar.setPadding(((int) rVar.f1048d.getResources().getDimension(R.dimen.dp2)) * 5, 0, 0, 0);
        jVar.setOnGroupExpandListener(new C0033l(new int[]{-1}, jVar, 1));
        jVar.setOnGroupCollapseListener(new C0021h(2));
        jVar.setOnItemLongClickListener(new C0042o(this, jVar, i2));
        int i4 = StaticDeclaration.f4497d[1];
        if (i4 != -1) {
            jVar.expandGroup(i4);
        }
        C0018g[] gVarArr5 = gVarArr[i2].f853f[0].f853f;
        if (gVarArr5 == null || gVarArr5[0] == null) {
            jVar.setGroupIndicator((Drawable) null);
        }
        return jVar;
    }

    public final int getChildrenCount(int i2) {
        if (this.f1019b[i2].f853f != null) {
            return 1;
        }
        return 0;
    }

    public final Object getGroup(int i2) {
        return Integer.valueOf(i2);
    }

    public final int getGroupCount() {
        return this.f1019b.length;
    }

    public final long getGroupId(int i2) {
        return (long) i2;
    }

    /* JADX WARNING: type inference failed for: r12v8, types: [H0.k, java.lang.Object] */
    public final View getGroupView(int i2, boolean z2, View view, ViewGroup viewGroup) {
        r rVar = this.f1020c;
        if (view == null) {
            view = ((LayoutInflater) rVar.f1048d.getSystemService("layout_inflater")).inflate(R.layout.explv_content, viewGroup, false);
            ? obj = new Object();
            this.f1018a = obj;
            obj.f918a = (TextView) view.findViewById(R.id.expTV1);
            this.f1018a.f919b = (TextView) view.findViewById(R.id.expTV2);
            this.f1018a.f918a.setTextColor(-16776961);
            this.f1018a.f918a.setTypeface((Typeface) null, 1);
            this.f1018a.f918a.setPadding((int) rVar.f1048d.getResources().getDimension(R.dimen.dp3), (int) rVar.f1048d.getResources().getDimension(R.dimen.dp2), (int) rVar.f1048d.getResources().getDimension(R.dimen.dp2), (int) rVar.f1048d.getResources().getDimension(R.dimen.dp2));
            this.f1018a.f919b.setTextColor(-16776961);
            this.f1018a.f919b.setPadding((int) rVar.f1048d.getResources().getDimension(R.dimen.dp2), (int) rVar.f1048d.getResources().getDimension(R.dimen.dp2), ((int) rVar.f1048d.getResources().getDimension(R.dimen.dp3)) * 5, (int) rVar.f1048d.getResources().getDimension(R.dimen.dp2));
            view.setTag(this.f1018a);
        } else {
            this.f1018a = (C0030k) view.getTag();
        }
        TextView textView = this.f1018a.f918a;
        C0018g[] gVarArr = this.f1019b;
        textView.setText(gVarArr[i2].f850c);
        TextView textView2 = this.f1018a.f919b;
        StringBuilder sb = new StringBuilder();
        a.v(rVar.f1045a, gVarArr[i2].f851d, sb, " to \n");
        sb.append(rVar.f1045a.k(gVarArr[i2].f852e));
        textView2.setText(sb.toString());
        C0018g gVar = gVarArr[i2];
        double d2 = gVar.f851d;
        double d3 = rVar.f1047c;
        if (d2 > d3 || gVar.f852e <= d3) {
            this.f1018a.f918a.setTextColor(-16776961);
            this.f1018a.f919b.setTextColor(-16776961);
            view.setBackgroundColor(0);
        } else {
            view.setBackgroundColor(i.getColor(rVar.f1048d, R.color.DARKPINK));
            this.f1018a.f918a.setTextColor(-1);
            this.f1018a.f919b.setTextColor(-1);
        }
        return view;
    }

    public final boolean hasStableIds() {
        return true;
    }

    public final boolean isChildSelectable(int i2, int i3) {
        return true;
    }
}
