package androidx.customview.widget;

import K.l;
import T1.g;
import android.graphics.Rect;
import java.util.Comparator;

public final class e implements Comparator {

    /* renamed from: c  reason: collision with root package name */
    public final Rect f3026c = new Rect();

    /* renamed from: d  reason: collision with root package name */
    public final Rect f3027d = new Rect();

    /* renamed from: f  reason: collision with root package name */
    public final boolean f3028f;
    public final c g;

    public e(boolean z2, c cVar) {
        this.f3028f = z2;
        this.g = cVar;
    }

    public final int compare(Object obj, Object obj2) {
        g gVar = (g) this.g;
        gVar.getClass();
        Rect rect = this.f3026c;
        ((l) obj).f(rect);
        gVar.getClass();
        Rect rect2 = this.f3027d;
        ((l) obj2).f(rect2);
        int i2 = rect.top;
        int i3 = rect2.top;
        if (i2 < i3) {
            return -1;
        }
        if (i2 > i3) {
            return 1;
        }
        int i4 = rect.left;
        int i5 = rect2.left;
        boolean z2 = this.f3028f;
        if (i4 < i5) {
            if (z2) {
                return 1;
            }
            return -1;
        } else if (i4 <= i5) {
            int i6 = rect.bottom;
            int i7 = rect2.bottom;
            if (i6 < i7) {
                return -1;
            }
            if (i6 > i7) {
                return 1;
            }
            int i8 = rect.right;
            int i9 = rect2.right;
            if (i8 < i9) {
                if (z2) {
                    return 1;
                }
                return -1;
            } else if (i8 <= i9) {
                return 0;
            } else {
                if (z2) {
                    return -1;
                }
                return 1;
            }
        } else if (z2) {
            return -1;
        } else {
            return 1;
        }
    }
}
