package l;

import G.g;
import a.C0073a;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public final class c extends C0073a {

    /* renamed from: a  reason: collision with root package name */
    public final Object f5194a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public final ExecutorService f5195b = Executors.newFixedThreadPool(4, new b());

    /* renamed from: c  reason: collision with root package name */
    public volatile Handler f5196c;

    public static Handler E(Looper looper) {
        if (Build.VERSION.SDK_INT >= 28) {
            return g.b(looper);
        }
        Class<Handler> cls = Handler.class;
        try {
            return cls.getDeclaredConstructor(new Class[]{Looper.class, Handler.Callback.class, Boolean.TYPE}).newInstance(new Object[]{looper, null, Boolean.TRUE});
        } catch (IllegalAccessException | InstantiationException | NoSuchMethodException unused) {
            return new Handler(looper);
        } catch (InvocationTargetException unused2) {
            return new Handler(looper);
        }
    }
}
