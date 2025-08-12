package f;

import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.app.AlertController$RecycleListView;

/* renamed from: f.e  reason: case insensitive filesystem */
public final class C0316e implements AdapterView.OnItemClickListener {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ AlertController$RecycleListView f4793c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ C0320i f4794d;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ C0317f f4795f;

    public C0316e(C0317f fVar, AlertController$RecycleListView alertController$RecycleListView, C0320i iVar) {
        this.f4795f = fVar;
        this.f4793c = alertController$RecycleListView;
        this.f4794d = iVar;
    }

    public final void onItemClick(AdapterView adapterView, View view, int i2, long j2) {
        C0317f fVar = this.f4795f;
        boolean[] zArr = fVar.f4800E;
        AlertController$RecycleListView alertController$RecycleListView = this.f4793c;
        if (zArr != null) {
            zArr[i2] = alertController$RecycleListView.isItemChecked(i2);
        }
        fVar.f4803I.onClick(this.f4794d.f4850b, i2, alertController$RecycleListView.isItemChecked(i2));
    }
}
