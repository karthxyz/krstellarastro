package androidx.activity;

import android.window.BackEvent;
import f1.g;

public final class b {

    /* renamed from: a  reason: collision with root package name */
    public final float f1938a;

    /* renamed from: b  reason: collision with root package name */
    public final float f1939b;

    /* renamed from: c  reason: collision with root package name */
    public final float f1940c;

    /* renamed from: d  reason: collision with root package name */
    public final int f1941d;

    public b(BackEvent backEvent) {
        g.e(backEvent, "backEvent");
        a aVar = a.f1937a;
        float d2 = aVar.d(backEvent);
        float e2 = aVar.e(backEvent);
        float b3 = aVar.b(backEvent);
        int c3 = aVar.c(backEvent);
        this.f1938a = d2;
        this.f1939b = e2;
        this.f1940c = b3;
        this.f1941d = c3;
    }

    public final String toString() {
        return "BackEventCompat{touchX=" + this.f1938a + ", touchY=" + this.f1939b + ", progress=" + this.f1940c + ", swipeEdge=" + this.f1941d + '}';
    }
}
