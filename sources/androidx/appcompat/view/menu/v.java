package androidx.appcompat.view.menu;

import E.a;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.CollapsibleActionView;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import java.lang.reflect.Method;

public final class v extends C0081d implements MenuItem {

    /* renamed from: c  reason: collision with root package name */
    public final a f2160c;

    /* renamed from: d  reason: collision with root package name */
    public Method f2161d;

    public v(Context context, a aVar) {
        super(context);
        if (aVar != null) {
            this.f2160c = aVar;
            return;
        }
        throw new IllegalArgumentException("Wrapped Object can not be null.");
    }

    public final boolean collapseActionView() {
        return this.f2160c.collapseActionView();
    }

    public final boolean expandActionView() {
        return this.f2160c.expandActionView();
    }

    public final ActionProvider getActionProvider() {
        r a3 = this.f2160c.a();
        if (a3 instanceof r) {
            return a3.f2153b;
        }
        return null;
    }

    public final View getActionView() {
        View actionView = this.f2160c.getActionView();
        if (actionView instanceof s) {
            return (View) ((s) actionView).f2155c;
        }
        return actionView;
    }

    public final int getAlphabeticModifiers() {
        return this.f2160c.getAlphabeticModifiers();
    }

    public final char getAlphabeticShortcut() {
        return this.f2160c.getAlphabeticShortcut();
    }

    public final CharSequence getContentDescription() {
        return this.f2160c.getContentDescription();
    }

    public final int getGroupId() {
        return this.f2160c.getGroupId();
    }

    public final Drawable getIcon() {
        return this.f2160c.getIcon();
    }

    public final ColorStateList getIconTintList() {
        return this.f2160c.getIconTintList();
    }

    public final PorterDuff.Mode getIconTintMode() {
        return this.f2160c.getIconTintMode();
    }

    public final Intent getIntent() {
        return this.f2160c.getIntent();
    }

    public final int getItemId() {
        return this.f2160c.getItemId();
    }

    public final ContextMenu.ContextMenuInfo getMenuInfo() {
        return this.f2160c.getMenuInfo();
    }

    public final int getNumericModifiers() {
        return this.f2160c.getNumericModifiers();
    }

    public final char getNumericShortcut() {
        return this.f2160c.getNumericShortcut();
    }

    public final int getOrder() {
        return this.f2160c.getOrder();
    }

    public final SubMenu getSubMenu() {
        return this.f2160c.getSubMenu();
    }

    public final CharSequence getTitle() {
        return this.f2160c.getTitle();
    }

    public final CharSequence getTitleCondensed() {
        return this.f2160c.getTitleCondensed();
    }

    public final CharSequence getTooltipText() {
        return this.f2160c.getTooltipText();
    }

    public final boolean hasSubMenu() {
        return this.f2160c.hasSubMenu();
    }

    public final boolean isActionViewExpanded() {
        return this.f2160c.isActionViewExpanded();
    }

    public final boolean isCheckable() {
        return this.f2160c.isCheckable();
    }

    public final boolean isChecked() {
        return this.f2160c.isChecked();
    }

    public final boolean isEnabled() {
        return this.f2160c.isEnabled();
    }

    public final boolean isVisible() {
        return this.f2160c.isVisible();
    }

    public final MenuItem setActionProvider(ActionProvider actionProvider) {
        r rVar = new r(this, actionProvider);
        if (actionProvider == null) {
            rVar = null;
        }
        this.f2160c.b(rVar);
        return this;
    }

    public final MenuItem setActionView(int i2) {
        a aVar = this.f2160c;
        aVar.setActionView(i2);
        View actionView = aVar.getActionView();
        if (actionView instanceof CollapsibleActionView) {
            aVar.setActionView(new s(actionView));
        }
        return this;
    }

    public final MenuItem setAlphabeticShortcut(char c3) {
        this.f2160c.setAlphabeticShortcut(c3);
        return this;
    }

    public final MenuItem setCheckable(boolean z2) {
        this.f2160c.setCheckable(z2);
        return this;
    }

    public final MenuItem setChecked(boolean z2) {
        this.f2160c.setChecked(z2);
        return this;
    }

    public final MenuItem setContentDescription(CharSequence charSequence) {
        this.f2160c.setContentDescription(charSequence);
        return this;
    }

    public final MenuItem setEnabled(boolean z2) {
        this.f2160c.setEnabled(z2);
        return this;
    }

    public final MenuItem setIcon(int i2) {
        this.f2160c.setIcon(i2);
        return this;
    }

    public final MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f2160c.setIconTintList(colorStateList);
        return this;
    }

    public final MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f2160c.setIconTintMode(mode);
        return this;
    }

    public final MenuItem setIntent(Intent intent) {
        this.f2160c.setIntent(intent);
        return this;
    }

    public final MenuItem setNumericShortcut(char c3) {
        this.f2160c.setNumericShortcut(c3);
        return this;
    }

    public final MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.f2160c.setOnActionExpandListener(onActionExpandListener != null ? new t(this, onActionExpandListener) : null);
        return this;
    }

    public final MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f2160c.setOnMenuItemClickListener(onMenuItemClickListener != null ? new u(this, onMenuItemClickListener) : null);
        return this;
    }

    public final MenuItem setShortcut(char c3, char c4) {
        this.f2160c.setShortcut(c3, c4);
        return this;
    }

    public final void setShowAsAction(int i2) {
        this.f2160c.setShowAsAction(i2);
    }

    public final MenuItem setShowAsActionFlags(int i2) {
        this.f2160c.setShowAsActionFlags(i2);
        return this;
    }

    public final MenuItem setTitle(int i2) {
        this.f2160c.setTitle(i2);
        return this;
    }

    public final MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f2160c.setTitleCondensed(charSequence);
        return this;
    }

    public final MenuItem setTooltipText(CharSequence charSequence) {
        this.f2160c.setTooltipText(charSequence);
        return this;
    }

    public final MenuItem setVisible(boolean z2) {
        return this.f2160c.setVisible(z2);
    }

    public final MenuItem setActionView(View view) {
        if (view instanceof CollapsibleActionView) {
            view = new s(view);
        }
        this.f2160c.setActionView(view);
        return this;
    }

    public final MenuItem setAlphabeticShortcut(char c3, int i2) {
        this.f2160c.setAlphabeticShortcut(c3, i2);
        return this;
    }

    public final MenuItem setIcon(Drawable drawable) {
        this.f2160c.setIcon(drawable);
        return this;
    }

    public final MenuItem setNumericShortcut(char c3, int i2) {
        this.f2160c.setNumericShortcut(c3, i2);
        return this;
    }

    public final MenuItem setShortcut(char c3, char c4, int i2, int i3) {
        this.f2160c.setShortcut(c3, c4, i2, i3);
        return this;
    }

    public final MenuItem setTitle(CharSequence charSequence) {
        this.f2160c.setTitle(charSequence);
        return this;
    }
}
