package androidx.appcompat.view.menu;

import A.i;
import E.a;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* renamed from: androidx.appcompat.view.menu.a  reason: case insensitive filesystem */
public final class C0078a implements a {

    /* renamed from: a  reason: collision with root package name */
    public CharSequence f2055a;

    /* renamed from: b  reason: collision with root package name */
    public CharSequence f2056b;

    /* renamed from: c  reason: collision with root package name */
    public Intent f2057c;

    /* renamed from: d  reason: collision with root package name */
    public char f2058d;

    /* renamed from: e  reason: collision with root package name */
    public int f2059e = 4096;

    /* renamed from: f  reason: collision with root package name */
    public char f2060f;
    public int g = 4096;

    /* renamed from: h  reason: collision with root package name */
    public Drawable f2061h;

    /* renamed from: i  reason: collision with root package name */
    public final Context f2062i;

    /* renamed from: j  reason: collision with root package name */
    public CharSequence f2063j;

    /* renamed from: k  reason: collision with root package name */
    public CharSequence f2064k;

    /* renamed from: l  reason: collision with root package name */
    public ColorStateList f2065l = null;

    /* renamed from: m  reason: collision with root package name */
    public PorterDuff.Mode f2066m = null;
    public boolean n = false;

    /* renamed from: o  reason: collision with root package name */
    public boolean f2067o = false;

    /* renamed from: p  reason: collision with root package name */
    public int f2068p = 16;

    public C0078a(Context context, CharSequence charSequence) {
        this.f2062i = context;
        this.f2055a = charSequence;
    }

    public final r a() {
        return null;
    }

    public final a b(r rVar) {
        throw new UnsupportedOperationException();
    }

    public final void c() {
        Drawable drawable = this.f2061h;
        if (drawable == null) {
            return;
        }
        if (this.n || this.f2067o) {
            this.f2061h = drawable;
            Drawable mutate = drawable.mutate();
            this.f2061h = mutate;
            if (this.n) {
                D.a.h(mutate, this.f2065l);
            }
            if (this.f2067o) {
                D.a.i(this.f2061h, this.f2066m);
            }
        }
    }

    public final boolean collapseActionView() {
        return false;
    }

    public final boolean expandActionView() {
        return false;
    }

    public final ActionProvider getActionProvider() {
        throw new UnsupportedOperationException();
    }

    public final View getActionView() {
        return null;
    }

    public final int getAlphabeticModifiers() {
        return this.g;
    }

    public final char getAlphabeticShortcut() {
        return this.f2060f;
    }

    public final CharSequence getContentDescription() {
        return this.f2063j;
    }

    public final int getGroupId() {
        return 0;
    }

    public final Drawable getIcon() {
        return this.f2061h;
    }

    public final ColorStateList getIconTintList() {
        return this.f2065l;
    }

    public final PorterDuff.Mode getIconTintMode() {
        return this.f2066m;
    }

    public final Intent getIntent() {
        return this.f2057c;
    }

    public final int getItemId() {
        return 16908332;
    }

    public final ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    public final int getNumericModifiers() {
        return this.f2059e;
    }

    public final char getNumericShortcut() {
        return this.f2058d;
    }

    public final int getOrder() {
        return 0;
    }

    public final SubMenu getSubMenu() {
        return null;
    }

    public final CharSequence getTitle() {
        return this.f2055a;
    }

