package androidx.appcompat.view.menu;

import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import f.C0322k;

public final class p implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, z {

    /* renamed from: c  reason: collision with root package name */
    public o f2121c;

    /* renamed from: d  reason: collision with root package name */
    public C0322k f2122d;

    /* renamed from: f  reason: collision with root package name */
    public k f2123f;

    public final boolean c(o oVar) {
        return false;
    }

    public final void onClick(DialogInterface dialogInterface, int i2) {
        k kVar = this.f2123f;
        if (kVar.f2114j == null) {
            kVar.f2114j = new j(kVar);
        }
        this.f2121c.performItemAction(kVar.f2114j.getItem(i2), 0);
    }

    public final void onCloseMenu(o oVar, boolean z2) {
        C0322k kVar;
        if ((z2 || oVar == this.f2121c) && (kVar = this.f2122d) != null) {
            kVar.dismiss();
        }
    }

    public final void onDismiss(DialogInterface dialogInterface) {
        this.f2123f.onCloseMenu(this.f2121c, true);
    }

    public final boolean onKey(DialogInterface dialogInterface, int i2, KeyEvent keyEvent) {
        Window window;
        View decorView;
        KeyEvent.DispatcherState keyDispatcherState;
        View decorView2;
        KeyEvent.DispatcherState keyDispatcherState2;
        o oVar = this.f2121c;
        if (i2 == 82 || i2 == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                Window window2 = this.f2122d.getWindow();
                if (!(window2 == null || (decorView2 = window2.getDecorView()) == null || (keyDispatcherState2 = decorView2.getKeyDispatcherState()) == null)) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.f2122d.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                oVar.close(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return oVar.performShortcut(i2, keyEvent, 0);
    }
}
