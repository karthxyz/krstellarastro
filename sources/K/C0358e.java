package k;

import android.content.Context;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.view.menu.m;
import androidx.appcompat.view.menu.o;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.C0116n;
import java.lang.ref.WeakReference;

/* renamed from: k.e  reason: case insensitive filesystem */
public final class C0358e extends C0355b implements m {

    /* renamed from: f  reason: collision with root package name */
    public Context f5126f;
    public ActionBarContextView g;

    /* renamed from: i  reason: collision with root package name */
    public C0354a f5127i;

    /* renamed from: j  reason: collision with root package name */
    public WeakReference f5128j;

    /* renamed from: o  reason: collision with root package name */
    public boolean f5129o;

    /* renamed from: p  reason: collision with root package name */
    public o f5130p;

    public final void a() {
        if (!this.f5129o) {
            this.f5129o = true;
            this.f5127i.f(this);
        }
    }

    public final View b() {
        WeakReference weakReference = this.f5128j;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    public final o c() {
        return this.f5130p;
    }

    public final MenuInflater d() {
        return new C0362i(this.g.getContext());
    }

    public final CharSequence e() {
        return this.g.getSubtitle();
    }

    public final CharSequence f() {
        return this.g.getTitle();
    }

    public final void g() {
        this.f5127i.c(this, this.f5130p);
    }

    public final boolean h() {
        return this.g.f2194A;
    }

    public final void i(View view) {
        WeakReference weakReference;
        this.g.setCustomView(view);
        if (view != null) {
            weakReference = new WeakReference(view);
        } else {
            weakReference = null;
        }
        this.f5128j = weakReference;
    }

    public final void j(int i2) {
        k(this.f5126f.getString(i2));
    }

    public final void k(CharSequence charSequence) {
        this.g.setSubtitle(charSequence);
    }

    public final void l(int i2) {
        m(this.f5126f.getString(i2));
    }

    public final void m(CharSequence charSequence) {
        this.g.setTitle(charSequence);
    }

    public final void n(boolean z2) {
        this.f5119d = z2;
        this.g.setTitleOptional(z2);
    }

    public final boolean onMenuItemSelected(o oVar, MenuItem menuItem) {
        return this.f5127i.a(this, menuItem);
    }

    public final void onMenuModeChange(o oVar) {
        g();
        C0116n nVar = this.g.g;
        if (nVar != null) {
            nVar.d();
        }
    }
}
