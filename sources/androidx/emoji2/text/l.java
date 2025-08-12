package androidx.emoji2.text;

import G.o;
import android.os.Trace;
import java.lang.reflect.Method;

public final class l implements Runnable {
    public final void run() {
        try {
            Method method = o.f290b;
            Trace.beginSection("EmojiCompat.EmojiCompatInitializer.run");
            if (j.f3097k != null) {
                j.a().c();
            }
            Trace.endSection();
        } catch (Throwable th) {
            Method method2 = o.f290b;
            Trace.endSection();
            throw th;
        }
    }
}
