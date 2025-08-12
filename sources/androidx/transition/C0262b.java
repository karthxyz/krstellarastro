package androidx.transition;

import android.graphics.PointF;
import android.graphics.Rect;
import android.util.Property;
import android.view.View;

/* renamed from: androidx.transition.b  reason: case insensitive filesystem */
public final class C0262b extends Property {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3825a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0262b(String str, int i2, Class cls) {
        super(cls, str);
        this.f3825a = i2;
    }

    public final Object get(Object obj) {
        switch (this.f3825a) {
            case 0:
                C0265e eVar = (C0265e) obj;
                return null;
            case 1:
                C0265e eVar2 = (C0265e) obj;
                return null;
            case 2:
                View view = (View) obj;
                return null;
            case 3:
                View view2 = (View) obj;
                return null;
            case 4:
                View view3 = (View) obj;
                return null;
            case 5:
                return Float.valueOf(M.f3802a.q((View) obj));
            default:
                return ((View) obj).getClipBounds();
        }
    }

    public final void set(Object obj, Object obj2) {
        switch (this.f3825a) {
            case 0:
                C0265e eVar = (C0265e) obj;
                PointF pointF = (PointF) obj2;
                eVar.getClass();
                eVar.f3828a = Math.round(pointF.x);
                int round = Math.round(pointF.y);
                eVar.f3829b = round;
                int i2 = eVar.f3833f + 1;
                eVar.f3833f = i2;
                if (i2 == eVar.g) {
                    M.a(eVar.f3832e, eVar.f3828a, round, eVar.f3830c, eVar.f3831d);
                    eVar.f3833f = 0;
                    eVar.g = 0;
                    return;
                }
                return;
            case 1:
                C0265e eVar2 = (C0265e) obj;
                PointF pointF2 = (PointF) obj2;
                eVar2.getClass();
                eVar2.f3830c = Math.round(pointF2.x);
                int round2 = Math.round(pointF2.y);
                eVar2.f3831d = round2;
                int i3 = eVar2.g + 1;
                eVar2.g = i3;
                if (eVar2.f3833f == i3) {
                    M.a(eVar2.f3832e, eVar2.f3828a, eVar2.f3829b, eVar2.f3830c, round2);
                    eVar2.f3833f = 0;
                    eVar2.g = 0;
                    return;
                }
                return;
            case 2:
                View view = (View) obj;
                PointF pointF3 = (PointF) obj2;
                M.a(view, view.getLeft(), view.getTop(), Math.round(pointF3.x), Math.round(pointF3.y));
                return;
            case 3:
                View view2 = (View) obj;
                PointF pointF4 = (PointF) obj2;
                M.a(view2, Math.round(pointF4.x), Math.round(pointF4.y), view2.getRight(), view2.getBottom());
                return;
            case 4:
                View view3 = (View) obj;
                PointF pointF5 = (PointF) obj2;
                int round3 = Math.round(pointF5.x);
                int round4 = Math.round(pointF5.y);
                M.a(view3, round3, round4, view3.getWidth() + round3, view3.getHeight() + round4);
                return;
            case 5:
                float floatValue = ((Float) obj2).floatValue();
                M.f3802a.B((View) obj, floatValue);
                return;
            default:
                ((View) obj).setClipBounds((Rect) obj2);
                return;
        }
    }
}
