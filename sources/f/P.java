package f;

import C0.e;
import android.content.Context;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.view.menu.m;
import androidx.appcompat.view.menu.o;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.C0116n;
import java.lang.ref.WeakReference;
import k.C0354a;
import k.C0355b;
import k.C0362i;

public final class P extends C0355b implements m {

    /* renamed from: f  reason: collision with root package name */
    public final Context f4756f;
    public final o g;

    /* renamed from: i  reason: collision with root package name */
    public C0354a f4757i;

    /* renamed from: j  reason: collision with root package name */
    public WeakReference f4758j;

    /* renamed from: o  reason: collision with root package name */
    public final /* synthetic */ Q f4759o;

    public P(Q q2, Context context, e eVar) {
        this.f4759o = q2;
        this.f4756f = context;
        this.f4757i = eVar;
        o defaultShowAsAction = new o(context).setDefaultShowAsAction(1);
        this.g = defaultShowAsAction;
        defaultShowAsAction.setCallback(this);
    }

    public final void a() {
        Q q2 = this.f4759o;
        if (q2.f4769i == this) {
            if (q2.f4775p) {
                q2.f4770j = this;
                q2.f4771k = this.f4757i;
            } else {
                this.f4757i.f(this);
            }
            this.f4757i = null;
            q2.a(false);
            ActionBarContextView actionBarContextView = q2.f4767f;
            if (actionBarContextView.f2205s == null) {
                actionBarContextView.e();
            }
            q2.f4764c.setHideOnContentScrollEnabled(q2.f4780u);
            q2.f4769i = null;
        }
    }

    public final View b() {
        WeakReference weakReference = this.f4758j;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    public final o c() {
        return this.g;
    }

    public final MenuInflater d() {
        return new C0362i(this.f4756f);
    }

    public final CharSequence e() {
        return this.f4759o.f4767f.getSubtitle();
    }

    public final CharSequence f() {
        return this.f4759o.f4767f.getTitle();
    }

    public final void g() {
        if (this.f4759o.f4769i == this) {
            o oVar = this.g;
            oVar.stopDispatchingItemsChanged();
            try {
                this.f4757i.c(this, oVar);
            } finally {
                oVar.startDispatchingItemsChanged();
            }
        }
    }

    public final boolean h() {
        return this.f4759o.f4767f.f2194A;
    }

    public final void i(View view) {
        this.f4759o.f4767f.setCustomView(view);
        this.f4758j = new WeakReference(view);
    }

    public final void j(int i2) {
        k(this.f4759o.f4762a.getResources().getString(i2));
    }

    public final void k(CharSequence charSequence) {
        this.f4759o.f4767f.setSubtitle(charSequence);
    }

    public final void l(int i2) {
        m(this.f4759o.f4762a.getResources().getString(i2));
    }

    public final void m(CharSequence charSequence) {
        this.f4759o.f4767f.setTitle(charSequence);
    }

    public final void n(boolean z2) {
        this.f5119d = z2;
        this.f4759o.f4767f.setTitleOptional(z2);
    }

    public final boolean onMenuItemSelected(o oVar, MenuItem menuItem) {
        C0354a aVar = this.f4757i;
        if (aVar != null) {
            return aVar.a(this, menuItem);
        }
        return false;
    }

    public final void onMenuModeChange(o oVar) {
        if (this.f4757i != null) {
            g();
            C0116n nVar = this.f4759o.f4767f.g;
            if (nVar != null) {
                nVar.d();
            }
        }
    }
}
