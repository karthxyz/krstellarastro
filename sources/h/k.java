package H;

import android.os.Process;

public final class k extends Thread {

    /* renamed from: c  reason: collision with root package name */
    public final int f324c;

    public k(Runnable runnable, String str, int i2) {
        super(runnable, str);
        this.f324c = i2;
    }

    public final void run() {
        Process.setThreadPriority(this.f324c);
        super.run();
    }
}
