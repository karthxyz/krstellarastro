package androidx.dynamicanimation.animation;

import android.util.FloatProperty;

public final class f extends g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ FloatProperty f3060a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public f(String str, FloatProperty floatProperty) {
        super(str);
        this.f3060a = floatProperty;
    }

    public final float getValue(Object obj) {
        return ((Float) this.f3060a.get(obj)).floatValue();
    }

    public final void setValue(Object obj, float f2) {
        this.f3060a.setValue(obj, f2);
    }
}