    public final CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f2056b;
        return charSequence != null ? charSequence : this.f2055a;
    }

    public final CharSequence getTooltipText() {
        return this.f2064k;
    }

    public final boolean hasSubMenu() {
        return false;
    }

    public final boolean isActionViewExpanded() {
        return false;
    }

    public final boolean isCheckable() {
        return (this.f2068p & 1) != 0;
    }

    public final boolean isChecked() {
        return (this.f2068p & 2) != 0;
    }

    public final boolean isEnabled() {
        return (this.f2068p & 16) != 0;
    }

    public final boolean isVisible() {
        return (this.f2068p & 8) == 0;
    }

    public final MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException();
    }

    public final MenuItem setActionView(int i2) {
        throw new UnsupportedOperationException();
    }

    public final MenuItem setAlphabeticShortcut(char c3) {
        this.f2060f = Character.toLowerCase(c3);
        return this;
    }

    public final MenuItem setCheckable(boolean z2) {
        this.f2068p = z2 | (this.f2068p & true) ? 1 : 0;
        return this;
    }

    public final MenuItem setChecked(boolean z2) {
        this.f2068p = (z2 ? 2 : 0) | (this.f2068p & -3);
        return this;
    }

    public final a setContentDescription(CharSequence charSequence) {
        this.f2063j = charSequence;
        return this;
    }

    public final MenuItem setEnabled(boolean z2) {
        this.f2068p = (z2 ? 16 : 0) | (this.f2068p & -17);
        return this;
    }

    public final MenuItem setIcon(int i2) {
        this.f2061h = i.getDrawable(this.f2062i, i2);
        c();
        return this;
    }

    public final MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f2065l = colorStateList;
        this.n = true;
        c();
        return this;
    }

    public final MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f2066m = mode;
        this.f2067o = true;
        c();
        return this;
    }

    public final MenuItem setIntent(Intent intent) {
        this.f2057c = intent;
        return this;
    }

    public final MenuItem setNumericShortcut(char c3) {
        this.f2058d = c3;
        return this;
    }

    public final MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        throw new UnsupportedOperationException();
    }

    public final MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        return this;
    }

    public final MenuItem setShortcut(char c3, char c4) {
        this.f2058d = c3;
        this.f2060f = Character.toLowerCase(c4);
        return this;
    }

    public final void setShowAsAction(int i2) {
    }

    public final MenuItem setShowAsActionFlags(int i2) {
        return this;
    }

    public final MenuItem setTitle(int i2) {
        this.f2055a = this.f2062i.getResources().getString(i2);
        return this;
    }

    public final MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f2056b = charSequence;
        return this;
    }

    public final a setTooltipText(CharSequence charSequence) {
        this.f2064k = charSequence;
        return this;
    }

    public final MenuItem setVisible(boolean z2) {
        int i2 = 8;
        int i3 = this.f2068p & 8;
        if (z2) {
            i2 = 0;
        }
        this.f2068p = i3 | i2;
        return this;
    }

    public final MenuItem setActionView(View view) {
        throw new UnsupportedOperationException();
    }

    public final MenuItem setAlphabeticShortcut(char c3, int i2) {
        this.f2060f = Character.toLowerCase(c3);
        this.g = KeyEvent.normalizeMetaState(i2);
        return this;
    }

    /* renamed from: setContentDescription  reason: collision with other method in class */
    public final MenuItem m0setContentDescription(CharSequence charSequence) {
        this.f2063j = charSequence;
        return this;
    }

    public final MenuItem setIcon(Drawable drawable) {
        this.f2061h = drawable;
        c();
        return this;
    }

    public final MenuItem setNumericShortcut(char c3, int i2) {
        this.f2058d = c3;
        this.f2059e = KeyEvent.normalizeMetaState(i2);
        return this;
    }

    public final MenuItem setShortcut(char c3, char c4, int i2, int i3) {
        this.f2058d = c3;
        this.f2059e = KeyEvent.normalizeMetaState(i2);
        this.f2060f = Character.toLowerCase(c4);
        this.g = KeyEvent.normalizeMetaState(i3);
        return this;
    }

    public final MenuItem setTitle(CharSequence charSequence) {
        this.f2055a = charSequence;
        return this;
    }

    /* renamed from: setTooltipText  reason: collision with other method in class */
    public final MenuItem m1setTooltipText(CharSequence charSequence) {
        this.f2064k = charSequence;
        return this;
    }
}
