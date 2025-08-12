package androidx.room;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import f1.g;
import g0.n;
import g0.o;
import java.util.LinkedHashMap;

public final class MultiInstanceInvalidationService extends Service {

    /* renamed from: c  reason: collision with root package name */
    public int f3777c;

    /* renamed from: d  reason: collision with root package name */
    public final LinkedHashMap f3778d = new LinkedHashMap();

    /* renamed from: f  reason: collision with root package name */
    public final o f3779f = new o(this);
    public final n g = new n(this);

    public final IBinder onBind(Intent intent) {
        g.e(intent, "intent");
        return this.g;
    }
}
