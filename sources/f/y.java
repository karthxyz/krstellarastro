package f;

import K.e;
import android.app.Activity;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.activity.r;
import java.util.Objects;

public abstract class y {
    public static OnBackInvokedDispatcher a(Activity activity) {
        return activity.getOnBackInvokedDispatcher();
    }

    public static OnBackInvokedCallback b(Object obj, D d2) {
        Objects.requireNonNull(d2);
        r rVar = new r(d2, 3);
        e.f(obj).registerOnBackInvokedCallback(1000000, rVar);
        return rVar;
    }

    public static void c(Object obj, Object obj2) {
        e.f(obj).unregisterOnBackInvokedCallback(e.b(obj2));
    }
}
