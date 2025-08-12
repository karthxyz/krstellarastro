package H0;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import com.guruvashishta.brahmaved.GetDetails;
import com.guruvashishta.brahmaved.StaticDeclaration;
import com.guruvashishta.brahmaved.Tabs;
import com.guruvashishta.brahmaved.searchPlace;
import f.C0325n;
import java.util.Iterator;

public final class E implements AdapterView.OnItemClickListener {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f387c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ C0325n f388d;

    public /* synthetic */ E(C0325n nVar, int i2) {
        this.f387c = i2;
        this.f388d = nVar;
    }

    public final void onItemClick(AdapterView adapterView, View view, int i2, long j2) {
        switch (this.f387c) {
            case 0:
                GetDetails getDetails = (GetDetails) this.f388d;
                int intValue = ((Integer) getDetails.f4380X.get(i2)).intValue();
                getDetails.getClass();
                Bundle bundle = new Bundle();
                Iterator it = getDetails.f4383a0.iterator();
                while (it.hasNext()) {
                    F f2 = (F) it.next();
                    if (f2.f397a == intValue) {
                        bundle.putString("name", f2.f398b);
                        bundle.putInt("day", f2.g);
                        bundle.putInt("month", f2.f403h);
                        bundle.putInt("year", f2.f404i);
                        bundle.putInt("hour", f2.f405j);
                        bundle.putInt("minute", f2.f406k);
                        bundle.putInt("second", f2.f407l);
                        bundle.putString("placeofbirth", f2.f402f);
                        bundle.putDouble("longitude", f2.n);
                        bundle.putDouble("latitude", f2.f409o);
                        bundle.putDouble("timezone", f2.f410p);
                        bundle.putDouble("dst", f2.f411q);
                        bundle.putString("gender", f2.f401e);
                        bundle.putString("filename", f2.f399c);
                        bundle.putString("notes", f2.f400d);
                        bundle.putInt("prashna", f2.f408m);
                        StaticDeclaration.f4497d = new int[]{-1, -1, -1, -1};
                        Intent intent = new Intent(getDetails, Tabs.class);
                        intent.putExtras(bundle);
                        getDetails.startActivity(intent);
                        return;
                    }
                }
                return;
            default:
                searchPlace searchplace = (searchPlace) this.f388d;
                searchplace.g = false;
                searchplace.f4554d.setText(searchplace.f4559p.getItemAtPosition(i2).toString());
                searchplace.f4561r = (String) searchplace.f4558o.get(i2);
                searchplace.f4562s = searchplace.f4561r.split("%")[0];
                return;
        }
    }
}
