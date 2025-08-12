package androidx.constraintlayout.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

public final class s extends View {

    /* renamed from: c  reason: collision with root package name */
    public boolean f2803c = true;

    public s(Context context) {
        super(context);
        super.setVisibility(8);
    }

    public final void draw(Canvas canvas) {
    }

    public final void onMeasure(int i2, int i3) {
        setMeasuredDimension(0, 0);
    }

    public void setFilterRedundantCalls(boolean z2) {
        this.f2803c = z2;
    }

    public void setGuidelineBegin(int i2) {
        e eVar = (e) getLayoutParams();
        if (!this.f2803c || eVar.f2629a != i2) {
            eVar.f2629a = i2;
            setLayoutParams(eVar);
        }
    }

    public void setGuidelineEnd(int i2) {
        e eVar = (e) getLayoutParams();
        if (!this.f2803c || eVar.f2631b != i2) {
            eVar.f2631b = i2;
            setLayoutParams(eVar);
        }
    }

    public void setGuidelinePercent(float f2) {
        e eVar = (e) getLayoutParams();
        if (!this.f2803c || eVar.f2633c != f2) {
            eVar.f2633c = f2;
            setLayoutParams(eVar);
        }
    }

    public void setVisibility(int i2) {
    }
}
