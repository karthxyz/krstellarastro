package H0;

import android.view.View;
import android.widget.AdapterView;
import android.widget.ExpandableListView;

/* renamed from: H0.o  reason: case insensitive filesystem */
public final class C0042o implements AdapterView.OnItemLongClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0027j f1012a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f1013b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ C0045p f1014c;

    public C0042o(C0045p pVar, C0027j jVar, int i2) {
        this.f1014c = pVar;
        this.f1012a = jVar;
        this.f1013b = i2;
    }

    public final boolean onItemLongClick(AdapterView adapterView, View view, int i2, long j2) {
        long expandableListPosition = this.f1012a.getExpandableListPosition(i2);
        int packedPositionGroup = ExpandableListView.getPackedPositionGroup(expandableListPosition);
        if (ExpandableListView.getPackedPositionChild(expandableListPosition) != -1) {
            return false;
        }
        C0045p pVar = this.f1014c;
        C0018g[] gVarArr = pVar.f1019b;
        int i3 = this.f1013b;
        C0018g gVar = gVarArr[i3];
        String str = gVar.f850c;
        String str2 = gVar.f853f[packedPositionGroup].f850c;
        r rVar = pVar.f1020c;
        C0018g[] gVarArr2 = rVar.f1049e;
        C0018g gVar2 = new C0018g();
        gVarArr2[1] = gVar2;
        C0018g gVar3 = gVarArr[i3].f853f[packedPositionGroup];
        gVar2.f848a = gVar3.f848a;
        gVar2.f851d = gVar3.f851d;
        gVar2.f852e = gVar3.f852e;
        r.a(rVar, 2);
        return false;
    }
}
