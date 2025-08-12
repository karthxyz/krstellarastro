package k;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.View;
import androidx.appcompat.view.menu.D;

/* renamed from: k.f  reason: case insensitive filesystem */
public final class C0359f extends ActionMode {

    /* renamed from: a  reason: collision with root package name */
    public final Context f5131a;

    /* renamed from: b  reason: collision with root package name */
    public final C0355b f5132b;

    public C0359f(Context context, C0355b bVar) {
        this.f5131a = context;
        this.f5132b = bVar;
    }

    public final void finish() {
        this.f5132b.a();
    }

    public final View getCustomView() {
        return this.f5132b.b();
    }

    public final Menu getMenu() {
        return new D(this.f5131a, this.f5132b.c());
    }

    public final MenuInflater getMenuInflater() {
        return this.f5132b.d();
    }

    public final CharSequence getSubtitle() {
        return this.f5132b.e();
    }

    public final Object getTag() {
        return this.f5132b.f5118c;
    }

    public final CharSequence getTitle() {
        return this.f5132b.f();
    }

    public final boolean getTitleOptionalHint() {
        return this.f5132b.f5119d;
    }

    public final void invalidate() {
        this.f5132b.g();
    }

    public final boolean isTitleOptional() {
        return this.f5132b.h();
    }

    public final void setCustomView(View view) {
        this.f5132b.i(view);
    }

    public final void setSubtitle(int i2) {
        this.f5132b.j(i2);
    }

    public final void setTag(Object obj) {
        this.f5132b.f5118c = obj;
    }

    public final void setTitle(int i2) {
        this.f5132b.l(i2);
    }

    public final void setTitleOptionalHint(boolean z2) {
        this.f5132b.n(z2);
    }

    public final void setSubtitle(CharSequence charSequence) {
        this.f5132b.k(charSequence);
    }

    public final void setTitle(CharSequence charSequence) {
        this.f5132b.m(charSequence);
    }
}
