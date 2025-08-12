package androidx.appcompat.view.menu;

import C.j;
import E.a;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.widget.LinearLayout;
import t0.C0402G;

public final class q implements a {

    /* renamed from: A  reason: collision with root package name */
    public r f2124A;

    /* renamed from: B  reason: collision with root package name */
    public MenuItem.OnActionExpandListener f2125B;

    /* renamed from: C  reason: collision with root package name */
    public boolean f2126C = false;

    /* renamed from: D  reason: collision with root package name */
    public ContextMenu.ContextMenuInfo f2127D;

    /* renamed from: a  reason: collision with root package name */
    public final int f2128a;

    /* renamed from: b  reason: collision with root package name */
    public final int f2129b;

    /* renamed from: c  reason: collision with root package name */
    public final int f2130c;

    /* renamed from: d  reason: collision with root package name */
    public final int f2131d;

    /* renamed from: e  reason: collision with root package name */
    public CharSequence f2132e;

    /* renamed from: f  reason: collision with root package name */
    public CharSequence f2133f;
    public Intent g;

    /* renamed from: h  reason: collision with root package name */
    public char f2134h;

    /* renamed from: i  reason: collision with root package name */
    public int f2135i = 4096;

    /* renamed from: j  reason: collision with root package name */
    public char f2136j;

    /* renamed from: k  reason: collision with root package name */
    public int f2137k = 4096;

    /* renamed from: l  reason: collision with root package name */
    public Drawable f2138l;

    /* renamed from: m  reason: collision with root package name */
    public int f2139m = 0;
    public final o n;

    /* renamed from: o  reason: collision with root package name */
    public G f2140o;

    /* renamed from: p  reason: collision with root package name */
    public MenuItem.OnMenuItemClickListener f2141p;

    /* renamed from: q  reason: collision with root package name */
    public CharSequence f2142q;

    /* renamed from: r  reason: collision with root package name */
    public CharSequence f2143r;

    /* renamed from: s  reason: collision with root package name */
    public ColorStateList f2144s = null;

    /* renamed from: t  reason: collision with root package name */
    public PorterDuff.Mode f2145t = null;

    /* renamed from: u  reason: collision with root package name */
    public boolean f2146u = false;

    /* renamed from: v  reason: collision with root package name */
    public boolean f2147v = false;

    /* renamed from: w  reason: collision with root package name */
    public boolean f2148w = false;

    /* renamed from: x  reason: collision with root package name */
    public int f2149x = 16;

    /* renamed from: y  reason: collision with root package name */
    public int f2150y;

    /* renamed from: z  reason: collision with root package name */
    public View f2151z;

    public q(o oVar, int i2, int i3, int i4, int i5, CharSequence charSequence, int i6) {
        this.n = oVar;
        this.f2128a = i3;
        this.f2129b = i2;
        this.f2130c = i4;
        this.f2131d = i5;
        this.f2132e = charSequence;
        this.f2150y = i6;
    }

    public static void c(int i2, int i3, String str, StringBuilder sb) {
        if ((i2 & i3) == i3) {
            sb.append(str);
        }
    }

    public final r a() {
        return this.f2124A;
    }

    public final a b(r rVar) {
        r rVar2 = this.f2124A;
        if (rVar2 != null) {
            rVar2.getClass();
        }
        this.f2151z = null;
        this.f2124A = rVar;
        this.n.onItemsChanged(true);
        r rVar3 = this.f2124A;
        if (rVar3 != null) {
            rVar3.f2152a = new j((Object) this, 18);
            rVar3.f2153b.setVisibilityListener(rVar3);
        }
        return this;
    }

    public final boolean collapseActionView() {
        if ((this.f2150y & 8) == 0) {
            return false;
        }
        if (this.f2151z == null) {
            return true;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f2125B;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionCollapse(this)) {
            return this.n.collapseItemActionView(this);
        }
        return false;
    }

    public final Drawable d(Drawable drawable) {
        if (drawable != null && this.f2148w && (this.f2146u || this.f2147v)) {
            drawable = drawable.mutate();
            if (this.f2146u) {
                D.a.h(drawable, this.f2144s);
            }
            if (this.f2147v) {
                D.a.i(drawable, this.f2145t);
            }
            this.f2148w = false;
        }
        return drawable;
    }

    public final boolean e() {
        r rVar;
        if ((this.f2150y & 8) == 0) {
            return false;
        }
        if (this.f2151z == null && (rVar = this.f2124A) != null) {
            this.f2151z = rVar.f2153b.onCreateActionView(this);
        }
        if (this.f2151z != null) {
            return true;
        }
        return false;
    }

