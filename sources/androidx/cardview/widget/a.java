package androidx.cardview.widget;

import android.graphics.Rect;
import android.graphics.drawable.Drawable;

public final class a implements d {

    /* renamed from: a  reason: collision with root package name */
    public Drawable f2575a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ b f2576b;

    public a(b bVar) {
        this.f2576b = bVar;
    }

    public final void a(int i2, int i3, int i4, int i5) {
        b bVar = this.f2576b;
        bVar.mShadowBounds.set(i2, i3, i4, i5);
        Rect rect = bVar.mContentPadding;
        a.super.setPadding(i2 + rect.left, i3 + rect.top, i4 + rect.right, i5 + rect.bottom);
    }
}
