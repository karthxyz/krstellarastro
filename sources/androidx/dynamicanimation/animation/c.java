package androidx.dynamicanimation.animation;

import android.view.View;

public final class c extends g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3057a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(String str, int i2) {
        super(str);
        this.f3057a = i2;
    }

    public final float getValue(Object obj) {
        View view = (View) obj;
        switch (this.f3057a) {
            case 0:
                return view.getAlpha();
            case 1:
                return view.getScaleX();
            case 2:
                return view.getScaleY();
            case 3:
                return view.getRotation();
            case 4:
                return view.getRotationX();
            default:
                return view.getRotationY();
        }
    }

    public final void setValue(Object obj, float f2) {
        View view = (View) obj;
        switch (this.f3057a) {
            case 0:
                view.setAlpha(f2);
                return;
            case 1:
                view.setScaleX(f2);
                return;
            case 2:
                view.setScaleY(f2);
                return;
            case 3:
                view.setRotation(f2);
                return;
            case 4:
                view.setRotationX(f2);
                return;
            default:
                view.setRotationY(f2);
                return;
        }
    }
}