    public final boolean expandActionView() {
        if (!e()) {
            return false;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f2125B;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionExpand(this)) {
            return this.n.expandItemActionView(this);
        }
        return false;
    }

    public final boolean f() {
        return (this.f2149x & 32) == 32;
    }

    public final void g(boolean z2) {
        this.f2149x = (z2 ? 4 : 0) | (this.f2149x & -5);
    }

    public final ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    public final View getActionView() {
        View view = this.f2151z;
        if (view != null) {
            return view;
        }
        r rVar = this.f2124A;
        if (rVar == null) {
            return null;
        }
        View onCreateActionView = rVar.f2153b.onCreateActionView(this);
        this.f2151z = onCreateActionView;
        return onCreateActionView;
    }

    public final int getAlphabeticModifiers() {
        return this.f2137k;
    }

    public final char getAlphabeticShortcut() {
        return this.f2136j;
    }

    public final CharSequence getContentDescription() {
        return this.f2142q;
    }

    public final int getGroupId() {
        return this.f2129b;
    }

    public final Drawable getIcon() {
        Drawable drawable = this.f2138l;
        if (drawable != null) {
            return d(drawable);
        }
        if (this.f2139m == 0) {
            return null;
        }
        Drawable o2 = C0402G.o(this.n.getContext(), this.f2139m);
        this.f2139m = 0;
        this.f2138l = o2;
        return d(o2);
    }

    public final ColorStateList getIconTintList() {
        return this.f2144s;
    }

    public final PorterDuff.Mode getIconTintMode() {
        return this.f2145t;
    }

    public final Intent getIntent() {
        return this.g;
    }

    public final int getItemId() {
        return this.f2128a;
    }

    public final ContextMenu.ContextMenuInfo getMenuInfo() {
        return this.f2127D;
    }

    public final int getNumericModifiers() {
        return this.f2135i;
    }

    public final char getNumericShortcut() {
        return this.f2134h;
    }

    public final int getOrder() {
        return this.f2130c;
    }

    public final SubMenu getSubMenu() {
        return this.f2140o;
    }

    public final CharSequence getTitle() {
        return this.f2132e;
    }

