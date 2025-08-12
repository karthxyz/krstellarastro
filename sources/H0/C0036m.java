package H0;

import android.view.View;
import android.widget.AdapterView;
import android.widget.BaseExpandableListAdapter;
import android.widget.ExpandableListView;

/* renamed from: H0.m  reason: case insensitive filesystem */
public final class C0036m implements AdapterView.OnItemLongClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f972a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C0027j f973b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ BaseExpandableListAdapter f974c;

    public /* synthetic */ C0036m(BaseExpandableListAdapter baseExpandableListAdapter, C0027j jVar, int i2) {
        this.f972a = i2;
        this.f974c = baseExpandableListAdapter;
        this.f973b = jVar;
    }

    public final boolean onItemLongClick(AdapterView adapterView, View view, int i2, long j2) {
        switch (this.f972a) {
            case 0:
                long expandableListPosition = this.f973b.getExpandableListPosition(i2);
                int packedPositionGroup = ExpandableListView.getPackedPositionGroup(expandableListPosition);
                if (ExpandableListView.getPackedPositionChild(expandableListPosition) != -1) {
                    return false;
                }
                C0039n nVar = (C0039n) this.f974c;
                String str = nVar.f984c;
                C0018g[] gVarArr = nVar.f985d;
                int i3 = nVar.f986e;
                C0018g gVar = gVarArr[i3];
                String str2 = gVar.f850c;
                String str3 = gVar.f853f[packedPositionGroup].f850c;
                r rVar = nVar.f987f;
                C0018g[] gVarArr2 = rVar.f1049e;
                C0018g gVar2 = new C0018g();
                gVarArr2[2] = gVar2;
                C0018g gVar3 = gVarArr[i3].f853f[packedPositionGroup];
                gVar2.f848a = gVar3.f848a;
                gVar2.f851d = gVar3.f851d;
                gVar2.f852e = gVar3.f852e;
                r.a(rVar, 3);
                return false;
            default:
                long expandableListPosition2 = this.f973b.getExpandableListPosition(i2);
                int packedPositionGroup2 = ExpandableListView.getPackedPositionGroup(expandableListPosition2);
                int packedPositionChild = ExpandableListView.getPackedPositionChild(expandableListPosition2);
                C0039n nVar2 = (C0039n) this.f974c;
                if (packedPositionChild == -1) {
                    String str4 = nVar2.f984c;
                    C0018g[] gVarArr3 = nVar2.f985d;
                    int i4 = nVar2.f986e;
                    C0018g gVar4 = gVarArr3[i4];
                    String str5 = gVar4.f850c;
                    String str6 = gVar4.f853f[packedPositionGroup2].f850c;
                    r rVar2 = nVar2.f987f;
                    C0018g[] gVarArr4 = rVar2.f1049e;
                    C0018g gVar5 = new C0018g();
                    gVarArr4[3] = gVar5;
                    C0018g gVar6 = gVarArr3[i4].f853f[packedPositionGroup2];
                    gVar5.f848a = gVar6.f848a;
                    gVar5.f851d = gVar6.f851d;
                    gVar5.f852e = gVar6.f852e;
                    r.a(rVar2, 4);
                    return false;
                }
                String str7 = nVar2.f984c;
                C0018g[] gVarArr5 = nVar2.f985d;
                int i5 = nVar2.f986e;
                C0018g gVar7 = gVarArr5[i5];
                String str8 = gVar7.f850c;
                C0018g gVar8 = gVar7.f853f[packedPositionGroup2];
                String str9 = gVar8.f850c;
                String str10 = gVar8.f853f[packedPositionChild].f850c;
                C0018g[] gVarArr6 = nVar2.f987f.f1049e;
                C0018g gVar9 = new C0018g();
                gVarArr6[3] = gVar9;
                C0018g gVar10 = gVarArr5[i5].f853f[packedPositionGroup2];
                gVar9.f848a = gVar10.f848a;
                gVar9.f851d = gVar10.f851d;
                gVar9.f852e = gVar10.f852e;
                C0018g gVar11 = new C0018g();
                gVarArr6[4] = gVar11;
                C0018g gVar12 = gVarArr5[i5].f853f[packedPositionGroup2].f853f[packedPositionChild];
                gVar11.f848a = gVar12.f848a;
                gVar11.f851d = gVar12.f851d;
                gVar11.f852e = gVar12.f852e;
                return false;
        }
    }
}
