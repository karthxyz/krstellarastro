package androidx.vectordrawable.graphics.drawable;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;

public final class s extends Drawable.ConstantState {

    /* renamed from: a  reason: collision with root package name */
    public final Drawable.ConstantState f3944a;

    public s(Drawable.ConstantState constantState) {
        this.f3944a = constantState;
    }

    public final boolean canApplyTheme() {
        return this.f3944a.canApplyTheme();
    }

    public int getChangingConfigurations() {
        return this.f3944a.getChangingConfigurations();
    }

    public final Drawable newDrawable() {
        t tVar = new t();
        tVar.f3894c = (VectorDrawable) this.f3944a.newDrawable();
        return tVar;
    }

    public final Drawable newDrawable(Resources resources) {
        t tVar = new t();
        tVar.f3894c = (VectorDrawable) this.f3944a.newDrawable(resources);
        return tVar;
    }

    public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
        t tVar = new t();
        tVar.f3894c = (VectorDrawable) this.f3944a.newDrawable(resources, theme);
        return tVar;
    }
}
