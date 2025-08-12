package androidx.vectordrawable.graphics.drawable;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;

public final class r extends Drawable.ConstantState {

    /* renamed from: a  reason: collision with root package name */
    public int f3933a;

    /* renamed from: b  reason: collision with root package name */
    public q f3934b;

    /* renamed from: c  reason: collision with root package name */
    public ColorStateList f3935c;

    /* renamed from: d  reason: collision with root package name */
    public PorterDuff.Mode f3936d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f3937e;

    /* renamed from: f  reason: collision with root package name */
    public Bitmap f3938f;
    public ColorStateList g;

    /* renamed from: h  reason: collision with root package name */
    public PorterDuff.Mode f3939h;

    /* renamed from: i  reason: collision with root package name */
    public int f3940i;

    /* renamed from: j  reason: collision with root package name */
    public boolean f3941j;

    /* renamed from: k  reason: collision with root package name */
    public boolean f3942k;

    /* renamed from: l  reason: collision with root package name */
    public Paint f3943l;

    public int getChangingConfigurations() {
        return this.f3933a;
    }

    public final Drawable newDrawable() {
        return new t(this);
    }

    public final Drawable newDrawable(Resources resources) {
        return new t(this);
    }
}