    public final CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f2133f;
        return charSequence != null ? charSequence : this.f2132e;
    }

    public final CharSequence getTooltipText() {
        return this.f2143r;
    }

    public final void h(boolean z2) {
        this.f2149x = z2 ? this.f2149x | 32 : this.f2149x & -33;
    }

    public final boolean hasSubMenu() {
        return this.f2140o != null;
    }

    public final boolean isActionViewExpanded() {
        return this.f2126C;
    }

    public final boolean isCheckable() {
        return (this.f2149x & 1) == 1;
    }

    public final boolean isChecked() {
        return (this.f2149x & 2) == 2;
    }

    public final boolean isEnabled() {
        return (this.f2149x & 16) != 0;
    }

    public final boolean isVisible() {
        r rVar = this.f2124A;
        if (rVar == null || !rVar.f2153b.overridesItemVisibility()) {
            if ((this.f2149x & 8) == 0) {
                return true;
            }
            return false;
        } else if ((this.f2149x & 8) != 0 || !this.f2124A.f2153b.isVisible()) {
            return false;
        } else {
            return true;
        }
    }

    public final MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    public final MenuItem setActionView(int i2) {
        int i3;
        Context context = this.n.getContext();
        View inflate = LayoutInflater.from(context).inflate(i2, new LinearLayout(context), false);
        this.f2151z = inflate;
        this.f2124A = null;
        if (inflate != null && inflate.getId() == -1 && (i3 = this.f2128a) > 0) {
            inflate.setId(i3);
        }
        this.n.onItemActionRequestChanged(this);
        return this;
    }

    public final MenuItem setAlphabeticShortcut(char c3) {
        if (this.f2136j == c3) {
            return this;
        }
        this.f2136j = Character.toLowerCase(c3);
        this.n.onItemsChanged(false);
        return this;
    }

    public final MenuItem setCheckable(boolean z2) {
        int i2 = this.f2149x;
        boolean z3 = z2 | (i2 & true);
        this.f2149x = z3 ? 1 : 0;
        if (i2 != z3) {
            this.n.onItemsChanged(false);
        }
        return this;
    }

    public final MenuItem setChecked(boolean z2) {
        int i2;
        int i3 = this.f2149x;
        if ((i3 & 4) != 0) {
            this.n.setExclusiveItemChecked(this);
        } else {
            int i4 = i3 & -3;
            if (z2) {
                i2 = 2;
            } else {
                i2 = 0;
            }
            int i5 = i2 | i4;
            this.f2149x = i5;
            if (i3 != i5) {
                this.n.onItemsChanged(false);
            }
        }
        return this;
    }

    public final a setContentDescription(CharSequence charSequence) {
        this.f2142q = charSequence;
        this.n.onItemsChanged(false);
        return this;
    }

    public final MenuItem setEnabled(boolean z2) {
        this.f2149x = z2 ? this.f2149x | 16 : this.f2149x & -17;
        this.n.onItemsChanged(false);
        return this;
    }

    public final MenuItem setIcon(int i2) {
        this.f2138l = null;
        this.f2139m = i2;
        this.f2148w = true;
        this.n.onItemsChanged(false);
        return this;
    }

    public final MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f2144s = colorStateList;
        this.f2146u = true;
        this.f2148w = true;
        this.n.onItemsChanged(false);
        return this;
    }

    public final MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f2145t = mode;
        this.f2147v = true;
        this.f2148w = true;
        this.n.onItemsChanged(false);
        return this;
    }

    public final MenuItem setIntent(Intent intent) {
        this.g = intent;
        return this;
    }

    public final MenuItem setNumericShortcut(char c3) {
        if (this.f2134h == c3) {
            return this;
        }
        this.f2134h = c3;
        this.n.onItemsChanged(false);
        return this;
    }

    public final MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.f2125B = onActionExpandListener;
        return this;
    }

    public final MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f2141p = onMenuItemClickListener;
        return this;
    }

    public final MenuItem setShortcut(char c3, char c4) {
        this.f2134h = c3;
        this.f2136j = Character.toLowerCase(c4);
        this.n.onItemsChanged(false);
        return this;
    }

    public final void setShowAsAction(int i2) {
        int i3 = i2 & 3;
        if (i3 == 0 || i3 == 1 || i3 == 2) {
            this.f2150y = i2;
            this.n.onItemActionRequestChanged(this);
            return;
        }
        throw new IllegalArgumentException("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
    }

    public final MenuItem setShowAsActionFlags(int i2) {
        setShowAsAction(i2);
        return this;
    }

    public final MenuItem setTitle(int i2) {
        setTitle((CharSequence) this.n.getContext().getString(i2));
        return this;
    }

    public final MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f2133f = charSequence;
        this.n.onItemsChanged(false);
        return this;
    }

    public final a setTooltipText(CharSequence charSequence) {
        this.f2143r = charSequence;
        this.n.onItemsChanged(false);
        return this;
    }

    public final MenuItem setVisible(boolean z2) {
        int i2;
        int i3 = this.f2149x;
        int i4 = i3 & -9;
        if (z2) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        int i5 = i2 | i4;
        this.f2149x = i5;
        if (i3 != i5) {
            this.n.onItemVisibleChanged(this);
        }
        return this;
    }

    public final String toString() {
        CharSequence charSequence = this.f2132e;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    public final MenuItem setAlphabeticShortcut(char c3, int i2) {
        if (this.f2136j == c3 && this.f2137k == i2) {
            return this;
        }
        this.f2136j = Character.toLowerCase(c3);
        this.f2137k = KeyEvent.normalizeMetaState(i2);
        this.n.onItemsChanged(false);
        return this;
    }

    public final MenuItem setIcon(Drawable drawable) {
        this.f2139m = 0;
        this.f2138l = drawable;
        this.f2148w = true;
        this.n.onItemsChanged(false);
        return this;
    }

    public final MenuItem setNumericShortcut(char c3, int i2) {
        if (this.f2134h == c3 && this.f2135i == i2) {
            return this;
        }
        this.f2134h = c3;
        this.f2135i = KeyEvent.normalizeMetaState(i2);
        this.n.onItemsChanged(false);
        return this;
    }

    public final MenuItem setShortcut(char c3, char c4, int i2, int i3) {
        this.f2134h = c3;
        this.f2135i = KeyEvent.normalizeMetaState(i2);
        this.f2136j = Character.toLowerCase(c4);
        this.f2137k = KeyEvent.normalizeMetaState(i3);
        this.n.onItemsChanged(false);
        return this;
    }

    public final MenuItem setTitle(CharSequence charSequence) {
        this.f2132e = charSequence;
        this.n.onItemsChanged(false);
        G g2 = this.f2140o;
        if (g2 != null) {
            g2.setHeaderTitle(charSequence);
        }
        return this;
    }

    public final MenuItem setActionView(View view) {
        int i2;
        this.f2151z = view;
        this.f2124A = null;
        if (view != null && view.getId() == -1 && (i2 = this.f2128a) > 0) {
            view.setId(i2);
        }
        this.n.onItemActionRequestChanged(this);
        return this;
    }
}
