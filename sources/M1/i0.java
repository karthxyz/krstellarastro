package m1;

public abstract class i0 {

    /* renamed from: a  reason: collision with root package name */
    public static final ThreadLocal f6419a = new ThreadLocal();

    public static J a() {
        ThreadLocal threadLocal = f6419a;
        J j2 = (J) threadLocal.get();
        if (j2 != null) {
            return j2;
        }
        C0523c cVar = new C0523c(Thread.currentThread());
        threadLocal.set(cVar);
        return cVar;
    }
}
