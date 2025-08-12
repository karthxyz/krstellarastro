package f;

import android.content.DialogInterface;
import android.view.View;
import android.widget.AdapterView;

/* renamed from: f.d  reason: case insensitive filesystem */
public final class C0315d implements AdapterView.OnItemClickListener {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ C0320i f4791c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ C0317f f4792d;

    public C0315d(C0317f fVar, C0320i iVar) {
        this.f4792d = fVar;
        this.f4791c = iVar;
    }

    public final void onItemClick(AdapterView adapterView, View view, int i2, long j2) {
        C0317f fVar = this.f4792d;
        DialogInterface.OnClickListener onClickListener = fVar.f4828w;
        C0320i iVar = this.f4791c;
        onClickListener.onClick(iVar.f4850b, i2);
        if (!fVar.f4801G) {
            iVar.f4850b.dismiss();
        }
    }
}
