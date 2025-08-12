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

/* renamed from: H0.n  reason: case insensitive filesystem */
public final class C0039n extends BaseExpandableListAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f982a;

    /* renamed from: b  reason: collision with root package name */
    public C0030k f983b;

    /* renamed from: c  reason: collision with root package name */
    public final String f984c;

    /* renamed from: d  reason: collision with root package name */
    public final C0018g[] f985d;

    /* renamed from: e  reason: collision with root package name */
    public int f986e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ r f987f;

    public C0039n(r rVar, String str, C0018g[] gVarArr, int i2) {
        this.f982a = i2;
        switch (i2) {
            case 1:
                this.f987f = rVar;
                C0018g[] gVarArr2 = new C0018g[gVarArr.length];
                this.f985d = gVarArr2;
                System.arraycopy(gVarArr, 0, gVarArr2, 0, gVarArr.length);
                this.f984c = str;
                return;
            default:
                this.f987f = rVar;
                C0018g[] gVarArr3 = new C0018g[gVarArr.length];
                this.f985d = gVarArr3;
                System.arraycopy(gVarArr, 0, gVarArr3, 0, gVarArr.length);
                this.f984c = str;
                return;
        }
    }

    public final Object getChild(int i2, int i3) {
        switch (this.f982a) {
            case 0:
                return Integer.valueOf(i3);
            default:
                return Integer.valueOf(i3);
        }
    }

    public final long getChildId(int i2, int i3) {
        switch (this.f982a) {
            case 0:
                return (long) i3;
            default:
                return (long) i3;
        }
    }

    public final View getChildView(int i2, int i3, boolean z2, View view, ViewGroup viewGroup) {
        C0018g gVar;
        switch (this.f982a) {
            case 0:
                r rVar = this.f987f;
                C0027j jVar = new C0027j(rVar, rVar.f1048d);
                C0018g[] gVarArr = this.f985d;
                C0018g[] gVarArr2 = gVarArr[i2].f853f;
                if (gVarArr2 == null || (gVar = gVarArr2[0]) == null) {
                    return view;
                }
                C0018g[] gVarArr3 = gVar.f853f;
                jVar.setGroupIndicator((Drawable) null);
                jVar.setPadding(((int) rVar.f1048d.getResources().getDimension(R.dimen.dp2)) * 10, 0, 0, 0);
                jVar.setOnGroupExpandListener(new C0033l(new int[]{-1}, jVar, 0));
                jVar.setOnGroupCollapseListener(new C0021h(1));
                this.f986e = i2;
                C0018g[] gVarArr4 = rVar.f1049e;
                C0018g gVar2 = new C0018g();
                gVarArr4[1] = gVar2;
                C0018g gVar3 = gVarArr[i2];
                gVar2.f848a = gVar3.f848a;
                gVar2.f851d = gVar3.f851d;
                gVar2.f852e = gVar3.f852e;
                jVar.setAdapter(new C0039n(rVar, this.f984c + "/" + gVarArr[i2].f850c, gVarArr[i2].f853f, 1));
                jVar.setOnItemLongClickListener(new C0036m(this, jVar, 0));
                int i4 = StaticDeclaration.f4497d[2];
                if (i4 != -1) {
                    jVar.expandGroup(i4);
                }
                C0018g[] gVarArr5 = gVarArr[i2].f853f[0].f853f;
                if (gVarArr5 == null || gVarArr5[0] == null) {
                    jVar.setGroupIndicator((Drawable) null);
                }
                return jVar;
            default:
                r rVar2 = this.f987f;
                C0027j jVar2 = new C0027j(rVar2, rVar2.f1048d);
                C0018g[] gVarArr6 = this.f985d;
                C0018g[] gVarArr7 = gVarArr6[i2].f853f;
                if (gVarArr7 == null || gVarArr7[0] == null) {
                    return view;
                }
                jVar2.setAdapter(new C0048q(rVar2, this.f984c + "/" + gVarArr6[i2].f850c, gVarArr6[i2].f853f));
                C0018g[] gVarArr8 = gVarArr6[i2].f853f[0].f853f;
                jVar2.setGroupIndicator((Drawable) null);
                jVar2.setOnGroupExpandListener(new C0033l(new int[]{-1}, jVar2, 2));
                jVar2.setOnGroupCollapseListener(new C0021h(3));
                this.f986e = i2;
                C0018g[] gVarArr9 = rVar2.f1049e;
                C0018g gVar4 = new C0018g();
                gVarArr9[2] = gVar4;
                C0018g gVar5 = gVarArr6[i2];
                gVar4.f848a = gVar5.f848a;
                gVar4.f851d = gVar5.f851d;
                gVar4.f852e = gVar5.f852e;
                jVar2.setOnItemLongClickListener(new C0036m(this, jVar2, 1));
                int i5 = StaticDeclaration.f4497d[3];
                if (i5 != -1) {
                    jVar2.expandGroup(i5);
                }
                C0018g[] gVarArr10 = gVarArr6[i2].f853f[0].f853f;
                if (gVarArr10 == null || gVarArr10[0] == null) {
                    jVar2.setGroupIndicator((Drawable) null);
                }
                jVar2.setPadding(((int) rVar2.f1048d.getResources().getDimension(R.dimen.dp2)) * 5, 0, 0, 0);
                return jVar2;
        }
    }

    public final int getChildrenCount(int i2) {
        switch (this.f982a) {
            case 0:
                C0018g[] gVarArr = this.f985d[i2].f853f;
                if (gVarArr == null || gVarArr[0] == null) {
                    return 0;
                }
                return 1;
            default:
                C0018g[] gVarArr2 = this.f985d[i2].f853f;
                if (gVarArr2 == null || gVarArr2[0] == null) {
                    return 0;
                }
                return 1;
        }
    }

    public final Object getGroup(int i2) {
        switch (this.f982a) {
            case 0:
                return Integer.valueOf(i2);
            default:
                return Integer.valueOf(i2);
        }
    }

    public final int getGroupCount() {
        switch (this.f982a) {
            case 0:
                return this.f985d.length;
            default:
                return this.f985d.length;
        }
    }

    public final long getGroupId(int i2) {
        switch (this.f982a) {
            case 0:
                return (long) i2;
            default:
                return (long) i2;
        }
    }

    /* JADX WARNING: type inference failed for: r12v12, types: [H0.k, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r12v36, types: [H0.k, java.lang.Object] */
    public final View getGroupView(int i2, boolean z2, View view, ViewGroup viewGroup) {
        switch (this.f982a) {
            case 0:
                r rVar = this.f987f;
                if (view == null) {
                    view = ((LayoutInflater) rVar.f1048d.getSystemService("layout_inflater")).inflate(R.layout.explv_content, viewGroup, false);
                    ? obj = new Object();
                    this.f983b = obj;
                    obj.f918a = (TextView) view.findViewById(R.id.expTV1);
                    this.f983b.f919b = (TextView) view.findViewById(R.id.expTV2);
                    this.f983b.f918a.setTextColor(i.getColor(rVar.f1048d, R.color.DARKBLUE));
                    this.f983b.f918a.setTypeface((Typeface) null, 1);
                    this.f983b.f918a.setPadding((int) rVar.f1048d.getResources().getDimension(R.dimen.dp3), (int) rVar.f1048d.getResources().getDimension(R.dimen.dp2), (int) rVar.f1048d.getResources().getDimension(R.dimen.dp2), (int) rVar.f1048d.getResources().getDimension(R.dimen.dp2));
                    this.f983b.f919b.setTextColor(i.getColor(rVar.f1048d, R.color.DARKBLUE));
                    this.f983b.f919b.setPadding((int) rVar.f1048d.getResources().getDimension(R.dimen.dp2), (int) rVar.f1048d.getResources().getDimension(R.dimen.dp2), ((int) rVar.f1048d.getResources().getDimension(R.dimen.dp3)) * 5, (int) rVar.f1048d.getResources().getDimension(R.dimen.dp2));
                    view.setTag(this.f983b);
                } else {
                    this.f983b = (C0030k) view.getTag();
                }
                TextView textView = this.f983b.f918a;
                StringBuilder sb = new StringBuilder();
                sb.append(this.f984c);
                sb.append("/");
                C0018g[] gVarArr = this.f985d;
                sb.append(gVarArr[i2].f850c);
                textView.setText(sb.toString());
                TextView textView2 = this.f983b.f919b;
                StringBuilder sb2 = new StringBuilder();
                a.v(rVar.f1045a, gVarArr[i2].f851d, sb2, " to \n");
                sb2.append(rVar.f1045a.k(gVarArr[i2].f852e));
                textView2.setText(sb2.toString());
                C0018g gVar = gVarArr[i2];
                double d2 = gVar.f851d;
                double d3 = rVar.f1047c;
                if (d2 > d3 || gVar.f852e <= d3) {
                    this.f983b.f918a.setTextColor(i.getColor(rVar.f1048d, R.color.DARKBLUE));
                    this.f983b.f919b.setTextColor(i.getColor(rVar.f1048d, R.color.DARKBLUE));
                    view.setBackgroundColor(0);
                } else {
                    view.setBackgroundColor(i.getColor(rVar.f1048d, R.color.DARKPINK));
                    this.f983b.f918a.setTextColor(-1);
                    this.f983b.f919b.setTextColor(-1);
                }
                return view;
            default:
                r rVar2 = this.f987f;
                if (view == null) {
                    view = ((LayoutInflater) rVar2.f1048d.getSystemService("layout_inflater")).inflate(R.layout.explv_content, viewGroup, false);
                    ? obj2 = new Object();
                    this.f983b = obj2;
                    obj2.f918a = (TextView) view.findViewById(R.id.expTV1);
                    this.f983b.f919b = (TextView) view.findViewById(R.id.expTV2);
                    this.f983b.f918a.setTextColor(i.getColor(rVar2.f1048d, R.color.BloodRed));
                    this.f983b.f918a.setTypeface((Typeface) null, 1);
                    this.f983b.f918a.setPadding((int) rVar2.f1048d.getResources().getDimension(R.dimen.dp3), (int) rVar2.f1048d.getResources().getDimension(R.dimen.dp2), (int) rVar2.f1048d.getResources().getDimension(R.dimen.dp2), (int) rVar2.f1048d.getResources().getDimension(R.dimen.dp2));
                    this.f983b.f919b.setTextColor(i.getColor(rVar2.f1048d, R.color.BloodRed));
                    this.f983b.f919b.setPadding((int) rVar2.f1048d.getResources().getDimension(R.dimen.dp2), (int) rVar2.f1048d.getResources().getDimension(R.dimen.dp2), ((int) rVar2.f1048d.getResources().getDimension(R.dimen.dp3)) * 5, (int) rVar2.f1048d.getResources().getDimension(R.dimen.dp2));
                    view.setTag(this.f983b);
                } else {
                    this.f983b = (C0030k) view.getTag();
                }
                TextView textView3 = this.f983b.f918a;
                StringBuilder sb3 = new StringBuilder();
                sb3.append(this.f984c);
                sb3.append("/");
                C0018g[] gVarArr2 = this.f985d;
                sb3.append(gVarArr2[i2].f850c);
                textView3.setText(sb3.toString());
                TextView textView4 = this.f983b.f919b;
                StringBuilder sb4 = new StringBuilder();
                a.v(rVar2.f1045a, gVarArr2[i2].f851d, sb4, " to \n");
                sb4.append(rVar2.f1045a.k(gVarArr2[i2].f852e));
                textView4.setText(sb4.toString());
                C0018g gVar2 = gVarArr2[i2];
                double d4 = gVar2.f851d;
                double d5 = rVar2.f1047c;
                if (d4 > d5 || gVar2.f852e <= d5) {
                    this.f983b.f918a.setTextColor(i.getColor(rVar2.f1048d, R.color.BloodRed));
                    this.f983b.f919b.setTextColor(i.getColor(rVar2.f1048d, R.color.BloodRed));
                    view.setBackgroundColor(0);
                } else {
                    view.setBackgroundColor(i.getColor(rVar2.f1048d, R.color.DARKPINK));
                    this.f983b.f918a.setTextColor(-1);
                    this.f983b.f919b.setTextColor(-1);
                }
                return view;
        }
    }

    public final boolean hasStableIds() {
        switch (this.f982a) {
            case 0:
                return true;
            default:
                return true;
        }
    }

    public final boolean isChildSelectable(int i2, int i3) {
        switch (this.f982a) {
            case 0:
                return true;
            default:
                return true;
        }
    }
}
