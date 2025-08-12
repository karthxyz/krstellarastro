package androidx.appcompat.view.menu;

import A0.d;
import E.a;
import android.content.Context;
import android.content.IntentFilter;
import android.view.MenuItem;
import f.D;
import p.C0384k;

/* renamed from: androidx.appcompat.view.menu.d  reason: case insensitive filesystem */
public abstract class C0081d {

    /* renamed from: a  reason: collision with root package name */
    public Object f2071a;

    /* renamed from: b  reason: collision with root package name */
    public Object f2072b;

    public C0081d(Context context) {
        this.f2071a = context;
    }

    public void c() {
        d dVar = (d) this.f2071a;
        if (dVar != null) {
            try {
                ((D) this.f2072b).f4734s.unregisterReceiver(dVar);
            } catch (IllegalArgumentException unused) {
            }
            this.f2071a = null;
        }
    }

    public abstract IntentFilter d();

    public abstract int e();

    public MenuItem f(MenuItem menuItem) {
        if (!(menuItem instanceof a)) {
            return menuItem;
        }
        a aVar = (a) menuItem;
        if (((C0384k) this.f2072b) == null) {
            this.f2072b = new C0384k();
        }
        MenuItem menuItem2 = (MenuItem) ((C0384k) this.f2072b).get(aVar);
        if (menuItem2 != null) {
            return menuItem2;
        }
        v vVar = new v((Context) this.f2071a, aVar);
        ((C0384k) this.f2072b).put(aVar, vVar);
        return vVar;
    }

    public abstract void g();

    public void h() {
        c();
        IntentFilter d2 = d();
        if (d2.countActions() != 0) {
            if (((d) this.f2071a) == null) {
                this.f2071a = new d(this, 1);
            }
            ((D) this.f2072b).f4734s.registerReceiver((d) this.f2071a, d2);
        }
    }

    public C0081d(D d2) {
        this.f2072b = d2;
    }
}
