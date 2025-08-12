package androidx.appcompat.widget;

import D.a;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.CheckedTextView;

/* renamed from: androidx.appcompat.widget.x  reason: case insensitive filesystem */
public final class C0135x {

    /* renamed from: a  reason: collision with root package name */
    public final CheckedTextView f2542a;

    /* renamed from: b  reason: collision with root package name */
    public ColorStateList f2543b = null;

    /* renamed from: c  reason: collision with root package name */
    public PorterDuff.Mode f2544c = null;

    /* renamed from: d  reason: collision with root package name */
    public boolean f2545d = false;

    /* renamed from: e  reason: collision with root package name */
    public boolean f2546e = false;

    /* renamed from: f  reason: collision with root package name */
    public boolean f2547f;

    public C0135x(CheckedTextView checkedTextView) {
        this.f2542a = checkedTextView;
    }

    public final void a() {
        CheckedTextView checkedTextView = this.f2542a;
        Drawable checkMarkDrawable = checkedTextView.getCheckMarkDrawable();
        if (checkMarkDrawable == null) {
            return;
        }
        if (this.f2545d || this.f2546e) {
            Drawable mutate = checkMarkDrawable.mutate();
            if (this.f2545d) {
                a.h(mutate, this.f2543b);
            }
            if (this.f2546e) {
                a.i(mutate, this.f2544c);
            }
            if (mutate.isStateful()) {
                mutate.setState(checkedTextView.getDrawableState());
            }
            checkedTextView.setCheckMarkDrawable(mutate);
        }
    }
}
