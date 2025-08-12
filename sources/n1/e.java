package n1;

import K1.C0512d;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import f1.g;
import java.lang.reflect.Constructor;

public abstract class e {
    private static volatile Choreographer choreographer;

    static {
        Object obj;
        try {
            obj = new d(a(Looper.getMainLooper()));
        } catch (Throwable th) {
            obj = C0512d.h(th);
        }
        if (obj instanceof T0.e) {
            obj = null;
        }
        d dVar = (d) obj;
    }

    public static final Handler a(Looper looper) {
        Object newInstance;
        Class<Looper> cls = Looper.class;
        Class cls2 = Handler.class;
        if (Build.VERSION.SDK_INT >= 28) {
            newInstance = cls2.getDeclaredMethod("createAsync", new Class[]{cls}).invoke((Object) null, new Object[]{looper});
            g.c(newInstance, "null cannot be cast to non-null type android.os.Handler");
        } else {
            try {
                Constructor declaredConstructor = cls2.getDeclaredConstructor(new Class[]{cls, Handler.Callback.class, Boolean.TYPE});
                newInstance = declaredConstructor.newInstance(new Object[]{looper, null, Boolean.TRUE});
            } catch (NoSuchMethodException unused) {
                return new Handler(looper);
            }
        }
        return (Handler) newInstance;
    }
}
