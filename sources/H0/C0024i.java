package H0;

import android.view.View;
import android.widget.AdapterView;
import android.widget.ExpandableListView;

/* renamed from: H0.i  reason: case insensitive filesystem */
public final class C0024i implements AdapterView.OnItemLongClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ExpandableListView f882a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C0018g[] f883b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ r f884c;

    public C0024i(r rVar, ExpandableListView expandableListView, C0018g[] gVarArr) {
        this.f884c = rVar;
        this.f882a = expandableListView;
        this.f883b = gVarArr;
    }

    public final boolean onItemLongClick(AdapterView adapterView, View view, int i2, long j2) {
        long expandableListPosition = this.f882a.getExpandableListPosition(i2);
        int packedPositionGroup = ExpandableListView.getPackedPositionGroup(expandableListPosition);
        if (ExpandableListView.getPackedPositionChild(expandableListPosition) == -1) {
            r rVar = this.f884c;
            C0018g[] gVarArr = rVar.f1049e;
            C0018g gVar = new C0018g();
            gVarArr[0] = gVar;
            C0018g gVar2 = this.f883b[packedPositionGroup];
            gVar.f848a = gVar2.f848a;
            gVar.f851d = gVar2.f851d;
            gVar.f852e = gVar2.f852e;
            r.a(rVar, 1);
        }
        return false;
    }
}
