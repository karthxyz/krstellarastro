package androidx.cardview.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;

public final class c implements e {
    public static f o(d dVar) {
        return (f) ((a) dVar).f2575a;
    }

    public final float a(d dVar) {
        return o(dVar).f2581e;
    }

    public final ColorStateList b(d dVar) {
        return o(dVar).f2583h;
    }

    public final void c(d dVar, float f2) {
        f o2 = o(dVar);
        if (f2 != o2.f2577a) {
            o2.f2577a = f2;
            o2.b((Rect) null);
            o2.invalidateSelf();
        }
    }

    public final float d(d dVar) {
        return ((a) dVar).f2576b.getElevation();
    }

    public final void e(d dVar) {
        a aVar = (a) dVar;
        if (!aVar.f2576b.getUseCompatPadding()) {
            aVar.a(0, 0, 0, 0);
            return;
        }
        float f2 = o(dVar).f2581e;
        float f3 = o(dVar).f2577a;
        b bVar = aVar.f2576b;
        int ceil = (int) Math.ceil((double) g.a(f2, f3, bVar.getPreventCornerOverlap()));
        int ceil2 = (int) Math.ceil((double) g.b(f2, f3, bVar.getPreventCornerOverlap()));
        aVar.a(ceil, ceil2, ceil, ceil2);
    }

    public final float f(d dVar) {
        return o(dVar).f2577a;
    }

    public final float g(d dVar) {
        return o(dVar).f2577a * 2.0f;
    }

    public final float h(d dVar) {
        return o(dVar).f2577a * 2.0f;
    }

    public final void i(a aVar, Context context, ColorStateList colorStateList, float f2, float f3, float f4) {
        f fVar = new f(f2, colorStateList);
        aVar.f2575a = fVar;
        b bVar = aVar.f2576b;
        bVar.setBackgroundDrawable(fVar);
        bVar.setClipToOutline(true);
        bVar.setElevation(f3);
        n(aVar, f4);
    }

    public final void j(d dVar) {
        n(dVar, o(dVar).f2581e);
    }

    public final void k(d dVar, float f2) {
        ((a) dVar).f2576b.setElevation(f2);
    }

    public final void l(d dVar) {
        n(dVar, o(dVar).f2581e);
    }

    public final void m(d dVar, ColorStateList colorStateList) {
        f o2 = o(dVar);
        if (colorStateList == null) {
            o2.getClass();
            colorStateList = ColorStateList.valueOf(0);
        }
        o2.f2583h = colorStateList;
        o2.f2578b.setColor(colorStateList.getColorForState(o2.getState(), o2.f2583h.getDefaultColor()));
        o2.invalidateSelf();
    }

    public final void n(d dVar, float f2) {
        f o2 = o(dVar);
        a aVar = (a) dVar;
        boolean useCompatPadding = aVar.f2576b.getUseCompatPadding();
        boolean preventCornerOverlap = aVar.f2576b.getPreventCornerOverlap();
        if (!(f2 == o2.f2581e && o2.f2582f == useCompatPadding && o2.g == preventCornerOverlap)) {
            o2.f2581e = f2;
            o2.f2582f = useCompatPadding;
            o2.g = preventCornerOverlap;
            o2.b((Rect) null);
            o2.invalidateSelf();
        }
        e(dVar);
    }
}
