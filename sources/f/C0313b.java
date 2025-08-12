package f;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import androidx.appcompat.app.AlertController$RecycleListView;

/* renamed from: f.b  reason: case insensitive filesystem */
public final class C0313b extends ArrayAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AlertController$RecycleListView f4784a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C0317f f4785b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0313b(C0317f fVar, Context context, int i2, CharSequence[] charSequenceArr, AlertController$RecycleListView alertController$RecycleListView) {
        super(context, i2, 16908308, charSequenceArr);
        this.f4785b = fVar;
        this.f4784a = alertController$RecycleListView;
    }

    public final View getView(int i2, View view, ViewGroup viewGroup) {
        View view2 = super.getView(i2, view, viewGroup);
        boolean[] zArr = this.f4785b.f4800E;
        if (zArr != null && zArr[i2]) {
            this.f4784a.setItemChecked(i2, true);
        }
        return view2;
    }
}
