package H0;

import A.a;
import A.i;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseExpandableListAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;
import com.guruvashishta.brahmaved.R;
import com.guruvashishta.brahmaved.StaticDeclaration;
import com.guruvashishta.brahmaved.UserList;
import java.util.ArrayList;

/* renamed from: H0.q  reason: case insensitive filesystem */
public final class C0048q extends BaseExpandableListAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1024a = 0;

    /* renamed from: b  reason: collision with root package name */
    public Object f1025b;

    /* renamed from: c  reason: collision with root package name */
    public Object f1026c;

    /* renamed from: d  reason: collision with root package name */
    public final Object f1027d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Object f1028e;

    public C0048q(r rVar, String str, C0018g[] gVarArr) {
        this.f1028e = rVar;
        C0018g[] gVarArr2 = new C0018g[gVarArr.length];
        this.f1027d = gVarArr2;
        System.arraycopy(gVarArr, 0, gVarArr2, 0, gVarArr.length);
        this.f1026c = str;
    }

    public final Object getChild(int i2, int i3) {
        switch (this.f1024a) {
            case 0:
                return Integer.valueOf(i3);
            default:
                return null;
        }
    }

    public final long getChildId(int i2, int i3) {
        switch (this.f1024a) {
            case 0:
                return (long) i3;
            default:
                return (long) i3;
        }
    }

    /* JADX WARNING: type inference failed for: r13v10, types: [H0.k, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r10v30, types: [H0.z1, java.lang.Object] */
    public final View getChildView(int i2, int i3, boolean z2, View view, ViewGroup viewGroup) {
        switch (this.f1024a) {
            case 0:
                r rVar = (r) this.f1028e;
                if (view == null) {
                    view = ((LayoutInflater) rVar.f1048d.getSystemService("layout_inflater")).inflate(R.layout.explv_content, viewGroup, false);
                    ? obj = new Object();
                    this.f1025b = obj;
                    obj.f918a = (TextView) view.findViewById(R.id.expTV1);
                    ((C0030k) this.f1025b).f919b = (TextView) view.findViewById(R.id.expTV2);
                    ((C0030k) this.f1025b).f918a.setTextColor(-16777216);
                    ((C0030k) this.f1025b).f918a.setTypeface((Typeface) null, 1);
                    ((C0030k) this.f1025b).f918a.setPadding(((int) rVar.f1048d.getResources().getDimension(R.dimen.dp3)) * 2, (int) rVar.f1048d.getResources().getDimension(R.dimen.dp2), (int) rVar.f1048d.getResources().getDimension(R.dimen.dp2), (int) rVar.f1048d.getResources().getDimension(R.dimen.dp2));
                    ((C0030k) this.f1025b).f919b.setTextColor(-16777216);
                    ((C0030k) this.f1025b).f919b.setPadding((int) rVar.f1048d.getResources().getDimension(R.dimen.dp2), (int) rVar.f1048d.getResources().getDimension(R.dimen.dp2), ((int) rVar.f1048d.getResources().getDimension(R.dimen.dp3)) * 5, (int) rVar.f1048d.getResources().getDimension(R.dimen.dp2));
                    view.setPadding(((int) rVar.f1048d.getResources().getDimension(R.dimen.dp3)) * 5, 0, 0, 0);
                    view.setTag((C0030k) this.f1025b);
                } else {
                    this.f1025b = (C0030k) view.getTag();
                    StaticDeclaration.f4497d[3] = i2;
                }
                TextView textView = ((C0030k) this.f1025b).f918a;
                StringBuilder sb = new StringBuilder();
                sb.append((String) this.f1026c);
                sb.append("/");
                C0018g[] gVarArr = (C0018g[]) this.f1027d;
                sb.append(gVarArr[i2].f850c);
                sb.append("/");
                sb.append(gVarArr[i2].f853f[i3].f850c);
                textView.setText(sb.toString());
                TextView textView2 = ((C0030k) this.f1025b).f919b;
                StringBuilder sb2 = new StringBuilder();
                a.v(rVar.f1045a, gVarArr[i2].f853f[i3].f851d, sb2, " to \n");
                sb2.append(rVar.f1045a.k(gVarArr[i2].f853f[i3].f852e));
                textView2.setText(sb2.toString());
                C0018g gVar = gVarArr[i2].f853f[i3];
                double d2 = gVar.f851d;
                double d3 = rVar.f1047c;
                if (d2 > d3 || gVar.f852e <= d3) {
                    view.setBackgroundColor(0);
                    ((C0030k) this.f1025b).f918a.setTextColor(-16777216);
                    ((C0030k) this.f1025b).f919b.setTextColor(-16777216);
                } else {
                    view.setBackgroundColor(i.getColor(rVar.f1048d, R.color.DARKPINK));
                    ((C0030k) this.f1025b).f918a.setTextColor(-1);
                    ((C0030k) this.f1025b).f919b.setTextColor(-1);
                }
                return view;
            default:
                if (view == null) {
                    view = ((LayoutInflater) ((UserList) this.f1028e).getApplicationContext().getSystemService("layout_inflater")).inflate(R.layout.useractions, viewGroup, false);
                    ? obj2 = new Object();
                    this.f1026c = obj2;
                    obj2.f1219a = (TextView) view.findViewById(R.id.dob);
                    ((z1) this.f1026c).f1220b = (TextView) view.findViewById(R.id.tob);
                    ((z1) this.f1026c).f1221c = (TextView) view.findViewById(R.id.place);
                    ((z1) this.f1026c).f1222d = (Button) view.findViewById(R.id.load);
                    ((z1) this.f1026c).f1223e = (Button) view.findViewById(R.id.edit);
                    ((z1) this.f1026c).f1224f = (Button) view.findViewById(R.id.delete);
                    ((z1) this.f1026c).g = (Button) view.findViewById(R.id.email);
                    ((z1) this.f1026c).f1225h = (CheckBox) view.findViewById(R.id.cloud);
                    view.setTag((z1) this.f1026c);
                } else {
                    this.f1026c = (z1) view.getTag();
                }
                TextView textView3 = ((z1) this.f1026c).f1219a;
                StringBuilder sb3 = new StringBuilder();
                ArrayList arrayList = (ArrayList) this.f1027d;
                sb3.append(((B1) arrayList.get(i2)).f356e);
                sb3.append("-");
                sb3.append(((B1) arrayList.get(i2)).f357f);
                sb3.append("-");
                sb3.append(((B1) arrayList.get(i2)).g);
                textView3.setText(sb3.toString());
                TextView textView4 = ((z1) this.f1026c).f1220b;
                textView4.setText(((B1) arrayList.get(i2)).f358h + ":" + ((B1) arrayList.get(i2)).f359i + ":" + ((B1) arrayList.get(i2)).f360j);
                ((z1) this.f1026c).f1221c.setText(((B1) arrayList.get(i2)).f355d);
                ((z1) this.f1026c).f1222d.setOnClickListener(new C1(this, i2, 0));
                ((z1) this.f1026c).f1223e.setOnClickListener(new C1(this, i2, 1));
                ((z1) this.f1026c).f1224f.setOnClickListener(new C1(this, i2, 2));
                ((z1) this.f1026c).g.setOnClickListener(new L(this, 3));
                return view;
        }
    }

    public final int getChildrenCount(int i2) {
        switch (this.f1024a) {
            case 0:
                C0018g[] gVarArr = ((C0018g[]) this.f1027d)[i2].f853f;
                if (gVarArr == null || gVarArr[0] == null) {
                    return 0;
                }
                return gVarArr.length;
            default:
                return 1;
        }
    }

    public final Object getGroup(int i2) {
        switch (this.f1024a) {
            case 0:
                return Integer.valueOf(i2);
            default:
                return null;
        }
    }

    public final int getGroupCount() {
        switch (this.f1024a) {
            case 0:
                return ((C0018g[]) this.f1027d).length;
            default:
                return ((ArrayList) this.f1027d).size();
        }
    }

    public final long getGroupId(int i2) {
        switch (this.f1024a) {
            case 0:
                return (long) i2;
            default:
                return (long) i2;
        }
    }

    /* JADX WARNING: type inference failed for: r12v10, types: [H0.k, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r10v20, types: [java.lang.Object, H0.A1] */
    public final View getGroupView(int i2, boolean z2, View view, ViewGroup viewGroup) {
        TextView textView;
        int color;
        switch (this.f1024a) {
            case 0:
                r rVar = (r) this.f1028e;
                if (view == null) {
                    view = ((LayoutInflater) rVar.f1048d.getSystemService("layout_inflater")).inflate(R.layout.explv_content, viewGroup, false);
                    ? obj = new Object();
                    this.f1025b = obj;
                    obj.f918a = (TextView) view.findViewById(R.id.expTV1);
                    ((C0030k) this.f1025b).f919b = (TextView) view.findViewById(R.id.expTV2);
                    ((C0030k) this.f1025b).f918a.setTextColor(i.getColor(rVar.f1048d, R.color.BROWN));
                    ((C0030k) this.f1025b).f918a.setTypeface((Typeface) null, 1);
                    ((C0030k) this.f1025b).f918a.setPadding((int) rVar.f1048d.getResources().getDimension(R.dimen.dp3), (int) rVar.f1048d.getResources().getDimension(R.dimen.dp2), (int) rVar.f1048d.getResources().getDimension(R.dimen.dp2), (int) rVar.f1048d.getResources().getDimension(R.dimen.dp2));
                    ((C0030k) this.f1025b).f919b.setTextColor(i.getColor(rVar.f1048d, R.color.BROWN));
                    ((C0030k) this.f1025b).f919b.setPadding((int) rVar.f1048d.getResources().getDimension(R.dimen.dp2), (int) rVar.f1048d.getResources().getDimension(R.dimen.dp2), ((int) rVar.f1048d.getResources().getDimension(R.dimen.dp3)) * 5, (int) rVar.f1048d.getResources().getDimension(R.dimen.dp2));
                    view.setTag((C0030k) this.f1025b);
                } else {
                    this.f1025b = (C0030k) view.getTag();
                }
                TextView textView2 = ((C0030k) this.f1025b).f918a;
                StringBuilder sb = new StringBuilder();
                sb.append((String) this.f1026c);
                sb.append("/");
                C0018g[] gVarArr = (C0018g[]) this.f1027d;
                sb.append(gVarArr[i2].f850c);
                textView2.setText(sb.toString());
                TextView textView3 = ((C0030k) this.f1025b).f919b;
                StringBuilder sb2 = new StringBuilder();
                a.v(rVar.f1045a, gVarArr[i2].f851d, sb2, " to \n");
                sb2.append(rVar.f1045a.k(gVarArr[i2].f852e));
                textView3.setText(sb2.toString());
                C0018g gVar = gVarArr[i2];
                double d2 = gVar.f851d;
                double d3 = rVar.f1047c;
                if (d2 > d3 || gVar.f852e <= d3) {
                    view.setBackgroundColor(0);
                    ((C0030k) this.f1025b).f918a.setTextColor(i.getColor(rVar.f1048d, R.color.BROWN));
                    textView = ((C0030k) this.f1025b).f919b;
                    color = i.getColor(rVar.f1048d, R.color.BROWN);
                } else {
                    view.setBackgroundColor(i.getColor(rVar.f1048d, R.color.DARKPINK));
                    color = -1;
                    ((C0030k) this.f1025b).f918a.setTextColor(-1);
                    textView = ((C0030k) this.f1025b).f919b;
                }
                textView.setTextColor(color);
                return view;
            default:
                if (view == null) {
                    view = ((LayoutInflater) ((UserList) this.f1028e).getApplicationContext().getSystemService("layout_inflater")).inflate(R.layout.username, viewGroup, false);
                    ? obj2 = new Object();
                    this.f1025b = obj2;
                    obj2.f346a = (TextView) view.findViewById(R.id.username);
                    view.setTag((A1) this.f1025b);
                } else {
                    this.f1025b = (A1) view.getTag();
                }
                TextView textView4 = ((A1) this.f1025b).f346a;
                textView4.setText((i2 + 1) + ". " + ((B1) ((ArrayList) this.f1027d).get(i2)).f352a);
                return view;
        }
    }

    public final boolean hasStableIds() {
        switch (this.f1024a) {
            case 0:
                return true;
            default:
                return false;
        }
    }

    public final boolean isChildSelectable(int i2, int i3) {
        switch (this.f1024a) {
            case 0:
                return true;
            default:
                return false;
        }
    }

    public C0048q(UserList userList, ArrayList arrayList) {
        this.f1028e = userList;
        this.f1027d = (ArrayList) arrayList.clone();
    }
}
