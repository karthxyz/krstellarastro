package androidx.constraintlayout.widget;

import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import u.g;

public abstract class w extends c {

    /* renamed from: p  reason: collision with root package name */
    public boolean f2813p;

    /* renamed from: q  reason: collision with root package name */
    public boolean f2814q;

    public final void e(ConstraintLayout constraintLayout) {
        d(constraintLayout);
    }

    public void g(AttributeSet attributeSet) {
        super.g(attributeSet);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, u.f2805b);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = obtainStyledAttributes.getIndex(i2);
                if (index == 6) {
                    this.f2813p = true;
                } else if (index == 22) {
                    this.f2814q = true;
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    public abstract void j(g gVar, int i2, int i3);

    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f2813p || this.f2814q) {
            ViewParent parent = getParent();
            if (parent instanceof ConstraintLayout) {
                ConstraintLayout constraintLayout = (ConstraintLayout) parent;
                int visibility = getVisibility();
                float elevation = getElevation();
                for (int i2 = 0; i2 < this.f2599d; i2++) {
                    View viewById = constraintLayout.getViewById(this.f2598c[i2]);
                    if (viewById != null) {
                        if (this.f2813p) {
                            viewById.setVisibility(visibility);
                        }
                        if (this.f2814q && elevation > 0.0f) {
                            viewById.setTranslationZ(viewById.getTranslationZ() + elevation);
                        }
                    }
                }
            }
        }
    }

    public void setElevation(float f2) {
        super.setElevation(f2);
        ViewParent parent = getParent();
        if (parent != null && (parent instanceof ConstraintLayout)) {
            d((ConstraintLayout) parent);
        }
    }

    public void setVisibility(int i2) {
        super.setVisibility(i2);
        ViewParent parent = getParent();
        if (parent != null && (parent instanceof ConstraintLayout)) {
            d((ConstraintLayout) parent);
        }
    }
}
