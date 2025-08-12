package androidx.appcompat.widget;

import android.view.View;
import android.widget.AdapterView;

public final class V implements AdapterView.OnItemClickListener {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ X f2359c;

    public V(X x2) {
        this.f2359c = x2;
    }

    public final void onItemClick(AdapterView adapterView, View view, int i2, long j2) {
        X x2 = this.f2359c;
        x2.f2373P.setSelection(i2);
        if (x2.f2373P.getOnItemClickListener() != null) {
            x2.f2373P.performItemClick(view, i2, x2.f2370M.getItemId(i2));
        }
        x2.dismiss();
    }
}
