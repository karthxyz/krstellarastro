package androidx.vectordrawable.graphics.drawable;

import android.animation.AnimatorSet;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;
import p.C0379f;

public final class e extends Drawable.ConstantState {

    /* renamed from: a  reason: collision with root package name */
    public t f3882a;

    /* renamed from: b  reason: collision with root package name */
    public AnimatorSet f3883b;

    /* renamed from: c  reason: collision with root package name */
    public ArrayList f3884c;

    /* renamed from: d  reason: collision with root package name */
    public C0379f f3885d;

    public final int getChangingConfigurations() {
        return 0;
    }

    public final Drawable newDrawable() {
        throw new IllegalStateException("No constant state support for SDK < 24.");
    }

    public final Drawable newDrawable(Resources resources) {
        throw new IllegalStateException("No constant state support for SDK < 24.");
    }
}
