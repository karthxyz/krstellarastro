package Y1;

import a2.b;
import a2.c;
import a2.d;
import java.util.ArrayList;
import java.util.Iterator;

public final class C extends Thread {

    /* renamed from: c  reason: collision with root package name */
    public ArrayList f6086c;

    public final void run() {
        setName("Shutdown");
        c cVar = b.f6292f;
        if (cVar != null) {
            ((d) cVar).f((Object) null, "Shutdown hook executing", (String) null);
        }
        Iterator it = this.f6086c.iterator();
        while (it.hasNext()) {
            D d2 = (D) it.next();
            if (d2 != null) {
                try {
                    d2.stop();
                } catch (Exception e2) {
                    b.i(e2);
                }
                c cVar2 = b.f6292f;
                if (cVar2 != null) {
                    ((d) cVar2).f((Object) null, "Shutdown hook complete", (String) null);
                }
                try {
                    Thread.sleep(1000);
                } catch (Exception e3) {
                    b.i(e3);
                }
            }
        }
    }
}
