package androidx.appcompat.view.menu;

import E.a;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import p.C0384k;

public class D extends C0081d implements Menu {

    /* renamed from: c  reason: collision with root package name */
    public final o f2017c;

    public D(Context context, o oVar) {
        super(context);
        if (oVar != null) {
            this.f2017c = oVar;
            return;
        }
        throw new IllegalArgumentException("Wrapped Object can not be null.");
    }

    public final MenuItem add(int i2) {
        return f(this.f2017c.add(i2));
    }

    public final int addIntentOptions(int i2, int i3, int i4, ComponentName componentName, Intent[] intentArr, Intent intent, int i5, MenuItem[] menuItemArr) {
        MenuItem[] menuItemArr2 = menuItemArr;
        MenuItem[] menuItemArr3 = menuItemArr2 != null ? new MenuItem[menuItemArr2.length] : null;
        int addIntentOptions = this.f2017c.addIntentOptions(i2, i3, i4, componentName, intentArr, intent, i5, menuItemArr3);
        if (menuItemArr3 != null) {
            int length = menuItemArr3.length;
            for (int i6 = 0; i6 < length; i6++) {
                menuItemArr2[i6] = f(menuItemArr3[i6]);
            }
        }
        return addIntentOptions;
    }

    public final SubMenu addSubMenu(int i2) {
        return this.f2017c.addSubMenu(i2);
    }

    public final void clear() {
        C0384k kVar = (C0384k) this.f2072b;
        if (kVar != null) {
            kVar.clear();
        }
        this.f2017c.clear();
    }

    public final void close() {
        this.f2017c.close();
    }

    public final MenuItem findItem(int i2) {
        return f(this.f2017c.findItem(i2));
    }

    public final MenuItem getItem(int i2) {
        return f(this.f2017c.getItem(i2));
    }

    public final boolean hasVisibleItems() {
        return this.f2017c.hasVisibleItems();
    }

    public final boolean isShortcutKey(int i2, KeyEvent keyEvent) {
        return this.f2017c.isShortcutKey(i2, keyEvent);
    }

    public final boolean performIdentifierAction(int i2, int i3) {
        return this.f2017c.performIdentifierAction(i2, i3);
    }

    public final boolean performShortcut(int i2, KeyEvent keyEvent, int i3) {
        return this.f2017c.performShortcut(i2, keyEvent, i3);
    }

    public final void removeGroup(int i2) {
        if (((C0384k) this.f2072b) != null) {
            int i3 = 0;
            while (true) {
                C0384k kVar = (C0384k) this.f2072b;
                if (i3 >= kVar.f5282f) {
                    break;
                }
                if (((a) kVar.f(i3)).getGroupId() == i2) {
                    ((C0384k) this.f2072b).g(i3);
                    i3--;
                }
                i3++;
            }
        }
        this.f2017c.removeGroup(i2);
    }

    public final void removeItem(int i2) {
        if (((C0384k) this.f2072b) != null) {
            int i3 = 0;
            while (true) {
                C0384k kVar = (C0384k) this.f2072b;
                if (i3 >= kVar.f5282f) {
                    break;
                } else if (((a) kVar.f(i3)).getItemId() == i2) {
                    ((C0384k) this.f2072b).g(i3);
                    break;
                } else {
                    i3++;
                }
            }
        }
        this.f2017c.removeItem(i2);
    }

    public final void setGroupCheckable(int i2, boolean z2, boolean z3) {
        this.f2017c.setGroupCheckable(i2, z2, z3);
    }

    public final void setGroupEnabled(int i2, boolean z2) {
        this.f2017c.setGroupEnabled(i2, z2);
    }

    public final void setGroupVisible(int i2, boolean z2) {
        this.f2017c.setGroupVisible(i2, z2);
    }

    public final void setQwertyMode(boolean z2) {
        this.f2017c.setQwertyMode(z2);
    }

    public final int size() {
        return this.f2017c.size();
    }

    public final MenuItem add(int i2, int i3, int i4, int i5) {
        return f(this.f2017c.add(i2, i3, i4, i5));
    }

    public final SubMenu addSubMenu(int i2, int i3, int i4, int i5) {
        return this.f2017c.addSubMenu(i2, i3, i4, i5);
    }

    public final MenuItem add(int i2, int i3, int i4, CharSequence charSequence) {
        return f(this.f2017c.add(i2, i3, i4, charSequence));
    }

    public final SubMenu addSubMenu(int i2, int i3, int i4, CharSequence charSequence) {
        return this.f2017c.addSubMenu(i2, i3, i4, charSequence);
    }

    public final MenuItem add(CharSequence charSequence) {
        return f(this.f2017c.add(charSequence));
    }

    public final SubMenu addSubMenu(CharSequence charSequence) {
        return this.f2017c.addSubMenu(charSequence);
    }
}
