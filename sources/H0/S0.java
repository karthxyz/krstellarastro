package H0;

import C0.m;
import android.database.Cursor;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ListView;
import androidx.fragment.app.Fragment;
import com.guruvashishta.brahmaved.R;
import java.util.ArrayList;

public class S0 extends Fragment {

    /* renamed from: c  reason: collision with root package name */
    public m f583c;

    /* renamed from: d  reason: collision with root package name */
    public View f584d;

    /* renamed from: f  reason: collision with root package name */
    public EditText f585f;
    public ListView g;

    /* JADX WARNING: type inference failed for: r2v3, types: [java.lang.Object, H0.P0] */
    public final void f(String str) {
        String str2;
        String str3;
        if (this.f583c.d0("LANGUAGE") == 1) {
            str2 = "combinations_kan";
        } else {
            str2 = "combinations_eng";
        }
        if (str.equals("%")) {
            str3 = null;
        } else {
            str3 = "%".concat(str);
        }
        Cursor e2 = C0015f.e(str2, new String[]{"Events", "Combinations"}, "Events", str3);
        ArrayList arrayList = new ArrayList();
        if (e2.getCount() > 0) {
            do {
                ? obj = new Object();
                obj.f559a = e2.getString(0);
                String string = e2.getString(1);
                obj.f560b = string;
                String replace = string.replace(",", " ");
                obj.f560b = replace;
                obj.f560b = replace.replace("\\s+", ", ");
                arrayList.add(obj);
            } while (e2.moveToNext());
        }
        e2.close();
        this.g.setAdapter(new R0(this, getContext(), arrayList));
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        super.onCreate(bundle);
        this.f584d = layoutInflater.inflate(R.layout.comb, (ViewGroup) null);
        this.f583c = new m(getContext());
        this.f585f = (EditText) this.f584d.findViewById(R.id.search);
        this.g = (ListView) this.f584d.findViewById(R.id.lv_place);
        this.f585f.clearFocus();
        this.f585f.addTextChangedListener(new M0(this, 0));
        this.f585f.setOnFocusChangeListener(new N0(0));
        this.f585f.setOnClickListener(new O0(0));
        this.f585f.requestFocus();
        f("%");
        return this.f584d;
    }
}
