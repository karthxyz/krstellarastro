package androidx.dynamicanimation.animation;

import android.os.Looper;
import android.util.AndroidRuntimeException;
import androidx.transition.C0281v;
import androidx.transition.C0284y;
import java.util.ArrayList;

public final class h {
    public static final c n = new c("scaleX", 1);

    /* renamed from: o  reason: collision with root package name */
    public static final c f3061o = new c("scaleY", 2);

    /* renamed from: p  reason: collision with root package name */
    public static final c f3062p = new c("rotation", 3);

    /* renamed from: q  reason: collision with root package name */
    public static final c f3063q = new c("rotationX", 4);

    /* renamed from: r  reason: collision with root package name */
    public static final c f3064r = new c("rotationY", 5);

    /* renamed from: s  reason: collision with root package name */
    public static final c f3065s = new c("alpha", 0);

    /* renamed from: a  reason: collision with root package name */
    public float f3066a = 0.0f;

    /* renamed from: b  reason: collision with root package name */
    public float f3067b = Float.MAX_VALUE;

    /* renamed from: c  reason: collision with root package name */
    public boolean f3068c = false;

    /* renamed from: d  reason: collision with root package name */
    public final Object f3069d;

    /* renamed from: e  reason: collision with root package name */
    public final g f3070e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f3071f = false;
    public long g = 0;

    /* renamed from: h  reason: collision with root package name */
    public final float f3072h;

    /* renamed from: i  reason: collision with root package name */
    public final ArrayList f3073i = new ArrayList();

    /* renamed from: j  reason: collision with root package name */
    public final ArrayList f3074j = new ArrayList();

    /* renamed from: k  reason: collision with root package name */
    public i f3075k;

    /* renamed from: l  reason: collision with root package name */
    public float f3076l;

    /* renamed from: m  reason: collision with root package name */
    public boolean f3077m;

    public h(Object obj, g gVar) {
        float f2;
        this.f3069d = obj;
        this.f3070e = gVar;
        if (gVar == f3062p || gVar == f3063q || gVar == f3064r) {
            f2 = 0.1f;
        } else if (gVar == f3065s || gVar == n || gVar == f3061o) {
            this.f3072h = 0.00390625f;
            this.f3075k = null;
            this.f3076l = Float.MAX_VALUE;
            this.f3077m = false;
        } else {
            f2 = 1.0f;
        }
        this.f3072h = f2;
        this.f3075k = null;
        this.f3076l = Float.MAX_VALUE;
        this.f3077m = false;
    }

    public final void a(float f2) {
        ArrayList arrayList;
        this.f3070e.setValue(this.f3069d, f2);
        int i2 = 0;
        while (true) {
            arrayList = this.f3074j;
            if (i2 >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i2) != null) {
                C0281v vVar = (C0281v) arrayList.get(i2);
                float f3 = this.f3067b;
                C0284y yVar = vVar.f3863b;
                long max = Math.max(-1, Math.min(yVar.getTotalDurationMillis() + 1, Math.round((double) f3)));
                yVar.setCurrentPlayTimeMillis(max, vVar.f3862a);
                vVar.f3862a = max;
            }
            i2++;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size) == null) {
                arrayList.remove(size);
            }
        }
    }

    public final void b() {
        if (this.f3075k.f3079b <= 0.0d) {
            throw new UnsupportedOperationException("Spring animations can only come to an end when there is damping");
        } else if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be started on the main thread");
        } else if (this.f3071f) {
            this.f3077m = true;
        }
    }
}
