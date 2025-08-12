package androidx.fragment.app;

import android.util.Log;
import androidx.activity.result.a;
import androidx.activity.result.b;
import java.util.ArrayList;
import java.util.Map;

public final class N implements b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3168a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ X f3169b;

    public /* synthetic */ N(X x2, int i2) {
        this.f3168a = i2;
        this.f3169b = x2;
    }

    public final void a(Object obj) {
        int i2;
        switch (this.f3168a) {
            case 0:
                Map map = (Map) obj;
                String[] strArr = (String[]) map.keySet().toArray(new String[0]);
                ArrayList arrayList = new ArrayList(map.values());
                int[] iArr = new int[arrayList.size()];
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    if (((Boolean) arrayList.get(i3)).booleanValue()) {
                        i2 = 0;
                    } else {
                        i2 = -1;
                    }
                    iArr[i3] = i2;
                }
                X x2 = this.f3169b;
                U u2 = (U) x2.f3187D.pollFirst();
                if (u2 == null) {
                    Log.w("FragmentManager", "No permissions were requested for " + this);
                    return;
                }
                f0 f0Var = x2.f3199c;
                String str = u2.f3179c;
                Fragment d2 = f0Var.d(str);
                if (d2 == null) {
                    Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
                    return;
                }
                d2.onRequestPermissionsResult(u2.f3180d, strArr, iArr);
                return;
            case 1:
                a aVar = (a) obj;
                X x3 = this.f3169b;
                U u3 = (U) x3.f3187D.pollFirst();
                if (u3 == null) {
                    Log.w("FragmentManager", "No Activities were started for result for " + this);
                    return;
                }
                f0 f0Var2 = x3.f3199c;
                String str2 = u3.f3179c;
                Fragment d3 = f0Var2.d(str2);
                if (d3 == null) {
                    Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str2);
                    return;
                }
                d3.onActivityResult(u3.f3180d, aVar.f1971c, aVar.f1972d);
                return;
            default:
                a aVar2 = (a) obj;
                X x4 = this.f3169b;
                U u4 = (U) x4.f3187D.pollFirst();
                if (u4 == null) {
                    Log.w("FragmentManager", "No IntentSenders were started for " + this);
                    return;
                }
                f0 f0Var3 = x4.f3199c;
                String str3 = u4.f3179c;
                Fragment d4 = f0Var3.d(str3);
                if (d4 == null) {
                    Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str3);
                    return;
                }
                d4.onActivityResult(u4.f3180d, aVar2.f1971c, aVar2.f1972d);
                return;
        }
    }
}
