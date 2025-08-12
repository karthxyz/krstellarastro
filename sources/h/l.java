package H;

import java.util.concurrent.ThreadFactory;

public final class l implements ThreadFactory {

    /* renamed from: a  reason: collision with root package name */
    public String f325a;

    /* renamed from: b  reason: collision with root package name */
    public int f326b;

    public final Thread newThread(Runnable runnable) {
        return new k(runnable, this.f325a, this.f326b);
    }
}
