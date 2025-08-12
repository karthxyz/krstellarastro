package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

public class G extends o implements SubMenu {
    private q mItem;
    private o mParentMenu;

    public G(Context context, o oVar, q qVar) {
        super(context);
        this.mParentMenu = oVar;
        this.mItem = qVar;
    }

    public boolean collapseItemActionView(q qVar) {
        return this.mParentMenu.collapseItemActionView(qVar);
    }

    public boolean dispatchMenuItemSelected(o oVar, MenuItem menuItem) {
        return super.dispatchMenuItemSelected(oVar, menuItem) || this.mParentMenu.dispatchMenuItemSelected(oVar, menuItem);
    }

    public boolean expandItemActionView(q qVar) {
        return this.mParentMenu.expandItemActionView(qVar);
    }

    public String getActionViewStatesKey() {
        int i2;
        q qVar = this.mItem;
        if (qVar != null) {
            i2 = qVar.f2128a;
        } else {
            i2 = 0;
        }
        if (i2 == 0) {
            return null;
        }
        return super.getActionViewStatesKey() + ":" + i2;
    }

    public MenuItem getItem() {
        return this.mItem;
    }

    public Menu getParentMenu() {
        return this.mParentMenu;
    }

    public o getRootMenu() {
        return this.mParentMenu.getRootMenu();
    }

    public boolean isGroupDividerEnabled() {
        return this.mParentMenu.isGroupDividerEnabled();
    }

    public boolean isQwertyMode() {
        return this.mParentMenu.isQwertyMode();
    }

    public boolean isShortcutsVisible() {
        return this.mParentMenu.isShortcutsVisible();
    }

    public void setCallback(m mVar) {
        this.mParentMenu.setCallback(mVar);
    }

    public void setGroupDividerEnabled(boolean z2) {
        this.mParentMenu.setGroupDividerEnabled(z2);
    }

    public SubMenu setHeaderIcon(int i2) {
        return (SubMenu) super.setHeaderIconInt(i2);
    }

    public SubMenu setHeaderTitle(int i2) {
        return (SubMenu) super.setHeaderTitleInt(i2);
    }

    public SubMenu setHeaderView(View view) {
        return (SubMenu) super.setHeaderViewInt(view);
    }

    public SubMenu setIcon(int i2) {
        this.mItem.setIcon(i2);
        return this;
    }

    public void setQwertyMode(boolean z2) {
        this.mParentMenu.setQwertyMode(z2);
    }

    public void setShortcutsVisible(boolean z2) {
        this.mParentMenu.setShortcutsVisible(z2);
    }

    public SubMenu setHeaderIcon(Drawable drawable) {
        return (SubMenu) super.setHeaderIconInt(drawable);
    }

    public SubMenu setHeaderTitle(CharSequence charSequence) {
        return (SubMenu) super.setHeaderTitleInt(charSequence);
    }

    public SubMenu setIcon(Drawable drawable) {
        this.mItem.setIcon(drawable);
        return this;
    }
}
