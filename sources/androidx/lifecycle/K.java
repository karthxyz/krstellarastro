package androidx.lifecycle;

import C.j;
import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import f1.g;

public final class K extends Fragment {

    /* renamed from: d  reason: collision with root package name */
    public static final /* synthetic */ int f3413d = 0;

    /* renamed from: c  reason: collision with root package name */
    public j f3414c;

    public final void a(C0219m mVar) {
        if (Build.VERSION.SDK_INT < 29) {
            Activity activity = getActivity();
            g.d(activity, "activity");
            N.d(activity, mVar);
        }
    }

    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        a(C0219m.ON_CREATE);
    }

    public final void onDestroy() {
        super.onDestroy();
        a(C0219m.ON_DESTROY);
        this.f3414c = null;
    }

    public final void onPause() {
        super.onPause();
        a(C0219m.ON_PAUSE);
    }

    public final void onResume() {
        super.onResume();
        j jVar = this.f3414c;
        if (jVar != null) {
            ((H) jVar.f101d).a();
        }
        a(C0219m.ON_RESUME);
    }

    public final void onStart() {
        super.onStart();
        j jVar = this.f3414c;
        if (jVar != null) {
            H h2 = (H) jVar.f101d;
            int i2 = h2.f3406c + 1;
            h2.f3406c = i2;
            if (i2 == 1 && h2.g) {
                h2.f3410j.e(C0219m.ON_START);
                h2.g = false;
            }
        }
        a(C0219m.ON_START);
    }

    public final void onStop() {
        super.onStop();
        a(C0219m.ON_STOP);
    }
}
