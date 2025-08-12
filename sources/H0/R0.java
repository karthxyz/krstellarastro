package H0;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import com.guruvashishta.brahmaved.R;
import java.util.ArrayList;

public final class R0 extends ArrayAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f571a;

    /* renamed from: b  reason: collision with root package name */
    public final int f572b = R.layout.combinations_listview;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ S0 f573c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public R0(S0 s02, Context context, ArrayList arrayList) {
        super(context, R.layout.combinations_listview, arrayList);
        this.f573c = s02;
        this.f571a = arrayList;
    }

    /* JADX WARNING: type inference failed for: r5v5, types: [H0.Q0, java.lang.Object] */
    public final View getView(int i2, View view, ViewGroup viewGroup) {
        Q0 q02;
        if (view == null) {
            view = this.f573c.getLayoutInflater().inflate(this.f572b, viewGroup, false);
            ? obj = new Object();
            obj.f567a = (TextView) view.findViewById(R.id.events);
            obj.f568b = (TextView) view.findViewById(R.id.combs);
            view.setTag(obj);
            q02 = obj;
        } else {
            q02 = (Q0) view.getTag();
        }
        P0 p02 = (P0) this.f571a.get(i2);
        q02.f567a.setText(p02.f559a);
        q02.f568b.setText(p02.f560b);
        return view;
    }
}
