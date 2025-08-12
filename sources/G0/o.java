package g0;

import android.os.IInterface;
import android.os.RemoteCallbackList;
import androidx.room.MultiInstanceInvalidationService;
import f1.g;

public final class o extends RemoteCallbackList {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MultiInstanceInvalidationService f4972a;

    public o(MultiInstanceInvalidationService multiInstanceInvalidationService) {
        this.f4972a = multiInstanceInvalidationService;
    }

    public final void onCallbackDied(IInterface iInterface, Object obj) {
        g.e((h) iInterface, "callback");
        g.e(obj, "cookie");
        this.f4972a.f3778d.remove((Integer) obj);
    }
}
