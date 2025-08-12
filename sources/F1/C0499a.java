package F1;

import T1.c;
import android.support.v4.media.session.b;
import java.util.concurrent.ConcurrentHashMap;
import x1.g;

/* renamed from: F1.a  reason: case insensitive filesystem */
public final class C0499a implements g, c {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f6000c;

    /* renamed from: d  reason: collision with root package name */
    public final ConcurrentHashMap f6001d;

    public C0499a(byte b3, int i2) {
        this.f6000c = i2;
        switch (i2) {
            case 2:
                this.f6001d = new ConcurrentHashMap();
                return;
            default:
                this.f6001d = new ConcurrentHashMap();
                return;
        }
    }

    public void d(Object obj, String str) {
        ConcurrentHashMap concurrentHashMap = this.f6001d;
        if (obj != null) {
            concurrentHashMap.put(str, obj);
        } else {
            concurrentHashMap.remove(str);
        }
    }

    public final String toString() {
        switch (this.f6000c) {
            case 0:
                return this.f6001d.toString();
            case 1:
                return this.f6001d.toString();
            default:
                return this.f6001d.toString();
        }
    }

    public C0499a(int i2) {
        this.f6000c = 0;
        this.f6001d = new ConcurrentHashMap();
        b.x(i2, "Default max per route");
    }
}
