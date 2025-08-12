package r1;

import java.lang.reflect.Method;
import java.util.concurrent.ScheduledThreadPoolExecutor;

/* renamed from: r1.c  reason: case insensitive filesystem */
public abstract class C0562c {

    /* renamed from: a  reason: collision with root package name */
    public static final Method f6641a;

    static {
        Method method;
        Class<ScheduledThreadPoolExecutor> cls = ScheduledThreadPoolExecutor.class;
        try {
            method = cls.getMethod("setRemoveOnCancelPolicy", new Class[]{Boolean.TYPE});
        } catch (Throwable unused) {
            method = null;
        }
        f6641a = method;
    }
}
