package androidx.appcompat.widget;

import androidx.core.view.C0166m0;

/* renamed from: androidx.appcompat.widget.a  reason: case insensitive filesystem */
public final class C0085a implements C0166m0 {

    /* renamed from: a  reason: collision with root package name */
    public boolean f2378a = false;

    /* renamed from: b  reason: collision with root package name */
    public int f2379b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ ActionBarContextView f2380c;

    public C0085a(ActionBarContextView actionBarContextView) {
        this.f2380c = actionBarContextView;
    }

    public final void a() {
        C0085a.super.setVisibility(0);
        this.f2378a = false;
    }

    public final void onAnimationCancel() {
        this.f2378a = true;
    }

    public final void onAnimationEnd() {
        if (!this.f2378a) {
            ActionBarContextView actionBarContextView = this.f2380c;
            actionBarContextView.f2200j = null;
            C0085a.super.setVisibility(this.f2379b);
        }
    }
}
