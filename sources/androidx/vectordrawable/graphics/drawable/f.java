package androidx.vectordrawable.graphics.drawable;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;

public final class f extends Drawable.ConstantState {

    /* renamed from: a  reason: collision with root package name */
    public final Drawable.ConstantState f3886a;

    public f(Drawable.ConstantState constantState) {
        this.f3886a = constantState;
    }

    public final boolean canApplyTheme() {
        return this.f3886a.canApplyTheme();
    }

    public final int getChangingConfigurations() {
        return this.f3886a.getChangingConfigurations();
    }

    public final Drawable newDrawable() {
        h hVar = new h((Context) null);
        Drawable newDrawable = this.f3886a.newDrawable();
        hVar.f3894c = newDrawable;
        newDrawable.setCallback(hVar.f3891j);
        return hVar;
    }

    public final Drawable newDrawable(Resources resources) {
        h hVar = new h((Context) null);
        Drawable newDrawable = this.f3886a.newDrawable(resources);
        hVar.f3894c = newDrawable;
        newDrawable.setCallback(hVar.f3891j);
        return hVar;
    }

    public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
        h hVar = new h((Context) null);
        Drawable newDrawable = this.f3886a.newDrawable(resources, theme);
        hVar.f3894c = newDrawable;
        newDrawable.setCallback(hVar.f3891j);
        return hVar;
    }
}
