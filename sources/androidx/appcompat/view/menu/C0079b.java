package androidx.appcompat.view.menu;

import android.view.View;
import androidx.appcompat.widget.C0106i;
import androidx.appcompat.widget.C0108j;
import androidx.appcompat.widget.C0112l;
import androidx.appcompat.widget.C0116n;
import androidx.appcompat.widget.I0;

/* renamed from: androidx.appcompat.view.menu.b  reason: case insensitive filesystem */
public final class C0079b extends I0 {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f2069r = 0;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ View f2070s;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0079b(ActionMenuItemView actionMenuItemView) {
        super(actionMenuItemView);
        this.f2070s = actionMenuItemView;
    }

    public final E b() {
        C0106i iVar;
        switch (this.f2069r) {
            case 0:
                C0080c cVar = ((ActionMenuItemView) this.f2070s).f2011j;
                if (cVar == null || (iVar = ((C0108j) cVar).f2438a.f2455C) == null) {
                    return null;
                }
                return iVar.a();
            default:
                C0106i iVar2 = ((C0112l) this.f2070s).f2447c.f2454B;
                if (iVar2 == null) {
                    return null;
                }
                return iVar2.a();
        }
    }

    public final boolean c() {
        E b3;
        switch (this.f2069r) {
            case 0:
                ActionMenuItemView actionMenuItemView = (ActionMenuItemView) this.f2070s;
                n nVar = actionMenuItemView.g;
                if (nVar == null || !nVar.a(actionMenuItemView.f2007c) || (b3 = b()) == null || !b3.a()) {
                    return false;
                }
                return true;
            default:
                ((C0112l) this.f2070s).f2447c.d();
                return true;
        }
    }

    public boolean d() {
        switch (this.f2069r) {
            case 1:
                C0116n nVar = ((C0112l) this.f2070s).f2447c;
                if (nVar.f2456D != null) {
                    return false;
                }
                nVar.b();
                return true;
            default:
                return super.d();
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0079b(C0112l lVar, View view) {
        super(view);
        this.f2070s = lVar;
    }
}
